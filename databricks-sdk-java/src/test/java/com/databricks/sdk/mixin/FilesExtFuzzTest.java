package com.databricks.sdk.mixin;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.core.utils.TestClockSupplier;
import com.databricks.sdk.mixin.FilesExtDownload.ByteRange;
import com.databricks.sdk.mixin.FilesExtDownload.RangeResponse;
import com.databricks.sdk.mixin.FilesExtDownload.ResilientDownload;
import com.databricks.sdk.mixin.FilesExtRetry.Budget;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Seeded random-input tests of the two parsers that take server input: the endpoint entries of the
 * endpoints API, and the byte ranges a download reads and resumes. Java 8 has no built-in fuzzer
 * and these tests add no dependency, so each test runs a fixed number of cases from a fixed seed: a
 * failure names its seed and case, and reproduces.
 */
public class FilesExtFuzzTest {
  private static final ObjectMapper MAPPER = new ObjectMapper();
  private static final int CASES = 400;

  private static final String[] APIS = {"IO_OFFLOAD", "FILES_API", "files_api", "", "OTHER"};
  private static final String[] VERSIONS = {"2.0", "3.0", "1.0", "2", "", "4.0"};
  private static final String[] SCHEMES = {"http", "https", "HTTPS", "ftp", "", "http://"};
  private static final String[] HOSTS = {
    "localhost",
    "ws.example.com",
    "proxy.example.com",
    "proxy.example.com:8443",
    "123.storage.us-west-2.example.com",
    "",
    " ",
    "a b",
    "user@evil.example.com",
    "evil.example.com/path",
    "evil.example.com?q=1",
    "evil.example.com#f",
    "host:99999",
    "host:-1",
    "[::1]:8080",
    "[::1",
    "xn--caf-dma.example",
    "café.example",
    "host:",
    ":8080",
    "a..b",
    "very-long-" + new String(new char[300]).replace('\0', 'x') + ".example.com",
  };

  private static Object randomScalar(Random r) {
    switch (r.nextInt(6)) {
      case 0:
        return null;
      case 1:
        return r.nextBoolean();
      case 2:
        return r.nextInt();
      case 3:
        return Collections.emptyList();
      case 4:
        return Collections.singletonMap("x", 1);
      default:
        return "s" + r.nextInt(10);
    }
  }

  private static <T> Object pick(Random r, T[] values) {
    // Mostly a value from the corpus, sometimes a wrong type or nothing.
    return r.nextInt(8) == 0 ? randomScalar(r) : values[r.nextInt(values.length)];
  }

  private static final String[] VALID_APIS = {"IO_OFFLOAD", "FILES_API"};
  private static final String[] VALID_VERSIONS = {"2.0", "3.0"};
  private static final String[] VALID_SCHEMES = {"http", "https"};
  private static final String[] VALID_HOSTS = {
    "localhost", "ws.example.com", "proxy.example.com", "proxy.example.com:8443"
  };

  /** An entry of valid parts, so that the boundaries between them are reached often. */
  private static Object nearValidEntry(Random r) {
    Map<String, Object> entry = new LinkedHashMap<>();
    entry.put("api", VALID_APIS[r.nextInt(VALID_APIS.length)]);
    entry.put("api_version", VALID_VERSIONS[r.nextInt(VALID_VERSIONS.length)]);
    entry.put("scheme", VALID_SCHEMES[r.nextInt(VALID_SCHEMES.length)]);
    entry.put("hostname", VALID_HOSTS[r.nextInt(VALID_HOSTS.length)]);
    entry.put("multipart_upload_supported", r.nextBoolean());
    return entry;
  }

  private static Object randomEntry(Random r) {
    if (r.nextBoolean()) {
      return nearValidEntry(r);
    }
    if (r.nextInt(10) == 0) {
      return randomScalar(r);
    }
    Map<String, Object> entry = new LinkedHashMap<>();
    if (r.nextInt(10) != 0) {
      entry.put("api", pick(r, APIS));
    }
    if (r.nextBoolean()) {
      entry.put("api_version", pick(r, VERSIONS));
    }
    if (r.nextInt(10) != 0) {
      entry.put("scheme", pick(r, SCHEMES));
    }
    if (r.nextInt(10) != 0) {
      entry.put("hostname", pick(r, HOSTS));
    }
    if (r.nextBoolean()) {
      entry.put("multipart_upload_supported", r.nextBoolean() ? r.nextBoolean() : randomScalar(r));
    }
    if (r.nextInt(4) == 0) {
      entry.put("extra_" + r.nextInt(3), randomScalar(r));
    }
    return entry;
  }

  private static String randomBody(Random r) throws IOException {
    switch (r.nextInt(12)) {
      case 0:
        return "";
      case 1:
        return "not json";
      case 2:
        return "[]";
      case 3:
        return MAPPER.writeValueAsString(Collections.singletonMap("endpoints", randomScalar(r)));
      default:
        List<Object> entries = new ArrayList<>();
        for (int i = r.nextInt(7); i > 0; i--) {
          entries.add(randomEntry(r));
        }
        return MAPPER.writeValueAsString(Collections.singletonMap("endpoints", entries));
    }
  }

  private static final Pattern BASE_URL = Pattern.compile("^https?://[^/?#@\\s]+$");

  /** Every listed endpoint the parser accepts is a bare http or https origin, and none throws. */
  @ParameterizedTest
  @ValueSource(strings = {"http://localhost", "https://ws.example.com"})
  void endpointEntries_neverFailDiscovery_andEveryAcceptedEntryIsSafe(String workspace)
      throws IOException {
    for (int i = 0; i < CASES; i++) {
      Random r = new Random(0x46494c45L + i);
      String body = randomBody(r);
      int status = r.nextInt(10) == 0 ? 500 : 200;
      HttpClient server =
          request -> {
            Map<String, List<String>> headers = new LinkedHashMap<>();
            headers.put("Content-Type", Collections.singletonList("application/json"));
            return new Response(
                request,
                request.getUri().toURL(),
                status,
                "status " + status,
                headers,
                new ByteArrayInputStream(body.getBytes(StandardCharsets.UTF_8)));
          };
      DatabricksConfig config =
          new DatabricksConfig()
              .setHost(workspace)
              .setCredentialsProvider(new DummyCredentialsProvider())
              .setHttpClient(server);
      List<FilesExtEndpoint> resolved;
      try {
        resolved =
            new FilesExtEndpoints(
                    config,
                    true,
                    new TestClockSupplier(Instant.parse("2026-11-13T00:00:00Z")),
                    Duration.ofSeconds(5))
                .resolve();
      } catch (RuntimeException e) {
        throw new AssertionError("case " + i + " threw for body " + body, e);
      }
      assertFalse(resolved.isEmpty(), "case " + i + ": discovery must never leave no endpoint");
      for (FilesExtEndpoint e : resolved) {
        String where = "case " + i + ", body " + body + ": " + e.kind() + " " + e.baseUrl();
        assertNotNull(e.kind(), where);
        assertTrue(BASE_URL.matcher(e.baseUrl()).matches(), where);
        URI uri = URI.create(e.baseUrl());
        assertNotNull(uri.getHost(), where);
        assertTrue(uri.getPort() == -1 || (uri.getPort() > 0 && uri.getPort() < 65536), where);
      }
    }
  }

  /** A body that serves {@code data} in random chunks, breaking after {@code breakAt} bytes. */
  private static InputStream chunked(byte[] data, Random r, int breakAt) {
    return new InputStream() {
      private int pos;

      @Override
      public int read() {
        throw new UnsupportedOperationException();
      }

      @Override
      public int read(byte[] b, int off, int len) throws IOException {
        if (breakAt >= 0 && pos >= breakAt) {
          throw new IOException("break at " + pos);
        }
        if (pos >= data.length) {
          return -1;
        }
        int limit = breakAt >= 0 ? Math.min(data.length, breakAt) : data.length;
        int n = Math.min(Math.min(len, limit - pos), 1 + r.nextInt(17));
        if (n <= 0) {
          throw new IOException("break at " + pos);
        }
        System.arraycopy(data, pos, b, off, n);
        pos += n;
        return n;
      }
    };
  }

  /**
   * A download of a random range of a random file, served in random chunks with random breaks and,
   * sometimes, a body longer than asked for: it either reads exactly the range or fails with a
   * walk, never writes past the range, and each resume asks for the next byte, guarded by the first
   * answer's Last-Modified.
   */
  @ParameterizedTest
  @ValueSource(ints = {0, 1, 2, 3})
  void rangeReads_readExactlyTheRange_orFail_andResumeFromTheNextByte(int seedGroup) {
    for (int i = 0; i < CASES; i++) {
      long seed = 0x52414e47L + seedGroup * 100_000L + i;
      Random r = new Random(seed);
      byte[] file = new byte[r.nextInt(200)];
      r.nextBytes(file);
      long start = file.length == 0 || r.nextBoolean() ? 0 : r.nextInt(file.length);
      Long end =
          r.nextBoolean() || file.length == 0
              ? null
              : Long.valueOf(start + r.nextInt((int) (file.length - start)));
      ByteRange range = new ByteRange(start, end);
      boolean lastModified = r.nextInt(5) != 0;
      boolean overlong = r.nextInt(12) == 0;
      List<ByteRange> asked = new ArrayList<>();
      List<String> guards = new ArrayList<>();
      FilesExtDownload.RangeOpener opener =
          (requested, guard, expected, status) -> {
            asked.add(requested);
            guards.add(guard);
            int from = (int) requested.start;
            int to =
                requested.endOrNull == null ? file.length : (int) (long) requested.endOrNull + 1;
            to = Math.min(to, file.length);
            byte[] slice = Arrays.copyOfRange(file, Math.min(from, to), to);
            // The length the server reports is the true one; an over-long body breaks it.
            long reported = slice.length;
            if (overlong) {
              byte[] longer = Arrays.copyOf(slice, slice.length + 1 + r.nextInt(5));
              slice = longer;
            }
            int breakAt = r.nextInt(3) == 0 && slice.length > 0 ? r.nextInt(slice.length) : -1;
            return Result.of(
                new RangeResponse(
                    requested.endOrNull == null ? Long.valueOf(reported) : null,
                    "application/octet-stream",
                    lastModified ? "yesterday" : null,
                    chunked(slice, r, breakAt)));
          };
      TransferStatus status = new TransferStatus(true, 0);
      status.commit();
      Result<ResilientDownload> opened =
          ResilientDownload.open(
              opener, new Budget(null, Duration.ofDays(1), 3), status, range, null);
      String where = "seed " + seed + ", file " + file.length + ", range " + range;
      assertFalse(opened.failed(), where);
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      byte[] buffer = new byte[1 + r.nextInt(32)];
      Result<Integer> read;
      int reads = 0;
      while (!(read = opened.value.read(buffer, 0, buffer.length)).failed() && read.value >= 0) {
        out.write(buffer, 0, read.value);
        if (++reads > 10_000) {
          fail(where + ": the read never ended");
        }
      }
      opened.value.close();
      int wantEnd = end == null ? file.length : (int) (long) end + 1;
      byte[] want = Arrays.copyOfRange(file, (int) start, wantEnd);
      byte[] got = out.toByteArray();
      assertTrue(got.length <= want.length, where + ": read past the range");
      assertArrayEquals(Arrays.copyOf(want, got.length), got, where + ": wrong bytes");
      if (!read.failed()) {
        assertArrayEquals(want, got, where + ": ended early without a failure");
      } else {
        assertEquals(Decision.WALK, read.failure.decision, where);
      }
      long next = start;
      for (int k = 1; k < asked.size(); k++) {
        assertTrue(asked.get(k).start >= next, where + ": a resume went back");
        assertEquals(end, asked.get(k).endOrNull, where + ": a resume changed the end");
        assertEquals("yesterday", guards.get(k), where + ": a resume without the guard");
        next = asked.get(k).start;
      }
      if (!lastModified) {
        assertEquals(1, asked.size(), where + ": resumed without Last-Modified");
      }
    }
  }

  /** The range check accepts exactly the ranges it should, and closes what it refuses. */
  @ParameterizedTest
  @ValueSource(ints = {0, 1})
  void rangeChecks_acceptExactlyTheRule(int seedGroup) {
    int[] statuses = {200, 201, 206, 204, 404};
    for (int i = 0; i < CASES; i++) {
      Random r = new Random(0x43484b52L + seedGroup * 100_000L + i);
      long start = r.nextBoolean() ? 0 : r.nextInt(50);
      Long end = r.nextBoolean() ? null : Long.valueOf(start + r.nextInt(50));
      ByteRange requested = new ByteRange(start, end);
      int status = statuses[r.nextInt(statuses.length)];
      Long length = r.nextInt(4) == 0 ? null : Long.valueOf(r.nextInt(60));
      Long expected = r.nextInt(3) == 0 ? null : Long.valueOf(r.nextInt(60));
      boolean[] closed = {false};
      RangeResponse response =
          new RangeResponse(
              length,
              null,
              null,
              new ByteArrayInputStream(new byte[0]) {
                @Override
                public void close() {
                  closed[0] = true;
                }
              });
      boolean accept =
          requested.isWholeFile()
              || status == 206
              || (status == 200 && expected != null && expected.equals(length));
      String where = "case " + i + ": " + requested + " status " + status + " length " + length;
      try {
        assertEquals(
            response,
            FilesExtEndpointClients.checkRange(requested, status, response, expected, "x"),
            where);
        assertTrue(accept, where + ": accepted what the rule refuses");
        assertFalse(closed[0], where);
      } catch (IllegalArgumentException e) {
        assertFalse(accept, where + ": refused what the rule accepts");
        assertTrue(closed[0], where + ": a refused response was left open");
      }
    }
  }
}

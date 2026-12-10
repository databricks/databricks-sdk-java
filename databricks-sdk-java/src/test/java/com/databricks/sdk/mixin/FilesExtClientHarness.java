package com.databricks.sdk.mixin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.core.utils.FakeTimer;
import com.databricks.sdk.core.utils.Timer;
import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.databricks.sdk.mixin.FilesExtEndpointClients.FilesApiClient;
import com.databricks.sdk.mixin.FilesExtEndpointClients.Transfer;
import com.databricks.sdk.mixin.FilesExtUploadWalk.UploadClient;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;

/**
 * The endpoint clients' tests' rig: a FilesExt built from a config whose HTTP client is the {@link
 * FilesExtFakeServer}, optionally wrapped, and the transfer its clients share, on a fake timer. The
 * fake checks every request's shape (credentials, session tokens, Content-Length) as the contract
 * does.
 */
final class FilesExtClientHarness {
  static final String HOST = "http://localhost";
  static final String PATH = "/Volumes/catalog/schema/volume/file.bin";

  final FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
  final FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
  final FakeTimer timer = new FakeTimer();
  final Transfer transfer;

  FilesExtClientHarness() {
    this(fake -> fake);
  }

  FilesExtClientHarness(Function<HttpClient, HttpClient> wrap) {
    this(wrap, null);
  }

  FilesExtClientHarness(Function<HttpClient, HttpClient> wrap, String workspaceIdOrNull) {
    this(wrap, workspaceIdOrNull, false);
  }

  /** As above, with the configuration's {@code disableRetries} as given. */
  FilesExtClientHarness(
      Function<HttpClient, HttpClient> wrap, String workspaceIdOrNull, boolean retriesDisabled) {
    HttpClient http = wrap.apply(fake);
    DatabricksConfig config =
        new DatabricksConfig()
            .setHost(HOST)
            .setCredentialsProvider(new DummyCredentialsProvider())
            .setHttpClient(http)
            .setDisableRetries(retriesDisabled);
    FilesExt files = new FilesExt(new ApiClient(config), config);
    transfer =
        new Transfer(
            files.singleAttemptApiClient(),
            files.workspaceResponses(),
            http,
            HOST,
            workspaceIdOrNull,
            timer,
            Clock.fixed(Instant.parse("2026-11-12T00:00:00Z"), ZoneOffset.UTC),
            Duration.ofMinutes(5),
            config);
  }

  FilesApiClient workspace() {
    return new FilesApiClient(transfer, new FilesExtEndpoint(Kind.FILES_API_V2, HOST, false));
  }

  FilesExtPresigned.PresignedClient presigned() {
    return new FilesExtPresigned.PresignedClient(
        transfer, new FilesExtEndpoint(Kind.IO_OFFLOAD, HOST, true));
  }

  /** The built-in order: presigned, then the workspace. */
  List<UploadClient> builtInOrder() {
    return Arrays.asList(presigned(), workspace());
  }

  /** Uploads {@code content} as a one-pass stream over {@code clients}, with 4-byte parts. */
  static void upload(
      List<? extends UploadClient> clients, byte[] content, boolean parallel, int minMultipartSize)
      throws IOException {
    FilesExtUploadWalk.upload(
        clients,
        FilesExtUploadData.fromStream(new ByteArrayInputStream(content)),
        PATH,
        null,
        4,
        1,
        parallel,
        parallel ? 2 : null,
        minMultipartSize);
  }

  void assertNoViolations() {
    assertEquals(Collections.emptyList(), fake.violations());
    assertNull(fake.credentialViolation());
  }

  static Response response(Request request, int status, String body, Map<String, String> headers) {
    Map<String, List<String>> all = new HashMap<>();
    headers.forEach((k, v) -> all.put(k, Collections.singletonList(v)));
    return new Response(request, status, "status " + status, all, body);
  }

  static HttpClient recordingWorkspacePuts(HttpClient fake, List<Request> puts) {
    return request -> {
      if (request.getMethod().equals("PUT") && request.getUri().getHost().equals("localhost")) {
        puts.add(request);
      }
      return fake.execute(request);
    };
  }

  /** The transfer threads still alive, each given a moment to finish exiting. */
  static List<String> transferThreads() throws InterruptedException {
    List<String> names = new ArrayList<>();
    for (Thread t : Thread.getAllStackTraces().keySet()) {
      if (t.getName().startsWith(FilesExtUploadWalk.TRANSFER_THREAD_NAME)) {
        t.join(5000);
        if (t.isAlive()) {
          names.add(t.getName());
        }
      }
    }
    return names;
  }

  /** A fake clock that several transfer threads may sleep on at once. */
  static final class ConcurrentFakeTimer implements Timer {
    private final AtomicLong now = new AtomicLong();

    @Override
    public void sleep(long milliseconds) {
      now.addAndGet(milliseconds);
    }

    @Override
    public long getCurrentTime() {
      return now.get();
    }
  }

  static void awaitUninterruptibly(CountDownLatch latch) {
    while (true) {
      try {
        latch.await();
        return;
      } catch (InterruptedException e) {
        // Keep waiting, as a blocked socket read does.
      }
    }
  }
}

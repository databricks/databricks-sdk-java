package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.mixin.FilesExtDownload.ByteRange;
import com.databricks.sdk.mixin.FilesExtDownload.DownloadClient;
import com.databricks.sdk.mixin.FilesExtDownload.RangeOpener;
import com.databricks.sdk.mixin.FilesExtDownload.RangeResponse;
import com.databricks.sdk.mixin.FilesExtDownload.ResilientDownload;
import com.databricks.sdk.mixin.FilesExtDownload.WalkingDownloadStream;
import com.databricks.sdk.mixin.FilesExtRetry.Budget;
import com.databricks.sdk.mixin.FilesExtRetry.Cancelled;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.RequestFailed;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.UncheckedIOException;
import java.net.SocketTimeoutException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.impl.execchain.RequestAbortedException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * The download engine: a range read that resumes after a break, the walking stream, the split into
 * ranges, and the ranges written to a file.
 */
public class FilesExtDownloadTest {
  private static final Duration FOREVER = Duration.ofDays(365);
  private static final String LAST_MODIFIED = "yesterday";

  private static byte[] bytes(String s) {
    return s.getBytes(UTF_8);
  }

  /** A body that returns one scripted chunk per read, or throws a scripted exception. */
  static class ScriptedBody extends InputStream {
    private final LinkedList<Object> chunks;
    boolean closed;

    ScriptedBody(Object... chunks) {
      this.chunks = new LinkedList<>(Arrays.asList(chunks));
    }

    @Override
    public int read() {
      throw new UnsupportedOperationException();
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
      if (chunks.isEmpty()) {
        return -1;
      }
      Object next = chunks.removeFirst();
      if (next instanceof IOException) {
        throw (IOException) next;
      }
      if (next instanceof RuntimeException) {
        throw (RuntimeException) next;
      }
      byte[] chunk = (byte[]) next;
      System.arraycopy(chunk, 0, b, off, chunk.length);
      return chunk.length;
    }

    @Override
    public void close() {
      closed = true;
    }
  }

  private static RangeResponse response(Long contentLength, Object... chunks) {
    return response(contentLength, LAST_MODIFIED, chunks);
  }

  private static RangeResponse response(Long contentLength, String lastModified, Object... chunks) {
    return new RangeResponse(
        contentLength, "application/octet-stream", lastModified, new ScriptedBody(chunks));
  }

  /** Answers with the given responses or failures in turn, recording what it was asked. */
  static final class ScriptedOpener implements RangeOpener {
    private final LinkedList<Object> outcomes;
    final List<ByteRange> ranges = new ArrayList<>();
    final List<String> guards = new ArrayList<>();
    final List<Long> expectedLengths = new ArrayList<>();

    ScriptedOpener(Object... outcomes) {
      this.outcomes = new LinkedList<>(Arrays.asList(outcomes));
    }

    @Override
    public Result<RangeResponse> open(
        ByteRange requested,
        String ifUnmodifiedSinceOrNull,
        Long expectedLengthOrNull,
        TransferStatus status) {
      ranges.add(requested);
      guards.add(ifUnmodifiedSinceOrNull);
      expectedLengths.add(expectedLengthOrNull);
      Object next = outcomes.removeFirst();
      return next instanceof Failure
          ? Result.failed((Failure) next)
          : Result.of((RangeResponse) next);
    }
  }

  private static TransferStatus committed() {
    TransferStatus status = new TransferStatus(false, 0);
    status.commit();
    return status;
  }

  private static ResilientDownload open(
      RangeOpener opener, Budget budget, TransferStatus status, ByteRange range, String guard) {
    Result<ResilientDownload> opened = ResilientDownload.open(opener, budget, status, range, guard);
    assertFalse(opened.failed(), "the first open failed");
    return opened.value;
  }

  /** The bytes until the end, or the failure that ended the read. */
  private static Object readAll(ResilientDownload download) {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buffer = new byte[64];
    while (true) {
      Result<Integer> read = download.read(buffer, 0, buffer.length);
      if (read.failed()) {
        return read.failure;
      }
      if (read.value < 0) {
        return new String(out.toByteArray(), UTF_8);
      }
      out.write(buffer, 0, read.value);
    }
  }

  private static Failure readFailure(ResilientDownload download) {
    Object result = readAll(download);
    assertInstanceOf(Failure.class, result, "read " + result);
    return (Failure) result;
  }

  private static IOException cut() {
    return new IOException("cut");
  }

  @Test
  void resumesAfterABreak_fromTheOffset_guardedByTheFirstLastModified() {
    ScriptedOpener opener =
        new ScriptedOpener(response(6L, bytes("abc"), cut()), response(3L, bytes("def")));
    ResilientDownload download =
        open(opener, new Budget(null, FOREVER, 1), committed(), new ByteRange(0, null), null);

    assertEquals("abcdef", readAll(download));
    assertEquals("bytes=3-", opener.ranges.get(1).header());
    assertEquals(Arrays.asList(null, LAST_MODIFIED), opener.guards);
    // The resume knows the rest is 3 bytes long, from the first Content-Length.
    assertEquals(3L, opener.expectedLengths.get(1));
  }

  @Test
  void stopsResuming_withoutProgress() {
    IOException cut = cut();
    ScriptedOpener opener =
        new ScriptedOpener(response(null, cut), response(null, cut), response(null, bytes("x")));
    ResilientDownload download =
        open(opener, new Budget(null, FOREVER, 1), committed(), new ByteRange(0, null), null);

    Failure failure = readFailure(download);

    assertEquals(Decision.WALK, failure.decision);
    assertSame(cut, failure.error.getCause());
    assertEquals(2, opener.ranges.size());
  }

  @Test
  void surfacesTheBreak_withTheDecisionOfAFailedReopen() {
    IOException cut = cut();
    ScriptedOpener opener =
        new ScriptedOpener(
            response(null, bytes("a"), cut),
            new Failure(new IllegalArgumentException("reopen failed"), Decision.RAISE));
    ResilientDownload download =
        open(opener, new Budget(null, FOREVER, 1), committed(), new ByteRange(0, null), null);

    Failure failure = readFailure(download);

    assertEquals(Decision.RAISE, failure.decision);
    assertInstanceOf(DatabricksError.class, failure.error);
    assertSame(cut, failure.error.getCause());
  }

  @Test
  void stopsWhenCancelled() {
    TransferStatus status = committed();
    ResilientDownload download =
        open(
            new ScriptedOpener(response(null, bytes("abc"), bytes("def"))),
            new Budget(null, FOREVER, 1),
            status,
            new ByteRange(0, null),
            null);
    assertEquals(3, download.read(new byte[8], 0, 8).value);

    status.cancel();

    Result<Integer> read = download.read(new byte[8], 0, 8);
    assertInstanceOf(Cancelled.class, read.failure.error);
    assertEquals(Decision.WALK, read.failure.decision);
  }

  @Test
  void doesNotResume_afterAnUnexpectedError() {
    IllegalStateException error = new IllegalStateException("unexpected");
    ScriptedOpener opener =
        new ScriptedOpener(response(null, bytes("a"), error), response(null, bytes("x")));
    ResilientDownload download =
        open(opener, new Budget(null, FOREVER, 1), committed(), new ByteRange(0, null), null);

    Failure failure = readFailure(download);

    assertSame(error, failure.error);
    assertEquals(Decision.WALK, failure.decision);
    assertEquals(1, opener.ranges.size());
  }

  @Test
  void skipsEmptyChunks() {
    ResilientDownload download =
        open(
            new ScriptedOpener(response(null, bytes("ab"), new byte[0], bytes("cd"))),
            new Budget(null, FOREVER, 1),
            new TransferStatus(false, 0),
            new ByteRange(0, null),
            null);

    assertEquals("abcd", readAll(download));
  }

  @Test
  void resumesWithTheCallersIfUnmodifiedSince() {
    ScriptedOpener opener =
        new ScriptedOpener(response(null, bytes("a"), cut()), response(null, bytes("b")));
    ResilientDownload download =
        open(opener, new Budget(null, FOREVER, 1), committed(), new ByteRange(0, null), "caller");

    assertEquals("ab", readAll(download));
    assertEquals(Arrays.asList("caller", "caller"), opener.guards);
  }

  @Test
  void stopsAtTheTotalResumeBudget() {
    IOException second = cut();
    ScriptedOpener opener =
        new ScriptedOpener(
            response(null, bytes("a"), cut()),
            response(null, bytes("b"), second),
            response(null, bytes("x")));
    ResilientDownload download =
        open(opener, new Budget(1, FOREVER, null), committed(), new ByteRange(0, null), null);

    // The second break made progress, but the one resume allowed is spent.
    Failure failure = readFailure(download);
    assertSame(second, failure.error.getCause());
    assertEquals(2, opener.ranges.size());
  }

  @ParameterizedTest
  @CsvSource(
      value = {"5, null", "null, 6"},
      nullValues = "null")
  void resumesABodyThatEndsShort(Long end, Long contentLength) {
    ScriptedOpener opener =
        new ScriptedOpener(response(contentLength, bytes("abc")), response(null, bytes("def")));
    ResilientDownload download =
        open(opener, new Budget(null, FOREVER, 1), committed(), new ByteRange(0, end), null);

    assertEquals("abcdef", readAll(download));
    assertEquals(3, opener.ranges.get(1).start);
    assertEquals(end, opener.ranges.get(1).endOrNull);
  }

  @ParameterizedTest
  @CsvSource(
      value = {"2, null", "null, 3"},
      nullValues = "null")
  void failsABodyLongerThanExpected(Long end, Long contentLength) {
    ResilientDownload download =
        open(
            new ScriptedOpener(response(contentLength, bytes("ab"), bytes("cd"))),
            new Budget(null, FOREVER, 1),
            new TransferStatus(false, 0),
            new ByteRange(0, end),
            null);
    assertEquals(2, download.read(new byte[8], 0, 8).value);

    Result<Integer> read = download.read(new byte[8], 0, 8);

    assertEquals(Decision.WALK, read.failure.decision);
    assertInstanceOf(IOException.class, read.failure.error.getCause());
    assertTrue(read.failure.error.getMessage().contains("went past byte 3"));
  }

  @Test
  void failsABodyThatEndsShort_withoutAResume() {
    ResilientDownload download =
        open(
            new ScriptedOpener(response(null, bytes("abc"))),
            new Budget(0, FOREVER, 0),
            new TransferStatus(false, 0),
            new ByteRange(0, 5L),
            null);

    Failure failure = readFailure(download);

    assertEquals(Decision.WALK, failure.decision);
    assertTrue(failure.error.getMessage().contains("ended at byte 3 of 6"));
  }

  @Test
  void doesNotResumeBeforeCommit_unlessNoEndpointIsLeft() {
    ScriptedOpener opener = new ScriptedOpener(response(null, cut()), response(3L, bytes("abc")));
    ResilientDownload download =
        open(
            opener,
            new Budget(null, FOREVER),
            new TransferStatus(false, 0),
            new ByteRange(0, null),
            null);

    assertEquals(Decision.WALK, readFailure(download).decision);
    assertEquals(1, opener.ranges.size());
  }

  @Test
  void resumesBeforeCommit_onTheLastEndpoint() {
    ScriptedOpener opener = new ScriptedOpener(response(null, cut()), response(3L, bytes("abc")));
    ResilientDownload download =
        open(
            opener,
            new Budget(null, FOREVER, 1),
            new TransferStatus(true, 0),
            new ByteRange(0, null),
            null);

    assertEquals("abc", readAll(download));
  }

  @Test
  void doesNotResume_withoutLastModified() {
    ScriptedOpener opener =
        new ScriptedOpener(response(null, null, bytes("a"), cut()), response(null, bytes("x")));
    ResilientDownload download =
        open(opener, new Budget(null, FOREVER, 1), committed(), new ByteRange(0, null), null);

    assertEquals(Decision.WALK, readFailure(download).decision);
    assertEquals(1, opener.ranges.size());
  }

  @Test
  void anInterruptDuringABrokenRead_failsTheTransfer_withoutAResume() {
    ScriptedOpener opener = new ScriptedOpener(response(null, cut()), response(null, bytes("x")));
    ResilientDownload download =
        open(opener, new Budget(null, FOREVER, 1), committed(), new ByteRange(0, null), null);
    Thread.currentThread().interrupt();
    try {
      DatabricksException e =
          assertThrows(DatabricksException.class, () -> download.read(new byte[8], 0, 8));
      assertEquals("Current thread was interrupted", e.getMessage());
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
    assertEquals(1, opener.ranges.size());
  }

  @Test
  void close_closesTheOpenResponse() {
    RangeResponse first = response(null, bytes("a"));
    ResilientDownload download =
        open(
            new ScriptedOpener(first),
            new Budget(null, FOREVER, 1),
            committed(),
            new ByteRange(0, null),
            null);

    download.close();

    assertTrue(((ScriptedBody) first.body).closed);
  }

  /** A client whose getFileRange opens scripted outcomes, recording the guard it was given. */
  static final class Client implements DownloadClient {
    private final String name;
    private final LinkedList<Object> outcomes;
    final List<String> guards = new ArrayList<>();
    final List<ByteRange> ranges = Collections.synchronizedList(new ArrayList<>());

    Client(String name, Object... outcomes) {
      this.name = name;
      this.outcomes = new LinkedList<>(Arrays.asList(outcomes));
    }

    @Override
    public String name() {
      return name;
    }

    @Override
    public synchronized Result<ResilientDownload> getFileRange(
        String path, ByteRange range, String ifUnmodifiedSinceOrNull, TransferStatus status) {
      guards.add(ifUnmodifiedSinceOrNull);
      ranges.add(range);
      Object next = outcomes.removeFirst();
      if (next instanceof Failure) {
        return Result.failed((Failure) next);
      }
      return ResilientDownload.open(
          new ScriptedOpener(next),
          new Budget(0, FOREVER, 0),
          status,
          range,
          ifUnmodifiedSinceOrNull);
    }
  }

  private static String readAll(InputStream in) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buffer = new byte[64];
    for (int n; (n = in.read(buffer)) >= 0; ) {
      out.write(buffer, 0, n);
    }
    return new String(out.toByteArray(), UTF_8);
  }

  @Test
  void walkingStream_walksAtOpenAndBeforeTheFirstByte() throws IOException {
    List<Client> clients =
        Arrays.asList(
            new Client("a", new Failure(new IllegalArgumentException("a"), Decision.WALK)),
            new Client("b", response(null, cut())),
            new Client("c", response(4L, bytes("data"))));

    try (WalkingDownloadStream stream = new WalkingDownloadStream(clients, "/f")) {
      assertEquals("data", readAll(stream));
    }
  }

  @Test
  void walkingStream_describesTheFileFromTheFirstEndpointThatAnswers() {
    List<Client> clients =
        Arrays.asList(
            new Client("a", new Failure(new IllegalArgumentException("a"), Decision.WALK)),
            new Client("b", response(4L, bytes("data"))));

    WalkingDownloadStream stream = new WalkingDownloadStream(clients, "/f");

    assertEquals(4L, stream.contentLengthOrNull());
    assertEquals("application/octet-stream", stream.contentTypeOrNull());
    assertEquals(LAST_MODIFIED, stream.lastModifiedOrNull());
  }

  @Test
  void walkingStream_asksLaterEndpointsForTheFileItDescribed() {
    // The file changed after the first endpoint described it: the next fails the precondition.
    DatabricksError changed = new DatabricksError("FAILED_PRECONDITION", "412", 412);
    Failure precondition =
        new Failure(changed, FilesExtRetry.commonDecision(new RequestFailed(changed, 412, null)));
    Client a = new Client("a", response(null, cut()));
    Client b = new Client("b", precondition);
    Client c = new Client("c", response(null, bytes("new")));
    WalkingDownloadStream stream = new WalkingDownloadStream(Arrays.asList(a, b, c), "/f");

    assertSame(changed, assertThrows(IOException.class, () -> stream.read(new byte[8])).getCause());
    assertEquals(Collections.singletonList(null), a.guards);
    assertEquals(Collections.singletonList(LAST_MODIFIED), b.guards);
    assertEquals(Collections.emptyList(), c.guards);
  }

  static Stream<Arguments> unpinnedTransfers() {
    return Stream.of(
        Arguments.of("two ranges, pinned", 2, LAST_MODIFIED, Arrays.asList("downloaded", "2")),
        Arguments.of("one range, unpinned", 1, null, Arrays.asList("downloaded", "1")),
        Arguments.of(
            "two ranges, unpinned",
            2,
            null,
            Arrays.asList("Not downloading in ranges: no Last-Modified to guard them with", "0")));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("unpinnedTransfers")
  void downloadRanges_needALastModifiedToSplitAFile(
      String name, int rangeCount, String pin, List<String> want) {
    List<Object> outcomes = new ArrayList<>();
    for (int i = 0; i < rangeCount; i++) {
      outcomes.add(response(2L, bytes("ab")));
    }
    Client client = new Client("a", outcomes.toArray());

    Failure failure =
        FilesExtDownload.downloadRanges(
            client,
            new TransferStatus(false, 0),
            "/f",
            FilesExtDownload.splitIntoRanges(2L * rangeCount, 2),
            pin,
            new MemorySink(2 * rangeCount),
            1);

    assertEquals(
        want,
        Arrays.asList(
            failure == null ? "downloaded" : failure.error.getCause().getMessage(),
            String.valueOf(client.ranges.size())));
  }

  static Stream<Arguments> walksAfterTheFirstResponse() {
    return Stream.of(
        Arguments.of("first response has a Last-Modified", LAST_MODIFIED, "walked: new"),
        Arguments.of("first response has none", null, "raised"));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("walksAfterTheFirstResponse")
  void walkingStream_walksBeforeTheFirstByteOnlyToAPinnedEndpoint(
      String name, String lastModified, String want) throws IOException {
    // The first endpoint's metadata was returned; another endpoint may only serve that version.
    Client a = new Client("a", response(null, lastModified, cut()));
    Client b = new Client("b", response(null, bytes("new")));
    WalkingDownloadStream stream = new WalkingDownloadStream(Arrays.asList(a, b), "/f");

    String got;
    try {
      byte[] buffer = new byte[8];
      got = "walked: " + new String(buffer, 0, stream.read(buffer), UTF_8);
    } catch (RuntimeException | IOException e) {
      got = "raised";
    }

    assertEquals(want, got);
  }

  static Stream<Arguments> bodyFailuresAfterTheFirstByte() {
    // The body's IOException ends the resumes as an SDK error; anything else ends them at once. A
    // timeout is an InterruptedIOException, but no interruption of the caller; an aborted request
    // is one.
    return Stream.of(
        Arguments.of("a cut", cut(), DatabricksError.class, false),
        Arguments.of(
            "a read timeout",
            new SocketTimeoutException("Read timed out"),
            DatabricksError.class,
            false),
        Arguments.of(
            "a connect timeout",
            new ConnectTimeoutException("Connect timed out"),
            DatabricksError.class,
            false),
        Arguments.of(
            "a connection-pool timeout",
            new ConnectionPoolTimeoutException("Timeout waiting for connection"),
            DatabricksError.class,
            false),
        Arguments.of(
            "an aborted request",
            new RequestAbortedException("Request aborted"),
            DatabricksError.class,
            true),
        Arguments.of(
            "an unchecked error",
            new IllegalStateException("the body broke"),
            IllegalStateException.class,
            false));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("bodyFailuresAfterTheFirstByte")
  void walkingStream_raisesAfterTheFirstByte(
      String name, Exception failure, Class<?> cause, boolean interrupted) throws IOException {
    Client b = new Client("b", response(null, bytes("data")));
    WalkingDownloadStream stream =
        new WalkingDownloadStream(
            Arrays.asList(new Client("a", response(null, bytes("x"), failure)), b), "/f");

    assertEquals('x', stream.read());
    // The stream is the caller's by now: the error is the cause of an IOException.
    IOException e;
    boolean marked;
    try {
      e = assertThrows(IOException.class, () -> stream.read(new byte[8]));
    } finally {
      marked = Thread.interrupted();
    }
    assertEquals(
        Arrays.asList(interrupted, interrupted),
        Arrays.asList(marked, e instanceof InterruptedIOException),
        e.toString());
    assertInstanceOf(cause, e.getCause());
    assertTrue(
        e.getCause() == failure || e.getCause().getCause() == failure,
        String.valueOf(e.getCause()));
    assertEquals(Collections.emptyList(), b.guards);
  }

  @Test
  void walkingStream_throwsTheLastEndpointsFailure_atOpen() {
    IllegalArgumentException last = new IllegalArgumentException("b");
    List<Client> clients =
        Arrays.asList(
            new Client("a", new Failure(new IllegalArgumentException("a"), Decision.WALK)),
            new Client("b", new Failure(last, Decision.WALK)));

    assertSame(
        last,
        assertThrows(
            IllegalArgumentException.class, () -> new WalkingDownloadStream(clients, "/f")));
  }

  @Test
  void walkingStream_raisesARaiseFailure_withoutWalking() {
    IllegalArgumentException error = new IllegalArgumentException("a");
    Client b = new Client("b", response(null, bytes("data")));
    List<Client> clients = Arrays.asList(new Client("a", new Failure(error, Decision.RAISE)), b);

    assertSame(
        error,
        assertThrows(
            IllegalArgumentException.class, () -> new WalkingDownloadStream(clients, "/f")));
    assertEquals(Collections.emptyList(), b.guards);
  }

  @Test
  void walkingStream_withoutEndpoints_throws() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new WalkingDownloadStream(Collections.<Client>emptyList(), "/f"));
  }

  @Test
  void walkingStream_closedIsClosed() throws IOException {
    RangeResponse first = response(null, bytes("data"));
    WalkingDownloadStream stream =
        new WalkingDownloadStream(Collections.singletonList(new Client("a", first)), "/f");

    stream.close();

    assertTrue(((ScriptedBody) first.body).closed);
    assertThrows(IOException.class, () -> stream.read(new byte[8]));
    assertEquals(
        0,
        new WalkingDownloadStream(
                Collections.singletonList(new Client("a", response(null, bytes("x")))), "/f")
            .read(new byte[8], 0, 0));
  }

  @ParameterizedTest
  @CsvSource({"0, 2", "1, 2", "5, 2", "6, 2", "7, 7", "1000, 7"})
  void splitIntoRanges_coversTheFileWithoutGapsOrOverlaps(long size, long partSize) {
    List<ByteRange> ranges = FilesExtDownload.splitIntoRanges(size, partSize);

    long next = 0;
    for (int i = 0; i < ranges.size(); i++) {
      ByteRange range = ranges.get(i);
      assertEquals(next, range.start);
      if (i + 1 < ranges.size()) {
        assertEquals(partSize, range.endOrNull - range.start + 1);
      }
      next = range.endOrNull + 1;
    }
    assertEquals(size, next);
  }

  /** A sink that keeps what was written at each offset. */
  static final class MemorySink implements FilesExtDownload.RangeSink {
    final byte[] data;
    final ConcurrentHashMap<Long, Integer> writes = new ConcurrentHashMap<>();

    MemorySink(int size) {
      data = new byte[size];
    }

    @Override
    public synchronized void writeAt(long offset, byte[] bytes, int length) {
      System.arraycopy(bytes, 0, data, (int) offset, length);
      writes.put(offset, length);
    }
  }

  @ParameterizedTest
  @CsvSource({"1", "3"})
  void downloadRanges_writesEveryRangeAtItsOffset(int parallelism) {
    Client client = new Client("a");
    // The ranges may be opened in any order, so each answers with its own bytes.
    DownloadClient byRange =
        new DownloadClient() {
          @Override
          public String name() {
            return "a";
          }

          @Override
          public Result<ResilientDownload> getFileRange(
              String path, ByteRange range, String guard, TransferStatus status) {
            String text = "abcdef".substring((int) range.start, (int) (long) range.endOrNull + 1);
            client.ranges.add(range);
            client.guards.add(guard);
            return ResilientDownload.open(
                new ScriptedOpener(response(2L, bytes(text))),
                new Budget(0, FOREVER, 0),
                status,
                range,
                guard);
          }
        };
    MemorySink sink = new MemorySink(6);
    TransferStatus status = new TransferStatus(true, 0);

    Failure failure =
        FilesExtDownload.downloadRanges(
            byRange,
            status,
            "/f",
            FilesExtDownload.splitIntoRanges(6, 2),
            LAST_MODIFIED,
            sink,
            parallelism);

    assertNull(failure);
    assertArrayEquals(bytes("abcdef"), sink.data);
    assertTrue(status.committed());
    assertEquals(3, client.ranges.size());
    assertTrue(client.guards.stream().allMatch(LAST_MODIFIED::equals));
  }

  @Test
  void downloadRanges_returnsTheFirstFailure_andClosesEveryResponse() {
    Failure failure = new Failure(new IllegalArgumentException("range 2"), Decision.WALK);
    List<ScriptedBody> bodies = new ArrayList<>();
    DownloadClient client =
        new DownloadClient() {
          @Override
          public String name() {
            return "a";
          }

          @Override
          public Result<ResilientDownload> getFileRange(
              String path, ByteRange range, String guard, TransferStatus status) {
            if (range.start == 2) {
              return Result.failed(failure);
            }
            RangeResponse r = response(null, bytes("ab"));
            bodies.add((ScriptedBody) r.body);
            return ResilientDownload.open(
                new ScriptedOpener(r), new Budget(0, FOREVER, 0), status, range, guard);
          }
        };
    TransferStatus status = new TransferStatus(false, 0);

    Failure result =
        FilesExtDownload.downloadRanges(
            client,
            status,
            "/f",
            FilesExtDownload.splitIntoRanges(6, 2),
            LAST_MODIFIED,
            new MemorySink(6),
            1);

    assertSame(failure, result);
    assertTrue(status.cancelled());
    // The first range was written, so the transfer is committed and won't walk.
    assertTrue(status.committed());
    assertEquals(1, bodies.size());
    assertTrue(bodies.get(0).closed);
  }

  @Test
  void downloadRanges_aLocalWriteFailure_raisesTheOriginalError() {
    IOException diskFull = new IOException("No space left on device");
    Client client = new Client("a", response(2L, bytes("ab")));
    TransferStatus status = new TransferStatus(false, 0);

    Failure failure =
        FilesExtDownload.downloadRanges(
            client,
            status,
            "/f",
            Collections.singletonList(new ByteRange(0, null)),
            null,
            (offset, data, length) -> {
              throw diskFull;
            },
            1);

    assertEquals(Decision.RAISE, failure.decision);
    assertInstanceOf(UncheckedIOException.class, failure.error);
    assertSame(diskFull, failure.error.getCause());
  }

  @ParameterizedTest
  @ValueSource(longs = {0, -1})
  void splitIntoRanges_rejectsAPartSizeThatIsNotPositive(long partSize) {
    assertThrows(
        IllegalArgumentException.class, () -> FilesExtDownload.splitIntoRanges(5, partSize));
  }

  @Test
  void splitIntoRanges_doesNotOverflow_withAHugePartSize() {
    List<ByteRange> ranges = FilesExtDownload.splitIntoRanges(10, Long.MAX_VALUE);

    assertEquals(1, ranges.size());
    assertEquals("bytes=0-9", ranges.get(0).header());
  }

  @Test
  void walkingStream_closesItsResponse_onTheFailureThatEndsIt() throws IOException {
    RangeResponse first = response(null, bytes("x"), cut());
    WalkingDownloadStream stream =
        new WalkingDownloadStream(Collections.singletonList(new Client("a", first)), "/f");
    assertEquals('x', stream.read());

    assertInstanceOf(
        DatabricksError.class,
        assertThrows(IOException.class, () -> stream.read(new byte[8])).getCause());

    assertTrue(((ScriptedBody) first.body).closed);
    // Never resumed after the failure surfaced.
    assertThrows(IOException.class, () -> stream.read(new byte[8]));
  }

  @Test
  void walkingStream_onAnInterruptedThread_failsAsTheApiClientDoes_withoutWalking() {
    Client b = new Client("b", response(null, bytes("data")));
    WalkingDownloadStream stream =
        new WalkingDownloadStream(
            Arrays.asList(new Client("a", response(null, bytes("x"))), b), "/f");
    Thread.currentThread().interrupt();
    try {
      InterruptedIOException e =
          assertThrows(InterruptedIOException.class, () -> stream.read(new byte[8]));
      DatabricksException error = assertInstanceOf(DatabricksException.class, e.getCause());
      assertEquals("Current thread was interrupted", error.getMessage());
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
    assertEquals(Collections.emptyList(), b.guards);
  }

  @Test
  void downloadRanges_onAnInterruptedCaller_startsNoRange() {
    Client client = new Client("a");
    for (int parallelism : new int[] {1, 3}) {
      Thread.currentThread().interrupt();
      try {
        DatabricksException e =
            assertThrows(
                DatabricksException.class,
                () ->
                    FilesExtDownload.downloadRanges(
                        client,
                        new TransferStatus(false, 0),
                        "/f",
                        FilesExtDownload.splitIntoRanges(6, 2),
                        LAST_MODIFIED,
                        new MemorySink(6),
                        parallelism));
        assertEquals("Current thread was interrupted", e.getMessage());
        assertTrue(Thread.currentThread().isInterrupted());
      } finally {
        Thread.interrupted();
      }
    }
    assertEquals(Collections.emptyList(), client.ranges);
  }

  /** Blocks its second read until the transfer is cancelled, after signalling its first read. */
  static final class BodyUntilCancelled extends InputStream {
    private final TransferStatus status;
    private final CountDownLatch firstChunkTaken;
    private int reads;
    volatile boolean closed;

    BodyUntilCancelled(TransferStatus status, CountDownLatch firstChunkTaken) {
      this.status = status;
      this.firstChunkTaken = firstChunkTaken;
    }

    @Override
    public int read() {
      throw new UnsupportedOperationException();
    }

    @Override
    public int read(byte[] b, int off, int len) {
      if (reads++ > 0) {
        // The first chunk was committed and written before this read was asked for.
        firstChunkTaken.countDown();
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
        while (!status.cancelled() && System.nanoTime() < deadline) {
          Thread.yield();
        }
      }
      b[off] = 'c';
      return 1;
    }

    @Override
    public void close() {
      closed = true;
    }
  }

  @Test
  void parallelDownload_raises_whenALaterRangeFailsAfterTheFirstCommitted() {
    // The first range's first bytes commit the download on the calling thread before any other
    // range starts, so a later range's failure raises instead of walking.
    IllegalArgumentException rangeB = new IllegalArgumentException("502 on range B");
    List<BodyUntilCancelled> bodies = Collections.synchronizedList(new ArrayList<>());
    DownloadClient first =
        new DownloadClient() {
          @Override
          public String name() {
            return "first";
          }

          @Override
          public Result<ResilientDownload> getFileRange(
              String path, ByteRange range, String guard, TransferStatus status) {
            if (range.start != 0) {
              return Result.failed(new Failure(rangeB, Decision.WALK));
            }
            BodyUntilCancelled body = new BodyUntilCancelled(status, new CountDownLatch(1));
            bodies.add(body);
            return ResilientDownload.open(
                new ScriptedOpener(new RangeResponse(2L, null, LAST_MODIFIED, body)),
                new Budget(0, FOREVER, 0),
                status,
                range,
                guard);
          }
        };
    DownloadClient neverUsed =
        new DownloadClient() {
          @Override
          public String name() {
            return "second";
          }

          @Override
          public Result<ResilientDownload> getFileRange(
              String path, ByteRange range, String guard, TransferStatus status) {
            throw new AssertionError("the download walked after commit");
          }
        };

    IllegalArgumentException thrown =
        assertThrows(
            IllegalArgumentException.class,
            () ->
                FilesExtRetry.walkEndpoints(
                    Arrays.asList(first, neverUsed),
                    (client, status) ->
                        FilesExtDownload.downloadRanges(
                            client,
                            status,
                            "/f",
                            FilesExtDownload.splitIntoRanges(4, 2),
                            LAST_MODIFIED,
                            new MemorySink(4),
                            2),
                    () -> true,
                    () -> {},
                    FilesExtDownload.RETRIES_BEFORE_COMMIT));

    assertSame(rangeB, thrown);
    // The first range stopped at the cancel, with its response closed.
    assertEquals(1, bodies.size());
    assertTrue(bodies.get(0).closed);
  }

  /** Thread names of the live parallel transfer threads. */
  private static List<String> liveTransferThreads() {
    List<String> names = new ArrayList<>();
    for (Thread t : Thread.getAllStackTraces().keySet()) {
      if (t.isAlive() && t.getName().startsWith(FilesExtUploadWalk.TRANSFER_THREAD_NAME)) {
        names.add(t.getName());
      }
    }
    return names;
  }

  /** Serves "abcdef" by range, recording what was opened and what ran at the first read. */
  static final class OrderedClient implements DownloadClient {
    final List<ByteRange> opened = Collections.synchronizedList(new ArrayList<>());
    final List<String> threadsBefore;
    volatile List<ByteRange> openedAtFirstRead;
    volatile List<String> newThreadsAtFirstRead;
    volatile String firstReadThread;

    OrderedClient(List<String> threadsBefore) {
      this.threadsBefore = threadsBefore;
    }

    @Override
    public String name() {
      return "ordered";
    }

    @Override
    public Result<ResilientDownload> getFileRange(
        String path, ByteRange range, String guard, TransferStatus status) {
      opened.add(range);
      String text = "abcdef".substring((int) range.start, (int) (long) range.endOrNull + 1);
      // The first range answers in two chunks, so that its rest is read after the fan-out.
      Object[] chunks =
          range.start == 0
              ? new Object[] {bytes(text.substring(0, 1)), bytes(text.substring(1))}
              : new Object[] {bytes(text)};
      InputStream body =
          new ScriptedBody(chunks) {
            private boolean read;

            @Override
            public int read(byte[] b, int off, int len) throws IOException {
              if (!read && range.start == 0) {
                read = true;
                openedAtFirstRead = new ArrayList<>(opened);
                List<String> now = liveTransferThreads();
                now.removeAll(threadsBefore);
                newThreadsAtFirstRead = now;
                firstReadThread = Thread.currentThread().getName();
              }
              return super.read(b, off, len);
            }
          };
      return ResilientDownload.open(
          new ScriptedOpener(
              new RangeResponse(range.endOrNull - range.start + 1, null, LAST_MODIFIED, body)),
          new Budget(0, FOREVER, 0),
          status,
          range,
          guard);
    }
  }

  @Test
  void parallelDownload_startsNoOtherRangeOrThread_beforeTheFirstChunk() {
    OrderedClient client = new OrderedClient(liveTransferThreads());
    MemorySink sink = new MemorySink(6);
    TransferStatus status = new TransferStatus(false, 0);

    Failure failure =
        FilesExtDownload.downloadRanges(
            client, status, "/f", FilesExtDownload.splitIntoRanges(6, 2), LAST_MODIFIED, sink, 3);

    assertNull(failure);
    assertArrayEquals(bytes("abcdef"), sink.data);
    assertEquals(Thread.currentThread().getName(), client.firstReadThread);
    assertEquals(1, client.openedAtFirstRead.size());
    assertEquals(0, client.openedAtFirstRead.get(0).start);
    assertEquals(Collections.emptyList(), client.newThreadsAtFirstRead);
    // The first range's rest continued on its open response: it was opened once.
    assertEquals(3, client.opened.size());
    assertEquals(1, client.opened.stream().filter(r -> r.start == 0).count());
  }

  @Test
  void parallelDownload_aFailureOfTheFirstRead_walksBeforeCommit_withoutStartingAnything() {
    IOException cut = cut();
    List<String> before = liveTransferThreads();
    Client client = new Client("a", response(null, cut));

    Failure failure =
        FilesExtDownload.downloadRanges(
            client,
            new TransferStatus(false, 0),
            "/f",
            FilesExtDownload.splitIntoRanges(6, 2),
            LAST_MODIFIED,
            new MemorySink(6),
            3);

    assertEquals(Decision.WALK, failure.decision);
    assertSame(cut, failure.error.getCause());
    assertEquals(1, client.ranges.size());
    List<String> now = liveTransferThreads();
    now.removeAll(before);
    assertEquals(Collections.emptyList(), now);
  }

  @Test
  void parallelDownload_anInterruptDuringTheFirstRead_failsWithoutStartingAnything() {
    List<String> before = liveTransferThreads();
    List<ByteRange> opened = Collections.synchronizedList(new ArrayList<>());
    DownloadClient client =
        new DownloadClient() {
          @Override
          public String name() {
            return "a";
          }

          @Override
          public Result<ResilientDownload> getFileRange(
              String path, ByteRange range, String guard, TransferStatus status) {
            opened.add(range);
            InputStream body =
                new ScriptedBody(bytes("ab")) {
                  @Override
                  public int read(byte[] b, int off, int len) throws IOException {
                    // The caller is interrupted while its first read is in flight.
                    Thread.currentThread().interrupt();
                    return super.read(b, off, len);
                  }
                };
            return ResilientDownload.open(
                new ScriptedOpener(new RangeResponse(2L, null, LAST_MODIFIED, body)),
                new Budget(0, FOREVER, 0),
                status,
                range,
                guard);
          }
        };
    try {
      DatabricksException e =
          assertThrows(
              DatabricksException.class,
              () ->
                  FilesExtDownload.downloadRanges(
                      client,
                      new TransferStatus(false, 0),
                      "/f",
                      FilesExtDownload.splitIntoRanges(6, 2),
                      LAST_MODIFIED,
                      new MemorySink(6),
                      3));
      assertEquals("Current thread was interrupted", e.getMessage());
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
    assertEquals(1, opened.size());
    List<String> now = liveTransferThreads();
    now.removeAll(before);
    assertEquals(Collections.emptyList(), now);
  }

  @Test
  void parallelDownload_anInterruptBeforeTheStart_opensNothing() {
    Client client = new Client("a");
    Thread.currentThread().interrupt();
    try {
      assertThrows(
          DatabricksException.class,
          () ->
              FilesExtDownload.downloadRanges(
                  client,
                  new TransferStatus(false, 0),
                  "/f",
                  FilesExtDownload.splitIntoRanges(6, 2),
                  null,
                  new MemorySink(6),
                  1));
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
    assertEquals(Collections.emptyList(), client.ranges);
  }

  @Test
  void firstRange_isClosed_whenItsFirstReadFails() {
    RangeResponse first = response(null, cut());
    Client client = new Client("a", first);

    Failure failure =
        FilesExtDownload.downloadRanges(
            client,
            new TransferStatus(false, 0),
            "/f",
            FilesExtDownload.splitIntoRanges(6, 2),
            LAST_MODIFIED,
            new MemorySink(6),
            3);

    assertEquals(Decision.WALK, failure.decision);
    assertTrue(((ScriptedBody) first.body).closed);
  }

  @Test
  void firstRange_isClosed_whenItsFirstChunkCannotBeWritten() {
    RangeResponse first = response(2L, bytes("ab"));
    IOException diskFull = new IOException("No space left on device");

    Failure failure =
        FilesExtDownload.downloadRanges(
            new Client("a", first),
            new TransferStatus(false, 0),
            "/f",
            FilesExtDownload.splitIntoRanges(6, 2),
            LAST_MODIFIED,
            (offset, data, length) -> {
              throw diskFull;
            },
            3);

    assertEquals(Decision.RAISE, failure.decision);
    assertSame(diskFull, failure.error.getCause());
    assertTrue(((ScriptedBody) first.body).closed);
  }

  @Test
  void firstRange_anUnexpectedErrorOnTheCallingThread_walks() {
    IllegalStateException bug = new IllegalStateException("bug");
    DownloadClient client =
        new DownloadClient() {
          @Override
          public String name() {
            return "a";
          }

          @Override
          public Result<ResilientDownload> getFileRange(
              String path, ByteRange range, String guard, TransferStatus status) {
            throw bug;
          }
        };

    Failure failure =
        FilesExtDownload.downloadRanges(
            client,
            new TransferStatus(false, 0),
            "/f",
            FilesExtDownload.splitIntoRanges(6, 2),
            LAST_MODIFIED,
            new MemorySink(6),
            3);

    assertEquals(Decision.WALK, failure.decision);
    assertSame(bug, failure.error);
  }

  @Test
  void firstRange_resumesItsRemainder_onAWorker_fromWhereItBroke() {
    ScriptedOpener first =
        new ScriptedOpener(response(4L, bytes("a"), bytes("b"), cut()), response(2L, bytes("cd")));
    List<ByteRange> opened = Collections.synchronizedList(new ArrayList<>());
    DownloadClient client =
        new DownloadClient() {
          @Override
          public String name() {
            return "a";
          }

          @Override
          public Result<ResilientDownload> getFileRange(
              String path, ByteRange range, String guard, TransferStatus status) {
            opened.add(range);
            RangeOpener opener =
                range.start == 0 ? first : new ScriptedOpener(response(2L, bytes("ef")));
            return ResilientDownload.open(
                opener, new Budget(null, FOREVER, 1), status, range, LAST_MODIFIED);
          }
        };
    MemorySink sink = new MemorySink(6);

    Failure failure =
        FilesExtDownload.downloadRanges(
            client,
            new TransferStatus(false, 0),
            "/f",
            Arrays.asList(new ByteRange(0, 3L), new ByteRange(4, 5L)),
            LAST_MODIFIED,
            sink,
            2);

    assertNull(failure);
    assertArrayEquals(bytes("abcdef"), sink.data);
    // Opened once, and resumed at the byte after the two read: one on the caller, one on a worker.
    assertEquals(1, opened.stream().filter(r -> r.start == 0).count());
    assertEquals("bytes=2-3", first.ranges.get(1).header());
    assertEquals(LAST_MODIFIED, first.guards.get(1));
  }
}

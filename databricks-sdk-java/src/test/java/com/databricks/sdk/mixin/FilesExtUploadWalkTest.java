package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.utils.SystemTimer;
import com.databricks.sdk.mixin.FilesExtRetry.Budget;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.RequestFailed;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import com.databricks.sdk.mixin.FilesExtUploadWalk.MultipartSession;
import com.databricks.sdk.mixin.FilesExtUploadWalk.UploadClient;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** The upload walk, and its threads: bounded, gone on return, never interrupted. */
public class FilesExtUploadWalkTest {
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);

  @TempDir Path tempDir;

  // --- runInParallel ---

  @Test
  void runInParallel_cancelsTheOtherThreadsOnTheFirstFailure() {
    Failure failure = walk("first");
    TransferStatus status = new TransferStatus(true, 0);
    Set<Integer> started = ConcurrentHashMap.newKeySet();
    Iterator<Integer> items = IntStream.range(0, 100).boxed().iterator();

    Failure result =
        FilesExtUploadWalk.runInParallel(
            4,
            () -> items.hasNext() ? items.next() : null,
            (item, s) -> {
              started.add(item);
              if (item == 0) {
                return failure;
              }
              // The other items run until the failure cancels them.
              long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(10);
              while (!s.cancelled() && System.nanoTime() < deadline) {
                Thread.yield();
              }
              return walk("cancelled " + item);
            },
            status);

    assertSame(failure, result);
    assertTrue(status.cancelled());
    assertTrue(started.size() <= 4, started.toString());
  }

  @ParameterizedTest
  @ValueSource(strings = {"next", "work"})
  void runInParallel_turnsAnExceptionIntoAWalkFailure(String raisesIn) {
    IllegalStateException error = new IllegalStateException("unexpected");

    Failure failure =
        FilesExtUploadWalk.runInParallel(
            2,
            () -> {
              if (raisesIn.equals("next")) {
                throw error;
              }
              return 1;
            },
            (item, s) -> {
              throw error;
            },
            new TransferStatus(true, 0));

    assertSame(error, failure.error);
    assertEquals(Decision.WALK, failure.decision);
  }

  @ParameterizedTest
  @ValueSource(strings = {"next", "work"})
  void runInParallel_onTheCallingThread_letsAnInterruptThrough(String raisesIn) {
    DatabricksException interrupt =
        new DatabricksException("Current thread was interrupted", new InterruptedException());
    try {
      DatabricksException e =
          assertThrows(
              DatabricksException.class,
              () ->
                  FilesExtUploadWalk.runInParallel(
                      1,
                      () -> {
                        if (raisesIn.equals("next")) {
                          Thread.currentThread().interrupt();
                          throw interrupt;
                        }
                        return 1;
                      },
                      (item, s) -> {
                        Thread.currentThread().interrupt();
                        throw interrupt;
                      },
                      new TransferStatus(true, 0)));

      assertSame(interrupt, e);
    } finally {
      Thread.interrupted();
    }
  }

  @Test
  void runInParallel_stopsAtTheFirstFailure() {
    Failure failure = walk("third");
    TransferStatus status = new TransferStatus(true, 0);
    List<Integer> done = new ArrayList<>();
    Iterator<Integer> items = IntStream.range(0, 100).boxed().iterator();

    Failure result =
        FilesExtUploadWalk.runInParallel(
            1,
            () -> items.hasNext() ? items.next() : null,
            (item, s) -> {
              if (item == 3) {
                return failure;
              }
              done.add(item);
              return null;
            },
            status);

    assertSame(failure, result);
    assertTrue(status.cancelled());
    assertEquals(Arrays.asList(0, 1, 2), done);
  }

  @Test
  void runInParallel_runsEveryItem_andLeavesNoThreads() throws InterruptedException {
    Set<Integer> done = ConcurrentHashMap.newKeySet();
    Iterator<Integer> items = IntStream.range(0, 50).boxed().iterator();

    Failure result =
        FilesExtUploadWalk.runInParallel(
            4,
            () -> items.hasNext() ? items.next() : null,
            (item, s) -> {
              done.add(item);
              return null;
            },
            new TransferStatus(true, 0));

    assertNull(result);
    assertEquals(IntStream.range(0, 50).boxed().collect(Collectors.toSet()), done);
    assertEquals(Collections.emptyList(), transferThreads());
  }

  // --- uploadTo ---

  @ParameterizedTest
  @ValueSource(ints = {1, 3})
  void uploadTo_commitsOnTheFirstPartAndCompletes(int parallelism) throws Exception {
    Session session = new Session();
    Client client = new Client(session);
    TransferStatus status = new TransferStatus(true, 0);
    FilesExtUploadData data = FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN));
    FilesExtUploadPlan plan =
        FilesExtUploadPlan.plan(data.sizeOrNull(), client, parallelism > 1, parallelism, 4, 1, 0);

    assertNull(FilesExtUploadWalk.uploadTo(client, status, plan, "/f", null, data));

    assertTrue(status.committed());
    assertEquals("0123|4567|89", session.partsJoined());
    assertEquals("{1=etag-1, 2=etag-2, 3=etag-3}", String.valueOf(session.completed));
    assertEquals(0, session.aborts.get());
    assertEquals(Collections.emptyList(), transferThreads());
  }

  @ParameterizedTest
  @ValueSource(ints = {1, 2})
  void uploadTo_abortsOnceOnFailure(int failOn) throws IOException {
    Session session = new Session(failOn);
    Client client = new Client(session);
    TransferStatus status = new TransferStatus(true, 0);
    FilesExtUploadData data = FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN));

    Failure failure =
        FilesExtUploadWalk.uploadTo(
            client, status, new FilesExtUploadPlan(true, 4, 1, 1), "/f", null, data);

    assertEquals(Decision.WALK, failure.decision);
    assertEquals(failOn == 2, status.committed());
    assertEquals(1, session.aborts.get());
    assertNull(session.completed);
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  void uploadTo_singleShotCommitsOnlyOnSuccess(boolean fails) throws IOException {
    Failure failure = walk("put");
    List<String> puts = new ArrayList<>();
    Client client =
        new Client(null) {
          @Override
          public Failure putFile(
              String path, Boolean overwrite, FilesExtUploadData data, TransferStatus status) {
            puts.add(readAll(data));
            return fails ? failure : null;
          }
        };
    TransferStatus status = new TransferStatus(true, 0);
    FilesExtUploadData data = FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN));

    Failure result =
        FilesExtUploadWalk.uploadTo(
            client, status, new FilesExtUploadPlan(false, 4, 1, 1), "/f", null, data);

    assertSame(fails ? failure : null, result);
    assertEquals(!fails, status.committed());
    assertEquals(Collections.singletonList("0123456789"), puts);
  }

  @Test
  void uploadTo_returnsAnInitiateFailureWithoutSendingParts() {
    Failure failure = walk("initiate");
    Client client =
        new Client(null) {
          @Override
          public Result<MultipartSession> initiateUpload(
              String path, Boolean overwrite, TransferStatus status, int batchSize) {
            return Result.failed(failure);
          }
        };
    TransferStatus status = new TransferStatus(true, 0);
    FilesExtUploadData data = FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN));

    Failure result =
        FilesExtUploadWalk.uploadTo(
            client, status, new FilesExtUploadPlan(true, 4, 1, 1), "/f", null, data);

    assertSame(failure, result);
    assertFalse(status.committed());
    assertTrue(data.canSendAgain());
  }

  @Test
  void uploadTo_abortsWhenCompleteFails() {
    Failure failure = walk("complete");
    Session session = new Session();
    session.completeFailure = failure;
    Client client = new Client(session);
    TransferStatus status = new TransferStatus(true, 0);
    FilesExtUploadData data = FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN));

    Failure result =
        FilesExtUploadWalk.uploadTo(
            client, status, new FilesExtUploadPlan(true, 4, 1, 7), "/f", null, data);

    assertSame(failure, result);
    assertTrue(status.committed());
    assertEquals(1, session.aborts.get());
    assertEquals(Collections.singletonList(7), client.batchSizes);
  }

  @Test
  void uploadTo_throwsForAMultipartUploadOfEmptyData() {
    Session session = new Session();
    Client client = new Client(session);
    FilesExtUploadData data = FilesExtUploadData.fromStream(new ByteArrayInputStream(new byte[0]));

    IllegalStateException e =
        assertThrows(
            IllegalStateException.class,
            () ->
                FilesExtUploadWalk.uploadTo(
                    client,
                    new TransferStatus(true, 0),
                    new FilesExtUploadPlan(true, 4, 1, 1),
                    "/f",
                    null,
                    data));

    assertTrue(e.getMessage().contains("empty data"), e.getMessage());
    assertEquals(1, session.aborts.get());
  }

  // --- upload ---

  @Test
  void upload_walksToTheNextEndpointBeforeCommitFromTheStart() throws IOException {
    Session failing = new Session(1);
    Session working = new Session();
    Client first = new Client(failing, "first");
    Client second = new Client(working, "second");
    ClosingStream stream = new ClosingStream(TEN);

    FilesExtUploadWalk.upload(
        Arrays.asList(first, second),
        FilesExtUploadData.fromStream(stream),
        "/f",
        null,
        4,
        1,
        false,
        null,
        0);

    assertEquals(1, failing.aborts.get());
    assertEquals("0123|4567|89", working.partsJoined());
    assertFalse(stream.closed);
  }

  @ParameterizedTest
  @ValueSource(ints = {0, 3})
  void upload_readsAShortStreamOfUnknownSizeAheadAndSendsItInOneShot(int length)
      throws IOException {
    List<String> puts = new ArrayList<>();
    Client client =
        new Client(new Session()) {
          @Override
          public Failure putFile(
              String path, Boolean overwrite, FilesExtUploadData data, TransferStatus status) {
            puts.add(readAll(data));
            return null;
          }
        };

    FilesExtUploadWalk.upload(
        Collections.singletonList(client),
        FilesExtUploadData.fromStream(new ByteArrayInputStream(Arrays.copyOf(TEN, length))),
        "/f",
        null,
        4,
        1,
        false,
        null,
        10);

    assertEquals(Collections.singletonList(new String(Arrays.copyOf(TEN, length), UTF_8)), puts);
    assertEquals(Collections.emptyList(), client.batchSizes);
  }

  @Test
  void upload_withOnlySingleShotClientsUnderTheSize_throws() throws IOException {
    Client small =
        new Client(null, "workspace") {
          @Override
          public boolean supportsMultipart() {
            return false;
          }

          @Override
          public Long maxSingleShotSizeOrNull() {
            return 5L;
          }
        };
    Path file = Files.write(tempDir.resolve("big"), TEN);

    IllegalArgumentException e =
        assertThrows(
            IllegalArgumentException.class,
            () ->
                FilesExtUploadWalk.upload(
                    Collections.singletonList(small),
                    FilesExtUploadData.fromFile(file),
                    "/f",
                    null,
                    4,
                    1,
                    false,
                    null,
                    0));

    assertTrue(
        e.getMessage().startsWith("No endpoint can take this upload of 10 bytes: workspace"));
  }

  // --- interrupts ---

  @Test
  void interruptedParallelUpload_returnsOnlyOnceTheInFlightPartsFinish() throws Exception {
    Path file = Files.write(tempDir.resolve("source"), new byte[40]);
    FileChannel channel = FileChannel.open(file, StandardOpenOption.READ);
    CountDownLatch release = new CountDownLatch(1);
    CountDownLatch inFlight = new CountDownLatch(2);
    AtomicInteger afterInterrupt = new AtomicInteger();
    AtomicBoolean interruptSent = new AtomicBoolean();
    AtomicBoolean workerInterrupted = new AtomicBoolean();
    AtomicReference<TransferStatus> transfer = new AtomicReference<>();
    AtomicBoolean workersAreDaemons = new AtomicBoolean(true);
    Session session =
        new Session() {
          @Override
          public Result<String> putPart(int number, byte[] data, TransferStatus status) {
            if (number == 1) {
              return super.putPart(number, data, status);
            }
            if (interruptSent.get()) {
              afterInterrupt.incrementAndGet();
            }
            transfer.set(status);
            inFlight.countDown();
            if (!Thread.currentThread().isDaemon()) {
              workersAreDaemons.set(false);
            }
            // A request that only the server can end: not interruptible.
            if (awaitUninterruptibly(release)) {
              workerInterrupted.set(true);
            }
            return super.putPart(number, data, status);
          }
        };
    Client client = new Client(session);
    AtomicReference<Throwable> thrown = new AtomicReference<>();
    AtomicBoolean interruptedOnReturn = new AtomicBoolean();
    Thread caller =
        new Thread(
            () -> {
              try {
                FilesExtUploadWalk.upload(
                    Collections.singletonList(client),
                    FilesExtUploadData.fromChannel(channel),
                    "/f",
                    null,
                    4,
                    1,
                    true,
                    2,
                    0);
              } catch (Throwable t) {
                thrown.set(t);
              }
              interruptedOnReturn.set(Thread.currentThread().isInterrupted());
            });
    caller.start();
    assertTrue(inFlight.await(10, TimeUnit.SECONDS));

    interruptSent.set(true);
    caller.interrupt();
    long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(10);
    while (!transfer.get().cancelled() && System.nanoTime() < deadline) {
      Thread.sleep(10);
    }
    assertTrue(transfer.get().cancelled());
    caller.join(200);
    // Still waiting for the requests in flight.
    assertTrue(caller.isAlive());
    release.countDown();
    caller.join(10_000);

    assertFalse(caller.isAlive());
    assertTrue(thrown.get() instanceof DatabricksException, String.valueOf(thrown.get()));
    assertEquals("Current thread was interrupted", thrown.get().getMessage());
    assertTrue(interruptedOnReturn.get());
    assertEquals(0, afterInterrupt.get());
    // The workers are never interrupted: that could close the caller's channel mid-read.
    assertFalse(workerInterrupted.get());
    assertTrue(workersAreDaemons.get());
    assertEquals(1, session.aborts.get());
    assertNull(session.completed);
    assertTrue(channel.isOpen());
    assertEquals(Collections.emptyList(), transferThreads());
    channel.close();
  }

  @Test
  void interruptedParallelUpload_wakesARetryBackoffWithinASecond() throws Exception {
    CountDownLatch backingOff = new CountDownLatch(1);
    Session session =
        new Session() {
          @Override
          public Result<String> putPart(int number, byte[] data, TransferStatus status) {
            if (number == 1) {
              return super.putPart(number, data, status);
            }
            // The server asks for 60 s: the retry loop waits in steps that see cancellation.
            return FilesExtRetry.retry(
                () -> {
                  backingOff.countDown();
                  throw new RequestFailed(
                      new DatabricksError("THROTTLED", "slow down", 429), 429, null, 60L);
                },
                FilesExtRetry::commonDecision,
                new Budget(null, Duration.ofMinutes(5)),
                status,
                new SystemTimer());
          }
        };
    Client client = new Client(session);
    AtomicReference<Throwable> thrown = new AtomicReference<>();
    Thread caller =
        new Thread(
            () -> {
              try {
                FilesExtUploadWalk.upload(
                    Collections.singletonList(client),
                    FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN)),
                    "/f",
                    null,
                    4,
                    1,
                    true,
                    2,
                    0);
              } catch (Throwable t) {
                thrown.set(t);
              }
            });
    caller.start();
    assertTrue(backingOff.await(10, TimeUnit.SECONDS));
    Thread.sleep(100);

    long interruptedAt = System.nanoTime();
    caller.interrupt();
    caller.join(10_000);
    long tookMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - interruptedAt);

    assertFalse(caller.isAlive());
    // The backoff asked for 60 s; its 1 s steps see the cancellation.
    assertTrue(tookMillis < 5000, tookMillis + " ms");
    assertEquals("Current thread was interrupted", thrown.get().getMessage());
    assertEquals(1, session.aborts.get());
    assertEquals(Collections.emptyList(), transferThreads());
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  void interruptAfterASuccessfulPart_stopsBeforeTheNextOne(boolean parallel) throws Exception {
    Session session =
        new Session() {
          @Override
          public Result<String> putPart(int number, byte[] data, TransferStatus status) {
            Result<String> etag = super.putPart(number, data, status);
            if (number == (parallel ? 1 : 2)) {
              // The caller's thread is interrupted while this part succeeds.
              Thread.currentThread().interrupt();
            }
            return etag;
          }
        };
    try {
      DatabricksException e =
          assertThrows(
              DatabricksException.class,
              () ->
                  FilesExtUploadWalk.upload(
                      Collections.singletonList(new Client(session)),
                      FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN)),
                      "/f",
                      null,
                      4,
                      1,
                      parallel,
                      2,
                      0));

      assertEquals("Current thread was interrupted", e.getMessage());
      assertTrue(Thread.currentThread().isInterrupted());
      assertEquals(parallel ? "0123" : "0123|4567", session.partsJoined());
      assertEquals(1, session.aborts.get());
      assertNull(session.completed);
    } finally {
      Thread.interrupted();
    }
    assertEquals(Collections.emptyList(), transferThreads());
  }

  @Test
  void interruptedSequentialUpload_abortsOnceAndThrowsTheInterrupt() throws IOException {
    Session session =
        new Session() {
          @Override
          public Result<String> putPart(int number, byte[] data, TransferStatus status) {
            if (number == 2) {
              // As the retry loop fails when its thread is interrupted.
              Thread.currentThread().interrupt();
              throw new DatabricksException(
                  "Current thread was interrupted", new InterruptedException());
            }
            return super.putPart(number, data, status);
          }
        };
    Client client = new Client(session);
    try {
      DatabricksException e =
          assertThrows(
              DatabricksException.class,
              () ->
                  FilesExtUploadWalk.upload(
                      Arrays.asList(client, new Client(new Session(), "next")),
                      FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN)),
                      "/f",
                      null,
                      4,
                      1,
                      false,
                      null,
                      0));

      assertEquals("Current thread was interrupted", e.getMessage());
      assertTrue(Thread.currentThread().isInterrupted());
      assertEquals(1, session.aborts.get());
    } finally {
      Thread.interrupted();
    }
  }

  // --- helpers ---

  private static Failure walk(String message) {
    return new Failure(new IllegalStateException(message), Decision.WALK);
  }

  /**
   * The transfer threads still alive. A pool is terminated just before its last thread exits, so
   * each is given a moment to finish exiting first.
   */
  private static List<String> transferThreads() throws InterruptedException {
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

  /** Waits for the latch: whether the thread was interrupted while waiting. */
  private static boolean awaitUninterruptibly(CountDownLatch latch) {
    boolean interrupted = false;
    while (true) {
      try {
        latch.await();
        break;
      } catch (InterruptedException e) {
        interrupted = true;
      }
    }
    return interrupted;
  }

  private static String readAll(FilesExtUploadData data) {
    try (InputStream in = data.whole()) {
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      byte[] chunk = new byte[4];
      for (int n = in.read(chunk); n >= 0; n = in.read(chunk)) {
        out.write(chunk, 0, n);
      }
      return new String(out.toByteArray(), UTF_8);
    } catch (IOException e) {
      throw new AssertionError(e);
    }
  }

  /** A multipart session recording parts, failing the part numbers given. */
  private static class Session implements MultipartSession {
    final Map<Integer, byte[]> parts = new ConcurrentHashMap<>();
    final AtomicInteger aborts = new AtomicInteger();
    final List<Integer> failOn;
    volatile Map<Integer, String> completed;
    Failure completeFailure;

    Session(Integer... failOn) {
      this.failOn = Arrays.asList(failOn);
    }

    @Override
    public Result<String> putPart(int number, byte[] data, TransferStatus status) {
      if (failOn.contains(number)) {
        return Result.failed(walk("part " + number));
      }
      parts.put(number, data);
      return Result.of("etag-" + number);
    }

    @Override
    public Failure complete(Map<Integer, String> etags, TransferStatus status) {
      completed = new TreeMap<>(etags);
      return completeFailure;
    }

    @Override
    public void abort() {
      aborts.incrementAndGet();
    }

    String partsJoined() {
      return new TreeMap<>(parts)
          .values().stream().map(b -> new String(b, UTF_8)).collect(Collectors.joining("|"));
    }
  }

  /** An endpoint client with single shot and multipart, opening the given session. */
  private static class Client implements UploadClient {
    private final Session session;
    private final String name;
    final List<Integer> batchSizes = new ArrayList<>();

    Client(Session session) {
      this(session, "a");
    }

    Client(Session session, String name) {
      this.session = session;
      this.name = name;
    }

    @Override
    public String name() {
      return name;
    }

    @Override
    public boolean supportsMultipart() {
      return true;
    }

    @Override
    public boolean supportsSingleShot() {
      return true;
    }

    @Override
    public Long maxSingleShotSizeOrNull() {
      return null;
    }

    @Override
    public Long maxPartSizeOrNull() {
      return null;
    }

    @Override
    public Failure putFile(
        String path, Boolean overwrite, FilesExtUploadData data, TransferStatus status) {
      throw new AssertionError("no single shot expected");
    }

    @Override
    public Result<MultipartSession> initiateUpload(
        String path, Boolean overwrite, TransferStatus status, int batchSize) {
      batchSizes.add(batchSize);
      return Result.of(session);
    }
  }

  private static final class ClosingStream extends ByteArrayInputStream {
    boolean closed;

    ClosingStream(byte[] content) {
      super(content);
    }

    @Override
    public void close() throws IOException {
      closed = true;
      super.close();
    }
  }
}

package com.databricks.sdk.mixin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.error.platform.AlreadyExists;
import com.databricks.sdk.core.utils.Timer;
import com.databricks.sdk.mixin.FilesExtRetry.Budget;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.EndpointClient;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.RequestFailed;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.Send;
import com.databricks.sdk.mixin.FilesExtRetry.SourceReadFailed;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import com.databricks.sdk.mixin.FilesExtRetry.UrlExpired;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.http.ConnectionClosedException;
import org.apache.http.TruncatedChunkException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/** The retry loop and endpoint walk of the Files transfer extension, on a fake clock. */
public class FilesExtRetryTest {
  private static final Budget UNCAPPED = new Budget(null, Duration.ofMinutes(5));

  static List<Arguments> commonDecision() {
    return Arrays.asList(
        Arguments.of("408", failed(408), Decision.RETRY),
        Arguments.of("429", failed(429), Decision.RETRY),
        Arguments.of("502", failed(502), Decision.RETRY),
        Arguments.of("503", failed(503), Decision.RETRY),
        Arguments.of("504", failed(504), Decision.RETRY),
        Arguments.of("412", failed(412), Decision.RAISE),
        Arguments.of("400", failed(400), Decision.WALK),
        Arguments.of("403", failed(403), Decision.WALK),
        Arguments.of("404", failed(404), Decision.WALK),
        Arguments.of("500", failed(500), Decision.WALK),
        Arguments.of(
            "a 503 whose client decided to raise",
            new RequestFailed(error(503), 503, Decision.RAISE),
            Decision.RAISE));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource
  void commonDecision(String name, Exception failure, Decision want) {
    assertEquals(want, FilesExtRetry.commonDecision(failure));
  }

  static List<Arguments> apiClientDecision() {
    SourceReadFailed sourceRead = new SourceReadFailed(new IOException("disk"));
    return Arrays.asList(
        Arguments.of("already exists", new AlreadyExists("exists", null), Decision.RAISE),
        // The classic API client's error for a 429 or 503, which has no Retry-After of its own.
        Arguments.of("429 from the API client", error(429), Decision.RETRY),
        Arguments.of("503 from the API client", error(503), Decision.RETRY),
        // Only the common rows retry a 502; the API client's rules do not.
        Arguments.of("502 from the API client", error(502), Decision.WALK),
        Arguments.of("connection refused", new ConnectException("refused"), Decision.RETRY),
        Arguments.of("read timeout", new SocketTimeoutException("read"), Decision.RETRY),
        // As the classic API client reports an I/O failure.
        Arguments.of(
            "IO_ERROR from the API client",
            new DatabricksError("IO_ERROR", 523, new IOException("reset")),
            Decision.RETRY),
        Arguments.of("body closed mid-read", new ConnectionClosedException("cut"), Decision.WALK),
        Arguments.of("chunk cut mid-read", new TruncatedChunkException("cut"), Decision.WALK),
        Arguments.of("source read failed", sourceRead, Decision.WALK),
        // As the classic API client reports it when the read fails while it sends the body.
        Arguments.of(
            "source read failed, as IO_ERROR",
            new DatabricksError("IO_ERROR", 523, sourceRead),
            Decision.WALK),
        // One message that RetryUtils matches, and one that only the extension adds.
        Arguments.of(
            "transient message from RetryUtils",
            new DatabricksError("INTERNAL_ERROR", "failed: ClusterNotReadyException", 500),
            Decision.RETRY),
        Arguments.of(
            "transient message from the extension",
            new DatabricksError(
                "INTERNAL_ERROR", "failed: RPC token bucket limit has been exceeded", 500),
            Decision.RETRY),
        Arguments.of("expired URL", new UrlExpired("expired"), Decision.WALK),
        Arguments.of("unexpected error", new IllegalStateException("surprise"), Decision.WALK));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource
  void apiClientDecision(String name, Exception failure, Decision want) {
    assertEquals(want, FilesExtRetry.apiClientDecision(failure));
  }

  static List<Arguments> retryAfterSeconds() {
    return Arrays.asList(
        Arguments.of(
            "a recorded response's own Retry-After",
            new RequestFailed(error(429), 429, null, 30L),
            30L),
        // A 500 whose error class is a 503 one: the response said no Retry-After, so none.
        Arguments.of(
            "a recorded 500 with a 503 error class",
            new RequestFailed(error(503), 500, null),
            null),
        // The classic API client's error for a 429 or 503 has no response to read.
        Arguments.of(
            "a throttled API client error",
            error(503),
            Long.valueOf(FilesExtRetry.DEFAULT_RETRY_AFTER_SECONDS)),
        Arguments.of("an API client 404", error(404), null));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource
  void retryAfterSeconds(String name, Exception failure, Long want) {
    assertEquals(want, FilesExtRetry.retryAfterSeconds(failure));
  }

  @Test
  void retry_aFailureToReadTheSource_isNotRetried() {
    Sends sends = new Sends(new SourceReadFailed(new IOException("disk")));

    Result<String> result = retryOnLastEndpoint(sends, UNCAPPED, new FakeClock());

    assertEquals(Decision.WALK, result.failure.decision);
    assertEquals(1, sends.count());
  }

  @Test
  void unwrap_surfacesIoFailuresAsTheApiClientDoes() {
    IOException cause = new IOException("reset");

    RuntimeException error = FilesExtRetry.unwrap(cause);

    assertTrue(error instanceof DatabricksError, error.getClass().getName());
    assertEquals("IO_ERROR", ((DatabricksError) error).getErrorCode());
    assertEquals(523, ((DatabricksError) error).getStatusCode());
    assertSame(cause, error.getCause());
  }

  @Test
  void unwrap_surfacesTheErrorOfARequestFailed() {
    DatabricksError error = error(503);

    assertSame(error, FilesExtRetry.unwrap(new RequestFailed(error, 503, null)));
  }

  @Test
  void retry_returnsTheFirstSuccess() {
    FakeClock clock = new FakeClock();
    Sends sends = new Sends(failed(503), failed(503));

    Result<String> result = retryOnLastEndpoint(sends, UNCAPPED, clock);

    assertEquals("ok", result.value);
    assertFalse(result.failed());
    assertEquals(3, sends.count());
  }

  @Test
  void retry_backsOffMinOfTenAndTheAttemptPlusJitter() {
    FakeClock clock = new FakeClock();
    Exception[] failures = new Exception[12];
    Arrays.fill(failures, failed(502));

    retryOnLastEndpoint(new Sends(failures), UNCAPPED, clock);

    List<Long> waits = clock.waits();
    assertEquals(12, waits.size(), waits.toString());
    for (int i = 0; i < waits.size(); i++) {
      long base = Math.min(10, i + 1) * 1000L;
      assertTrue(waits.get(i) >= base && waits.get(i) < base + 1000, i + ": " + waits);
    }
  }

  @Test
  void retry_a503WithoutRetryAfterFromItsClient_backsOff() {
    // A cloud request's 503: its client read no Retry-After, so the wait is the backoff, not the
    // API client's 1 s default.
    FakeClock clock = new FakeClock();
    retryOnLastEndpoint(new Sends(failed(503), failed(503), failed(503)), UNCAPPED, clock);

    List<Long> waits = clock.waits();
    assertEquals(3, waits.size(), waits.toString());
    for (int i = 0; i < waits.size(); i++) {
      long base = (i + 1) * 1000L;
      assertTrue(waits.get(i) >= base && waits.get(i) < base + 1000, i + ": " + waits);
    }
    assertNull(FilesExtRetry.retryAfterSeconds(failed(503)));
  }

  @Test
  void retry_waitsRetryAfter() {
    FakeClock clock = new FakeClock();
    Sends sends = new Sends(new RequestFailed(error(429), 429, null, 7L));

    retryOnLastEndpoint(sends, UNCAPPED, clock);

    long wait = clock.waits().get(0);
    assertTrue(wait >= 7000 && wait < 8000, String.valueOf(wait));
  }

  @ParameterizedTest
  @ValueSource(longs = {60, Long.MAX_VALUE})
  void retry_aRetryAfterPastTheBudget_failsAtOnceWithoutWaiting(long retryAfter) {
    FakeClock clock = new FakeClock();
    Sends sends = new Sends(new RequestFailed(error(429), 429, null, retryAfter));

    Result<String> result =
        retryOnLastEndpoint(sends, new Budget(null, Duration.ofSeconds(10)), clock);

    assertEquals(Decision.WALK, result.failure.decision);
    assertEquals("Timed out after PT10S", result.failure.error.getMessage());
    assertEquals(1, sends.count());
    assertEquals(Collections.emptyList(), clock.sleeps);
  }

  @Test
  void retry_aNegativeRetryAfter_waitsOnlyTheJitter() {
    FakeClock clock = new FakeClock();
    Sends sends = new Sends(new RequestFailed(error(429), 429, null, -5L));

    retryOnLastEndpoint(sends, UNCAPPED, clock);

    long wait = clock.waits().get(0);
    assertTrue(wait >= 0 && wait < 1000, String.valueOf(wait));
    assertEquals(2, sends.count());
    long computed = FilesExtRetry.waitMillis(-5L, 1);
    assertTrue(computed >= 0 && computed < 1000, String.valueOf(computed));
  }

  @Test
  void waitMillis_ofAHugeRetryAfter_saturatesInsteadOfOverflowing() {
    long wait = FilesExtRetry.waitMillis(Long.MAX_VALUE, 1);

    assertTrue(wait > Long.MAX_VALUE - 2000, String.valueOf(wait));
  }

  @Test
  void retry_sleepsInStepsOfAtMostASecond() {
    FakeClock clock = new FakeClock();

    retryOnLastEndpoint(new Sends(new RequestFailed(error(429), 429, null, 3L)), UNCAPPED, clock);

    for (long step : clock.sleeps) {
      assertTrue(step <= 1000, clock.sleeps.toString());
    }
  }

  @Test
  void retry_stopsAtWalkOrRaiseWithoutWaiting() {
    FakeClock clock = new FakeClock();
    DatabricksError notFound = error(404);

    Result<String> walked = retryOnLastEndpoint(new Sends(notFound), UNCAPPED, clock);
    Result<String> raised = retryOnLastEndpoint(new Sends(failed(412)), UNCAPPED, clock);

    assertEquals(Decision.WALK, walked.failure.decision);
    assertSame(notFound, walked.failure.error);
    assertEquals(Decision.RAISE, raised.failure.decision);
    assertEquals(Collections.emptyList(), clock.waits());
  }

  @Test
  void retry_beforeCommitWithAnotherEndpoint_retriesOnlyRetriesBeforeCommitTimes() {
    FakeClock clock = new FakeClock();
    Sends sends = new Sends(failed(503), failed(503), failed(503));

    Result<String> result =
        FilesExtRetry.retry(
            sends, FilesExtRetry::commonDecision, UNCAPPED, new TransferStatus(false, 1), clock);

    assertEquals(Decision.WALK, result.failure.decision);
    assertEquals(2, sends.count());
  }

  @Test
  void retry_afterCommit_retriesEvenWithAnotherEndpoint() {
    FakeClock clock = new FakeClock();
    Sends sends = new Sends(failed(503), failed(503));
    TransferStatus status = new TransferStatus(false, 0);
    status.commit();

    Result<String> result =
        FilesExtRetry.retry(sends, FilesExtRetry::commonDecision, UNCAPPED, status, clock);

    assertEquals("ok", result.value);
    assertEquals(3, sends.count());
  }

  @Test
  void retry_exceedingMaxAttempts_walksWithTheExhaustedError() {
    FakeClock clock = new FakeClock();
    Exception[] failures = new Exception[5];
    Arrays.fill(failures, failed(503));
    Sends sends = new Sends(failures);

    Result<String> result = retryOnLastEndpoint(sends, new Budget(3, Duration.ofMinutes(5)), clock);

    assertEquals(3, sends.count());
    assertEquals(Decision.WALK, result.failure.decision);
    assertEquals(DatabricksException.class, result.failure.error.getClass());
    assertEquals("Exceeded max retry attempts (3)", result.failure.error.getMessage());
    assertTrue(result.failure.error.getCause() instanceof DatabricksError);
    // No wait after the last attempt.
    assertEquals(2, clock.waits().size());
  }

  @Test
  void retry_runningOutOfTime_walksWithTheTimeoutError() {
    FakeClock clock = new FakeClock();
    Exception[] failures = new Exception[100];
    Arrays.fill(failures, failed(503));
    Sends sends = new Sends(failures);

    Result<String> result =
        retryOnLastEndpoint(sends, new Budget(null, Duration.ofSeconds(10)), clock);

    assertEquals(DatabricksException.class, result.failure.error.getClass());
    assertEquals("Timed out after PT10S", result.failure.error.getMessage());
    assertTrue(result.failure.error.getCause() instanceof DatabricksError);
    // It stops before a wait that would end past the budget, rather than sleeping into it.
    assertTrue(clock.now < 10_000, String.valueOf(clock.now));
  }

  @Test
  void retry_whenTheRequestCannotBeSentAgain_walks() {
    FakeClock clock = new FakeClock();
    Sends sends = new Sends(failed(503));

    Result<String> result =
        FilesExtRetry.retry(
            sends,
            FilesExtRetry::commonDecision,
            UNCAPPED,
            new TransferStatus(true, 0),
            clock,
            null,
            () -> false);

    assertEquals(Decision.WALK, result.failure.decision);
    assertEquals(1, sends.count());
  }

  @Test
  void retry_runsBeforeRetryBeforeEachWait() {
    FakeClock clock = new FakeClock();
    AtomicInteger beforeRetries = new AtomicInteger();

    FilesExtRetry.retry(
        new Sends(failed(503), failed(503)),
        FilesExtRetry::commonDecision,
        UNCAPPED,
        new TransferStatus(true, 0),
        clock,
        beforeRetries::incrementAndGet,
        null);

    assertEquals(2, beforeRetries.get());
  }

  @Test
  void retry_cancelledDuringTheWait_wakesEarlyAndWalks() {
    TransferStatus status = new TransferStatus(true, 0);
    FakeClock clock = new FakeClock();
    clock.onSleep = status::cancel;
    Sends sends = new Sends(new RequestFailed(error(429), 429, null, 30L));

    Result<String> result =
        FilesExtRetry.retry(sends, FilesExtRetry::commonDecision, UNCAPPED, status, clock);

    assertEquals(Decision.WALK, result.failure.decision);
    assertEquals(1, clock.sleeps.size(), clock.sleeps.toString());
    assertEquals(1, sends.count());
  }

  @Test
  void retry_cancelled_doesNotRetry() {
    TransferStatus status = new TransferStatus(true, 0);
    status.cancel();
    Sends sends = new Sends(failed(503));

    Result<String> result =
        FilesExtRetry.retry(
            sends, FilesExtRetry::commonDecision, UNCAPPED, status, new FakeClock());

    assertEquals(Decision.WALK, result.failure.decision);
    assertEquals(1, sends.count());
  }

  @Test
  void retry_interruptedWhileWaiting_throwsAsTheApiClientDoes() {
    Timer interrupting =
        new Timer() {
          @Override
          public void sleep(long milliseconds) throws InterruptedException {
            throw new InterruptedException();
          }

          @Override
          public long getCurrentTime() {
            return 0;
          }
        };

    try {
      DatabricksException e =
          assertThrows(
              DatabricksException.class,
              () -> retryOnLastEndpoint(new Sends(failed(503)), UNCAPPED, interrupting));

      assertEquals("Current thread was interrupted", e.getMessage());
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
  }

  @ParameterizedTest
  @ValueSource(ints = {503, 404})
  void retry_failureWhileInterrupted_throwsWithoutRetryingOrWalking(int status) {
    RequestFailed failure = failed(status);
    Sends sends = new Sends(failure);
    Thread.currentThread().interrupt();
    try {
      DatabricksException e =
          assertThrows(
              DatabricksException.class,
              () -> retryOnLastEndpoint(sends, UNCAPPED, new FakeClock()));

      assertEquals("Current thread was interrupted", e.getMessage());
      assertSame(failure.error, e.getCause());
      assertEquals(1, sends.count());
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
  }

  @Test
  void walkEndpoints_walksToTheNextEndpointBeforeCommit() {
    List<String> tried = new ArrayList<>();
    AtomicInteger beforeNext = new AtomicInteger();

    FilesExtRetry.walkEndpoints(
        clients("offload", "workspace"),
        (client, status) -> {
          tried.add(client.name() + (status.isLastEndpoint ? " last" : ""));
          return client.name().equals("offload") ? walk() : null;
        },
        () -> true,
        beforeNext::incrementAndGet,
        2);

    assertEquals(Arrays.asList("offload", "workspace last"), tried);
    assertEquals(1, beforeNext.get());
  }

  @Test
  void walkEndpoints_givesEachEndpointANewStatus() {
    List<TransferStatus> statuses = new ArrayList<>();

    FilesExtRetry.walkEndpoints(
        clients("a", "b"),
        (client, status) -> {
          statuses.add(status);
          return statuses.size() == 1 ? walk() : null;
        },
        () -> true,
        () -> {},
        3);

    assertEquals(2, statuses.size());
    assertFalse(statuses.get(0) == statuses.get(1));
    assertEquals(3, statuses.get(1).retriesBeforeCommit);
  }

  @Test
  void walkEndpoints_raisesWithoutWalking() {
    List<String> tried = new ArrayList<>();
    DatabricksError error = error(412);

    DatabricksError thrown =
        assertThrows(
            DatabricksError.class,
            () ->
                FilesExtRetry.walkEndpoints(
                    clients("a", "b"),
                    (client, status) -> {
                      tried.add(client.name());
                      return new Failure(error, Decision.RAISE);
                    }));

    assertSame(error, thrown);
    assertEquals(Collections.singletonList("a"), tried);
  }

  @Test
  void walkEndpoints_afterCommit_doesNotWalk() {
    List<String> tried = new ArrayList<>();

    assertThrows(
        DatabricksError.class,
        () ->
            FilesExtRetry.walkEndpoints(
                clients("a", "b"),
                (client, status) -> {
                  tried.add(client.name());
                  status.commit();
                  return walk();
                }));

    assertEquals(Collections.singletonList("a"), tried);
  }

  @Test
  void walkEndpoints_whenTheDataCannotBeSentAgain_doesNotWalk() {
    List<String> tried = new ArrayList<>();

    assertThrows(
        DatabricksError.class,
        () ->
            FilesExtRetry.walkEndpoints(
                clients("a", "b"),
                (client, status) -> {
                  tried.add(client.name());
                  return walk();
                },
                () -> false,
                () -> {},
                0));

    assertEquals(Collections.singletonList("a"), tried);
  }

  @Test
  void walkEndpoints_throwsTheLastEndpointsError() {
    DatabricksError last = error(500);

    DatabricksError thrown =
        assertThrows(
            DatabricksError.class,
            () ->
                FilesExtRetry.walkEndpoints(
                    clients("a", "b"),
                    (client, status) ->
                        new Failure(client.name().equals("b") ? last : error(404), Decision.WALK)));

    assertSame(last, thrown);
  }

  @Test
  void walkEndpoints_withoutEndpoints_throws() {
    assertThrows(
        IllegalArgumentException.class,
        () -> FilesExtRetry.walkEndpoints(clients(), (client, status) -> null));
  }

  @Test
  void mayWalk_onlyAWalkBeforeCommitWithAnotherEndpointAndDataToSend() {
    TransferStatus status = new TransferStatus(false, 0);
    Failure walk = walk();

    assertTrue(FilesExtRetry.mayWalk(walk, status, true, () -> true));
    assertFalse(
        FilesExtRetry.mayWalk(new Failure(error(412), Decision.RAISE), status, true, () -> true));
    assertFalse(FilesExtRetry.mayWalk(walk, status, false, () -> true));
    assertFalse(FilesExtRetry.mayWalk(walk, status, true, () -> false));
    status.commit();
    assertFalse(FilesExtRetry.mayWalk(walk, status, true, () -> true));
  }

  @Test
  void retry_outOfTimeOnTheLastAllowedAttempt_isATimeout() {
    FakeClock clock = new FakeClock();
    Exception[] failures = new Exception[10];
    Arrays.fill(failures, failed(502));
    Sends sends = new Sends(failures);

    // Waits of 1, 2, 3 and 4 seconds use up the 10 seconds just as the fifth attempt is due.
    Result<String> result =
        retryOnLastEndpoint(sends, new Budget(5, Duration.ofSeconds(10)), clock);

    assertEquals(4, sends.count());
    assertEquals("Timed out after PT10S", result.failure.error.getMessage());
  }

  @Test
  void exhaustedError_keepsTheLastFailureAsItsCause() {
    DatabricksError last = error(503);

    assertSame(
        last,
        FilesExtRetry.exhaustedError(new Budget(2, Duration.ofSeconds(1)), 3, last).getCause());
    assertNull(FilesExtRetry.exhaustedError(UNCAPPED, 1, null).getCause());
  }

  private static Result<String> retryOnLastEndpoint(Send<String> send, Budget budget, Timer clock) {
    Runnable beforeRetry = clock instanceof FakeClock ? ((FakeClock) clock)::newWait : null;
    return FilesExtRetry.retry(
        send,
        FilesExtRetry::commonDecision,
        budget,
        new TransferStatus(true, 0),
        clock,
        beforeRetry,
        null);
  }

  private static Failure walk() {
    return new Failure(error(503), Decision.WALK);
  }

  private static DatabricksError error(int status) {
    return new DatabricksError("ERROR_" + status, "status " + status, status);
  }

  private static RequestFailed failed(int status) {
    return new RequestFailed(error(status), status, null);
  }

  private static List<EndpointClient> clients(String... names) {
    List<EndpointClient> clients = new ArrayList<>();
    for (String name : names) {
      clients.add(() -> name);
    }
    return clients;
  }

  /** Fails with the given exceptions in order, then returns "ok". */
  private static final class Sends implements Send<String> {
    private final List<Exception> failures;
    private int count;

    Sends(Exception... failures) {
      this.failures = new ArrayList<>(Arrays.asList(failures));
    }

    @Override
    public String send() throws Exception {
      count++;
      if (!failures.isEmpty()) {
        throw failures.remove(0);
      }
      return "ok";
    }

    int count() {
      return count;
    }
  }

  /** A clock that advances on sleep and records each sleep, grouped into waits. */
  private static final class FakeClock implements Timer {
    long now;
    final List<Long> sleeps = new ArrayList<>();
    private final List<Long> waits = new ArrayList<>();
    Runnable onSleep = () -> {};

    /** Starts a new wait; the loop calls it, through beforeRetry, before each one. */
    void newWait() {
      waits.add(0L);
    }

    @Override
    public void sleep(long milliseconds) {
      sleeps.add(milliseconds);
      if (!waits.isEmpty()) {
        waits.set(waits.size() - 1, waits.get(waits.size() - 1) + milliseconds);
      }
      now += milliseconds;
      onSleep.run();
    }

    @Override
    public long getCurrentTime() {
      return now;
    }

    List<Long> waits() {
      return new ArrayList<>(waits);
    }
  }
}

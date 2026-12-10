package com.databricks.sdk.mixin;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.error.platform.AlreadyExists;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.core.retry.RetryUtils;
import com.databricks.sdk.core.utils.Timer;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import org.apache.http.ConnectionClosedException;
import org.apache.http.MalformedChunkCodingException;
import org.apache.http.TruncatedChunkException;

/**
 * The retry loop and the endpoint walk that every client of the Files transfer extension shares:
 * what a failure means (retry on this endpoint, walk to the next one, or raise), how long to keep
 * retrying, and when a transfer may move to the next endpoint.
 *
 * <p>Errors surface as the classic SDK's own: an I/O failure as {@code DatabricksError("IO_ERROR",
 * 523, cause)}, as {@link com.databricks.sdk.core.ApiClient} reports it, and a spent budget as a
 * {@link DatabricksException} whose cause is the last failure, as its retries end.
 */
final class FilesExtRetry {
  private static final Logger LOG = LoggerFactory.getLogger(FilesExtRetry.class);

  private FilesExtRetry() {}

  /** What a failed request means for the transfer. */
  enum Decision {
    /** Send it again on this endpoint. */
    RETRY,
    /** Give up on this endpoint; the next one may take the transfer. */
    WALK,
    /** Fail the transfer: every endpoint would fail it the same way. */
    RAISE
  }

  /** A failure an endpoint client hands back: what the walk should do with it. */
  static final class Failure {
    /** Thrown as is at the public API. */
    final RuntimeException error;

    /** {@link Decision#WALK} or {@link Decision#RAISE}; retries already happened in the client. */
    final Decision decision;

    /**
     * The failure was one to retry, and walks only because the retries or the budget ran out: the
     * endpoint may be fine, so it does not count against it (see {@link FilesExtEndpointHealth}).
     */
    final boolean retryable;

    Failure(RuntimeException error, Decision decision) {
      this(error, decision, false);
    }

    Failure(RuntimeException error, Decision decision, boolean retryable) {
      this.error = error;
      this.decision = decision;
      this.retryable = retryable;
    }
  }

  /** How often and how long a request may be retried. */
  static final class Budget {
    /** Null for no cap on attempts. */
    final Integer maxAttempts;

    final Duration timeout;

    /** Null for no cap; used by downloads that resume after a break. */
    final Integer maxRetriesWithoutProgress;

    Budget(Integer maxAttempts, Duration timeout) {
      this(maxAttempts, timeout, null);
    }

    Budget(Integer maxAttempts, Duration timeout, Integer maxRetriesWithoutProgress) {
      this.maxAttempts = maxAttempts;
      this.timeout = timeout;
      this.maxRetriesWithoutProgress = maxRetriesWithoutProgress;
    }
  }

  /**
   * One transfer on one endpoint, shared by every thread of that transfer. Only the walk side sets
   * it; clients only read it. Both flags are only ever set, never cleared.
   */
  static final class TransferStatus {
    private volatile boolean committed;
    private volatile boolean cancelled;

    /** No endpoint is left to walk to, so a failure before commit is retried instead of walked. */
    final boolean isLastEndpoint;

    /** How often a request is retried before commit when another endpoint is left. */
    final int retriesBeforeCommit;

    TransferStatus(boolean isLastEndpoint, int retriesBeforeCommit) {
      this.isLastEndpoint = isLastEndpoint;
      this.retriesBeforeCommit = retriesBeforeCommit;
    }

    /** Set on the first acknowledged byte: from then on the transfer cannot move endpoints. */
    void commit() {
      committed = true;
    }

    /** Set on the first failure of a parallel transfer, so no new request starts. */
    void cancel() {
      cancelled = true;
    }

    boolean committed() {
      return committed;
    }

    boolean cancelled() {
      return cancelled;
    }
  }

  /**
   * A failed request inside an endpoint client: the error to surface, and what deciding needs to
   * know about it.
   */
  static final class RequestFailed extends Exception {
    final RuntimeException error;

    /** Null if no response came back. */
    final Integer statusCode;

    /** Null to let the decision rules decide. */
    final Decision decision;

    /** The response's Retry-After, or null without one. */
    final Long retryAfterSeconds;

    /** Carries {@link Failure#retryable} when a client rethrows a failure from an inner retry. */
    final boolean retryable;

    RequestFailed(RuntimeException error, Integer statusCode, Decision decision) {
      this(error, statusCode, decision, null);
    }

    RequestFailed(
        RuntimeException error, Integer statusCode, Decision decision, Long retryAfterSeconds) {
      this(error, statusCode, decision, retryAfterSeconds, false);
    }

    /** Rethrows an inner retry's failure, keeping its decision and whether it was retryable. */
    RequestFailed(Failure failure) {
      this(failure.error, null, failure.decision, null, failure.retryable);
    }

    private RequestFailed(
        RuntimeException error,
        Integer statusCode,
        Decision decision,
        Long retryAfterSeconds,
        boolean retryable) {
      super(error.getMessage(), error);
      this.error = error;
      this.statusCode = statusCode;
      this.decision = decision;
      this.retryAfterSeconds = retryAfterSeconds;
      this.retryable = retryable;
    }
  }

  /**
   * Reading the data to upload failed, not the connection. Clients wrap the user's source in it, so
   * that a local I/O failure is not retried as a dropped connection would be.
   */
  static final class SourceReadFailed extends IOException {
    SourceReadFailed(IOException cause) {
      super("Reading the data to upload failed: " + cause.getMessage(), cause);
    }
  }

  /** A parallel transfer was cancelled after another of its parts failed: never surfaced. */
  static final class Cancelled extends RuntimeException {
    Cancelled() {
      // Dropped by the parallel runner, so no stack trace.
      super("The transfer was cancelled", null, false, false);
    }
  }

  /** A presigned URL was answered with the cloud's "URL expired" error. */
  static final class UrlExpired extends RuntimeException {
    UrlExpired(String message) {
      super(message);
    }
  }

  /** An endpoint client, named in the walk's log. */
  interface EndpointClient {
    String name();
  }

  /** One request, which may fail with any exception. */
  interface Send<T> {
    T send() throws Exception;
  }

  /** One attempt of a transfer on one endpoint client: null on success, else its failure. */
  interface AttemptOnEndpoint<C> {
    Failure attempt(C client, TransferStatus status);
  }

  /**
   * Called once a transfer succeeded, with the clients it walked past on a failure that counts
   * against their endpoint, then every client it tried, in order, ending with the one that took it.
   */
  interface OnTransferDone<C> {
    void done(List<C> walkedPast, List<C> tried);
  }

  /**
   * Whether a failure the walk moved on from says something about the endpoint, rather than a
   * passing fault: a retryable one or a cancellation does not.
   */
  static boolean countsAgainstEndpoint(Failure failure) {
    return !failure.retryable && !(failure.error instanceof Cancelled);
  }

  /** The value a retried request returned, or the failure it ended with. */
  static final class Result<T> {
    final T value;
    final Failure failure;

    private Result(T value, Failure failure) {
      this.value = value;
      this.failure = failure;
    }

    static <T> Result<T> of(T value) {
      return new Result<>(value, null);
    }

    static <T> Result<T> failed(Failure failure) {
      return new Result<>(null, failure);
    }

    boolean failed() {
      return failure != null;
    }
  }

  static final Set<Integer> RETRYABLE_STATUS_CODES =
      Collections.unmodifiableSet(new HashSet<>(Arrays.asList(408, 429, 502, 503, 504)));

  /** The longest wait between two attempts without Retry-After, in seconds. */
  static final int MAX_BACKOFF_SECONDS = 10;

  /** The wait after a 429 or 503 that has no Retry-After, in seconds. */
  static final long DEFAULT_RETRY_AFTER_SECONDS = 1;

  /**
   * Messages of errors that are retried whatever their status, beyond those {@link
   * RetryUtils#isCausedByTransientError} already matches: the server reports these for conditions
   * that clear on their own.
   */
  private static final List<String> MORE_TRANSIENT_ERROR_MESSAGES =
      Arrays.asList(
          "Unexpected error",
          "Please try again later or try a faster operation.",
          "RPC token bucket limit has been exceeded");

  /** The error a failure surfaces as. */
  static RuntimeException unwrap(Exception failure) {
    if (failure instanceof RequestFailed) {
      return ((RequestFailed) failure).error;
    }
    if (failure instanceof IOException) {
      return new DatabricksError("IO_ERROR", 523, failure);
    }
    if (failure instanceof RuntimeException) {
      return (RuntimeException) failure;
    }
    return new DatabricksException(failure.getMessage(), failure);
  }

  /**
   * The API client's rules: a throttled response, a dropped connection or a timeout is retried.
   * Anything else walks, as no rule says it is certain to fail everywhere.
   */
  static Decision apiClientDecision(Exception failure) {
    if (failure instanceof RequestFailed && ((RequestFailed) failure).decision != null) {
      return ((RequestFailed) failure).decision;
    }
    RuntimeException error = unwrap(failure);
    if (error instanceof AlreadyExists) {
      return Decision.RAISE;
    }
    if (retryAfterSeconds(failure) != null || isRetryable(error)) {
      return Decision.RETRY;
    }
    if (!(error instanceof DatabricksError
        || error instanceof IllegalArgumentException
        || error instanceof UncheckedIOException
        || error instanceof UrlExpired)) {
      LOG.warn("Unexpected error, trying the next endpoint: {}", error.toString(), error);
    }
    return Decision.WALK;
  }

  /**
   * The rows every endpoint shares: 408, 429, 502, 503 and 504 responses are retried, a 412 raises,
   * then the API client's rules.
   */
  static Decision commonDecision(Exception failure) {
    if (failure instanceof RequestFailed && ((RequestFailed) failure).decision == null) {
      Integer status = ((RequestFailed) failure).statusCode;
      if (status != null && RETRYABLE_STATUS_CODES.contains(status)) {
        return Decision.RETRY;
      }
      if (status != null && status == 412) {
        // The file no longer matches the request's precondition, on every endpoint.
        return Decision.RAISE;
      }
    }
    return apiClientDecision(failure);
  }

  /**
   * How long the server asked to wait, or null. Workspace calls get the response's Retry-After
   * through {@link #onWorkspace}. A 429 or 503 the classic API client threw outside it has no
   * response, so it waits {@link #DEFAULT_RETRY_AFTER_SECONDS}, as for a missing Retry-After.
   */
  static Long retryAfterSeconds(Exception failure) {
    if (failure instanceof RequestFailed) {
      // What its client read from the response: a cloud error has none, so it backs off.
      return ((RequestFailed) failure).retryAfterSeconds;
    }
    RuntimeException error = unwrap(failure);
    if (error instanceof DatabricksError) {
      int status = ((DatabricksError) error).getStatusCode();
      if (status == 429 || status == 503) {
        return DEFAULT_RETRY_AFTER_SECONDS;
      }
    }
    return null;
  }

  /**
   * The retryable errors: a failed connection or a timeout, or a message known to be transient. A
   * response body cut off mid-read is not one of them, nor is a failure to read the data to upload.
   */
  static boolean isRetryable(RuntimeException error) {
    if (!(error instanceof DatabricksError)) {
      return false;
    }
    Throwable cause = error.getCause();
    if (cause instanceof IOException) {
      return !(cause instanceof SourceReadFailed) && !isBrokenBody((IOException) cause);
    }
    if (RetryUtils.isCausedByTransientError((DatabricksError) error)) {
      return true;
    }
    String message = error.getMessage();
    if (message != null) {
      for (String transient_ : MORE_TRANSIENT_ERROR_MESSAGES) {
        if (message.contains(transient_)) {
          return true;
        }
      }
    }
    return false;
  }

  /** Whether the body of a response was cut off before its declared end. */
  static boolean isBrokenBody(IOException e) {
    return e instanceof ConnectionClosedException
        || e instanceof TruncatedChunkException
        || e instanceof MalformedChunkCodingException;
  }

  /**
   * The error the classic SDK's retries end with once the budget is spent: a {@link
   * DatabricksException} whose cause is the last failure.
   */
  static DatabricksException exhaustedError(Budget budget, int attempts, RuntimeException last) {
    if (budget.maxAttempts != null && attempts > budget.maxAttempts) {
      return new DatabricksException(
          "Exceeded max retry attempts (" + budget.maxAttempts + ")", last);
    }
    return new DatabricksException("Timed out after " + budget.timeout, last);
  }

  /** Waits, waking early once the transfer is cancelled. */
  static void sleep(Timer clock, long millis, TransferStatus status) {
    long remaining = millis;
    while (remaining > 0 && !status.cancelled()) {
      long step = Math.min(remaining, 1000);
      try {
        clock.sleep(step);
      } catch (InterruptedException e) {
        throw interrupted(e);
      }
      remaining -= step;
    }
  }

  /** What the classic API client throws when its thread is interrupted. */
  private static DatabricksException interrupted(InterruptedException e) {
    Thread.currentThread().interrupt();
    return new DatabricksException("Current thread was interrupted", e);
  }

  /** A workspace call's value, and the status of the response it came from. */
  static final class Answered<T> {
    final T value;
    final int statusCode;

    Answered(T value, int statusCode) {
      this.value = value;
      this.statusCode = statusCode;
    }
  }

  /**
   * Sends one workspace request through the single-attempt API client: an error response becomes a
   * {@link RequestFailed} with its status code and Retry-After, and a request that got no response
   * fails with its own error. The recorded answer is forgotten on every path.
   */
  static <T> Answered<T> onWorkspace(
      ApiClient workspace, FilesExtResponseRecorder responses, Request request, Class<T> type)
      throws IOException, RequestFailed {
    responses.expect(request);
    try {
      T value = workspace.execute(request, type);
      FilesExtResponseRecorder.Answer answer = responses.answerTo(request);
      return new Answered<>(value, answer == null ? 200 : answer.statusCode);
    } catch (DatabricksError e) {
      FilesExtResponseRecorder.Answer answer = responses.answerTo(request);
      if (answer == null) {
        // No response came back, as for a failure before the request was sent.
        throw e;
      }
      // The response's own status: a typed error carries its class's canonical one, as for a 412
      // whose body says UNKNOWN.
      throw new RequestFailed(e, answer.statusCode, null, answer.retryAfterSeconds);
    } finally {
      responses.forget(request);
    }
  }

  static <T> Result<T> retry(
      Send<T> send,
      Function<Exception, Decision> decide,
      Budget budget,
      TransferStatus status,
      Timer clock) {
    return retry(send, decide, budget, status, clock, null, null);
  }

  /**
   * The one retry loop, which every client calls. Sends until it succeeds, until {@code decide}
   * says walk or raise, until the budget is spent (then walks), or until the transfer is cancelled.
   * Before commit it retries only {@code status.retriesBeforeCommit} times, unless this is the last
   * endpoint: walking is cheaper than waiting. Waits min(10, attempt) seconds plus up to a second
   * of jitter, or Retry-After; the wait ends early if the transfer is cancelled.
   *
   * @param beforeRetry runs before each wait, or null
   * @param canRetry whether the request can be sent again, or null if it always can
   */
  static <T> Result<T> retry(
      Send<T> send,
      Function<Exception, Decision> decide,
      Budget budget,
      TransferStatus status,
      Timer clock,
      Runnable beforeRetry,
      BooleanSupplier canRetry) {
    long deadline = clock.getCurrentTime() + budget.timeout.toMillis();
    int attempt = 1;
    Exception last = null;
    RuntimeException lastError = null;
    while (clock.getCurrentTime() < deadline
        && (budget.maxAttempts == null || attempt <= budget.maxAttempts)) {
      try {
        return Result.of(send.send());
      } catch (InterruptedException e) {
        throw interrupted(e);
      } catch (Exception e) {
        last = e;
        lastError = unwrap(e);
      }
      if (Thread.currentThread().isInterrupted()) {
        // The caller is stopping the transfer: neither retry nor walk, as the API client would not.
        throw new DatabricksException("Current thread was interrupted", lastError);
      }
      Decision decision = decide.apply(last);
      if (decision != Decision.RETRY) {
        return Result.failed(
            new Failure(
                lastError,
                decision,
                last instanceof RequestFailed && ((RequestFailed) last).retryable));
      }
      if (status.cancelled()
          || (!(status.committed() || status.isLastEndpoint)
              && attempt > status.retriesBeforeCommit)
          || (canRetry != null && !canRetry.getAsBoolean())) {
        return Result.failed(new Failure(lastError, Decision.WALK, true));
      }
      if (budget.maxAttempts != null && attempt >= budget.maxAttempts) {
        attempt++;
        break;
      }
      long waitMillis = waitMillis(retryAfterSeconds(last), attempt);
      if (waitMillis >= deadline - clock.getCurrentTime()) {
        // A wait that would outlast the budget ends the same way, without holding the thread.
        attempt++;
        break;
      }
      LOG.debug("Retrying after {} (sleeping {}ms)", lastError, waitMillis);
      if (beforeRetry != null) {
        beforeRetry.run();
      }
      sleep(clock, waitMillis, status);
      if (status.cancelled()) {
        return Result.failed(new Failure(lastError, Decision.WALK, true));
      }
      attempt++;
    }
    return Result.failed(
        new Failure(exhaustedError(budget, attempt, lastError), Decision.WALK, true));
  }

  /**
   * The wait before the next attempt: the server's Retry-After, never negative, or min(10, attempt)
   * seconds; plus up to a second of jitter. Saturates rather than overflows on a huge Retry-After.
   */
  static long waitMillis(Long retryAfterSeconds, int attempt) {
    long seconds =
        retryAfterSeconds != null
            ? Math.min(Math.max(retryAfterSeconds, 0L), Long.MAX_VALUE / 1000 - 1)
            : Math.min(MAX_BACKOFF_SECONDS, attempt);
    return seconds * 1000 + ThreadLocalRandom.current().nextLong(1000);
  }

  /** The one walk rule, shared by the endpoint walk and the walking download stream. */
  static boolean mayWalk(
      Failure failure,
      TransferStatus status,
      boolean hasNextEndpoint,
      BooleanSupplier canSendAgain) {
    return failure.decision == Decision.WALK
        && !status.committed()
        && hasNextEndpoint
        && canSendAgain.getAsBoolean();
  }

  static <C extends EndpointClient> void walkEndpoints(
      List<C> clients, AttemptOnEndpoint<C> attempt) {
    walkEndpoints(clients, attempt, () -> true, () -> {}, 0);
  }

  /**
   * Runs the transfer on each client in order, each with a new {@link TransferStatus}, and returns
   * once one succeeds. Moves on only if the failure walks, the transfer is not committed, and the
   * data can be sent again; otherwise throws the failure's error.
   */
  static <C extends EndpointClient> void walkEndpoints(
      List<C> clients,
      AttemptOnEndpoint<C> attempt,
      BooleanSupplier canSendAgain,
      Runnable beforeNextEndpoint,
      int retriesBeforeCommit) {
    walkEndpoints(
        clients, attempt, canSendAgain, beforeNextEndpoint, retriesBeforeCommit, (p, t) -> {});
  }

  /** As above, reporting a success to {@code onDone}. */
  static <C extends EndpointClient> void walkEndpoints(
      List<C> clients,
      AttemptOnEndpoint<C> attempt,
      BooleanSupplier canSendAgain,
      Runnable beforeNextEndpoint,
      int retriesBeforeCommit,
      OnTransferDone<C> onDone) {
    List<C> walkedPast = new ArrayList<>();
    for (int index = 0; index < clients.size(); index++) {
      C client = clients.get(index);
      boolean isLast = index + 1 == clients.size();
      TransferStatus status = new TransferStatus(isLast, retriesBeforeCommit);
      Failure failure = attempt.attempt(client, status);
      if (failure == null) {
        onDone.done(walkedPast, new ArrayList<>(clients.subList(0, index + 1)));
        return;
      }
      if (!mayWalk(failure, status, !isLast, canSendAgain)) {
        throw failure.error;
      }
      if (countsAgainstEndpoint(failure)) {
        walkedPast.add(client);
      }
      LOG.info(
          "{} failed before commit, trying the next endpoint: {}",
          client.name(),
          failure.error.toString());
      beforeNextEndpoint.run();
    }
    throw new IllegalArgumentException("No endpoint can take this transfer");
  }
}

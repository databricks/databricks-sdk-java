package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.CredentialsProvider;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.HeaderFactory;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.core.utils.FakeTimer;
import com.databricks.sdk.mixin.FilesExtRetry.Budget;
import com.databricks.sdk.mixin.FilesExtRetry.RequestFailed;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.Send;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * The single-attempt workspace client's responses reach the retry loop with what the retry needs: a
 * 429 or 503 waits the server's Retry-After.
 */
public class FilesExtResponseRecorderTest {
  private static final String FILES_PATH = "/api/2.0/fs/files/Volumes/catalog/schema/volume/f";

  static List<Arguments> firstWait() {
    Answer transientError = new Answer(500, "7");
    transientError.message = "Unexpected error";
    return Arrays.asList(
        Arguments.of("429 with Retry-After 7", new Answer(429, "7"), 7000L),
        Arguments.of("503 with Retry-After 7", new Answer(503, "7"), 7000L),
        Arguments.of("429 without Retry-After", new Answer(429, null), 1000L),
        Arguments.of("503 without Retry-After", new Answer(503, null), 1000L),
        // Only integer seconds are read, not HTTP dates.
        Arguments.of("429 with Retry-After soon", new Answer(429, "soon"), 1000L),
        Arguments.of(
            "429 with an HTTP date", new Answer(429, "Wed, 21 Oct 2026 07:28:00 GMT"), 1000L),
        Arguments.of("429 with an empty Retry-After", new Answer(429, ""), 1000L),
        // Only a 429 or 503 carries Retry-After: a 502 retries on the common rows, and a 500 with
        // a transient message on the API client's rules, both with the first backoff.
        Arguments.of("502 ignores Retry-After", new Answer(502, "7"), 1000L),
        Arguments.of("transient 500 ignores Retry-After", transientError, 1000L));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource
  void firstWait(String name, Answer first, long wantMillis) {
    assertWaitsAbout(wantMillis, firstWait(first));
  }

  @Test
  void errorResponse_failsWithItsStatusAndRetryAfter() {
    Server server = new Server(new Answer(429, "30"));
    FilesExt files = files(server);

    RequestFailed failure = assertThrows(RequestFailed.class, () -> workspaceGet(files).send());

    assertEquals(Integer.valueOf(429), failure.statusCode);
    assertEquals(Long.valueOf(30), failure.retryAfterSeconds);
    assertNull(failure.decision);
    assertTrue(failure.error instanceof DatabricksError, failure.error.toString());
  }

  @Test
  void errorResponse_failsWithTheResponsesStatus_notItsErrorClasss() {
    Answer precondition = new Answer(412, null);
    precondition.errorCode = "UNKNOWN";
    FilesExt files = files(new Server(precondition));

    RequestFailed failure = assertThrows(RequestFailed.class, () -> workspaceGet(files).send());

    // The typed error carries its class's canonical status; the response said 412.
    assertNotEquals(412, ((DatabricksError) failure.error).getStatusCode());
    assertEquals(Integer.valueOf(412), failure.statusCode);
    assertEquals(FilesExtRetry.Decision.RAISE, FilesExtRetry.commonDecision(failure));
  }

  @Test
  void noResponse_failsWithTheApiClientsOwnError_evenAfterAnErrorResponse() {
    Server server = new Server(new Answer(429, "30"), Answer.dropped());
    FilesExt files = files(server);
    assertThrows(RequestFailed.class, () -> workspaceGet(files).send());

    DatabricksError error = assertThrows(DatabricksError.class, () -> workspaceGet(files).send());

    // Not the previous call's answer: a transport failure is not a response.
    assertEquals("IO_ERROR", error.getErrorCode());
    assertEquals(0, files.workspaceResponses().pending());
  }

  @Test
  void aFailureBeforeTheRequest_doesNotTakeAnEarlierAnswer() {
    DatabricksError beforeTheRequest = new DatabricksError("UNAUTHENTICATED", "no token", 401);
    AtomicBoolean failAuth = new AtomicBoolean();
    DatabricksConfig config =
        new DatabricksConfig()
            .setHost("http://localhost")
            .setCredentialsProvider(
                new CredentialsProvider() {
                  @Override
                  public String authType() {
                    return "test";
                  }

                  @Override
                  public HeaderFactory configure(DatabricksConfig c) {
                    return () -> {
                      if (failAuth.get()) {
                        throw beforeTheRequest;
                      }
                      return Collections.singletonMap("Authorization", "Basic test");
                    };
                  }
                })
            .setHttpClient(new Server(new Answer(429, "30")));
    FilesExt files = new FilesExt(new ApiClient(config), config);
    assertThrows(RequestFailed.class, () -> workspaceGet(files).send());
    failAuth.set(true);

    Exception e = assertThrows(Exception.class, () -> workspaceGet(files).send());

    // The authentication failure itself, not a RequestFailed with the earlier 429's answer.
    assertFalse(e instanceof RequestFailed, e.toString());
    boolean causedByIt = false;
    for (Throwable t = e; t != null; t = t.getCause()) {
      causedByIt |= t == beforeTheRequest;
    }
    assertTrue(causedByIt, e.toString());
    assertEquals(0, files.workspaceResponses().pending());
  }

  @Test
  void everyRequestReachesTheConfiguredHttpClient() {
    Server server = new Server(new Answer(429, "1"), new Answer(503, null));
    FilesExt files = files(server);

    Result<Void> result =
        FilesExtRetry.retry(
            workspaceGet(files),
            FilesExtRetry::commonDecision,
            new Budget(null, Duration.ofMinutes(5)),
            new TransferStatus(true, 0),
            new FakeTimer());

    assertFalse(result.failed());
    assertEquals(3, server.fileRequests.size());
    for (Request request : server.fileRequests) {
      assertTrue(
          request.getHeaders().containsKey("Authorization"), request.getHeaders().toString());
    }
  }

  @Test
  void retryAfterSeconds_readsIntegerSecondsOnly() {
    assertEquals(
        Long.valueOf(30), FilesExtResponseRecorder.retryAfterSeconds(response(429, " 30 ")));
    assertEquals(Long.valueOf(1), FilesExtResponseRecorder.retryAfterSeconds(response(503, "1.5")));
    assertNull(FilesExtResponseRecorder.retryAfterSeconds(response(500, "30")));
    assertNull(FilesExtResponseRecorder.retryAfterSeconds(response(200, "30")));
  }

  /** How long the retry loop waits after a workspace call that got {@code first}, then a 200. */
  private static long firstWait(Answer first) {
    Server server = new Server(first);
    FilesExt files = files(server);
    FakeTimer clock = new FakeTimer();

    Result<Void> result =
        FilesExtRetry.retry(
            workspaceGet(files),
            FilesExtRetry::commonDecision,
            new Budget(2, Duration.ofMinutes(5)),
            new TransferStatus(true, 0),
            clock);

    assertFalse(result.failed(), () -> String.valueOf(result.failure.error));
    assertEquals(2, server.fileRequests.size());
    return clock.getCurrentTime();
  }

  private static void assertWaitsAbout(long millis, long waited) {
    assertTrue(waited >= millis && waited < millis + 1000, "waited " + waited + " ms");
  }

  private static Send<Void> workspaceGet(FilesExt files) {
    return () -> get(files, FILES_PATH).value;
  }

  private static FilesExtRetry.Answered<Void> get(FilesExt files, String path) throws Exception {
    return FilesExtRetry.onWorkspace(
        files.singleAttemptApiClient(),
        files.workspaceResponses(),
        new Request("GET", path),
        Void.class);
  }

  @Test
  void theApiClient_handsTheCallersOwnRequestToItsHttpClient() throws IOException {
    // The recorder keys answers by request identity: an API client that copied the request would
    // lose every Retry-After, so this fails loudly instead.
    List<Request> seen = new ArrayList<>();
    Server server = new Server();
    FilesExt files =
        files(
            request -> {
              seen.add(request);
              return server.execute(request);
            });
    Request request = new Request("GET", FILES_PATH);

    files.singleAttemptApiClient().execute(request, Void.class);

    assertTrue(seen.stream().anyMatch(r -> r == request), "the API client copied the request");
  }

  @Test
  void aSuccess_readsItsOwnStatus_andForgetsIt() throws Exception {
    FilesExt files = files(new Server(new Answer(206, null)));

    FilesExtRetry.Answered<Void> answered = get(files, FILES_PATH);

    assertEquals(206, answered.statusCode);
    assertEquals(0, files.workspaceResponses().pending());
  }

  @Test
  void everyPath_forgetsItsAnswer() {
    // A DatabricksError response, a dropped connection, and an unexpected error from the client.
    FilesExt files = files(new Server(new Answer(429, "3"), Answer.dropped()));
    assertThrows(RequestFailed.class, () -> get(files, FILES_PATH));
    assertEquals(0, files.workspaceResponses().pending());
    assertThrows(DatabricksError.class, () -> get(files, FILES_PATH));
    assertEquals(0, files.workspaceResponses().pending());

    FilesExt broken =
        files(
            request -> {
              if (request.getUri().getPath().startsWith("/api/2.0/fs/files")) {
                throw new IllegalStateException("bug");
              }
              return new Server().execute(request);
            });
    assertThrows(IllegalStateException.class, () -> get(broken, FILES_PATH));
    assertEquals(0, broken.workspaceResponses().pending());
  }

  @Test
  void anInterruptedCall_forgetsItsAnswer() {
    FilesExt files =
        files(
            request -> {
              if (request.getUri().getPath().startsWith("/api/2.0/fs/files")) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("interrupted");
              }
              return new Server().execute(request);
            });
    try {
      assertThrows(RuntimeException.class, () -> get(files, FILES_PATH));
    } finally {
      Thread.interrupted();
    }
    assertEquals(0, files.workspaceResponses().pending());
  }

  @Test
  void requestsNobodyExpects_areNotRecorded() throws IOException {
    FilesExt files = files(new Server(new Answer(429, "3")));

    assertThrows(
        DatabricksError.class,
        () -> files.singleAttemptApiClient().execute(new Request("GET", FILES_PATH), Void.class));

    assertEquals(0, files.workspaceResponses().pending());
  }

  @Test
  void concurrentCalls_eachReadTheirOwnAnswer() throws Exception {
    Map<String, Answer> byPath = new HashMap<>();
    byPath.put("/a", new Answer(429, "3"));
    byPath.put("/b", new Answer(429, "7"));
    byPath.put("/c", new Answer(503, null));
    byPath.put("/d", new Answer(200, null));
    CyclicBarrier together = new CyclicBarrier(4);
    FilesExt files =
        files(
            request -> {
              String path = request.getUri().getPath();
              for (Map.Entry<String, Answer> e : byPath.entrySet()) {
                if (path.endsWith(e.getKey())) {
                  try {
                    // All four are in flight at once before any answers.
                    together.await(10, TimeUnit.SECONDS);
                  } catch (Exception ex) {
                    throw new IOException(ex);
                  }
                  return new Server(e.getValue()).execute(request);
                }
              }
              return new Server().execute(request);
            });
    ExecutorService pool = Executors.newFixedThreadPool(4);
    try {
      Map<String, Future<Object>> results = new HashMap<>();
      for (String path : byPath.keySet()) {
        results.put(
            path,
            pool.submit(
                () -> {
                  try {
                    return get(files, FILES_PATH + path).statusCode;
                  } catch (RequestFailed e) {
                    return e;
                  }
                }));
      }

      assertEquals(Long.valueOf(3), ((RequestFailed) results.get("/a").get()).retryAfterSeconds);
      assertEquals(Long.valueOf(7), ((RequestFailed) results.get("/b").get()).retryAfterSeconds);
      RequestFailed unavailable = (RequestFailed) results.get("/c").get();
      assertEquals(Integer.valueOf(503), unavailable.statusCode);
      assertEquals(Long.valueOf(1), unavailable.retryAfterSeconds);
      assertEquals(200, results.get("/d").get());
      assertEquals(0, files.workspaceResponses().pending());
    } finally {
      pool.shutdownNow();
    }
  }

  /** What new WorkspaceClient(config) builds. */
  private static FilesExt files(HttpClient httpClient) {
    DatabricksConfig config =
        new DatabricksConfig()
            .setHost("http://localhost")
            .setCredentialsProvider(new DummyCredentialsProvider())
            .setHttpClient(httpClient);
    FilesExt files = new FilesExt(new ApiClient(config), config);
    assertTrue(files.hasTransferExtension());
    return files;
  }

  private static Response response(int status, String retryAfter) {
    Request request = new Request("GET", "http://localhost" + FILES_PATH);
    Map<String, List<String>> headers = new HashMap<>();
    headers.put("retry-after", Collections.singletonList(retryAfter));
    return new Response(request, status, "status " + status, headers);
  }

  /** One queued answer of the fake server. */
  private static final class Answer {
    final int status;
    final String retryAfter;
    String message = "no";
    String errorCode = "TEMPORARILY_UNAVAILABLE";
    boolean dropped;

    Answer(int status, String retryAfter) {
      this.status = status;
      this.retryAfter = retryAfter;
    }

    static Answer dropped() {
      Answer a = new Answer(0, null);
      a.dropped = true;
      return a;
    }
  }

  /**
   * Answers the Files API with the queued answers, then 200, and the host-metadata request with
   * 404, recording the Files API requests.
   */
  private static final class Server implements HttpClient {
    private final Deque<Answer> answers = new ArrayDeque<>();
    final List<Request> fileRequests = new ArrayList<>();

    Server(Answer... queued) {
      Collections.addAll(answers, queued);
    }

    @Override
    public Response execute(Request in) throws IOException {
      boolean files = in.getUri().getPath().startsWith("/api/2.0/fs/files");
      Answer answer = files ? answers.poll() : new Answer(404, null);
      if (files) {
        fileRequests.add(in);
      }
      if (answer != null && answer.dropped) {
        throw new IOException("connection reset");
      }
      int code = answer == null ? 200 : answer.status;
      String body =
          code == 200
              ? ""
              : "{\"error_code\": \""
                  + answer.errorCode
                  + "\", \"message\": \""
                  + answer.message
                  + "\"}";
      Map<String, List<String>> headers = new HashMap<>();
      headers.put("Content-Type", Collections.singletonList("application/json"));
      if (answer != null && answer.retryAfter != null) {
        headers.put("Retry-After", Collections.singletonList(answer.retryAfter));
      }
      return new Response(
          in,
          in.getUri().toURL(),
          code,
          "status " + code,
          headers,
          new ByteArrayInputStream(body.getBytes(UTF_8)));
    }
  }
}

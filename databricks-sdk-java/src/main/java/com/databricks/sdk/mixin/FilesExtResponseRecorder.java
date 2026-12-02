package com.databricks.sdk.mixin;

import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import java.io.IOException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * The HTTP client of the extension's single-attempt workspace API client: the configured client,
 * unchanged, which also records what the response to each expected request said. The classic API
 * client keeps no response on the error it throws, and the retry loop needs the response's
 * Retry-After, as a download needs the status of a success.
 *
 * <p>Answers are kept by request identity, which holds because the API client hands the caller's
 * own {@link Request} to its HTTP client. Only expected requests are recorded, and their callers
 * forget them in a {@code finally}, so nothing outlives its call.
 */
final class FilesExtResponseRecorder implements HttpClient {
  /** What a workspace response said that its error does not. */
  static final class Answer {
    final int statusCode;

    /** The wait the server asked for, or null when it asks for none. */
    final Long retryAfterSeconds;

    Answer(int statusCode, Long retryAfterSeconds) {
      this.statusCode = statusCode;
      this.retryAfterSeconds = retryAfterSeconds;
    }
  }

  /** The answer of an expected request that has none yet. */
  private static final Answer NONE = new Answer(0, null);

  private final HttpClient delegate;

  private final Map<Request, Answer> answers = Collections.synchronizedMap(new IdentityHashMap<>());

  FilesExtResponseRecorder(HttpClient delegate) {
    this.delegate = delegate;
  }

  @Override
  public Response execute(Request in) throws IOException {
    Response response = delegate.execute(in);
    answers.replace(in, NONE, new Answer(response.getStatusCode(), retryAfterSeconds(response)));
    return response;
  }

  /** Records the answer to {@code request} when it comes; {@link #forget} it once done. */
  void expect(Request request) {
    answers.put(request, NONE);
  }

  /** The answer to an expected request, or null if no response came back. */
  Answer answerTo(Request request) {
    Answer answer = answers.get(request);
    return answer == NONE ? null : answer;
  }

  void forget(Request request) {
    answers.remove(request);
  }

  /** How many requests are expected or answered and not yet forgotten. */
  int pending() {
    return answers.size();
  }

  /**
   * The Retry-After of a 429 or 503: the header's integer seconds, or 1 when it is missing or not
   * an integer. HTTP dates are not parsed, so a wait does not depend on the client's clock. Other
   * responses ask for no wait.
   */
  static Long retryAfterSeconds(Response response) {
    int status = response.getStatusCode();
    if (status != 429 && status != 503) {
      return null;
    }
    String header = response.getFirstHeader("Retry-After");
    if (header == null) {
      return FilesExtRetry.DEFAULT_RETRY_AFTER_SECONDS;
    }
    try {
      return Long.parseLong(header.trim());
    } catch (NumberFormatException e) {
      return FilesExtRetry.DEFAULT_RETRY_AFTER_SECONDS;
    }
  }
}

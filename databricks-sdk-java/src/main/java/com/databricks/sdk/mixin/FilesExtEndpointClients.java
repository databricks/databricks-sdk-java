package com.databricks.sdk.mixin;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.error.ApiErrors;
import com.databricks.sdk.core.http.Encoding;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.core.utils.Timer;
import com.databricks.sdk.mixin.FilesExtDownload.ByteRange;
import com.databricks.sdk.mixin.FilesExtDownload.DownloadClient;
import com.databricks.sdk.mixin.FilesExtDownload.RangeResponse;
import com.databricks.sdk.mixin.FilesExtDownload.ResilientDownload;
import com.databricks.sdk.mixin.FilesExtRetry.Budget;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.RequestFailed;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.Send;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import com.databricks.sdk.mixin.FilesExtUploadWalk.MultipartSession;
import com.databricks.sdk.mixin.FilesExtUploadWalk.UploadClient;
import com.databricks.sdk.service.files.DownloadResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Duration;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;
import org.apache.commons.io.IOUtils;

/**
 * What the endpoint clients share: the transfer's HTTP clients, budgets and request helpers, and
 * the Files API 2.0 client on the workspace host, which takes a single shot. The presigned client
 * is {@link FilesExtPresigned}.
 *
 * <p>Every workspace call goes through {@link Transfer#execute}: the single-attempt API client and
 * {@link FilesExtRetry#onWorkspace}, so the retry loop sees each response's status and Retry-After.
 */
final class FilesExtEndpointClients {
  private FilesExtEndpointClients() {}

  private static final Logger LOG = LoggerFactory.getLogger(FilesExtEndpointClients.class);
  private static final ObjectMapper MAPPER = new ObjectMapper();

  /** The workspace Files API takes a single request of at most this many bytes. */
  static final long WORKSPACE_MAX_SINGLE_SHOT_SIZE = 5L * 1024 * 1024 * 1024;

  private static final DateTimeFormatter RFC_3339_SECONDS =
      DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'").withZone(ZoneOffset.UTC);

  static final String FILES_API_PATH = "/api/2.0/fs/files";

  /** What every client of one transfer shares: the HTTP clients, the clock and the budgets. */
  static final class Transfer {
    final ApiClient workspace;
    final FilesExtResponseRecorder responses;
    final HttpClient cloud;
    final String host;
    final String workspaceIdOrNull;
    final Timer timer;
    final Clock clock;
    final Duration retryTimeout;
    final int cloudMaxRetries;
    final int urlRefreshes;
    final Duration urlExpiration;
    final Integer downloadMaxResumes;
    final int downloadMaxResumesWithoutProgress;

    /** The caller's {@code disableRetries}: every request is sent once, without backoff. */
    final boolean retriesDisabled;

    Transfer(
        ApiClient workspace,
        FilesExtResponseRecorder responses,
        HttpClient cloud,
        String host,
        String workspaceIdOrNull,
        Timer timer,
        Clock clock,
        Duration retryTimeout) {
      this(workspace, responses, cloud, host, workspaceIdOrNull, timer, clock, retryTimeout, false);
    }

    /**
     * @param workspace the single-attempt workspace API client, whose HTTP client is {@code
     *     responses}
     * @param cloud the configured HTTP client, for requests that carry their own authorization
     * @param retriesDisabled the caller's {@code disableRetries}. Moving to another endpoint is not
     *     a retry, so it still happens.
     */
    Transfer(
        ApiClient workspace,
        FilesExtResponseRecorder responses,
        HttpClient cloud,
        String host,
        String workspaceIdOrNull,
        Timer timer,
        Clock clock,
        Duration retryTimeout,
        boolean retriesDisabled) {
      this.retriesDisabled = retriesDisabled;
      this.workspace = workspace;
      this.responses = responses;
      this.cloud = cloud;
      this.host = host;
      this.workspaceIdOrNull = workspaceIdOrNull;
      this.timer = timer;
      this.clock = clock;
      this.retryTimeout = retryTimeout;
      // The defaults of the cloud retries and of the presigned part URLs.
      this.cloudMaxRetries = 3;
      this.urlRefreshes = 3;
      this.urlExpiration = Duration.ofHours(1);
      // How often a download may resume, in total and without progress.
      this.downloadMaxResumes = null;
      this.downloadMaxResumesWithoutProgress = 1;
    }

    /**
     * How often a download may resume after a break: in all, and in a row without progress. With
     * retries off, never: a break walks if nothing reached the caller yet, and fails otherwise.
     */
    Budget resumeBudget() {
      return new Budget(
          retriesDisabled ? Integer.valueOf(0) : downloadMaxResumes,
          retryTimeout,
          downloadMaxResumesWithoutProgress);
    }

    /**
     * The API client's budget: no attempt cap, or one with retries off; the retry timeout in all.
     */
    Budget apiClientBudget() {
      return new Budget(retriesDisabled ? Integer.valueOf(1) : null, retryTimeout);
    }

    /** The bounded budget for hosts other than the workspace, so a failing host gives way fast. */
    Budget cloudBudget() {
      return new Budget(retriesDisabled ? 1 : cloudMaxRetries, retryTimeout);
    }

    /** A call to the workspace through the single-attempt client, retried on this budget. */
    <T> Result<T> workspaceCall(Send<T> send, Budget budget, TransferStatus status) {
      return workspaceCall(send, budget, status, null);
    }

    /** As above, sent again only while {@code canRetry} allows, or always if it is null. */
    <T> Result<T> workspaceCall(
        Send<T> send, Budget budget, TransferStatus status, BooleanSupplier canRetry) {
      return FilesExtRetry.retry(
          send, FilesExtRetry::commonDecision, budget, status, timer, null, canRetry);
    }

    /**
     * Sends one request to the workspace through the single-attempt client: see {@link
     * FilesExtRetry#onWorkspace}.
     */
    <T> FilesExtRetry.Answered<T> execute(Request request, Class<T> type)
        throws IOException, RequestFailed {
      return FilesExtRetry.onWorkspace(workspace, responses, request, type);
    }

    /** POSTs to the workspace and parses the JSON answer, {} for an empty one. */
    JsonNode postJson(String path, Map<String, String> query, Object bodyOrNull)
        throws IOException, RequestFailed {
      String url = withQuery(path, query);
      // An empty body as a string, so it is sent with Content-Length: 0. A request with no body
      // at all is logged with its URL, query included, by the default HTTP client.
      Request request =
          bodyOrNull == null
              ? new Request("POST", url, "")
              : new Request("POST", url, toJson(bodyOrNull))
                  .withHeader("Content-Type", "application/json");
      request.withHeader("Accept", "application/json");
      String text;
      try (InputStream body = execute(request, InputStream.class).value) {
        text = body == null ? "" : IOUtils.toString(body, StandardCharsets.UTF_8);
      }
      try {
        return text.isEmpty() ? MAPPER.createObjectNode() : MAPPER.readTree(text);
      } catch (JsonProcessingException e) {
        // Not a dropped connection: an answer that isn't JSON, which walks.
        throw unexpected(text);
      }
    }

    /** The RFC 3339 time a presigned URL may be used until. */
    String urlExpireTime() {
      return RFC_3339_SECONDS.format(clock.instant().plus(urlExpiration));
    }
  }

  private static String toJson(Object body) {
    try {
      return MAPPER.writeValueAsString(body);
    } catch (JsonProcessingException e) {
      throw new IllegalStateException("Unable to serialize a request body", e);
    }
  }

  /** The workspace path of a file in the Files API 2.0. */
  static String filesApiPath(String path) {
    String escaped = Encoding.encodeMultiSegmentPathParameter(path);
    // Mirrors the API client, which collapses a doubled leading slash in Files API paths.
    return FILES_API_PATH + (escaped.startsWith("//") ? escaped.substring(1) : escaped);
  }

  /** The scheme, host and port of a URL, normalized so that two spellings compare equal. */
  static String origin(String url) {
    URI uri;
    try {
      uri = URI.create(url);
    } catch (IllegalArgumentException e) {
      // Unparsable: equal only to itself.
      return url;
    }
    if (uri.getScheme() == null || uri.getHost() == null) {
      return url;
    }
    String scheme = uri.getScheme().toLowerCase();
    int port =
        uri.getPort() != -1
            ? uri.getPort()
            : scheme.equals("https") ? 443 : scheme.equals("http") ? 80 : -1;
    return scheme + "://" + uri.getHost().toLowerCase() + ":" + port;
  }

  static void requireWorkspaceHost(FilesExtEndpoint endpoint, Transfer transfer) {
    if (!origin(endpoint.baseUrl()).equals(origin(transfer.host))) {
      throw new IllegalArgumentException(
          endpoint.kind() + " at " + endpoint.baseUrl() + " is not on the workspace host");
    }
  }

  static IllegalArgumentException unexpected(Object response) {
    return new IllegalArgumentException("Unexpected server response: " + response);
  }

  /**
   * Maps an unsuccessful data-plane response to an SDK error: its Databricks JSON error if it has
   * one, otherwise {@code message}, typed by the status code.
   */
  static DatabricksError responseError(Response response, String message) {
    return responseError(response, readBody(response), message);
  }

  /** The body of a response, read and closed, or "" if it can't be read. */
  static String readBody(Response response) {
    try (InputStream in = response.getBody()) {
      return in == null ? "" : IOUtils.toString(in, StandardCharsets.UTF_8);
    } catch (IOException e) {
      // The status alone still types the error.
      return "";
    }
  }

  /** As above, for a response whose body was already read. */
  static DatabricksError responseError(Response response, String body, String message) {
    boolean databricksError = false;
    try {
      JsonNode json = MAPPER.readTree(body);
      databricksError = json != null && (json.has("error_code") || json.has("message"));
    } catch (IOException e) {
      // Not JSON: cloud storage answers in XML.
    }
    String errorBody;
    try {
      errorBody =
          databricksError
              ? body
              : MAPPER.writeValueAsString(Collections.singletonMap("message", message));
    } catch (IOException e) {
      errorBody = "{}";
    }
    return ApiErrors.getDatabricksError(
        new Response(
            response.getRequest(),
            response.getStatusCode(),
            response.getStatus(),
            response.getAllHeaders(),
            errorBody));
  }

  /**
   * {@code url} with {@code query} appended, encoded as the SDK encodes query params: names in
   * order, each name and value form-encoded as UTF-8. The query is put in the URL rather than added
   * with {@code withQueryParam}, so the request is sent with its URL as is and the escapes of the
   * file path are kept.
   */
  static String withQuery(String url, Map<String, String> query) {
    if (query.isEmpty()) {
      return url;
    }
    StringJoiner joiner = new StringJoiner("&");
    for (Map.Entry<String, String> param : new TreeMap<>(query).entrySet()) {
      joiner.add(formEncode(param.getKey()) + "=" + formEncode(param.getValue()));
    }
    return url + (url.contains("?") ? "&" : "?") + joiner;
  }

  private static String formEncode(String s) {
    try {
      return URLEncoder.encode(s, StandardCharsets.UTF_8.name());
    } catch (UnsupportedEncodingException e) {
      throw new IllegalStateException("UTF-8 is not supported", e);
    }
  }

  /** The headers of a GET of a byte range. */
  static Map<String, String> rangeHeaders(ByteRange range, String ifUnmodifiedSinceOrNull) {
    Map<String, String> headers = new LinkedHashMap<>();
    headers.put("Accept", "application/octet-stream");
    if (!range.isWholeFile()) {
      headers.put("Range", range.header());
    }
    if (ifUnmodifiedSinceOrNull != null && !ifUnmodifiedSinceOrNull.isEmpty()) {
      headers.put("If-Unmodified-Since", ifUnmodifiedSinceOrNull);
    }
    return headers;
  }

  /** A header's integer value, or null without one; a malformed one fails. */
  static Long optionalLong(String value) {
    return value == null ? null : Long.valueOf(value.trim());
  }

  /**
   * Returns the response if it answers the requested range: a 206, or a 200 of exactly the
   * requested length. A 200 with the whole file must not be written at the range's offset, so
   * anything else is closed and fails, which walks.
   */
  static RangeResponse checkRange(
      ByteRange requested,
      int status,
      RangeResponse response,
      Long expectedLengthOrNull,
      String source) {
    if (requested.isWholeFile() || status == 206) {
      return response;
    }
    if (status == 200
        && expectedLengthOrNull != null
        && expectedLengthOrNull.equals(response.contentLengthOrNull)) {
      return response;
    }
    response.close();
    throw new IllegalArgumentException(
        "Received " + status + " from " + source + " for " + requested.header());
  }

  static Map<String, String> query(String... namesAndValues) {
    Map<String, String> query = new LinkedHashMap<>();
    for (int i = 0; i < namesAndValues.length; i += 2) {
      query.put(namesAndValues[i], namesAndValues[i + 1]);
    }
    return query;
  }

  /**
   * FILES_API 2.0 on the workspace host: a single shot of at most {@link
   * #WORKSPACE_MAX_SINGLE_SHOT_SIZE}, with the API client's budget. Its multipart session, used
   * through the storage proxy, comes with the endpoint clients beyond the built-in order.
   */
  static final class WorkspaceFilesClient implements UploadClient, DownloadClient {
    private final Transfer transfer;
    private final FilesExtEndpoint endpoint;

    WorkspaceFilesClient(Transfer transfer, FilesExtEndpoint endpoint) {
      requireWorkspaceHost(endpoint, transfer);
      this.transfer = transfer;
      this.endpoint = endpoint;
    }

    @Override
    public String name() {
      return endpoint.kind() + " at " + endpoint.baseUrl();
    }

    @Override
    public boolean supportsMultipart() {
      return false;
    }

    @Override
    public boolean supportsSingleShot() {
      return true;
    }

    @Override
    public Long maxSingleShotSizeOrNull() {
      return WORKSPACE_MAX_SINGLE_SHOT_SIZE;
    }

    @Override
    public Long maxPartSizeOrNull() {
      return null;
    }

    @Override
    public Failure putFile(
        String path, Boolean overwriteOrNull, FilesExtUploadData data, TransferStatus status) {
      LOG.debug("Using single-shot upload for input stream");
      Result<Void> result =
          transfer.workspaceCall(
              () -> send(path, overwriteOrNull, data),
              transfer.apiClientBudget(),
              status,
              data::canSendAgain);
      return result.failed() ? result.failure : null;
    }

    private Void send(String path, Boolean overwriteOrNull, FilesExtUploadData data)
        throws IOException, RequestFailed {
      Long size = data.sizeOrNull();
      // An empty body as a string, as an empty stream would go chunked, without the length these
      // hosts require.
      String url =
          withQuery(
              filesApiPath(path),
              overwriteOrNull == null
                  ? Collections.<String, String>emptyMap()
                  : query("overwrite", overwriteOrNull.toString()));
      Request request =
          Objects.equals(size, 0L)
              ? new Request("PUT", url, "")
              : new Request("PUT", url, data.whole());
      if (size != null && size > 0) {
        request.withHeader("Content-Length", size.toString());
      }
      request.withHeader("Content-Type", "application/octet-stream");
      if (transfer.workspaceIdOrNull != null) {
        request.withHeader("X-Databricks-Workspace-Id", transfer.workspaceIdOrNull);
      }
      transfer.execute(request, Void.class);
      return null;
    }

    @Override
    public Result<MultipartSession> initiateUpload(
        String path, Boolean overwriteOrNull, TransferStatus status, int batchSize) {
      throw new UnsupportedOperationException("The workspace Files API client takes single shots");
    }

    @Override
    public Result<ResilientDownload> getFileRange(
        String path, ByteRange range, String ifUnmodifiedSinceOrNull, TransferStatus status) {
      return ResilientDownload.open(
          (requested, guard, expectedLength, attemptStatus) ->
              transfer.workspaceCall(
                  () -> getOnce(path, requested, guard, expectedLength),
                  transfer.apiClientBudget(),
                  attemptStatus),
          transfer.resumeBudget(),
          status,
          range,
          ifUnmodifiedSinceOrNull);
    }

    private RangeResponse getOnce(
        String path, ByteRange requested, String guard, Long expectedLength)
        throws IOException, RequestFailed {
      Request request = new Request("GET", filesApiPath(path));
      rangeHeaders(requested, guard).forEach(request::withHeader);
      if (transfer.workspaceIdOrNull != null) {
        request.withHeader("X-Databricks-Workspace-Id", transfer.workspaceIdOrNull);
      }
      // The API client keeps no status on a success; its HTTP client recorded it.
      FilesExtRetry.Answered<DownloadResponse> answered =
          transfer.execute(request, DownloadResponse.class);
      DownloadResponse answer = answered.value;
      InputStream body =
          answer.getContents() == null
              ? new ByteArrayInputStream(new byte[0])
              : answer.getContents();
      RangeResponse response =
          new RangeResponse(
              answer.getContentLength(), answer.getContentType(), answer.getLastModified(), body);
      return checkRange(requested, answered.statusCode, response, expectedLength, "the Files API");
    }
  }
}

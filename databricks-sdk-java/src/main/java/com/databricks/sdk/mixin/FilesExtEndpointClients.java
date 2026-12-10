package com.databricks.sdk.mixin;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.UserAgent;
import com.databricks.sdk.core.error.ApiErrors;
import com.databricks.sdk.core.error.platform.AlreadyExists;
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
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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

  static final String FILES_API_V3_PATH = "/api/3.0/fs/files";

  /** The largest part the Files API 3.0 takes. */
  static final long FILES_API_V3_MAX_PART_SIZE = 4000L * 1024 * 1024;

  /** An endpoint client that serves both uploads and downloads, for one listed endpoint. */
  interface TransferClient extends UploadClient, DownloadClient {
    /** The endpoint it serves, which its transfers report on (see FilesExtEndpointHealth). */
    FilesExtEndpoint endpoint();
  }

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
    private final DatabricksConfig config;

    /** The caller's {@code disableRetries}: every request is sent once, without backoff. */
    final boolean retriesDisabled;

    /**
     * @param workspace the single-attempt workspace API client, whose HTTP client is {@code
     *     responses}
     * @param cloud the configured HTTP client, for requests that carry their own authorization
     * @param config the resolved configuration, whose credentials go to the Databricks hosts the
     *     workspace lists, and whose {@code disableRetries} sends every request once. Moving to
     *     another endpoint is not a retry, so it still happens.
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
        DatabricksConfig config) {
      this.retriesDisabled = config != null && config.getDisableRetries();
      this.workspace = workspace;
      this.config = config;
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
      return FilesExtRetry.onWorkspace(workspace, responses, withWorkspaceId(request), type);
    }

    /**
     * Names the configured workspace, as every call with its credentials does, so that a host
     * serving several workspaces answers for this one. Every such call goes through {@link
     * #execute} or {@link #sendAuthenticated}, which add it.
     */
    private Request withWorkspaceId(Request request) {
      if (workspaceIdOrNull != null) {
        request.withHeader("X-Databricks-Workspace-Id", workspaceIdOrNull);
      }
      return request;
    }

    /**
     * Sends a request to a Databricks host other than the workspace's: through the configured HTTP
     * client, with the workspace's credentials and the SDK's User-Agent. The caller closes the
     * response's body.
     */
    Response sendAuthenticated(Request request) throws IOException {
      // A redirect would carry these credentials to wherever it points: it fails instead, and the
      // transfer walks.
      request.setRedirectionBehavior(false);
      request.withHeaders(config.authenticate());
      withWorkspaceId(request);
      String authType = config.getAuthType();
      String userAgent = UserAgent.asString();
      // The User-Agent the API client sends.
      request.withHeader(
          "User-Agent",
          authType == null || authType.isEmpty() ? userAgent : userAgent + " auth/" + authType);
      return cloud.execute(request);
    }

    /**
     * POSTs to a Files API on another Databricks host and parses the JSON answer, {} for an empty
     * one. An error response fails with its status, as the API client's error parser maps it, and
     * with the Retry-After of a 429 or 503, as on the workspace.
     */
    JsonNode postJsonTo(String url, Map<String, String> query, Object bodyOrNull)
        throws IOException, RequestFailed {
      String withQuery = withQuery(url, query);
      // An empty body as a string, so it is sent with Content-Length: 0 rather than chunked.
      Request request =
          bodyOrNull == null
              ? new Request("POST", withQuery, "")
              : new Request("POST", withQuery, toJson(bodyOrNull))
                  .withHeader("Content-Type", "application/json");
      request.withHeader("Accept", "application/json");
      Response response = sendAuthenticated(request);
      String text = readBody(response);
      int code = response.getStatusCode();
      if (code < 200 || code >= 300) {
        // Retry-After is read from the response, as for a workspace call.
        throw new RequestFailed(
            responseError(response, text, "Response status: " + code),
            code,
            null,
            FilesExtResponseRecorder.retryAfterSeconds(response));
      }
      try {
        return text.isEmpty() ? MAPPER.createObjectNode() : MAPPER.readTree(text);
      } catch (JsonProcessingException e) {
        throw unexpected(text);
      }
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
    return filesApiPath(FILES_API_PATH, path);
  }

  /** The path of a file under a Files API's {@code prefix}. */
  static String filesApiPath(String prefix, String path) {
    String escaped = Encoding.encodeMultiSegmentPathParameter(path);
    // Mirrors the API client, which collapses a doubled leading slash in Files API paths.
    return prefix + (escaped.startsWith("//") ? escaped.substring(1) : escaped);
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

  /** A string or number as text, as any value that can go in a query; else null. */
  static String scalarOrNull(JsonNode node) {
    return node.isTextual() || node.isNumber() ? node.asText() : null;
  }

  static Map<String, String> query(String... namesAndValues) {
    Map<String, String> query = new LinkedHashMap<>();
    for (int i = 0; i < namesAndValues.length; i += 2) {
      query.put(namesAndValues[i], namesAndValues[i + 1]);
    }
    return query;
  }

  /**
   * FILES_API 2.0, on the workspace host or the storage proxy. On the workspace, requests go
   * through the single-attempt API client with its budget, and a single shot takes at most {@link
   * #WORKSPACE_MAX_SINGLE_SHOT_SIZE}. Elsewhere they carry the workspace's credentials through the
   * configured HTTP client, with the bounded budget, and the cloud's own single-request limit
   * applies. Multipart parts always go straight to the host.
   *
   * <p>On the storage proxy, a 412 with overwrite off is {@link AlreadyExists} on the single shot,
   * initiate and complete: each of them would create the file.
   */
  static class FilesApiClient implements TransferClient {
    final Transfer transfer;
    final FilesExtEndpoint endpoint;
    final boolean onWorkspace;

    FilesApiClient(Transfer transfer, FilesExtEndpoint endpoint) {
      this.transfer = transfer;
      this.endpoint = endpoint;
      this.onWorkspace = origin(endpoint.baseUrl()).equals(origin(transfer.host));
    }

    @Override
    public String name() {
      return endpoint.kind() + " at " + endpoint.baseUrl();
    }

    @Override
    public FilesExtEndpoint endpoint() {
      return endpoint;
    }

    @Override
    public boolean supportsMultipart() {
      return endpoint.multipartUploadSupported();
    }

    @Override
    public boolean supportsSingleShot() {
      return true;
    }

    @Override
    public Long maxSingleShotSizeOrNull() {
      // The storage proxy forwards the body to the cloud, whose own single-request limit applies.
      return onWorkspace ? Long.valueOf(WORKSPACE_MAX_SINGLE_SHOT_SIZE) : null;
    }

    @Override
    public Long maxPartSizeOrNull() {
      return null;
    }

    /** The path of a file in this endpoint's Files API. */
    String filesPath(String path) {
      return filesApiPath(path);
    }

    String fileUrl(String path) {
      return endpoint.baseUrl() + filesPath(path);
    }

    Budget budget() {
      return onWorkspace ? transfer.apiClientBudget() : transfer.cloudBudget();
    }

    <T> Result<T> control(Send<T> send, TransferStatus status) {
      return FilesExtRetry.retry(
          send, FilesExtRetry::commonDecision, budget(), status, transfer.timer);
    }

    /** A 412 with overwrite off: the file exists, on every endpoint. */
    static AlreadyExists alreadyExists() {
      return new AlreadyExists("The file being created already exists.", null);
    }

    @Override
    public Failure putFile(
        String path, Boolean overwriteOrNull, FilesExtUploadData data, TransferStatus status) {
      LOG.debug("Using single-shot upload for input stream");
      Result<Void> result =
          transfer.workspaceCall(
              () -> send(path, overwriteOrNull, data), budget(), status, data::canSendAgain);
      return result.failed() ? result.failure : null;
    }

    private Void send(String path, Boolean overwriteOrNull, FilesExtUploadData data)
        throws IOException, RequestFailed {
      Long size = data.sizeOrNull();
      String url =
          withQuery(
              onWorkspace ? filesPath(path) : fileUrl(path),
              overwriteOrNull == null
                  ? Collections.<String, String>emptyMap()
                  : query("overwrite", overwriteOrNull.toString()));
      // An empty body as a string, as an empty stream would go chunked, without the length these
      // hosts require.
      Request request =
          Objects.equals(size, 0L)
              ? new Request("PUT", url, "")
              : new Request("PUT", url, data.whole());
      if (size != null && size > 0) {
        request.withHeader("Content-Length", size.toString());
      }
      request.withHeader("Content-Type", "application/octet-stream");
      if (onWorkspace) {
        transfer.execute(request, Void.class);
        return null;
      }
      Response response = transfer.sendAuthenticated(request);
      String body = readBody(response);
      int code = response.getStatusCode();
      if (code == 412 && Boolean.FALSE.equals(overwriteOrNull)) {
        throw alreadyExists();
      }
      if (code < 200 || code >= 300) {
        throw new RequestFailed(
            responseError(
                response, body, "Unsuccessful single-shot upload. Response status: " + code),
            code,
            null);
      }
      return null;
    }

    /**
     * POSTs a control call to this endpoint's Files API: through the API client on the workspace.
     */
    JsonNode postJson(String path, Map<String, String> query, Object bodyOrNull, Boolean overwrite)
        throws IOException, RequestFailed {
      if (onWorkspace) {
        return transfer.postJson(filesPath(path), query, bodyOrNull);
      }
      try {
        return transfer.postJsonTo(fileUrl(path), query, bodyOrNull);
      } catch (RequestFailed e) {
        if (Integer.valueOf(412).equals(e.statusCode) && Boolean.FALSE.equals(overwrite)) {
          throw new RequestFailed(alreadyExists(), 412, null);
        }
        throw e;
      }
    }

    @Override
    public Result<MultipartSession> initiateUpload(
        String path, Boolean overwriteOrNull, TransferStatus status, int batchSize) {
      Map<String, String> query = query("action", "initiate-upload");
      if (overwriteOrNull != null) {
        query.put("overwrite", overwriteOrNull.toString());
      }
      Result<JsonNode> response =
          control(() -> postJson(path, query, null, overwriteOrNull), status);
      if (response.failed()) {
        return Result.failed(response.failure);
      }
      String token = sessionToken(response.value);
      if (token == null || token.isEmpty()) {
        return Result.failed(new Failure(unexpected(response.value), Decision.WALK));
      }
      return Result.of(new FilesApiSession(this, path, token, overwriteOrNull));
    }

    /** The session the initiate answer names, or null without one. */
    String sessionToken(JsonNode response) {
      return scalarOrNull(response.path("multipart_upload").path("session_token"));
    }

    Map<String, String> partQuery(String token, int number) {
      return query(
          "session_token",
          token,
          "upload_type",
          "multipart",
          "part_number",
          String.valueOf(number));
    }

    Map<String, String> completeQuery(String token) {
      return query("action", "complete-upload", "upload_type", "multipart", "session_token", token);
    }

    Map<String, String> abortQuery(String token) {
      return query("action", "abort-upload", "upload_type", "multipart", "session_token", token);
    }

    @Override
    public Result<ResilientDownload> getFileRange(
        String path, ByteRange range, String ifUnmodifiedSinceOrNull, TransferStatus status) {
      return ResilientDownload.open(
          (requested, guard, expectedLength, attemptStatus) ->
              control(() -> getOnce(path, requested, guard, expectedLength), attemptStatus),
          transfer.resumeBudget(),
          status,
          range,
          ifUnmodifiedSinceOrNull);
    }

    private RangeResponse getOnce(
        String path, ByteRange requested, String guard, Long expectedLength)
        throws IOException, RequestFailed {
      Request request =
          new Request("GET", onWorkspace ? filesPath(path) : fileUrl(path)).withRawResponseBody();
      rangeHeaders(requested, guard).forEach(request::withHeader);
      if (!onWorkspace) {
        // Only the range headers: the proxy needs nothing else to serve a range.
        return remoteGet(request, requested, expectedLength);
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

    private RangeResponse remoteGet(Request request, ByteRange requested, Long expectedLength)
        throws IOException, RequestFailed {
      Response response = transfer.sendAuthenticated(request);
      int code = response.getStatusCode();
      if (code != 200 && code != 201 && code != 206) {
        String body = readBody(response);
        String message = "Unsuccessful download. Response status: " + code + ", body: " + body;
        throw new RequestFailed(responseError(response, body, message), code, null);
      }
      InputStream body =
          response.getBody() == null ? new ByteArrayInputStream(new byte[0]) : response.getBody();
      Long contentLength;
      try {
        contentLength = optionalLong(response.getFirstHeader("Content-Length"));
      } catch (NumberFormatException e) {
        body.close();
        throw e;
      }
      RangeResponse range =
          new RangeResponse(
              contentLength,
              response.getFirstHeader("Content-Type"),
              response.getFirstHeader("Last-Modified"),
              body);
      return checkRange(requested, code, range, expectedLength, "the Files API");
    }
  }

  /**
   * FILES_API 3.0: the 2.0 protocol under {@code /api/3.0/fs/files}, with {@code upload_id} in
   * place of {@code session_token}, and parts of at most {@link #FILES_API_V3_MAX_PART_SIZE}. The
   * discovered list gives it only over https.
   *
   * <p>Off the workspace, a 412 with overwrite off is {@link AlreadyExists} on the single shot,
   * initiate and complete, as for the storage proxy.
   */
  static final class FilesApiV3Client extends FilesApiClient {
    FilesApiV3Client(Transfer transfer, FilesExtEndpoint endpoint) {
      super(transfer, endpoint);
    }

    @Override
    public Long maxPartSizeOrNull() {
      return FILES_API_V3_MAX_PART_SIZE;
    }

    @Override
    String filesPath(String path) {
      return filesApiPath(FILES_API_V3_PATH, path);
    }

    @Override
    String sessionToken(JsonNode response) {
      return scalarOrNull(response.path("upload_id"));
    }

    @Override
    Map<String, String> partQuery(String token, int number) {
      return query("upload_id", token, "part_number", String.valueOf(number));
    }

    @Override
    Map<String, String> completeQuery(String token) {
      return query("action", "complete-upload", "upload_id", token);
    }

    @Override
    Map<String, String> abortQuery(String token) {
      return query("action", "abort-upload", "upload_id", token);
    }
  }

  /**
   * A multipart upload whose parts go straight to the Files API host, so there is no URL to presign
   * or expire.
   */
  static final class FilesApiSession implements MultipartSession {
    private final FilesApiClient client;
    private final String path;
    private final String token;
    private final Boolean overwriteOrNull;

    FilesApiSession(FilesApiClient client, String path, String token, Boolean overwriteOrNull) {
      this.client = client;
      this.path = path;
      this.token = token;
      this.overwriteOrNull = overwriteOrNull;
    }

    private String putOnce(int number, byte[] data) throws IOException, RequestFailed {
      Request request =
          new Request(
                  "PUT",
                  withQuery(client.fileUrl(path), client.partQuery(token, number)),
                  new ByteArrayInputStream(data))
              .withHeader("Content-Type", "application/octet-stream")
              .withHeader("Content-Length", String.valueOf(data.length));
      Response response = client.transfer.sendAuthenticated(request);
      int code = response.getStatusCode();
      String body = readBody(response);
      if (code == 200 || code == 201) {
        String etag = response.getFirstHeader("ETag");
        return etag == null ? "" : etag;
      }
      throw new RequestFailed(
          responseError(
              response,
              body,
              "Unsuccessful chunk upload. Response status: " + code + ", body: " + body),
          code,
          null);
    }

    @Override
    public Result<String> putPart(int number, byte[] data, TransferStatus status) {
      LOG.debug("Uploading part {}", number);
      return FilesExtRetry.retry(
          () -> putOnce(number, data),
          FilesExtRetry::commonDecision,
          client.transfer.cloudBudget(),
          status,
          client.transfer.timer);
    }

    @Override
    public Failure complete(Map<Integer, String> etags, TransferStatus status) {
      Result<JsonNode> result =
          client.control(
              () ->
                  client.postJson(
                      path, client.completeQuery(token), partsBody(etags), overwriteOrNull),
              status);
      return result.failed() ? result.failure : null;
    }

    @Override
    public void abort() {
      try {
        Request request =
            new Request("POST", withQuery(client.fileUrl(path), client.abortQuery(token)), "");
        Response response = client.transfer.sendAuthenticated(request);
        String body = readBody(response);
        if (response.getStatusCode() < 200 || response.getStatusCode() >= 300) {
          throw new IllegalStateException(
              "Response status: " + response.getStatusCode() + ", body: " + body);
        }
      } catch (Exception e) {
        LOG.warn("Failed to abort upload: {}", e.toString());
      }
    }
  }

  /** The body of a complete-upload call: the parts in order. */
  static Map<String, Object> partsBody(Map<Integer, String> etags) {
    List<Map<String, Object>> parts = new ArrayList<>();
    new TreeMap<>(etags)
        .forEach(
            (number, etag) -> {
              Map<String, Object> part = new LinkedHashMap<>();
              part.put("part_number", number);
              part.put("etag", etag);
              parts.add(part);
            });
    return Collections.singletonMap("parts", parts);
  }
}

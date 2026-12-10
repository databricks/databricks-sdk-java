package com.databricks.sdk.mixin;

import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.mixin.FilesExtDownload.ByteRange;
import com.databricks.sdk.mixin.FilesExtDownload.RangeResponse;
import com.databricks.sdk.mixin.FilesExtDownload.ResilientDownload;
import com.databricks.sdk.mixin.FilesExtRetry.Budget;
import com.databricks.sdk.mixin.FilesExtRetry.Cancelled;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.RequestFailed;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.Send;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import com.databricks.sdk.mixin.FilesExtRetry.UrlExpired;
import com.databricks.sdk.mixin.FilesExtUploadWalk.MultipartSession;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/**
 * The presigned (IO_OFFLOAD) endpoint client: the session and the part URLs come from the Files API
 * 2.0 on the workspace host, and the parts go to cloud storage URLs the workspace presigns, through
 * the configured HTTP client without credentials and with a Content-Length, as cloud storage
 * requires. No single shot.
 */
final class FilesExtPresigned {
  private FilesExtPresigned() {}

  private static final Logger LOG = LoggerFactory.getLogger(FilesExtPresigned.class);

  static final String UPLOAD_PART_URLS_PATH = "/api/2.0/fs/create-upload-part-urls";

  static final String DOWNLOAD_URL_PATH = "/api/2.0/fs/create-download-url";

  /** A URL's query, to cut: a signed URL carries its signature there. */
  private static final Pattern URL_QUERY = Pattern.compile("(\\S)\\?\\S+");

  /** Whether a response is one of the cloud storage providers' "URL expired" errors. */
  static boolean isUrlExpired(int status, String body) {
    if (status != 400 && status != 403) {
      return false;
    }
    try {
      Element root = errorRoot(body);
      if (root == null) {
        return false;
      }
      String code = child(root, "Code");
      if ("ExpiredToken".equals(code)) {
        // GCP, and AWS when the URL was signed with temporary credentials that have since expired.
        return true;
      }
      if ("AuthenticationFailed".equals(code)) {
        // Azure
        String details = child(root, "AuthenticationErrorDetail");
        return details != null
            && details.contains("Signature not valid in the specified time frame");
      }
      // AWS
      return "AccessDenied".equals(code) && "Request has expired".equals(child(root, "Message"));
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * A cloud storage error for an error message: the status, and the provider's error code and
   * message when the body is its XML error. The rest of the body is left out, since it can echo the
   * request, the URL's signature included, and a URL's query is cut from the message for the same
   * reason.
   */
  static String cloudError(int status, String body) {
    StringBuilder error = new StringBuilder("Response status: ").append(status);
    try {
      Element root = errorRoot(body);
      String code = root == null ? null : child(root, "Code");
      String message = root == null ? null : child(root, "Message");
      if (code != null) {
        error.append(", code: ").append(code.trim());
      }
      if (message != null) {
        error.append(", message: ").append(URL_QUERY.matcher(message.trim()).replaceAll("$1"));
      }
    } catch (Exception e) {
      // Not the provider's XML error: the status alone.
    }
    return error.toString();
  }

  /** The root of a cloud storage XML error, or null if the body is XML but not an error. */
  private static Element errorRoot(String body) throws Exception {
    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
    factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
    Document doc =
        factory
            .newDocumentBuilder()
            .parse(new ByteArrayInputStream(body.getBytes(StandardCharsets.UTF_8)));
    Element root = doc.getDocumentElement();
    return root.getTagName().equals("Error") ? root : null;
  }

  /** The text of the first direct child named {@code name}: nested elements are not searched. */
  private static String child(Element parent, String name) {
    NodeList nodes = parent.getChildNodes();
    for (int i = 0; i < nodes.getLength(); i++) {
      if (nodes.item(i) instanceof Element && ((Element) nodes.item(i)).getTagName().equals(name)) {
        return nodes.item(i).getTextContent();
      }
    }
    return null;
  }

  /** A presigned URL and the headers it must be sent with. */
  static final class PresignedUrl {
    final String url;
    final Map<String, String> headers;
    final int partNumber;

    PresignedUrl(String url, Map<String, String> headers, int partNumber) {
      this.url = url;
      this.headers = headers;
      this.partNumber = partNumber;
    }
  }

  /**
   * IO_OFFLOAD: parts go to presigned URLs on cloud storage, without credentials; the session and
   * the URLs come from the Files API 2.0 on the workspace host. No single shot.
   */
  static final class PresignedClient implements FilesExtEndpointClients.TransferClient {
    private final FilesExtEndpointClients.Transfer transfer;
    private final FilesExtEndpoint endpoint;

    /**
     * The download URL of each path, shared by every range of its download. Kept with its failure
     * and its first range's status, so a client serves one transfer: clients are built per
     * transfer.
     */
    private final Map<String, DownloadUrls> downloadUrls = new HashMap<>();

    /** Whether the URLs are created on the workspace host; elsewhere, on the endpoint's own. */
    private final boolean onWorkspace;

    PresignedClient(FilesExtEndpointClients.Transfer transfer, FilesExtEndpoint endpoint) {
      this.transfer = transfer;
      this.endpoint = endpoint;
      this.onWorkspace =
          FilesExtEndpointClients.origin(endpoint.baseUrl())
              .equals(FilesExtEndpointClients.origin(transfer.host));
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
      return false;
    }

    @Override
    public Long maxSingleShotSizeOrNull() {
      return null;
    }

    @Override
    public Long maxPartSizeOrNull() {
      return null;
    }

    /**
     * A call that coordinates the presigned URLs: on the workspace, with the API client's budget;
     * elsewhere with the bounded one.
     */
    <T> Result<T> control(Send<T> send, TransferStatus status) {
      return transfer.workspaceCall(
          send, onWorkspace ? transfer.apiClientBudget() : transfer.cloudBudget(), status);
    }

    /**
     * POSTs a control call to the endpoint's host: through the API client on the workspace, with
     * the workspace's credentials elsewhere.
     */
    JsonNode post(String apiPath, Map<String, String> query, Object bodyOrNull)
        throws IOException, RequestFailed {
      return onWorkspace
          ? transfer.postJson(apiPath, query, bodyOrNull)
          : transfer.postJsonTo(endpoint.baseUrl() + apiPath, query, bodyOrNull);
    }

    @Override
    public Failure putFile(
        String path, Boolean overwriteOrNull, FilesExtUploadData data, TransferStatus status) {
      throw new UnsupportedOperationException("The offload path has no single-shot upload");
    }

    @Override
    public Result<MultipartSession> initiateUpload(
        String path, Boolean overwriteOrNull, TransferStatus status, int batchSize) {
      Map<String, String> query = FilesExtEndpointClients.query("action", "initiate-upload");
      if (overwriteOrNull != null) {
        query.put("overwrite", overwriteOrNull.toString());
      }
      Result<JsonNode> response =
          control(() -> post(FilesExtEndpointClients.filesApiPath(path), query, null), status);
      if (response.failed()) {
        return Result.failed(response.failure);
      }
      String token = response.value.path("multipart_upload").path("session_token").asText("");
      if (token.isEmpty()) {
        return Result.failed(
            new Failure(FilesExtEndpointClients.unexpected(response.value), Decision.WALK));
      }
      return Result.of(new PresignedSession(this, path, token, batchSize));
    }

    private DownloadUrls downloadUrlsFor(String path, TransferStatus status) {
      synchronized (downloadUrls) {
        // The URL is created with the status of the first range that asks.
        return downloadUrls.computeIfAbsent(
            path,
            p ->
                new DownloadUrls(
                    () ->
                        control(
                            () ->
                                parseDownloadUrl(
                                    post(
                                        DOWNLOAD_URL_PATH,
                                        FilesExtEndpointClients.query(
                                            "path", p, "expire_time", transfer.urlExpireTime()),
                                        null)),
                            status)));
      }
    }

    private static PresignedUrl parseDownloadUrl(JsonNode response) {
      if (!response.path("url").isTextual()) {
        throw new IllegalArgumentException("Missing 'url' in response data");
      }
      Map<String, String> headers = new LinkedHashMap<>();
      for (JsonNode h : response.path("headers")) {
        headers.put(h.path("name").asText(), h.path("value").asText());
      }
      return new PresignedUrl(response.get("url").asText(), headers, 0);
    }

    @Override
    public Result<ResilientDownload> getFileRange(
        String path, ByteRange range, String ifUnmodifiedSinceOrNull, TransferStatus status) {
      DownloadUrls urls = downloadUrlsFor(path, status);
      Budget budget = transfer.cloudBudget();
      return ResilientDownload.open(
          (requested, guard, expectedLength, attemptStatus) -> {
            for (int refreshes = 0; ; refreshes++) {
              Result<RangeResponse> result =
                  FilesExtRetry.retry(
                      () -> getOnce(urls, requested, guard, expectedLength, attemptStatus),
                      PresignedSession::decide,
                      budget,
                      attemptStatus,
                      transfer.timer);
              if (!(result.failed() && result.failure.error instanceof UrlExpired)) {
                return result;
              }
              if (refreshes >= transfer.urlRefreshes) {
                return Result.failed(
                    new Failure(
                        new IllegalArgumentException(
                            "Exceeded maximum retries for downloading with presigned URL: URL"
                                + " expired too many times"),
                        Decision.WALK));
              }
            }
          },
          transfer.resumeBudget(),
          status,
          range,
          ifUnmodifiedSinceOrNull);
    }

    private RangeResponse getOnce(
        DownloadUrls urls,
        ByteRange requested,
        String guard,
        Long expectedLength,
        TransferStatus status)
        throws Exception {
      DownloadUrls.Versioned url = urls.urlFor(status);
      Map<String, String> added = FilesExtEndpointClients.rangeHeaders(requested, guard);
      // Header names match whatever their case, as the HTTP client sends them.
      Set<String> urlHeaderNames = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
      urlHeaderNames.addAll(url.url.headers.keySet());
      Set<String> overlap = new TreeSet<>();
      for (String name : added.keySet()) {
        if (urlHeaderNames.contains(name)) {
          overlap.add(name);
        }
      }
      if (!overlap.isEmpty()) {
        throw new IllegalArgumentException(
            "Provided headers overlap with required headers from the CSP API bundle: " + overlap);
      }
      // Through the configured HTTP client, without workspace credentials.
      Request request =
          new Request("GET", url.url.url)
              .withHeaders(added)
              .withHeaders(url.url.headers)
              .withRawResponseBody();
      Response response = transfer.cloud.execute(request);
      int code = response.getStatusCode();
      if (code == 200 || code == 201 || code == 206) {
        InputStream body =
            response.getBody() == null ? new ByteArrayInputStream(new byte[0]) : response.getBody();
        Long contentLength;
        try {
          contentLength =
              FilesExtEndpointClients.optionalLong(response.getFirstHeader("Content-Length"));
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
        return FilesExtEndpointClients.checkRange(
            requested, code, range, expectedLength, "presigned URL");
      }
      String body = FilesExtEndpointClients.readBody(response);
      if (isUrlExpired(code, body)) {
        LOG.info("Presigned URL expired, fetching a new one.");
        urls.invalidate(url.version);
        throw new UrlExpired("The presigned download URL expired");
      }
      String message = "Unsuccessful download. " + cloudError(code, body);
      // The body is not passed on: a JSON error from the cloud or a proxy may echo the signed URL.
      throw new RequestFailed(
          FilesExtEndpointClients.responseError(response, "", message), code, null);
    }
  }

  /**
   * The presigned URL every range of one download shares: created on first use by one range while
   * the others wait for it, and replaced once it expires. A failure to create it is kept, so that
   * every range sees the same failure and none can commit an endpoint that is failing.
   */
  static final class DownloadUrls {
    /** How often a range waiting for the URL checks whether the transfer was cancelled. */
    private static final long CANCEL_CHECK_MILLIS = 100;

    /** A URL and the version that may invalidate it. */
    static final class Versioned {
      final PresignedUrl url;
      final int version;

      Versioned(PresignedUrl url, int version) {
        this.url = url;
        this.version = version;
      }
    }

    interface Mint {
      Result<PresignedUrl> mint();
    }

    private final Mint mint;
    private PresignedUrl current;
    private int version;
    private Failure failure;
    private boolean minting;

    DownloadUrls(Mint mint) {
      this.mint = mint;
    }

    /**
     * The current URL, created if there is none, or the creation's failure as RequestFailed. It is
     * created outside the lock, as it is a request to the workspace, and a range waiting for it
     * stops once the transfer is cancelled.
     */
    Versioned urlFor(TransferStatus status) throws RequestFailed, InterruptedException {
      synchronized (this) {
        while (true) {
          if (failure != null || current != null) {
            return currentOrThrow();
          }
          if (status.cancelled()) {
            throw new Cancelled();
          }
          if (!minting) {
            minting = true;
            break;
          }
          wait(CANCEL_CHECK_MILLIS);
        }
      }
      Result<PresignedUrl> minted;
      try {
        minted = mint.mint();
      } catch (RuntimeException | Error e) {
        synchronized (this) {
          minting = false;
          notifyAll();
        }
        throw e;
      }
      synchronized (this) {
        minting = false;
        notifyAll();
        if (minted.failed()) {
          failure = minted.failure;
        } else {
          current = minted.value;
        }
        return currentOrThrow();
      }
    }

    private Versioned currentOrThrow() throws RequestFailed {
      if (failure != null) {
        throw new RequestFailed(failure);
      }
      return new Versioned(current, version);
    }

    /**
     * Drops the URL if it is still the one of {@code expired}, so that the next use replaces it.
     */
    synchronized void invalidate(int expired) {
      if (expired == version) {
        current = null;
        version++;
      }
    }
  }

  /** A multipart upload whose parts go to presigned URLs, requested a batch at a time. */
  static final class PresignedSession implements MultipartSession {
    private final PresignedClient client;
    private final FilesExtEndpointClients.Transfer transfer;
    private final String path;
    private final String token;
    private final int batchSize;
    private final Map<Integer, PresignedUrl> urls = new HashMap<>();
    private Failure failureOrNull;

    PresignedSession(PresignedClient client, String path, String token, int batchSize) {
      this.client = client;
      this.transfer = client.transfer;
      this.path = path;
      this.token = token;
      this.batchSize = batchSize;
    }

    /** The part's presigned URL, asking for a batch if it has none, or the session's failure. */
    private Result<PresignedUrl> partUrl(int number, TransferStatus status) {
      synchronized (urls) {
        if (failureOrNull != null) {
          return Result.failed(failureOrNull);
        }
        PresignedUrl url = urls.get(number);
        if (url != null) {
          return Result.of(url);
        }
      }
      Map<String, Object> body = new LinkedHashMap<>();
      body.put("path", path);
      body.put("session_token", token);
      body.put("start_part_number", number);
      body.put("count", batchSize);
      body.put("expire_time", transfer.urlExpireTime());
      Result<List<PresignedUrl>> result =
          client.control(
              () ->
                  parseUrls(
                      client.post(UPLOAD_PART_URLS_PATH, FilesExtEndpointClients.query(), body)),
              status);
      synchronized (urls) {
        if (result.failed()) {
          failureOrNull = result.failure;
          return Result.failed(failureOrNull);
        }
        for (PresignedUrl url : result.value) {
          urls.put(url.partNumber, url);
        }
        PresignedUrl url = urls.get(number);
        if (url == null) {
          failureOrNull =
              new Failure(
                  FilesExtEndpointClients.unexpected("no URL for part " + number), Decision.WALK);
          return Result.failed(failureOrNull);
        }
        return Result.of(url);
      }
    }

    /**
     * The part URLs of a create-upload-part-urls answer. A malformed answer fails by naming what is
     * wrong, not with the answer itself, which holds other parts' signed URLs.
     */
    static List<PresignedUrl> parseUrls(JsonNode response) {
      JsonNode list = response.path("upload_part_urls");
      if (!list.isArray() || list.size() == 0) {
        throw FilesExtEndpointClients.unexpected(
            "upload_part_urls is missing, empty or not a list");
      }
      List<PresignedUrl> urls = new ArrayList<>();
      for (int i = 0; i < list.size(); i++) {
        JsonNode part = list.get(i);
        if (!part.path("url").isTextual()) {
          throw FilesExtEndpointClients.unexpected("upload_part_urls[" + i + "] has no url");
        }
        if (!part.path("part_number").canConvertToInt()) {
          throw FilesExtEndpointClients.unexpected(
              "upload_part_urls[" + i + "] has no integer part_number");
        }
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("Content-Type", "application/octet-stream");
        for (JsonNode h : part.path("headers")) {
          headers.put(h.path("name").asText(), h.path("value").asText());
        }
        urls.add(
            new PresignedUrl(part.get("url").asText(), headers, part.get("part_number").asInt()));
      }
      return urls;
    }

    private String putOnce(int number, byte[] data, TransferStatus status) throws Exception {
      Result<PresignedUrl> url = partUrl(number, status);
      if (url.failed()) {
        throw new RequestFailed(url.failure);
      }
      PresignedUrl presigned = url.value;
      LOG.debug("Uploading part {}", number);
      Request request =
          new Request("PUT", presigned.url, new ByteArrayInputStream(data))
              .withHeaders(presigned.headers)
              .withHeader("Content-Length", String.valueOf(data.length));
      Response response = transfer.cloud.execute(request);
      int code = response.getStatusCode();
      // Read and closed either way, so a streaming HTTP client's connection is released.
      String body = FilesExtEndpointClients.readBody(response);
      if (code == 200 || code == 201) {
        String etag = response.getFirstHeader("ETag");
        return etag == null ? "" : etag;
      }
      if (isUrlExpired(code, body)) {
        LOG.debug("Upload URL expired, retrying...");
        synchronized (urls) {
          urls.remove(number);
        }
        throw new UrlExpired("The presigned upload URL expired");
      }
      // The body is not passed on: a JSON error from the cloud or a proxy may echo the signed URL.
      throw new RequestFailed(
          FilesExtEndpointClients.responseError(
              response, "", "Unsuccessful chunk upload. " + cloudError(code, body)),
          code,
          null);
    }

    static Decision decide(Exception failure) {
      if (failure instanceof UrlExpired) {
        // Not retried here: the caller replaces the URL, up to its own limit.
        return Decision.WALK;
      }
      return FilesExtRetry.commonDecision(failure);
    }

    @Override
    public Result<String> putPart(int number, byte[] data, TransferStatus status) {
      for (int refreshes = 0; ; refreshes++) {
        Result<String> result =
            FilesExtRetry.retry(
                () -> putOnce(number, data, status),
                PresignedSession::decide,
                transfer.cloudBudget(),
                status,
                transfer.timer);
        if (!(result.failed() && result.failure.error instanceof UrlExpired)
            || status.cancelled()) {
          return result;
        }
        if (refreshes >= transfer.urlRefreshes) {
          // Don't confuse the user with an unrelated "Permission denied" error.
          return Result.failed(
              new Failure(
                  new IllegalArgumentException(
                      "Unsuccessful chunk upload: upload URL expired after "
                          + refreshes
                          + " retries"),
                  Decision.WALK));
        }
      }
    }

    @Override
    public Failure complete(Map<Integer, String> etags, TransferStatus status) {
      Result<JsonNode> result =
          client.control(
              () ->
                  client.post(
                      FilesExtEndpointClients.filesApiPath(path),
                      FilesExtEndpointClients.query(
                          "action",
                          "complete-upload",
                          "upload_type",
                          "multipart",
                          "session_token",
                          token),
                      FilesExtEndpointClients.partsBody(etags)),
              status);
      return result.failed() ? result.failure : null;
    }

    @Override
    public void abort() {
      // An interrupted upload still aborts its session, so the request is sent with the flag clear.
      boolean interrupted = Thread.interrupted();
      try {
        client.post(
            FilesExtEndpointClients.filesApiPath(path),
            FilesExtEndpointClients.query(
                "action", "abort-upload", "upload_type", "multipart", "session_token", token),
            null);
      } catch (Exception e) {
        LOG.warn("Failed to abort upload: {}", e.toString());
      } finally {
        if (interrupted) {
          Thread.currentThread().interrupt();
        }
      }
    }
  }
}

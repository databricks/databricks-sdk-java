package com.databricks.sdk.mixin;

import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.RequestFailed;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.Send;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import com.databricks.sdk.mixin.FilesExtRetry.UrlExpired;
import com.databricks.sdk.mixin.FilesExtUploadWalk.MultipartSession;
import com.databricks.sdk.mixin.FilesExtUploadWalk.UploadClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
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

  private static Map<String, Object> partsBody(Map<Integer, String> etags) {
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
  static final class PresignedClient implements UploadClient {
    private final FilesExtEndpointClients.Transfer transfer;
    private final FilesExtEndpoint endpoint;

    PresignedClient(FilesExtEndpointClients.Transfer transfer, FilesExtEndpoint endpoint) {
      FilesExtEndpointClients.requireWorkspaceHost(endpoint, transfer);
      this.transfer = transfer;
      this.endpoint = endpoint;
    }

    @Override
    public String name() {
      return endpoint.kind() + " at " + endpoint.baseUrl();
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
     * A call that coordinates the presigned URLs: on the workspace, with the API client's budget.
     */
    <T> Result<T> control(Send<T> send, TransferStatus status) {
      return transfer.workspaceCall(send, transfer.apiClientBudget(), status);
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
          control(
              () -> transfer.postJson(FilesExtEndpointClients.filesApiPath(path), query, null),
              status);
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
                      transfer.postJson(
                          UPLOAD_PART_URLS_PATH, FilesExtEndpointClients.query(), body)),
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
        throw new RequestFailed(url.failure.error, null, url.failure.decision);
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

    private static Decision decide(Exception failure) {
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
                  transfer.postJson(
                      FilesExtEndpointClients.filesApiPath(path),
                      FilesExtEndpointClients.query(
                          "action",
                          "complete-upload",
                          "upload_type",
                          "multipart",
                          "session_token",
                          token),
                      partsBody(etags)),
              status);
      return result.failed() ? result.failure : null;
    }

    @Override
    public void abort() {
      // An interrupted upload still aborts its session, so the request is sent with the flag clear.
      boolean interrupted = Thread.interrupted();
      try {
        transfer.postJson(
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

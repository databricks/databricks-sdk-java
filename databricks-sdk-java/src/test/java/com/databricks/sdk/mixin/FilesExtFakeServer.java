package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;

import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import org.apache.http.ConnectionClosedException;

/**
 * The FilesExt tests' fake server: an in-process fake of the hosts a Files transfer talks to. They
 * are the workspace (Files API 2.0, the upload control plane and the endpoints API), the storage
 * proxy, a Files API 3.0 host, and a cloud store reached through presigned URLs. It serves the
 * operations the transfer contract records, one for one. It is the SDK's {@link HttpClient}:
 * requests never reach the network. It is safe for concurrent use.
 */
final class FilesExtFakeServer implements HttpClient {
  private static final ObjectMapper MAPPER = new ObjectMapper();

  /** The failure of a request whose operation has a connection fault. */
  static final class FakeNetworkException extends IOException {
    FakeNetworkException(String message) {
      super(message);
    }
  }

  /**
   * The failure of a read from a download whose operation has a break fault: the exception Apache
   * HttpCore throws when a Content-Length body ends early, as the classic SDK's transport reports
   * it.
   */
  static final class FakeBrokenTransferException extends ConnectionClosedException {
    FakeBrokenTransferException(String message) {
      super(message);
    }
  }

  /** How one call of an operation fails. */
  static final class Fault {
    final int status;
    final boolean connection;
    final long breakAfter;

    private Fault(int status, boolean connection, long breakAfter) {
      this.status = status;
      this.connection = connection;
      this.breakAfter = breakAfter;
    }

    /** Answers the call with this HTTP status and a Databricks error body. */
    static Fault status(int status) {
      return new Fault(status, false, -1);
    }

    /** Fails the call with a {@link FakeNetworkException} before any response. */
    static Fault connection() {
      return new Fault(0, true, -1);
    }

    /** For a download, cuts the response body after {@code n} bytes. */
    static Fault breakAfter(long n) {
      return new Fault(0, false, n);
    }

    boolean breaks() {
      return breakAfter >= 0;
    }

    @Override
    public String toString() {
      return connection
          ? "connection"
          : breaks() ? "break after " + breakAfter : "status " + status;
    }
  }

  /** The fault of the {@code call}-th call of an operation, counting from 1, or null for none. */
  @FunctionalInterface
  interface FaultFunction {
    Fault fault(int call);
  }

  static FaultFunction always(Fault fault) {
    return call -> fault;
  }

  static FaultFunction onCalls(Fault fault, Integer... calls) {
    List<Integer> listed = Arrays.asList(calls);
    return call -> listed.contains(call) ? fault : null;
  }

  /** Configures the fake. */
  static final class Config {
    /** Serves Files API 2.0, the upload control plane and the endpoints API. */
    String workspaceHost = "localhost";

    /** Serves Files API 2.0. */
    String storageProxyHost = "proxy.example.com";

    /** Serves Files API 3.0. */
    String rigHost = "rig.example.com";

    /** Serves presigned part uploads and downloads. */
    String cloudHost = "cloud.example.com";

    /** The one remote file the fake stores and serves. */
    String filePath = "/Volumes/catalog/schema/volume/file.bin";

    /** The Last-Modified header of downloads and metadata. */
    String lastModified = "Thu, 28 Nov 2024 16:39:14 GMT";

    /**
     * The list {@code GET /api/2.0/fs/endpoints} answers with. When null, the workspace does not
     * serve that API and answers 404.
     */
    List<Object> endpoints;

    /** The faults of each operation's calls, by operation name. */
    Map<String, FaultFunction> faults = new HashMap<>();

    /** The content of the file downloads read. */
    byte[] downloadContent = new byte[0];

    /** The Content-Type of downloads and metadata. */
    String downloadContentType = "application/octet-stream";
  }

  /** Operations on presigned cloud URLs. They must never carry workspace credentials. */
  private static final Set<String> PRESIGNED_OPS =
      new HashSet<>(Arrays.asList("offload.part", "offload.get"));

  /** Requests that pick the endpoint list or read file metadata rather than transfer data. */
  private static final Set<String> NOT_ENDPOINTS =
      new HashSet<>(Arrays.asList("endpoints", "scim", "probe", "workspace"));

  /** Error codes of the error bodies, by HTTP status. */
  private static final Map<Integer, String> ERROR_CODES = new HashMap<>();

  static {
    ERROR_CODES.put(400, "INVALID_PARAMETER_VALUE");
    ERROR_CODES.put(403, "PERMISSION_DENIED");
    ERROR_CODES.put(404, "NOT_FOUND");
    ERROR_CODES.put(409, "ALREADY_EXISTS");
    ERROR_CODES.put(500, "INTERNAL_ERROR");
  }

  private final Config cfg;
  private final Object lock = new Object();
  private final List<String> calls = new ArrayList<>();
  private final Map<String, Integer> counts = new HashMap<>();
  private final Map<String, Map<Integer, byte[]>> parts = new HashMap<>();
  private final Map<String, byte[]> stored = new HashMap<>();
  private final Set<String> aborted = new HashSet<>();
  private final Map<String, List<Boolean>> credentials = new HashMap<>();
  private final Map<String, List<String>> ranges = new HashMap<>();
  private final List<String> violations = new ArrayList<>();
  private final List<String> sdkRequests = new ArrayList<>();

  FilesExtFakeServer(Config cfg) {
    this.cfg = cfg;
  }

  /** A protocol check that failed: the request is answered 400 and recorded. */
  private static final class ViolationException extends Exception {
    ViolationException(String message) {
      super(message);
    }
  }

  /**
   * The SDK's own host-metadata request, which is not part of a transfer. It is answered 404, which
   * the SDK treats as no metadata, and is not a contract operation.
   */
  static final String HOST_METADATA_PATH = "/.well-known/databricks-config";

  @Override
  public Response execute(Request request) throws IOException {
    if (request.getUri().getHost().equals(cfg.workspaceHost)
        && request.getUri().getPath().equals(HOST_METADATA_PATH)) {
      drain(request);
      synchronized (lock) {
        sdkRequests.add(request.getMethod() + " " + HOST_METADATA_PATH);
      }
      return jsonResponse(request, 404, Collections.singletonMap("error_code", "NOT_FOUND"));
    }
    String op;
    try {
      op = operation(request);
    } catch (ViolationException e) {
      return violation(request, e);
    }
    int call;
    synchronized (lock) {
      calls.add(op);
      call = counts.merge(op, 1, Integer::sum);
      credentials
          .computeIfAbsent(op, k -> new ArrayList<>())
          .add(header(request, "Authorization") != null);
    }
    FaultFunction faults = cfg.faults.get(op);
    Fault fault = faults == null ? null : faults.fault(call);
    if (fault != null && fault.connection) {
      drain(request);
      throw new FakeNetworkException("fake server: simulated network failure on " + op);
    }
    if (fault != null && fault.status != 0) {
      drain(request);
      Map<String, Object> error = new LinkedHashMap<>();
      error.put("error_code", ERROR_CODES.getOrDefault(fault.status, "UNKNOWN"));
      error.put("message", "simulated " + fault.status + " on " + op);
      return jsonResponse(request, fault.status, error);
    }
    try {
      return respond(op, request, fault);
    } catch (ViolationException e) {
      return violation(request, e);
    }
  }

  /**
   * Records a protocol check that failed and answers 400, so that a client that swallows its
   * request errors cannot hide it from the test.
   */
  private Response violation(Request request, ViolationException e) throws IOException {
    drain(request);
    synchronized (lock) {
      violations.add(e.getMessage());
    }
    return jsonResponse(request, 400, Collections.singletonMap("message", e.getMessage()));
  }

  private String operation(Request request) throws ViolationException {
    URI uri = request.getUri();
    String host = uri.getHost();
    String method = request.getMethod();
    String path = uri.getPath();
    Map<String, String> query = query(uri);
    if (host.equals(cfg.workspaceHost)
        && path.equals("/api/2.0/fs/endpoints")
        && method.equals("GET")) {
      return "endpoints";
    }
    if (host.equals(cfg.workspaceHost)
        && path.equals("/api/2.0/preview/scim/v2/Me")
        && method.equals("GET")) {
      return "scim";
    }
    if (host.equals(cfg.storageProxyHost)
        && path.equals("/api/2.0/fs/files/DatabricksInternal/Probe/fullstack/wis")) {
      return "probe";
    }
    if (path.equals("/api/3.0/fs/files" + cfg.filePath)) {
      if (!host.equals(cfg.rigHost)) {
        throw new ViolationException("files API 3.0 request to " + host);
      }
      if (query.containsKey("upload_type") || query.containsKey("session_token")) {
        throw new ViolationException("2.0 parameters on " + uri);
      }
      String action = query.getOrDefault("action", "");
      if (method.equals("POST")
          && (action.equals("initiate-upload")
              || action.equals("complete-upload")
              || action.equals("abort-upload"))) {
        return "rig." + action.substring(0, action.indexOf('-'));
      }
      if (method.equals("PUT") && query.containsKey("part_number")) {
        return "rig.part";
      }
      if (method.equals("PUT")) {
        return "rig.single";
      }
      if (method.equals("GET")) {
        return "rig.get";
      }
    }
    if (path.equals("/api/2.0/fs/files" + cfg.filePath)) {
      if (!host.equals(cfg.workspaceHost) && !host.equals(cfg.storageProxyHost)) {
        throw new ViolationException("files API 2.0 request to " + host);
      }
      // The workspace's control plane is the "offload" endpoint and its single-shot Files API the
      // "floor"; the storage proxy is "dp" for both.
      boolean proxy = host.equals(cfg.storageProxyHost);
      String control = proxy ? "dp" : "offload";
      String transfer = proxy ? "dp" : "floor";
      String action = query.getOrDefault("action", "");
      if (method.equals("POST") && action.equals("initiate-upload")) {
        return control + ".initiate";
      }
      if (method.equals("POST") && action.equals("complete-upload")) {
        return control + ".complete";
      }
      if (method.equals("POST") && action.equals("abort-upload")) {
        if (!"multipart".equals(query.get("upload_type"))) {
          throw new ViolationException("abort-upload without upload_type: " + uri);
        }
        return control + ".abort";
      }
      if (method.equals("PUT") && "multipart".equals(query.get("upload_type"))) {
        if (!proxy) {
          throw new ViolationException("multipart part sent to the workspace Files API: " + uri);
        }
        return "dp.part";
      }
      if (method.equals("PUT")) {
        return transfer + ".single";
      }
      if (method.equals("GET")) {
        return transfer + ".get";
      }
      if (method.equals("HEAD") && host.equals(cfg.workspaceHost)) {
        return "workspace.head";
      }
    }
    if (host.equals(cfg.workspaceHost) && path.equals("/api/2.0/fs/create-upload-part-urls")) {
      return "offload.part-urls";
    }
    if (host.equals(cfg.workspaceHost) && path.equals("/api/2.0/fs/create-download-url")) {
      return "offload.download-url";
    }
    if (host.equals(cfg.cloudHost) && path.startsWith("/part/") && method.equals("PUT")) {
      return "offload.part";
    }
    if (host.equals(cfg.cloudHost) && path.equals("/download") && method.equals("GET")) {
      return "offload.get";
    }
    throw new ViolationException("unexpected request " + method + " " + uri);
  }

  private Response respond(String op, Request request, Fault fault)
      throws IOException, ViolationException {
    switch (op) {
      case "endpoints":
        drain(request);
        if (cfg.endpoints == null) {
          Map<String, Object> error = new LinkedHashMap<>();
          error.put("error_code", "NOT_FOUND");
          error.put("message", "no endpoints API");
          return jsonResponse(request, 404, error);
        }
        return jsonResponse(request, 200, Collections.singletonMap("endpoints", cfg.endpoints));
      case "scim":
        drain(request);
        return response(
            request,
            200,
            headers("Content-Type", "application/json", "X-Databricks-Org-Id", "12345"),
            "{}".getBytes(UTF_8));
      case "probe":
        drain(request);
        return response(request, 200, headers(), new byte[0]);
      default:
        break;
    }
    int dot = op.indexOf('.');
    String endpoint = op.substring(0, dot);
    String action = op.substring(dot + 1);
    Map<String, String> query = query(request.getUri());
    if (endpoint.equals("rig")
        && (action.equals("part") || action.equals("complete") || action.equals("abort"))
        && !"upload-rig".equals(query.get("upload_id"))) {
      throw new ViolationException(op + " without the upload_id from initiate-upload");
    }
    // The session_token from initiate-upload, on every later call that names the upload. A
    // presigned part URL carries none: the URL itself names the part.
    if (!endpoint.equals("rig")
        && (action.equals("complete")
            || action.equals("abort")
            || (action.equals("part") && !endpoint.equals("offload")))
        && !("token-" + endpoint).equals(query.get("session_token"))) {
      throw new ViolationException(
          op + " with session_token \"" + query.get("session_token") + "\"");
    }
    if (endpoint.equals("rig")
        && (action.equals("part") || action.equals("single"))
        && !sendsContentLength(request)) {
      throw new ViolationException("files API 3.0 requires a Content-Length on " + op);
    }
    if ((op.equals("offload.part") || op.equals("dp.part")) && !sendsContentLength(request)) {
      // Cloud storage rejects a chunked part PUT: S3 with 501, and Azure needs a length.
      throw new ViolationException("a multipart part PUT requires a Content-Length on " + op);
    }
    byte[] body = readBody(request);
    if (op.equals("rig.initiate")) {
      return jsonResponse(request, 200, Collections.singletonMap("upload_id", "upload-rig"));
    }
    switch (action) {
      case "initiate":
        return jsonResponse(
            request,
            200,
            Collections.singletonMap(
                "multipart_upload",
                Collections.singletonMap("session_token", "token-" + endpoint)));
      case "part-urls":
        return partUrls(request, body);
      case "part":
        return part(request, endpoint, body);
      case "complete":
        return complete(request, endpoint, body);
      case "abort":
        synchronized (lock) {
          aborted.add(endpoint);
        }
        return jsonResponse(request, 200, Collections.emptyMap());
      case "single":
        synchronized (lock) {
          stored.put(endpoint, body);
        }
        return jsonResponse(request, 200, Collections.emptyMap());
      case "download-url":
        Map<String, Object> url = new LinkedHashMap<>();
        url.put("url", "https://" + cfg.cloudHost + "/download");
        url.put("headers", Collections.emptyList());
        return jsonResponse(request, 200, url);
      case "head":
        return response(request, 200, contentHeaders(cfg.downloadContent.length), new byte[0]);
      case "get":
        return download(request, endpoint, fault);
      default:
        throw new ViolationException("no response for " + op);
    }
  }

  private Response partUrls(Request request, byte[] body) throws IOException, ViolationException {
    Map<?, ?> in = jsonObject(body, "create-upload-part-urls body");
    if (!"token-offload".equals(in.get("session_token"))) {
      throw new ViolationException(
          "create-upload-part-urls with session_token \"" + in.get("session_token") + "\"");
    }
    long start = number(in.get("start_part_number"));
    long count = number(in.get("count"));
    List<Object> urls = new ArrayList<>();
    for (long n = start; n < start + count; n++) {
      Map<String, Object> url = new LinkedHashMap<>();
      url.put("part_number", n);
      url.put("url", "https://" + cfg.cloudHost + "/part/" + n);
      url.put("headers", Collections.emptyList());
      urls.add(url);
    }
    return jsonResponse(request, 200, Collections.singletonMap("upload_part_urls", urls));
  }

  private Response part(Request request, String endpoint, byte[] body)
      throws IOException, ViolationException {
    String raw;
    if (endpoint.equals("offload")) {
      String path = request.getUri().getPath();
      raw = path.substring(path.lastIndexOf('/') + 1);
    } else {
      raw = query(request.getUri()).getOrDefault("part_number", "");
    }
    int number;
    try {
      number = Integer.parseInt(raw);
    } catch (NumberFormatException e) {
      throw new ViolationException("part number \"" + raw + "\": " + e.getMessage());
    }
    synchronized (lock) {
      parts.computeIfAbsent(endpoint, k -> new HashMap<>()).put(number, body);
    }
    return response(request, 200, headers("ETag", "etag-" + endpoint + "-" + number), new byte[0]);
  }

  private Response complete(Request request, String endpoint, byte[] body)
      throws IOException, ViolationException {
    Map<?, ?> in = jsonObject(body, "complete-upload body");
    Object listed = in.get("parts");
    List<Integer> numbers = new ArrayList<>();
    if (listed != null && !(listed instanceof List)) {
      throw new ViolationException("complete-upload parts " + listed + " is not a JSON list");
    }
    if (listed instanceof List) {
      for (Object p : (List<?>) listed) {
        if (!(p instanceof Map)) {
          throw new ViolationException("complete-upload part " + p + " is not a JSON object");
        }
        Map<?, ?> part = (Map<?, ?>) p;
        int n = (int) number(part.get("part_number"));
        String want = "etag-" + endpoint + "-" + n;
        if (!want.equals(part.get("etag"))) {
          throw new ViolationException(
              "complete-upload part "
                  + n
                  + " with etag \""
                  + part.get("etag")
                  + "\", want \""
                  + want
                  + "\"");
        }
        numbers.add(n);
      }
    }
    synchronized (lock) {
      Map<Integer, byte[]> uploaded = parts.getOrDefault(endpoint, Collections.emptyMap());
      List<Integer> sorted = new ArrayList<>(new TreeSet<>(uploaded.keySet()));
      if (!numbers.equals(sorted)) {
        throw new ViolationException(
            "complete-upload must list every uploaded part: got "
                + numbers
                + ", uploaded "
                + sorted);
      }
      ByteArrayOutputStream file = new ByteArrayOutputStream();
      for (byte[] data : new TreeMap<>(uploaded).values()) {
        file.write(data, 0, data.length);
      }
      stored.put(endpoint, file.toByteArray());
    }
    return jsonResponse(request, 200, Collections.emptyMap());
  }

  private Response download(Request request, String endpoint, Fault fault)
      throws IOException, ViolationException {
    String rangeHeader = header(request, "Range");
    synchronized (lock) {
      ranges
          .computeIfAbsent(endpoint, k -> new ArrayList<>())
          .add(rangeHeader == null ? "" : rangeHeader);
    }
    byte[] data = cfg.downloadContent;
    int status = 200;
    if (rangeHeader != null && !rangeHeader.isEmpty()) {
      int dash = rangeHeader.indexOf('-');
      if (!rangeHeader.startsWith("bytes=") || dash < 0) {
        throw new ViolationException("unsupported Range \"" + rangeHeader + "\"");
      }
      int start;
      int end = data.length - 1;
      try {
        start = Integer.parseInt(rangeHeader.substring("bytes=".length(), dash));
        String endText = rangeHeader.substring(dash + 1);
        if (!endText.isEmpty()) {
          end = Integer.parseInt(endText);
        }
      } catch (NumberFormatException e) {
        throw new ViolationException("Range \"" + rangeHeader + "\": " + e.getMessage());
      }
      // A range past the end of the file is served empty, as the contract records it.
      end = Math.min(end, data.length - 1);
      start = Math.min(start, end + 1);
      data = Arrays.copyOfRange(data, start, end + 1);
      status = 206;
    }
    InputStream body =
        fault != null && fault.breaks()
            ? new BreakingInputStream(data, fault.breakAfter)
            : new ByteArrayInputStream(data);
    return new Response(
        request,
        request.getUri().toURL(),
        status,
        "status " + status,
        contentHeaders(data.length),
        body);
  }

  private Map<String, List<String>> contentHeaders(long length) {
    return headers(
        "Content-Length",
        Long.toString(length),
        "Content-Type",
        cfg.downloadContentType,
        "Last-Modified",
        cfg.lastModified);
  }

  /** Serves the first {@code breakAt} bytes, then fails like a dropped connection. */
  private static final class BreakingInputStream extends InputStream {
    private final byte[] data;
    private final long breakAt;
    private int pos;

    BreakingInputStream(byte[] data, long breakAt) {
      this.data = data;
      this.breakAt = breakAt;
    }

    @Override
    public int read() throws IOException {
      byte[] one = new byte[1];
      int n = read(one, 0, 1);
      return n < 0 ? -1 : one[0] & 0xff;
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
      if (pos >= breakAt) {
        throw new FakeBrokenTransferException(
            "fake server: download broken after " + pos + " bytes");
      }
      long end = Math.min(Math.min(breakAt, data.length), (long) pos + len);
      if (end <= pos) {
        return len == 0 ? 0 : -1;
      }
      int n = (int) (end - pos);
      System.arraycopy(data, pos, b, off, n);
      pos += n;
      return n;
    }
  }

  /** Every operation in the order it was received. */
  List<String> calls() {
    synchronized (lock) {
      return new ArrayList<>(calls);
    }
  }

  /** How many times each operation was called, sorted by operation. */
  Map<String, Integer> counts() {
    synchronized (lock) {
      return new TreeMap<>(counts);
    }
  }

  /**
   * The endpoints in the order they were first used, ignoring the probe, metadata and endpoint-list
   * requests.
   */
  List<String> endpointsTouched() {
    List<String> seen = new ArrayList<>();
    for (String op : calls()) {
      int dot = op.indexOf('.');
      String endpoint = dot < 0 ? op : op.substring(0, dot);
      if (!NOT_ENDPOINTS.contains(endpoint) && !seen.contains(endpoint)) {
        seen.add(endpoint);
      }
    }
    return seen;
  }

  /** The endpoints that stored the file, in name order. */
  List<String> storedBy() {
    synchronized (lock) {
      return new ArrayList<>(new TreeSet<>(stored.keySet()));
    }
  }

  /** Forgets the stored file, so that the next upload is seen alone. */
  void clearStored() {
    synchronized (lock) {
      stored.clear();
      parts.clear();
    }
  }

  /**
   * The file as a caller would read it back, whichever endpoint stored it, or null if none did.
   *
   * @throws AssertionError if more than one endpoint stored it
   */
  byte[] storedFile() {
    synchronized (lock) {
      if (stored.size() > 1) {
        throw new AssertionError(
            "the file was stored by more than one endpoint: " + new TreeSet<>(stored.keySet()));
      }
      return stored.isEmpty() ? null : stored.values().iterator().next();
    }
  }

  /** Whether {@code endpoint} received an abort-upload. */
  boolean aborted(String endpoint) {
    synchronized (lock) {
      return aborted.contains(endpoint);
    }
  }

  /** The Range headers of the downloads from {@code endpoint}, empty for a whole file. */
  List<String> ranges(String endpoint) {
    synchronized (lock) {
      return new ArrayList<>(ranges.getOrDefault(endpoint, Collections.emptyList()));
    }
  }

  /** The SDK's own requests outside the contract, such as {@link #HOST_METADATA_PATH}. */
  List<String> sdkRequests() {
    synchronized (lock) {
      return new ArrayList<>(sdkRequests);
    }
  }

  /** The protocol checks that failed. */
  List<String> violations() {
    synchronized (lock) {
      return new ArrayList<>(violations);
    }
  }

  /**
   * Returns why the credential rules were broken, or null if they were not: workspace credentials
   * must never reach a presigned URL, and every request to a Databricks host must carry them.
   */
  String credentialViolation() {
    synchronized (lock) {
      Map<String, List<Boolean>> byOp = new TreeMap<>(credentials);
      // A leak to a presigned URL first, so that a missing credential elsewhere cannot hide it.
      for (Map.Entry<String, List<Boolean>> e : byOp.entrySet()) {
        if (PRESIGNED_OPS.contains(e.getKey()) && e.getValue().contains(true)) {
          return "workspace credentials were sent to a presigned URL (" + e.getKey() + ")";
        }
      }
      for (Map.Entry<String, List<Boolean>> e : byOp.entrySet()) {
        if (!PRESIGNED_OPS.contains(e.getKey()) && e.getValue().contains(false)) {
          return "workspace credentials were missing on " + e.getKey();
        }
      }
      return null;
    }
  }

  /** A URI's query params, decoded, the first value of each. */
  static Map<String, String> query(URI uri) {
    Map<String, String> query = new LinkedHashMap<>();
    String raw = uri.getRawQuery();
    if (raw == null || raw.isEmpty()) {
      return query;
    }
    for (String pair : raw.split("&")) {
      int eq = pair.indexOf('=');
      String key = eq < 0 ? pair : pair.substring(0, eq);
      String value = eq < 0 ? "" : pair.substring(eq + 1);
      query.putIfAbsent(decode(key), decode(value));
    }
    return query;
  }

  private static String decode(String s) {
    try {
      return URLDecoder.decode(s, "UTF-8");
    } catch (UnsupportedEncodingException e) {
      throw new AssertionError(e);
    }
  }

  private static Map<?, ?> jsonObject(byte[] body, String what)
      throws IOException, ViolationException {
    Object parsed;
    try {
      parsed = MAPPER.readValue(body, Object.class);
    } catch (IOException e) {
      throw new ViolationException(what + ": " + e.getMessage());
    }
    if (!(parsed instanceof Map)) {
      throw new ViolationException(what + " is not a JSON object");
    }
    return (Map<?, ?>) parsed;
  }

  private static long number(Object value) throws ViolationException {
    if (!(value instanceof Number)) {
      throw new ViolationException("expected a number, got " + value);
    }
    return ((Number) value).longValue();
  }

  /** The value of a request header, whatever its case, or null. */
  private static String header(Request request, String name) {
    for (Map.Entry<String, String> e : request.getHeaders().entrySet()) {
      if (e.getKey().equalsIgnoreCase(name)) {
        return e.getValue();
      }
    }
    return null;
  }

  private static byte[] readBody(Request request) throws IOException {
    InputStream stream = request.getBodyStream();
    if (stream == null) {
      String text = request.getBodyString();
      return text == null ? new byte[0] : text.getBytes(UTF_8);
    }
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    try (InputStream in = stream) {
      byte[] buf = new byte[8192];
      for (int n; (n = in.read(buf)) >= 0; ) {
        out.write(buf, 0, n);
      }
    }
    return out.toByteArray();
  }

  /** Consumes the request body, as a server that rejects a request still receives what was sent. */
  static void drain(Request request) throws IOException {
    readBody(request);
  }

  /**
   * Whether the HTTP client would send a Content-Length header: it does for a body of known length,
   * which a stream body has only if the request sets the header.
   */
  private static boolean sendsContentLength(Request request) {
    return request.getBodyStream() == null || header(request, "Content-Length") != null;
  }

  private static Map<String, List<String>> headers(String... namesAndValues) {
    Map<String, List<String>> headers = new LinkedHashMap<>();
    for (int i = 0; i < namesAndValues.length; i += 2) {
      headers.put(namesAndValues[i], Collections.singletonList(namesAndValues[i + 1]));
    }
    return headers;
  }

  private static Response jsonResponse(Request request, int status, Object value)
      throws IOException {
    return response(
        request,
        status,
        headers("Content-Type", "application/json"),
        MAPPER.writeValueAsBytes(value));
  }

  private static Response response(
      Request request, int status, Map<String, List<String>> headers, byte[] body)
      throws IOException {
    byte[] sent = request.getMethod().equals("HEAD") ? new byte[0] : body;
    return new Response(
        request,
        request.getUri().toURL(),
        status,
        "status " + status,
        headers,
        new ByteArrayInputStream(sent));
  }
}

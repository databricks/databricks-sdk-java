package com.databricks.sdk.mixin;

import static com.databricks.sdk.mixin.FilesExtClientHarness.PATH;
import static com.databricks.sdk.mixin.FilesExtClientHarness.response;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.mixin.FilesExtDownload.ByteRange;
import com.databricks.sdk.mixin.FilesExtDownload.DownloadClient;
import com.databricks.sdk.mixin.FilesExtDownload.ResilientDownload;
import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.databricks.sdk.mixin.FilesExtEndpointClients.FilesApiClient;
import com.databricks.sdk.mixin.FilesExtEndpointClients.FilesApiV3Client;
import com.databricks.sdk.mixin.FilesExtFakeServer.Fault;
import com.databricks.sdk.mixin.FilesExtPresigned.DownloadUrls;
import com.databricks.sdk.mixin.FilesExtPresigned.PresignedUrl;
import com.databricks.sdk.mixin.FilesExtRetry.Cancelled;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Downloads through the workspace Files API and presigned clients, against the {@link
 * FilesExtFakeServer}.
 */
public class FilesExtDownloadClientsTest {
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);

  private static final String EXPIRED_AWS =
      "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Error><Code>AccessDenied</Code>"
          + "<Message>Request has expired</Message></Error>";

  /** A harness whose fake serves {@code content} and records every request. */
  private static FilesExtClientHarness harness(byte[] content, List<Request> requests) {
    return harness(content, requests, fake -> fake);
  }

  private static FilesExtClientHarness harness(
      byte[] content, List<Request> requests, Function<HttpClient, HttpClient> wrap) {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake -> {
              HttpClient inner = wrap.apply(fake);
              return request -> {
                synchronized (requests) {
                  requests.add(request);
                }
                return inner.execute(request);
              };
            },
            "1234");
    h.cfg.downloadContent = content;
    return h;
  }

  /** The bytes of the whole range, or the failure that ended it. */
  private static Object read(Result<ResilientDownload> opened) {
    if (opened.failed()) {
      return opened.failure;
    }
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buffer = new byte[3];
    try {
      while (true) {
        Result<Integer> n = opened.value.read(buffer, 0, buffer.length);
        if (n.failed()) {
          return n.failure;
        }
        if (n.value < 0) {
          return out.toByteArray();
        }
        out.write(buffer, 0, n.value);
      }
    } finally {
      opened.value.close();
    }
  }

  private static byte[] bytes(Object read) {
    if (read instanceof Failure) {
      throw new AssertionError("failed: " + ((Failure) read).error, ((Failure) read).error);
    }
    return (byte[]) read;
  }

  private static Failure failure(Object read) {
    assertInstanceOf(Failure.class, read, "read " + read);
    return (Failure) read;
  }

  private static List<Request> on(List<Request> requests, String host, String method) {
    List<Request> matching = new ArrayList<>();
    for (Request r : requests) {
      boolean data =
          !host.equals("localhost")
              || r.getUri().getPath().startsWith(FilesExtEndpointClients.FILES_API_PATH)
              || r.getUri().getPath().equals(FilesExtPresigned.DOWNLOAD_URL_PATH);
      if (data && r.getUri().getHost().equals(host) && r.getMethod().equals(method)) {
        matching.add(r);
      }
    }
    return matching;
  }

  private static TransferStatus last() {
    return new TransferStatus(true, 0);
  }

  /** The kinds of endpoint a file is downloaded from. */
  enum FileEndpoint {
    WORKSPACE,
    PRESIGNED,
    STORAGE_PROXY,
    FILES_API_V3
  }

  /**
   * Every file GET asks the HTTP client for the body as stored, so the default client neither reads
   * a JSON-typed file as text nor decompresses a gzip-encoded one.
   */
  @ParameterizedTest(name = "{0}")
  @EnumSource(FileEndpoint.class)
  void everyFileGet_asksForTheBodyAsStored(FileEndpoint endpoint) {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = harness(TEN, requests);
    DownloadClient client;
    String host;
    switch (endpoint) {
      case WORKSPACE:
        client = h.workspace();
        host = h.cfg.workspaceHost;
        break;
      case PRESIGNED:
        client = h.presigned();
        host = h.cfg.cloudHost;
        break;
      case STORAGE_PROXY:
        client =
            new FilesApiClient(
                h.transfer,
                new FilesExtEndpoint(Kind.FILES_API_V2, "http://" + h.cfg.storageProxyHost, true));
        host = h.cfg.storageProxyHost;
        break;
      default:
        client =
            new FilesApiV3Client(
                h.transfer,
                new FilesExtEndpoint(Kind.FILES_API_V3, "https://" + h.cfg.rigHost, true));
        host = h.cfg.rigHost;
    }

    Object read = read(client.getFileRange(PATH, new ByteRange(0, null), null, last()));

    List<Boolean> raw = new ArrayList<>();
    for (Request get : on(requests, host, "GET")) {
      raw.add(get.isRawResponseBody());
    }
    assertEquals(
        Arrays.asList(true, Collections.singletonList(true)),
        Arrays.asList(Arrays.equals(TEN, bytes(read)), raw));
    h.assertNoViolations();
  }

  @Test
  void workspace_wholeFile_isOneGetWithoutRange() {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = harness(TEN, requests);

    Object read = read(h.workspace().getFileRange(PATH, new ByteRange(0, null), null, last()));

    assertArrayEquals(TEN, bytes(read));
    List<Request> gets = on(requests, "localhost", "GET");
    assertEquals(1, gets.size());
    Map<String, String> headers = gets.get(0).getHeaders();
    assertFalse(headers.containsKey("Range"));
    assertFalse(headers.containsKey("If-Unmodified-Since"));
    assertEquals("application/octet-stream", headers.get("Accept"));
    assertEquals("1234", headers.get("X-Databricks-Workspace-Id"));
    h.assertNoViolations();
  }

  @Test
  void workspace_range_isA206OfThatRange_withTheGuard() {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = harness(TEN, requests);

    Object read = read(h.workspace().getFileRange(PATH, new ByteRange(2, 5L), "guard", last()));

    assertArrayEquals("2345".getBytes(UTF_8), bytes(read));
    Map<String, String> headers = on(requests, "localhost", "GET").get(0).getHeaders();
    assertEquals("bytes=2-5", headers.get("Range"));
    assertEquals("guard", headers.get("If-Unmodified-Since"));
    h.assertNoViolations();
  }

  static Stream<Arguments> breaksWithAndWithoutRetries() {
    // With retries on, a break resumes from the offset; with disableRetries, it is not resumed and
    // surfaces as a walk, which the endpoint walk takes only if nothing reached the caller yet.
    return Stream.of(
        Arguments.of("retries on", false, Arrays.asList(Arrays.asList("", "bytes=4-"), "TEN")),
        Arguments.of("retries off", true, Arrays.asList(Collections.singletonList(""), "WALK")));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("breaksWithAndWithoutRetries")
  void workspace_break_resumesFromTheOffset_guardedByLastModified_unlessRetriesAreOff(
      String name, boolean retriesDisabled, List<Object> want) {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  requests.add(request);
                  return fake.execute(request);
                },
            "1234",
            retriesDisabled);
    h.cfg.downloadContent = TEN;
    h.cfg.faults.put("floor.get", FilesExtFakeServer.onCalls(Fault.breakAfter(4), 1));

    Object read = read(h.workspace().getFileRange(PATH, new ByteRange(0, null), null, last()));

    Object outcome =
        read instanceof Failure
            ? ((Failure) read).decision.name()
            : (Arrays.equals(TEN, bytes(read)) ? "TEN" : "other bytes");
    assertEquals(want, Arrays.asList(h.fake.ranges("floor"), outcome));
    if (!retriesDisabled) {
      Map<String, String> resume = on(requests, "localhost", "GET").get(1).getHeaders();
      assertEquals(h.cfg.lastModified, resume.get("If-Unmodified-Since"));
    }
    h.assertNoViolations();
  }

  @Test
  void workspace_preconditionFailed_raisesWithoutRetrying() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>());
    h.cfg.faults.put("floor.get", FilesExtFakeServer.always(Fault.status(412)));

    Failure failure =
        failure(read(h.workspace().getFileRange(PATH, new ByteRange(0, null), "guard", last())));

    assertEquals(Decision.RAISE, failure.decision);
    assertEquals(Integer.valueOf(1), h.fake.counts().get("floor.get"));
  }

  @Test
  void workspace_unavailable_isRetried_onTheApiClientBudget() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>());
    h.cfg.faults.put("floor.get", FilesExtFakeServer.onCalls(Fault.status(503), 1, 2));

    Object read = read(h.workspace().getFileRange(PATH, new ByteRange(0, null), null, last()));

    assertArrayEquals(TEN, bytes(read));
    assertEquals(Integer.valueOf(3), h.fake.counts().get("floor.get"));
  }

  /** Answers every GET of the workspace file with a 200 of the whole file. */
  private static Function<HttpClient, HttpClient> wholeFileFor200() {
    return fake ->
        request -> {
          if (request.getMethod().equals("GET") && request.getUri().getHost().equals("localhost")) {
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/octet-stream");
            headers.put("Content-Length", "10");
            return response(request, 200, new String(TEN, UTF_8), headers);
          }
          return fake.execute(request);
        };
  }

  @Test
  void aRange_answeredWithA200OfTheWholeFile_walks() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>(), wholeFileFor200());

    Failure failure =
        failure(read(h.workspace().getFileRange(PATH, new ByteRange(2, 5L), null, last())));

    assertEquals(Decision.WALK, failure.decision);
    assertInstanceOf(IllegalArgumentException.class, failure.error);
    assertEquals("Received 200 from the Files API for bytes=2-5", failure.error.getMessage());
  }

  @Test
  void aRange_answeredWithA200OfItsLength_isAccepted() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>(), wholeFileFor200());

    Object read = read(h.workspace().getFileRange(PATH, new ByteRange(0, 9L), null, last()));

    assertArrayEquals(TEN, bytes(read));
  }

  @Test
  void presigned_wholeFile_getsOneUrl_andSendsNoCredentials() {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = harness(TEN, requests);

    Object read = read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last()));

    assertArrayEquals(TEN, bytes(read));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.download-url"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.get"));
    Request get = on(requests, h.cfg.cloudHost, "GET").get(0);
    assertFalse(get.getHeaders().containsKey("Range"));
    assertEquals("application/octet-stream", get.getHeaders().get("Accept"));
    assertTrue(
        on(requests, "localhost", "POST").get(0).getUri().getQuery().contains("expire_time="));
    h.assertNoViolations();
  }

  @Test
  void presigned_everyRangeOfADownload_sharesOneUrl() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>());
    DownloadClient client = h.presigned();

    assertArrayEquals(
        "01234".getBytes(UTF_8),
        bytes(read(client.getFileRange(PATH, new ByteRange(0, 4L), null, last()))));
    assertArrayEquals(
        "56789".getBytes(UTF_8),
        bytes(read(client.getFileRange(PATH, new ByteRange(5, 9L), null, last()))));

    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.download-url"));
    assertEquals(Arrays.asList("bytes=0-4", "bytes=5-9"), h.fake.ranges("offload"));
    h.assertNoViolations();
  }

  /** Answers the first {@code expiries} cloud GETs with the AWS "URL expired" error. */
  private static Function<HttpClient, HttpClient> expiring(int expiries) {
    AtomicInteger left = new AtomicInteger(expiries);
    return fake ->
        request -> {
          if (request.getMethod().equals("GET")
              && request.getUri().getHost().equals("cloud.example.com")
              && left.getAndDecrement() > 0) {
            return response(request, 403, EXPIRED_AWS, Collections.emptyMap());
          }
          return fake.execute(request);
        };
  }

  @Test
  void presigned_anExpiredUrl_isReplaced() {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = harness(TEN, requests, expiring(1));

    Object read = read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last()));

    assertArrayEquals(TEN, bytes(read));
    assertEquals(Integer.valueOf(2), h.fake.counts().get("offload.download-url"));
  }

  @Test
  void presigned_aUrlThatKeepsExpiring_walksAfterThreeRefreshes() {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = harness(TEN, requests, expiring(100));

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last())));

    assertEquals(Decision.WALK, failure.decision);
    assertEquals(
        "Exceeded maximum retries for downloading with presigned URL: URL expired too many times",
        failure.error.getMessage());
    assertEquals(4, on(requests, "cloud.example.com", "GET").size());
    assertEquals(Integer.valueOf(4), h.fake.counts().get("offload.download-url"));
  }

  @Test
  void presigned_aFailedUrl_failsEveryRange_withoutAnotherRequest() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>());
    h.cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(500)));
    DownloadClient client = h.presigned();

    Failure first = failure(read(client.getFileRange(PATH, new ByteRange(0, 4L), null, last())));
    Failure second = failure(read(client.getFileRange(PATH, new ByteRange(5, 9L), null, last())));

    assertEquals(Decision.WALK, first.decision);
    assertEquals(first.error, second.error);
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.download-url"));
    assertNull(h.fake.counts().get("offload.get"));
  }

  @Test
  void presigned_cloudThrottling_isRetried_onTheBoundedBudget() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>());
    h.cfg.faults.put("offload.get", FilesExtFakeServer.always(Fault.status(503)));

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last())));

    assertEquals(Decision.WALK, failure.decision);
    assertInstanceOf(DatabricksException.class, failure.error);
    assertEquals("Exceeded max retry attempts (3)", failure.error.getMessage());
    assertEquals(Integer.valueOf(3), h.fake.counts().get("offload.get"));
  }

  @Test
  void presigned_aCloudError_carriesItsStatusButNotItsBody_andWalks() {
    // The body can echo the signed URL, so only the status reaches the error.
    FilesExtClientHarness h = harness(TEN, new ArrayList<>());
    h.cfg.faults.put("offload.get", FilesExtFakeServer.always(Fault.status(400)));

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last())));

    assertEquals(Decision.WALK, failure.decision);
    DatabricksError e = assertInstanceOf(DatabricksError.class, failure.error);
    assertEquals(
        Arrays.asList(400, null, "Unsuccessful download. Response status: 400"),
        Arrays.asList(e.getStatusCode(), e.getErrorCode(), e.getMessage()));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.get"));
  }

  static Stream<Arguments> cloudErrorsOnADownload() {
    return Stream.of(
        Arguments.of(
            "S3 XML error with the signing details",
            "<Error><Code>SignatureDoesNotMatch</Code><Message>The request signature we calculated"
                + " does not match the signature you provided.</Message>"
                + "<AWSAccessKeyId>AKIAEXAMPLE</AWSAccessKeyId>"
                + "<StringToSign>AWS4-HMAC-SHA256 secret-scope</StringToSign>"
                + "<SignatureProvided>secret-signature</SignatureProvided></Error>",
            "Unsuccessful download. Response status: 403, code: SignatureDoesNotMatch, message: The"
                + " request signature we calculated does not match the signature you provided."),
        Arguments.of(
            "XML error whose message echoes the signed URL",
            "<Error><Code>AccessDenied</Code><Message>Denied for"
                + " https://cloud.example.com/download?X-Amz-Signature=secret-signature, check the"
                + " policy</Message></Error>",
            "Unsuccessful download. Response status: 403, code: AccessDenied, message: Denied for"
                + " https://cloud.example.com/download check the policy"),
        Arguments.of(
            "JSON error echoing the signed URL",
            "{\"error_code\":\"PERMISSION_DENIED\",\"message\":\"denied:"
                + " https://cloud.example.com/download?X-Amz-Signature=secret-signature\"}",
            "Unsuccessful download. Response status: 403"));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("cloudErrorsOnADownload")
  void presigned_aCloudErrorBody_keepsTheProvidersCodeAndMessageOnly(
      String name, String body, String expected) {
    FilesExtClientHarness h =
        harness(
            TEN,
            new ArrayList<>(),
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("cloud.example.com")) {
                    return response(request, 403, body, Collections.emptyMap());
                  }
                  return fake.execute(request);
                });

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last())));

    DatabricksError e = assertInstanceOf(DatabricksError.class, failure.error);
    assertEquals(expected, e.getMessage());
  }

  @ParameterizedTest(name = "{0}")
  @ValueSource(strings = {"Range", "range", "RANGE"})
  void presigned_urlHeadersThatOverlapTheRangeHeaders_walk(String headerName) {
    // The HTTP client matches header names whatever their case, so a URL header named "range"
    // would replace the SDK's own Range.
    FilesExtClientHarness h =
        harness(
            TEN,
            new ArrayList<>(),
            fake ->
                request -> {
                  if (request.getUri().getPath().equals(FilesExtPresigned.DOWNLOAD_URL_PATH)) {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Content-Type", "application/json");
                    return response(
                        request,
                        200,
                        "{\"url\":\"https://cloud.example.com/download\","
                            + "\"headers\":[{\"name\":\""
                            + headerName
                            + "\",\"value\":\"bytes=0-\"}]}",
                        headers);
                  }
                  return fake.execute(request);
                });

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(2, 5L), null, last())));

    assertEquals(
        Arrays.asList(
            Decision.WALK,
            "Provided headers overlap with required headers from the CSP API bundle: [Range]",
            null),
        Arrays.asList(
            failure.decision, failure.error.getMessage(), h.fake.counts().get("offload.get")));
  }

  @Test
  void presigned_aUrlAnswerWithoutUrl_walks() {
    FilesExtClientHarness h =
        harness(
            TEN,
            new ArrayList<>(),
            fake ->
                request -> {
                  if (request.getUri().getPath().equals(FilesExtPresigned.DOWNLOAD_URL_PATH)) {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Content-Type", "application/json");
                    return response(request, 200, "{}", headers);
                  }
                  return fake.execute(request);
                });

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last())));

    assertEquals(Decision.WALK, failure.decision);
    assertEquals("Missing 'url' in response data", failure.error.getMessage());
  }

  @Test
  void presigned_preconditionFailed_raisesWithoutRetrying() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>());
    h.cfg.faults.put("offload.get", FilesExtFakeServer.always(Fault.status(412)));

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(0, null), "guard", last())));

    assertEquals(Decision.RAISE, failure.decision);
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.get"));
  }

  @Test
  void presigned_break_resumesOnTheSameUrl_guardedByLastModified() {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = harness(TEN, requests);
    h.cfg.faults.put("offload.get", FilesExtFakeServer.onCalls(Fault.breakAfter(4), 1));

    Object read = read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last()));

    assertArrayEquals(TEN, bytes(read));
    assertEquals(Arrays.asList("", "bytes=4-"), h.fake.ranges("offload"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.download-url"));
    Map<String, String> resume = on(requests, h.cfg.cloudHost, "GET").get(1).getHeaders();
    assertEquals(h.cfg.lastModified, resume.get("If-Unmodified-Since"));
    h.assertNoViolations();
  }

  @Test
  void presigned_beforeCommit_withAnotherEndpointLeft_walksOnTheFirstFailure() {
    FilesExtClientHarness h = harness(TEN, new ArrayList<>());
    h.cfg.faults.put("offload.get", FilesExtFakeServer.always(Fault.status(503)));

    Failure failure =
        failure(
            read(
                h.presigned()
                    .getFileRange(
                        PATH,
                        new ByteRange(0, null),
                        null,
                        new TransferStatus(false, FilesExtDownload.RETRIES_BEFORE_COMMIT))));

    assertEquals(Decision.WALK, failure.decision);
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.get"));
  }

  @Test
  void presigned_aRangeAnsweredWithTheWholeFile_walks() {
    FilesExtClientHarness h =
        harness(
            TEN,
            new ArrayList<>(),
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("cloud.example.com")) {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Content-Length", "10");
                    return response(request, 200, new String(TEN, UTF_8), headers);
                  }
                  return fake.execute(request);
                });

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(2, 5L), null, last())));

    assertEquals("Received 200 from presigned URL for bytes=2-5", failure.error.getMessage());
  }

  @Test
  void presigned_aMalformedContentLength_walks_andClosesTheBody() {
    boolean[] closed = {false};
    FilesExtClientHarness h =
        harness(
            TEN,
            new ArrayList<>(),
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("cloud.example.com")) {
                    Map<String, List<String>> headers = new HashMap<>();
                    headers.put("Content-Length", Collections.singletonList("abc"));
                    return new Response(
                        request,
                        request.getUri().toURL(),
                        206,
                        "status 206",
                        headers,
                        new ByteArrayInputStream(TEN) {
                          @Override
                          public void close() {
                            closed[0] = true;
                          }
                        });
                  }
                  return fake.execute(request);
                });

    Failure failure =
        failure(read(h.presigned().getFileRange(PATH, new ByteRange(2, 5L), null, last())));

    assertEquals(Decision.WALK, failure.decision);
    assertInstanceOf(NumberFormatException.class, failure.error);
    assertTrue(closed[0]);
  }

  @Test
  void presigned_aBodilessSuccess_isAnEmptyDownload() {
    FilesExtClientHarness h =
        harness(
            new byte[0],
            new ArrayList<>(),
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("cloud.example.com")) {
                    return new Response(
                        request,
                        request.getUri().toURL(),
                        200,
                        "status 200",
                        Collections.singletonMap("Content-Length", Collections.singletonList("0")),
                        (InputStream) null);
                  }
                  return fake.execute(request);
                });

    Object read = read(h.presigned().getFileRange(PATH, new ByteRange(0, null), null, last()));

    assertArrayEquals(new byte[0], bytes(read));
  }

  @Test
  void presigned_aBlockedUrlRequest_doesNotHoldTheOtherRangesOfACancelledDownload()
      throws Exception {
    CountDownLatch minting = new CountDownLatch(1);
    CountDownLatch release = new CountDownLatch(1);
    DownloadUrls urls =
        new DownloadUrls(
            () -> {
              minting.countDown();
              try {
                release.await();
              } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
              }
              return Result.of(
                  new PresignedUrl("https://cloud.example.com/f", Collections.emptyMap(), 0));
            });
    TransferStatus status = new TransferStatus(true, 0);
    ExecutorService ranges = Executors.newFixedThreadPool(3);
    try {
      Future<DownloadUrls.Versioned> first = ranges.submit(() -> urls.urlFor(status));
      assertTrue(minting.await(10, TimeUnit.SECONDS), "the URL was never requested");
      List<Future<DownloadUrls.Versioned>> others =
          Arrays.asList(
              ranges.submit(() -> urls.urlFor(status)), ranges.submit(() -> urls.urlFor(status)));
      // Lets the other ranges start waiting for the URL.
      Thread.sleep(300);

      status.cancel();

      for (Future<DownloadUrls.Versioned> other : others) {
        ExecutionException e =
            assertThrows(ExecutionException.class, () -> other.get(5, TimeUnit.SECONDS));
        assertInstanceOf(Cancelled.class, e.getCause());
      }
      release.countDown();
      assertEquals("https://cloud.example.com/f", first.get(10, TimeUnit.SECONDS).url.url);
    } finally {
      release.countDown();
      ranges.shutdownNow();
    }
  }

  @Test
  void presigned_aFailedRemintAfterExpiry_failsEveryLaterRange() {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = harness(TEN, requests, expiring(1));
    h.cfg.faults.put("offload.download-url", FilesExtFakeServer.onCalls(Fault.status(500), 2));
    DownloadClient client = h.presigned();

    Failure first = failure(read(client.getFileRange(PATH, new ByteRange(0, 4L), null, last())));
    Failure second = failure(read(client.getFileRange(PATH, new ByteRange(5, 9L), null, last())));

    assertEquals(first.error, second.error);
    assertEquals(Integer.valueOf(2), h.fake.counts().get("offload.download-url"));
    assertEquals(1, on(requests, "cloud.example.com", "GET").size());
  }
}

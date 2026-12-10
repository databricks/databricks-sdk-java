package com.databricks.sdk.mixin;

import static com.databricks.sdk.mixin.FilesExtClientHarness.PATH;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.error.platform.AlreadyExists;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.mixin.FilesExtDownload.ByteRange;
import com.databricks.sdk.mixin.FilesExtDownload.ResilientDownload;
import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.databricks.sdk.mixin.FilesExtEndpointClients.FilesApiClient;
import com.databricks.sdk.mixin.FilesExtFakeServer.Fault;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * FILES_API 2.0 on the storage proxy, against the {@link FilesExtFakeServer}: the workspace's
 * credentials and User-Agent on every request, parts straight to the host, and the bounded budget.
 */
public class FilesExtStorageProxyTest {
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);
  private static final String PROXY = "http://proxy.example.com";

  private static FilesApiClient proxy(FilesExtClientHarness h) {
    return new FilesApiClient(h.transfer, new FilesExtEndpoint(Kind.FILES_API_V2, PROXY, true));
  }

  private static FilesExtClientHarness recording(List<Request> requests) {
    return new FilesExtClientHarness(
        fake ->
            request -> {
              if (request.getUri().getHost().equals("proxy.example.com")) {
                synchronized (requests) {
                  requests.add(request);
                }
              }
              return fake.execute(request);
            });
  }

  private static void upload(FilesApiClient client, byte[] content, Boolean overwrite, int minSize)
      throws IOException {
    FilesExtUploadWalk.upload(
        Collections.singletonList(client),
        FilesExtUploadData.fromStream(new ByteArrayInputStream(content)),
        PATH,
        overwrite,
        4,
        1,
        false,
        null,
        minSize);
  }

  private static void assertCarriesTheWorkspaceIdentity(List<Request> requests) {
    assertFalse(requests.isEmpty());
    for (Request r : requests) {
      assertEquals("Basic test", r.getHeaders().get("Authorization"), r.toString());
      String agent = r.getHeaders().get("User-Agent");
      assertTrue(agent != null && agent.contains(" databricks-sdk-java/"), agent);
      assertTrue(agent.endsWith(" auth/test"), agent);
    }
  }

  @Test
  void singleShot_goesToTheProxy_withTheWorkspacesCredentials() throws IOException {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = recording(requests);

    upload(proxy(h), TEN, null, 50);

    assertArrayEquals(TEN, h.fake.storedFile());
    assertEquals(Collections.singletonMap("dp.single", 1), h.fake.counts());
    assertEquals("10", requests.get(0).getHeaders().get("Content-Length"));
    assertCarriesTheWorkspaceIdentity(requests);
    h.assertNoViolations();
  }

  @Test
  void multipart_initiatesPutsPartsStraightToTheProxy_andCompletes() throws IOException {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = recording(requests);

    upload(proxy(h), TEN, null, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    assertEquals(Integer.valueOf(1), h.fake.counts().get("dp.initiate"));
    assertEquals(Integer.valueOf(3), h.fake.counts().get("dp.part"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("dp.complete"));
    assertEquals(Collections.singletonList("dp"), h.fake.endpointsTouched());
    assertCarriesTheWorkspaceIdentity(requests);
    h.assertNoViolations();
  }

  @Test
  void aPartFailureAfterCommit_raises_andAbortsOnce() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put("dp.part", FilesExtFakeServer.onCalls(Fault.status(500), 2));

    assertThrows(DatabricksError.class, () -> upload(proxy(h), TEN, null, 4));

    assertTrue(h.fake.aborted("dp"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("dp.abort"));
    assertNull(h.fake.counts().get("dp.complete"));
  }

  @Test
  void aThrottledPart_isRetriedOnTheBoundedBudget() throws IOException {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put("dp.part", FilesExtFakeServer.onCalls(Fault.status(503), 2, 3));

    upload(proxy(h), TEN, null, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    assertEquals(Integer.valueOf(5), h.fake.counts().get("dp.part"));
  }

  @ParameterizedTest
  @ValueSource(strings = {"dp.single", "dp.initiate", "dp.complete"})
  void a412WithOverwriteOff_isAlreadyExists_onTheSingleShotInitiateAndComplete(String op) {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(op, FilesExtFakeServer.always(Fault.status(412)));
    int minSize = op.equals("dp.single") ? 50 : 4;

    AlreadyExists e =
        assertThrows(AlreadyExists.class, () -> upload(proxy(h), TEN, false, minSize));

    assertEquals("The file being created already exists.", e.getMessage());
    // Raised at once: no endpoint would take it.
    assertEquals(Integer.valueOf(1), h.fake.counts().get(op));
  }

  @ParameterizedTest
  @ValueSource(strings = {"dp.single", "dp.initiate", "dp.complete"})
  void a412WithOverwriteOn_raisesItsOwnError(String op) {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(op, FilesExtFakeServer.always(Fault.status(412)));
    int minSize = op.equals("dp.single") ? 50 : 4;

    DatabricksError e =
        assertThrows(DatabricksError.class, () -> upload(proxy(h), TEN, true, minSize));

    assertFalse(e instanceof AlreadyExists, e.toString());
    assertEquals(Integer.valueOf(1), h.fake.counts().get(op));
  }

  @Test
  void onTheWorkspace_a412WithOverwriteOff_isNotMapped() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put("floor.single", FilesExtFakeServer.always(Fault.status(412)));

    DatabricksError e =
        assertThrows(DatabricksError.class, () -> upload(h.workspace(), TEN, false, 50));

    assertFalse(e instanceof AlreadyExists, e.toString());
  }

  /** The bytes of the whole range, or the failure that ended it. */
  private static Object read(Result<ResilientDownload> opened) {
    if (opened.failed()) {
      return opened.failure;
    }
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buffer = new byte[4];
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

  @Test
  void download_aRangeFromTheProxy_withTheWorkspacesIdentity() {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = recording(requests);
    h.cfg.downloadContent = TEN;

    Object read =
        read(
            proxy(h)
                .getFileRange(PATH, new ByteRange(2, 5L), "guard", new TransferStatus(true, 0)));

    assertArrayEquals("2345".getBytes(UTF_8), (byte[]) read);
    assertEquals(Arrays.asList("bytes=2-5"), h.fake.ranges("dp"));
    assertEquals("guard", requests.get(0).getHeaders().get("If-Unmodified-Since"));
    assertCarriesTheWorkspaceIdentity(requests);
    h.assertNoViolations();
  }

  @Test
  void download_aBreak_resumesOnTheProxy() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.downloadContent = TEN;
    h.cfg.faults.put("dp.get", FilesExtFakeServer.onCalls(Fault.breakAfter(4), 1));

    Object read =
        read(
            proxy(h).getFileRange(PATH, new ByteRange(0, null), null, new TransferStatus(true, 0)));

    assertArrayEquals(TEN, (byte[]) read);
    assertEquals(Arrays.asList("", "bytes=4-"), h.fake.ranges("dp"));
  }

  @Test
  void download_anUnavailableProxy_spendsTheBoundedBudget_andWalks() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.downloadContent = TEN;
    h.cfg.faults.put("dp.get", FilesExtFakeServer.always(Fault.status(503)));

    Object read =
        read(
            proxy(h).getFileRange(PATH, new ByteRange(0, null), null, new TransferStatus(true, 0)));

    Failure failure = assertInstanceOf(Failure.class, read);
    assertEquals(Decision.WALK, failure.decision);
    assertInstanceOf(DatabricksException.class, failure.error);
    assertEquals("Exceeded max retry attempts (3)", failure.error.getMessage());
    assertEquals(Integer.valueOf(3), h.fake.counts().get("dp.get"));
  }

  static Stream<Arguments> errorsFromTheProxy() {
    return Stream.of(
        Arguments.of("dp.initiate", 403, "PERMISSION_DENIED"),
        Arguments.of("dp.complete", 400, "INVALID_PARAMETER_VALUE"),
        Arguments.of("dp.get", 403, "PERMISSION_DENIED"),
        Arguments.of("dp.get", 404, "NOT_FOUND"));
  }

  @ParameterizedTest(name = "{0} {1}")
  @MethodSource("errorsFromTheProxy")
  void anErrorFromTheProxy_carriesItsErrorCodeAndMessage(String op, int status, String errorCode) {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.downloadContent = TEN;
    h.cfg.faults.put(op, FilesExtFakeServer.always(Fault.status(status)));

    DatabricksError e;
    if (op.equals("dp.get")) {
      Object read =
          read(
              proxy(h)
                  .getFileRange(PATH, new ByteRange(0, null), null, new TransferStatus(true, 0)));
      e = assertInstanceOf(DatabricksError.class, assertInstanceOf(Failure.class, read).error);
    } else {
      e = assertThrows(DatabricksError.class, () -> upload(proxy(h), TEN, true, 4));
    }

    assertEquals(
        Arrays.asList(status, errorCode, "simulated " + status + " on " + op),
        Arrays.asList(e.getStatusCode(), e.getErrorCode(), e.getMessage()));
  }

  @Test
  void anUnusedHttpClient_isNeverAskedForPresignedUrls() throws IOException {
    // Parts go straight to the host: no URL is created or presigned for them.
    FilesExtClientHarness h = new FilesExtClientHarness();

    upload(proxy(h), TEN, null, 4);

    assertNull(h.fake.counts().get("offload.part-urls"));
    assertNull(h.fake.counts().get("offload.initiate"));
  }

  @Test
  void everyRequestToTheProxy_refusesRedirects() throws IOException {
    // A redirect would carry the workspace's credentials wherever it points.
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = recording(requests);
    h.cfg.downloadContent = TEN;
    FilesApiClient client = proxy(h);

    upload(client, TEN, null, 4);
    read(client.getFileRange(PATH, new ByteRange(0, null), null, new TransferStatus(true, 0)));

    assertFalse(requests.isEmpty());
    for (Request r : requests) {
      assertEquals(Optional.of(false), r.getRedirectionBehavior(), r.toString());
    }
  }

  @ParameterizedTest(name = "{0}")
  @ValueSource(strings = {"7", "none"})
  void aThrottledInitiate_waitsItsRetryAfter_asOnTheWorkspace(String retryAfter)
      throws IOException {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake -> {
              AtomicBoolean first = new AtomicBoolean(true);
              return request -> {
                if (request.getUri().getHost().equals("proxy.example.com")
                    && request.getMethod().equals("POST")
                    && request.getUri().getQuery().contains("action=initiate-upload")
                    && first.getAndSet(false)) {
                  Map<String, String> headers = new HashMap<>();
                  if (!retryAfter.equals("none")) {
                    headers.put("Retry-After", retryAfter);
                  }
                  return FilesExtClientHarness.response(request, 503, "busy", headers);
                }
                return fake.execute(request);
              };
            });

    upload(proxy(h), TEN, null, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    // Its Retry-After, or the 1 s default without one, as the workspace's error parser reads it.
    long expected = retryAfter.equals("none") ? 1000 : 7000;
    long waited = h.timer.getCurrentTime();
    assertTrue(waited >= expected && waited < expected + 1000, "waited " + waited + " ms");
  }

  @Test
  void offTheWorkspace_aSingleShotsRetryAfterIsNotRead() throws IOException {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake -> {
              AtomicBoolean first = new AtomicBoolean(true);
              return request -> {
                if (request.getUri().getHost().equals("proxy.example.com")
                    && request.getMethod().equals("PUT")
                    && first.getAndSet(false)) {
                  Map<String, String> headers = new HashMap<>();
                  headers.put("Retry-After", "30");
                  return FilesExtClientHarness.response(request, 429, "slow down", headers);
                }
                return fake.execute(request);
              };
            });

    upload(proxy(h), TEN, null, 50);

    assertArrayEquals(TEN, h.fake.storedFile());
    // The first backoff, about a second, not the 30 seconds asked for.
    assertTrue(h.timer.getCurrentTime() < 3000, "waited " + h.timer.getCurrentTime() + " ms");
  }

  @Test
  void aFailingAbort_isStillSentOnce() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put("dp.part", FilesExtFakeServer.onCalls(Fault.status(500), 2));
    h.cfg.faults.put("dp.abort", FilesExtFakeServer.always(Fault.status(503)));

    assertThrows(DatabricksError.class, () -> upload(proxy(h), TEN, null, 4));

    assertEquals(Integer.valueOf(1), h.fake.counts().get("dp.abort"));
  }

  @ParameterizedTest(name = "{0}")
  @ValueSource(strings = {"single shot", "multipart", "abort"})
  void everyRequestToTheProxy_keepsTheEscapesOfThePath(String kind) {
    String path = "/Volumes/catalog/schema/volume/a b#c%d\u00e9.bin";
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = recording(requests);
    h.cfg.filePath = path;
    if (kind.equals("abort")) {
      h.cfg.faults.put("dp.part", FilesExtFakeServer.always(Fault.status(403)));
    }
    Runnable upload =
        () -> {
          try {
            FilesExtUploadWalk.upload(
                Collections.singletonList(proxy(h)),
                FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN)),
                path,
                true,
                4,
                1,
                false,
                null,
                kind.equals("single shot") ? 50 : 4);
          } catch (IOException e) {
            throw new UncheckedIOException(e);
          }
        };

    if (kind.equals("abort")) {
      assertThrows(DatabricksError.class, upload::run);
      assertEquals(Integer.valueOf(1), h.fake.counts().get("dp.abort"));
    } else {
      upload.run();
      assertArrayEquals(TEN, h.fake.storedFile());
    }

    assertFalse(requests.isEmpty());
    for (Request request : requests) {
      // Every request to the proxy carries a query: overwrite, or the multipart action.
      assertEquals(
          "/api/2.0/fs/files/Volumes/catalog/schema/volume/a%20b%23c%25d%C3%A9.bin",
          request.getUri().getRawPath());
      assertNotNull(request.getUri().getRawQuery(), request.getUri().toString());
    }
  }

  @Test
  void anEmptyFile_isOneSingleShot_withAnEmptyStringBody() throws IOException {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = recording(requests);

    upload(proxy(h), new byte[0], null, 4);

    assertArrayEquals(new byte[0], h.fake.storedFile());
    assertEquals(Collections.singletonMap("dp.single", 1), h.fake.counts());
    assertFalse(requests.get(0).isBodyStreaming());
  }

  /** A transfer that sends some of each kind of request the extension makes. */
  enum Flow {
    PROXY_SINGLE_SHOT,
    PROXY_MULTIPART,
    PROXY_ABORT,
    PROXY_DOWNLOAD,
    WORKSPACE_SINGLE_SHOT,
    WORKSPACE_DOWNLOAD,
    PRESIGNED_UPLOAD,
    PRESIGNED_DOWNLOAD
  }

  static Stream<Arguments> workspaceIds() {
    List<Arguments> rows = new ArrayList<>();
    for (String id : Arrays.asList(null, "1234")) {
      for (Flow flow : Flow.values()) {
        rows.add(Arguments.of(flow + ", workspace ID " + id, flow, id));
      }
    }
    return rows.stream();
  }

  /**
   * Every request with the workspace's credentials names the configured workspace, on the workspace
   * and on the storage proxy: control calls, parts, the single shot, the abort and the download. A
   * request to a presigned URL carries none of them.
   */
  @ParameterizedTest(name = "{0}")
  @MethodSource("workspaceIds")
  void everyRequestWithTheWorkspacesCredentials_namesTheWorkspace(
      String name, Flow flow, String workspaceIdOrNull) throws IOException {
    Map<String, Set<Optional<String>>> sent = new TreeMap<>();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  // The SDK's own host-metadata lookup resolves the config; it isn't the
                  // extension's.
                  if (!request.getUri().getPath().startsWith("/.well-known/")) {
                    synchronized (sent) {
                      sent.computeIfAbsent(request.getUri().getHost(), k -> new TreeSet<>(BY_VALUE))
                          .add(
                              Optional.ofNullable(
                                  request.getHeaders().get("X-Databricks-Workspace-Id")));
                    }
                  }
                  boolean proxyPart =
                      request.getUri().getHost().equals("proxy.example.com")
                          && request.getMethod().equals("PUT")
                          && request.getUri().getRawQuery() != null
                          && request.getUri().getRawQuery().contains("part_number");
                  if (flow == Flow.PROXY_ABORT && proxyPart) {
                    return new Response(request, 500, "status 500", new HashMap<>());
                  }
                  return fake.execute(request);
                },
            workspaceIdOrNull);
    h.cfg.downloadContent = TEN;

    switch (flow) {
      case PROXY_SINGLE_SHOT:
        upload(proxy(h), TEN, null, 50);
        break;
      case PROXY_MULTIPART:
        upload(proxy(h), TEN, null, 4);
        break;
      case PROXY_ABORT:
        assertThrows(DatabricksError.class, () -> upload(proxy(h), TEN, null, 4));
        break;
      case PROXY_DOWNLOAD:
        read(
            proxy(h).getFileRange(PATH, new ByteRange(0, null), null, new TransferStatus(true, 0)));
        break;
      case WORKSPACE_SINGLE_SHOT:
        upload(h.workspace(), TEN, null, 50);
        break;
      case WORKSPACE_DOWNLOAD:
        read(
            h.workspace()
                .getFileRange(PATH, new ByteRange(0, null), null, new TransferStatus(true, 0)));
        break;
      case PRESIGNED_UPLOAD:
        FilesExtUploadWalk.upload(
            Collections.singletonList(h.presigned()),
            FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN)),
            PATH,
            null,
            4,
            1,
            false,
            null,
            4);
        break;
      case PRESIGNED_DOWNLOAD:
        read(
            h.presigned()
                .getFileRange(PATH, new ByteRange(0, null), null, new TransferStatus(true, 0)));
        break;
      default:
        throw new AssertionError(flow);
    }

    Optional<String> id = Optional.ofNullable(workspaceIdOrNull);
    Map<String, Set<Optional<String>>> want = new TreeMap<>();
    switch (flow) {
      case PROXY_SINGLE_SHOT:
      case PROXY_MULTIPART:
      case PROXY_ABORT:
      case PROXY_DOWNLOAD:
        want.put("proxy.example.com", Collections.singleton(id));
        break;
      case WORKSPACE_SINGLE_SHOT:
      case WORKSPACE_DOWNLOAD:
        want.put(h.cfg.workspaceHost, Collections.singleton(id));
        break;
      default:
        want.put(h.cfg.workspaceHost, Collections.singleton(id));
        want.put(h.cfg.cloudHost, Collections.singleton(Optional.empty()));
    }
    assertEquals(want.toString(), sent.toString());
  }

  private static final Comparator<Optional<String>> BY_VALUE =
      Comparator.comparing(o -> o.orElse(""));
}

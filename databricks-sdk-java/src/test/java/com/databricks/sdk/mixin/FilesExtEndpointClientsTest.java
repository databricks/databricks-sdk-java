package com.databricks.sdk.mixin;

import static com.databricks.sdk.mixin.FilesExtClientHarness.HOST;
import static com.databricks.sdk.mixin.FilesExtClientHarness.PATH;
import static com.databricks.sdk.mixin.FilesExtClientHarness.recordingWorkspacePuts;
import static com.databricks.sdk.mixin.FilesExtClientHarness.response;
import static com.databricks.sdk.mixin.FilesExtClientHarness.upload;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.commons.CommonsHttpClient;
import com.databricks.sdk.core.error.platform.PermissionDenied;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.utils.FakeTimer;
import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.databricks.sdk.mixin.FilesExtEndpointClients.FilesApiClient;
import com.databricks.sdk.mixin.FilesExtEndpointClients.Transfer;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * The workspace Files API 2.0 client and the helpers every endpoint client shares, against the
 * {@link FilesExtFakeServer}.
 */
public class FilesExtEndpointClientsTest {
  @TempDir Path tempDir;

  private static final byte[] TEN = "0123456789".getBytes(UTF_8);

  @Test
  void workspace_smallDataGoesInOneShotWithItsLength() throws IOException {
    List<Request> puts = new ArrayList<>();
    FilesExtClientHarness h = new FilesExtClientHarness(fake -> recordingWorkspacePuts(fake, puts));

    upload(Collections.singletonList(h.workspace()), Arrays.copyOf(TEN, 3), false, 10);

    assertArrayEquals(Arrays.copyOf(TEN, 3), h.fake.storedFile());
    assertEquals(1, puts.size());
    assertEquals("3", puts.get(0).getHeaders().get("Content-Length"));
    assertEquals(Collections.singletonList("floor"), h.fake.endpointsTouched());
    h.assertNoViolations();
  }

  @Test
  void workspace_emptyDataGoesInOneShotAsAnEmptyStringBody() throws IOException {
    List<Request> puts = new ArrayList<>();
    FilesExtClientHarness h = new FilesExtClientHarness(fake -> recordingWorkspacePuts(fake, puts));

    upload(Collections.singletonList(h.workspace()), new byte[0], false, 10);

    assertArrayEquals(new byte[0], h.fake.storedFile());
    // A string body is sent with Content-Length: 0; an empty stream would go chunked.
    assertEquals(1, puts.size());
    assertFalse(puts.get(0).isBodyStreaming());
    assertEquals(Integer.valueOf(1), h.fake.counts().get("floor.single"));
    h.assertNoViolations();
  }

  @Test
  void workspaceSingleShot_preconditionFailed_raisesWithoutRetrying() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(
        "floor.single", FilesExtFakeServer.always(FilesExtFakeServer.Fault.status(412)));

    // A second endpoint, which a walk would move to: a raise never reaches it.
    FilesExtClientHarness next = new FilesExtClientHarness();

    assertThrows(
        DatabricksError.class,
        () ->
            upload(
                Arrays.asList(h.workspace(), next.workspace()), Arrays.copyOf(TEN, 3), false, 10));

    assertEquals(Integer.valueOf(1), h.fake.counts().get("floor.single"));
    assertTrue(next.fake.counts().isEmpty(), next.fake.counts().toString());
  }

  @Test
  void requests_carryOverwriteAndTheWorkspaceId() throws IOException {
    List<Request> sent = new ArrayList<>();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  sent.add(request);
                  return fake.execute(request);
                },
            "123");

    FilesExtUploadWalk.upload(
        Collections.singletonList(h.workspace()),
        FilesExtUploadData.fromStream(new ByteArrayInputStream(Arrays.copyOf(TEN, 3))),
        PATH,
        false,
        4,
        1,
        false,
        null,
        10);

    Request put =
        sent.stream()
            .filter(r -> r.getMethod().equals("PUT"))
            .findFirst()
            .orElseThrow(AssertionError::new);
    assertEquals("false", FilesExtFakeServer.query(put.getUri()).get("overwrite"));
    assertEquals("123", put.getHeaders().get("X-Databricks-Workspace-Id"));
  }

  @ParameterizedTest(name = "{0}")
  @ValueSource(strings = {"single shot", "control call"})
  void aRequestWithAQuery_keepsTheEscapesOfItsPath(String kind) throws Exception {
    String path = "/Volumes/catalog/schema/volume/a b#c%d\u00e9.bin";
    List<Request> sent = new ArrayList<>();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (!request.getMethod().equals("GET")) {
                    sent.add(request);
                  }
                  return response(request, 200, "{}", Collections.emptyMap());
                });

    String query;
    if (kind.equals("single shot")) {
      FilesExtUploadWalk.upload(
          Collections.singletonList(h.workspace()),
          FilesExtUploadData.fromStream(new ByteArrayInputStream(Arrays.copyOf(TEN, 3))),
          path,
          true,
          4,
          1,
          false,
          null,
          10);
      query = "overwrite=true";
    } else {
      h.transfer.postJson(
          FilesExtEndpointClients.filesApiPath(path),
          FilesExtEndpointClients.query("action", "initiate-upload", "a b", "c&d"),
          null);
      // In name order, form-encoded, as the SDK encodes query params.
      query = "a+b=c%26d&action=initiate-upload";
    }

    assertEquals(1, sent.size());
    assertEquals(
        HOST + "/api/2.0/fs/files/Volumes/catalog/schema/volume/a%20b%23c%25d%C3%A9.bin?" + query,
        sent.get(0).getUri().toString());
  }

  @Test
  void urlExpireTime_isAnHourAheadInRfc3339() {
    assertEquals("2026-11-12T01:00:00Z", new FilesExtClientHarness().transfer.urlExpireTime());
  }

  @Test
  void responseError_keepsADatabricksErrorOrTypesTheMessageByStatus() {
    Request request = new Request("PUT", "https://cloud.example.com/part/1");

    DatabricksError xml =
        FilesExtEndpointClients.responseError(
            response(request, 403, "<Error/>", Collections.emptyMap()),
            "Unsuccessful chunk upload");
    DatabricksError json =
        FilesExtEndpointClients.responseError(
            response(
                request,
                403,
                "{\"error_code\":\"PERMISSION_DENIED\",\"message\":\"no access\"}",
                Collections.emptyMap()),
            "ignored");

    assertTrue(xml instanceof PermissionDenied, xml.toString());
    assertEquals("Unsuccessful chunk upload", xml.getMessage());
    assertEquals("no access", json.getMessage());
  }

  @Test
  void filesApiPath_escapesAndCollapsesADoubledSlash() {
    assertEquals(
        "/api/2.0/fs/files/Volumes/a%20b/c",
        FilesExtEndpointClients.filesApiPath("/Volumes/a b/c"));
    assertEquals(
        "/api/2.0/fs/files/Volumes/c", FilesExtEndpointClients.filesApiPath("//Volumes/c"));
  }

  @Test
  void workspaceSingleShot_waitsTheServersRetryAfter() throws IOException {
    AtomicBoolean throttled = new AtomicBoolean();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getMethod().equals("PUT") && throttled.compareAndSet(false, true)) {
                    request.getBodyString();
                    return response(
                        request,
                        429,
                        "{\"error_code\":\"TOO_MANY_REQUESTS\",\"message\":\"slow down\"}",
                        Collections.singletonMap("Retry-After", "7"));
                  }
                  return fake.execute(request);
                });

    upload(Collections.singletonList(h.workspace()), Arrays.copyOf(TEN, 3), false, 10);

    assertArrayEquals(Arrays.copyOf(TEN, 3), h.fake.storedFile());
    long waited = h.timer.getCurrentTime();
    assertTrue(waited >= 7000 && waited < 8000, waited + " ms");
  }

  @Test
  void postJson_withoutABody_sendsAnEmptyBodyWithItsLength() throws Exception {
    List<String> seen = new CopyOnWriteArrayList<>();
    HttpServer server =
        HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
    server.createContext(
        "/",
        exchange -> {
          seen.add(
              "Content-Length="
                  + exchange.getRequestHeaders().getFirst("Content-Length")
                  + " Transfer-Encoding="
                  + exchange.getRequestHeaders().getFirst("Transfer-Encoding")
                  + " query="
                  + exchange.getRequestURI().getRawQuery());
          byte[] answer = "{}".getBytes(UTF_8);
          exchange.getResponseHeaders().add("Content-Type", "application/json");
          exchange.sendResponseHeaders(200, answer.length);
          exchange.getResponseBody().write(answer);
          exchange.close();
        });
    server.start();
    try {
      String host = "http://127.0.0.1:" + server.getAddress().getPort();
      CommonsHttpClient commons = new CommonsHttpClient.Builder().withTimeoutSeconds(5).build();
      List<Request> sent = new ArrayList<>();
      HttpClient recording =
          request -> {
            if (!request.getMethod().equals("GET")) {
              sent.add(request);
            }
            return commons.execute(request);
          };
      DatabricksConfig config =
          new DatabricksConfig()
              .setHost(host)
              .setConfigFile(tempDir.resolve("no-databrickscfg").toString())
              .setCredentialsProvider(new DummyCredentialsProvider())
              .setHttpClient(recording);
      FilesExt files = new FilesExt(new ApiClient(config), config);
      Transfer transfer =
          new Transfer(
              files.singleAttemptApiClient(),
              files.workspaceResponses(),
              recording,
              host,
              null,
              new FakeTimer(),
              Clock.systemUTC(),
              Duration.ofMinutes(1),
              config);

      transfer.postJson(
          FilesExtEndpointClients.filesApiPath(PATH),
          FilesExtEndpointClients.query(
              "action", "abort-upload", "upload_type", "multipart", "session_token", "secret"),
          null);

      // A string body, so the HTTP client never takes the path that logs a request without one.
      assertEquals(1, sent.size());
      assertTrue(sent.get(0).isBodyString());
      assertEquals("", sent.get(0).getBodyString());
      assertEquals(
          Collections.singletonList(
              "Content-Length=0 Transfer-Encoding=null"
                  + " query=action=abort-upload&session_token=secret&upload_type=multipart"),
          seen.subList(seen.size() - 1, seen.size()));
    } finally {
      server.stop(0);
    }
  }

  @Test
  void postJson_aMalformedAnswerIsAnUnexpectedResponse() {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> response(request, 200, "<html>proxy</html>", Collections.emptyMap()));

    IllegalArgumentException e =
        assertThrows(
            IllegalArgumentException.class,
            () ->
                h.transfer.postJson(
                    "/api/2.0/fs/files/x",
                    Collections.singletonMap("action", "initiate-upload"),
                    null));

    // An answer that isn't JSON walks: it is not a dropped connection.
    assertTrue(e.getMessage().startsWith("Unexpected server response"), e.getMessage());
    assertEquals(FilesExtRetry.Decision.WALK, FilesExtRetry.apiClientDecision(e));
  }

  @Test
  void filesApiClient_knowsTheWorkspaceHost_bySchemeHostAndPort() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    FilesExtEndpoint other =
        new FilesExtEndpoint(Kind.FILES_API_V2, "https://proxy.example.com", true);

    assertEquals(
        FilesExtEndpointClients.origin("HTTP://LOCALHOST:80/x"),
        FilesExtEndpointClients.origin(HOST));
    assertFalse(
        FilesExtEndpointClients.origin("no-scheme")
            .equals(FilesExtEndpointClients.origin("other")));
    // Off the workspace, the cloud's own single-request limit applies, and multipart is listed.
    FilesApiClient proxy = new FilesApiClient(h.transfer, other);
    assertNull(proxy.maxSingleShotSizeOrNull());
    assertTrue(proxy.supportsMultipart());
    assertEquals(
        Long.valueOf(FilesExtEndpointClients.WORKSPACE_MAX_SINGLE_SHOT_SIZE),
        h.workspace().maxSingleShotSizeOrNull());
  }
}

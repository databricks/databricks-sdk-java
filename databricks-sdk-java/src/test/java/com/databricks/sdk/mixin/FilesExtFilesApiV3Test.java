package com.databricks.sdk.mixin;

import static com.databricks.sdk.mixin.FilesExtClientHarness.PATH;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.error.platform.AlreadyExists;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.mixin.FilesExtDownload.ByteRange;
import com.databricks.sdk.mixin.FilesExtDownload.ResilientDownload;
import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.databricks.sdk.mixin.FilesExtEndpointClients.FilesApiV3Client;
import com.databricks.sdk.mixin.FilesExtFakeServer.Fault;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import com.databricks.sdk.mixin.FilesExtUploadWalk.MultipartSession;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * FILES_API 3.0, against the {@link FilesExtFakeServer}: {@code upload_id} in place of {@code
 * session_token}, the 3.0 path, the part-size cap, and the 2.0 client's behaviour off the
 * workspace.
 */
public class FilesExtFilesApiV3Test {
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);
  private static final String FILES_API_V3_HOST = "https://rig.example.com";

  private static FilesApiV3Client filesApiV3(FilesExtClientHarness h) {
    return new FilesApiV3Client(
        h.transfer, new FilesExtEndpoint(Kind.FILES_API_V3, FILES_API_V3_HOST, true));
  }

  private static FilesExtClientHarness recording(List<Request> requests) {
    return new FilesExtClientHarness(
        fake ->
            request -> {
              if (request.getUri().getHost().equals("rig.example.com")) {
                synchronized (requests) {
                  requests.add(request);
                }
              }
              return fake.execute(request);
            });
  }

  private static void upload(
      FilesApiV3Client client, byte[] content, Boolean overwrite, int minSize) throws IOException {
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

  @Test
  void multipart_usesTheUploadId_underTheV3Path_withTheWorkspacesIdentity() throws IOException {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = recording(requests);

    upload(filesApiV3(h), TEN, null, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    assertEquals(Integer.valueOf(1), h.fake.counts().get("rig.initiate"));
    assertEquals(Integer.valueOf(3), h.fake.counts().get("rig.part"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("rig.complete"));
    for (Request r : requests) {
      assertTrue(r.getUri().getPath().startsWith("/api/3.0/fs/files/"), r.getUri().toString());
      assertEquals("Basic test", r.getHeaders().get("Authorization"));
      Map<String, String> query = FilesExtFakeServer.query(r.getUri());
      assertFalse(query.containsKey("session_token"), r.getUri().toString());
      assertFalse(query.containsKey("upload_type"), r.getUri().toString());
      boolean session =
          r.getMethod().equals("PUT") || "complete-upload".equals(query.get("action"));
      if (session) {
        assertEquals("upload-rig", query.get("upload_id"), r.toString());
      }
    }
    h.assertNoViolations();
  }

  @Test
  void singleShot_carriesItsLength() throws IOException {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = recording(requests);

    upload(filesApiV3(h), TEN, null, 50);

    assertArrayEquals(TEN, h.fake.storedFile());
    assertEquals(Collections.singletonMap("rig.single", 1), h.fake.counts());
    assertEquals("10", requests.get(0).getHeaders().get("Content-Length"));
    h.assertNoViolations();
  }

  @Test
  void aPartFailureAfterCommit_abortsOnceWithTheUploadId() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put("rig.part", FilesExtFakeServer.onCalls(Fault.status(500), 2));

    assertThrows(DatabricksError.class, () -> upload(filesApiV3(h), TEN, null, 4));

    assertTrue(h.fake.aborted("rig"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("rig.abort"));
    h.assertNoViolations();
  }

  @ParameterizedTest
  @ValueSource(strings = {"rig.single", "rig.initiate", "rig.complete"})
  void a412WithOverwriteOff_isAlreadyExists_onTheSingleShotInitiateAndComplete(String op) {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(op, FilesExtFakeServer.always(Fault.status(412)));
    int minSize = op.equals("rig.single") ? 50 : 4;

    AlreadyExists e =
        assertThrows(AlreadyExists.class, () -> upload(filesApiV3(h), TEN, false, minSize));

    assertEquals("The file being created already exists.", e.getMessage());
    assertEquals(Integer.valueOf(1), h.fake.counts().get(op));
    if (op.equals("rig.complete")) {
      // The session is aborted once, with its upload_id.
      assertEquals(Integer.valueOf(1), h.fake.counts().get("rig.abort"));
    }
    h.assertNoViolations();
  }

  @ParameterizedTest
  @ValueSource(strings = {"rig.single", "rig.initiate", "rig.complete"})
  void a412WithOverwriteOn_raisesItsOwnError(String op) {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(op, FilesExtFakeServer.always(Fault.status(412)));
    int minSize = op.equals("rig.single") ? 50 : 4;

    DatabricksError e =
        assertThrows(DatabricksError.class, () -> upload(filesApiV3(h), TEN, true, minSize));

    assertFalse(e instanceof AlreadyExists, e.toString());
    assertEquals(Integer.valueOf(1), h.fake.counts().get(op));
    h.assertNoViolations();
  }

  @Test
  void download_aRangeUnderTheV3Path() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.downloadContent = TEN;
    Result<ResilientDownload> opened =
        filesApiV3(h).getFileRange(PATH, new ByteRange(2, 5L), null, new TransferStatus(true, 0));
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buffer = new byte[4];
    try {
      for (Result<Integer> n; !(n = opened.value.read(buffer, 0, 4)).failed() && n.value >= 0; ) {
        out.write(buffer, 0, n.value);
      }
    } finally {
      opened.value.close();
    }

    assertArrayEquals("2345".getBytes(UTF_8), out.toByteArray());
    assertEquals(Arrays.asList("bytes=2-5"), h.fake.ranges("rig"));
    h.assertNoViolations();
  }

  @Test
  void theParts_areCappedAtTheV3Limit_andNoSingleShotCapApplies() {
    FilesApiV3Client client = filesApiV3(new FilesExtClientHarness());

    assertEquals(Long.valueOf(4000L * 1024 * 1024), client.maxPartSizeOrNull());
    assertNull(client.maxSingleShotSizeOrNull());
  }

  @Test
  void anInitiateAnswerWithoutUploadId_walks() {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("rig.example.com")
                      && "initiate-upload"
                          .equals(FilesExtFakeServer.query(request.getUri()).get("action"))) {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Content-Type", "application/json");
                    return FilesExtClientHarness.response(
                        request,
                        200,
                        "{\"multipart_upload\":{\"session_token\":\"2.0-style\"}}",
                        headers);
                  }
                  return fake.execute(request);
                });

    Result<MultipartSession> session =
        filesApiV3(h).initiateUpload(PATH, null, new TransferStatus(true, 1), 1);

    assertTrue(session.failed());
    assertEquals(Decision.WALK, session.failure.decision);
    assertTrue(session.failure.error.getMessage().startsWith("Unexpected server response"));
  }

  @Test
  void anInitiateAnswerWithANumericUploadId_isUsed() {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("rig.example.com")) {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Content-Type", "application/json");
                    return FilesExtClientHarness.response(
                        request, 200, "{\"upload_id\":12345}", headers);
                  }
                  return fake.execute(request);
                });

    Result<MultipartSession> session =
        filesApiV3(h).initiateUpload(PATH, null, new TransferStatus(true, 1), 1);

    assertFalse(session.failed());
  }

  @Test
  void onTheWorkspaceHost_theSingleShotGoesThroughTheApiClient_underTheV3Path() throws IOException {
    List<Request> puts = new ArrayList<>();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("localhost")
                      && request.getUri().getPath().startsWith("/api/3.0/fs/files/")) {
                    puts.add(request);
                    return FilesExtClientHarness.response(request, 200, "", new HashMap<>());
                  }
                  return fake.execute(request);
                });
    FilesApiV3Client onWorkspace =
        new FilesApiV3Client(
            h.transfer, new FilesExtEndpoint(Kind.FILES_API_V3, FilesExtClientHarness.HOST, true));

    upload(onWorkspace, TEN, null, 50);

    assertEquals(1, puts.size());
    assertEquals("PUT", puts.get(0).getMethod());
    assertEquals(
        Long.valueOf(FilesExtEndpointClients.WORKSPACE_MAX_SINGLE_SHOT_SIZE),
        onWorkspace.maxSingleShotSizeOrNull());
    // Through the API client: its own redirect handling, not the off-workspace refusal.
    assertEquals(Optional.empty(), puts.get(0).getRedirectionBehavior());
  }

  /** A transfer on Files API 3.0 that sends one of each kind of request to its host. */
  enum Flow {
    SINGLE_SHOT,
    MULTIPART,
    ABORT,
    DOWNLOAD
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
   * Every request to a Files API 3.0 host carries the workspace's credentials, so it names the
   * configured workspace: control calls, parts, the single shot, the abort and the download.
   */
  @ParameterizedTest(name = "{0}")
  @MethodSource("workspaceIds")
  void everyRequestToTheHost_namesTheWorkspace(String name, Flow flow, String workspaceIdOrNull)
      throws IOException {
    String host = URI.create(FILES_API_V3_HOST).getHost();
    Set<Optional<String>> sent = new HashSet<>();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (!request.getUri().getHost().equals(host)) {
                    return fake.execute(request);
                  }
                  synchronized (sent) {
                    sent.add(
                        Optional.ofNullable(request.getHeaders().get("X-Databricks-Workspace-Id")));
                  }
                  String query = request.getUri().getRawQuery();
                  boolean part =
                      request.getMethod().equals("PUT")
                          && query != null
                          && query.contains("part_number");
                  if (flow == Flow.ABORT && part) {
                    return new Response(request, 500, "status 500", new HashMap<>());
                  }
                  return fake.execute(request);
                },
            workspaceIdOrNull);
    h.cfg.downloadContent = TEN;

    switch (flow) {
      case SINGLE_SHOT:
        upload(filesApiV3(h), TEN, null, 50);
        break;
      case MULTIPART:
        upload(filesApiV3(h), TEN, null, 4);
        break;
      case ABORT:
        assertThrows(DatabricksError.class, () -> upload(filesApiV3(h), TEN, null, 4));
        break;
      case DOWNLOAD:
        Result<ResilientDownload> opened =
            filesApiV3(h)
                .getFileRange(PATH, new ByteRange(0, null), null, new TransferStatus(true, 0));
        assertFalse(opened.failed(), String.valueOf(opened.failure));
        opened.value.close();
        break;
      default:
        throw new AssertionError(flow);
    }

    assertEquals(Collections.singleton(Optional.ofNullable(workspaceIdOrNull)), sent);
  }
}

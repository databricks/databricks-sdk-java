package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** Tests of {@link FilesExtFakeServer}, the FilesExt tests' fake server. */
public class FilesExtFakeServerTest {
  private static final String FILES =
      "http://localhost/api/2.0/fs/files/Volumes/catalog/schema/volume/file.bin";
  private static final String RIG_FILES =
      "https://rig.example.com/api/3.0/fs/files/Volumes/catalog/schema/volume/file.bin";
  private static final Map<String, String> AUTH =
      Collections.singletonMap("Authorization", "Bearer token");

  @Test
  void presignedMultipartUpload_isStored() throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());

    String initiate = read(send(fake, "POST", FILES + "?action=initiate-upload", "", AUTH));
    assertTrue(initiate.contains("token-offload"), initiate);
    String urls =
        read(
            send(
                fake,
                "POST",
                "http://localhost/api/2.0/fs/create-upload-part-urls",
                "{\"session_token\":\"token-offload\",\"start_part_number\":1,\"count\":2}",
                AUTH));
    assertTrue(urls.contains("https://cloud.example.com/part/2"), urls);
    String[] chunks = {"hello ", "world"};
    for (int i = 0; i < chunks.length; i++) {
      int n = i + 1;
      Response part =
          send(
              fake,
              "PUT",
              "https://cloud.example.com/part/" + n,
              chunks[i],
              Collections.singletonMap("Content-Length", String.valueOf(chunks[i].length())));
      assertEquals("etag-offload-" + n, part.getFirstHeader("ETag"));
    }
    Response complete =
        send(
            fake,
            "POST",
            FILES + "?action=complete-upload&upload_type=multipart&session_token=token-offload",
            "{\"parts\":[{\"part_number\":1,\"etag\":\"etag-offload-1\"},"
                + "{\"part_number\":2,\"etag\":\"etag-offload-2\"}]}",
            AUTH);
    assertEquals(200, complete.getStatusCode(), read(complete));

    assertArrayEquals("hello world".getBytes(UTF_8), fake.storedFile());
    assertEquals(Collections.singletonList("offload"), fake.endpointsTouched());
    assertNull(fake.credentialViolation());
    assertEquals(Collections.emptyList(), fake.violations());
  }

  @Test
  void credentialsOnPresignedUrl_areReported() throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());

    send(fake, "PUT", "https://cloud.example.com/part/1", "x", AUTH);

    assertNotNull(fake.credentialViolation());
  }

  @Test
  void aPresignedCredentialLeak_isReportedBeforeAMissingCredential() throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
    // A storage-proxy request without credentials sorts before the presigned one that leaks them.
    send(
        fake,
        "GET",
        "https://proxy.example.com/api/2.0/fs/files/Volumes/catalog/schema/volume/file.bin",
        "",
        noHeaders());
    send(fake, "PUT", "https://cloud.example.com/part/1", "x", AUTH);

    assertEquals(
        "workspace credentials were sent to a presigned URL (offload.part)",
        fake.credentialViolation());
  }

  @Test
  void aLaterMultipartCall_requiresTheSessionToken() throws IOException {
    List<String> calls =
        Arrays.asList(
            "POST " + FILES + "?action=complete-upload&upload_type=multipart&session_token=wrong",
            "PUT https://proxy.example.com/api/2.0/fs/files/Volumes/catalog/schema/volume/file.bin"
                + "?upload_type=multipart&session_token=wrong&part_number=1",
            "POST https://proxy.example.com/api/2.0/fs/files/Volumes/catalog/schema/volume/file.bin"
                + "?action=complete-upload&upload_type=multipart&session_token=wrong");
    // With a Content-Length and a parts body, so that only the session_token check can fire.
    Map<String, String> headers = new LinkedHashMap<>(AUTH);
    headers.put("Content-Length", "1");
    for (String call : calls) {
      FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
      String[] methodAndUrl = call.split(" ", 2);

      send(fake, methodAndUrl[0], methodAndUrl[1], "{\"parts\":[]}", headers);

      assertEquals(
          Collections.singletonList(
              (call.startsWith("PUT")
                      ? "dp.part"
                      : call.contains("proxy") ? "dp.complete" : "offload.complete")
                  + " with session_token \"wrong\""),
          fake.violations(),
          call);
    }
  }

  @Test
  void faults_applyToTheirCalls() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.faults.put(
        "floor.single", FilesExtFakeServer.onCalls(FilesExtFakeServer.Fault.status(403), 1));
    cfg.faults.put("floor.get", FilesExtFakeServer.always(FilesExtFakeServer.Fault.connection()));
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);

    Response first = send(fake, "PUT", FILES, "x", AUTH);
    assertEquals(403, first.getStatusCode());
    assertTrue(read(first).contains("PERMISSION_DENIED"));
    assertEquals(200, send(fake, "PUT", FILES, "x", AUTH).getStatusCode());
    assertThrows(
        FilesExtFakeServer.FakeNetworkException.class, () -> send(fake, "GET", FILES, "", AUTH));
    assertEquals(2, fake.counts().get("floor.single"));
  }

  @Test
  void download_servesRangesAndBreaks() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.downloadContent = "0123456789".getBytes(UTF_8);
    cfg.faults.put(
        "offload.get", FilesExtFakeServer.onCalls(FilesExtFakeServer.Fault.breakAfter(4), 2));
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);

    Response ranged =
        send(
            fake,
            "GET",
            "https://cloud.example.com/download",
            "",
            Collections.singletonMap("Range", "bytes=2-5"));
    assertEquals(206, ranged.getStatusCode());
    assertEquals("2345", read(ranged));
    InputStream broken =
        send(fake, "GET", "https://cloud.example.com/download", "", noHeaders()).getBody();
    byte[] got = new byte[4];
    assertEquals(4, broken.read(got));
    assertEquals("0123", new String(got, UTF_8));
    assertThrows(FilesExtFakeServer.FakeBrokenTransferException.class, broken::read);
    Response pastTheEnd =
        send(
            fake,
            "GET",
            "https://cloud.example.com/download",
            "",
            Collections.singletonMap("Range", "bytes=20-"));
    assertEquals(206, pastTheEnd.getStatusCode());
    assertEquals("", read(pastTheEnd));
    assertEquals(Arrays.asList("bytes=2-5", "", "bytes=20-"), fake.ranges("offload"));
  }

  @Test
  void endpointsApi_answersTheConfiguredList() throws IOException {
    String endpoints = "http://localhost/api/2.0/fs/endpoints";
    FilesExtFakeServer without = new FilesExtFakeServer(new FilesExtFakeServer.Config());
    assertEquals(404, send(without, "GET", endpoints, "", AUTH).getStatusCode());

    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    Map<String, Object> entry = new LinkedHashMap<>();
    entry.put("api", "IO_OFFLOAD");
    entry.put("scheme", "http");
    entry.put("hostname", "localhost");
    cfg.endpoints = Collections.singletonList(entry);
    String body = read(send(new FilesExtFakeServer(cfg), "GET", endpoints, "", AUTH));
    assertTrue(body.contains("IO_OFFLOAD"), body);
  }

  @Test
  void unexpectedRequest_isAViolation() throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());

    Response response = send(fake, "GET", "http://localhost/api/2.0/somewhere", "", AUTH);

    assertEquals(400, response.getStatusCode());
    assertEquals(1, fake.violations().size(), fake.violations().toString());
  }

  @Test
  void hostMetadataRequest_isAnswered404AndIsNotAnOperation() throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());

    Response response =
        send(
            fake,
            "GET",
            "http://localhost" + FilesExtFakeServer.HOST_METADATA_PATH,
            "",
            noHeaders());

    assertEquals(404, response.getStatusCode());
    assertEquals(Collections.emptyMap(), fake.counts());
    assertEquals(Collections.emptyList(), fake.violations());
    assertEquals(
        Collections.singletonList("GET " + FilesExtFakeServer.HOST_METADATA_PATH),
        fake.sdkRequests());
  }

  @Test
  void filesApi3_requiresTheUploadId() throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
    // With a Content-Length, so that only the upload_id check can fire.
    Map<String, String> headers = new LinkedHashMap<>(AUTH);
    headers.put("Content-Length", "1");

    send(fake, "PUT", RIG_FILES + "?part_number=1&upload_id=wrong", "x", headers);

    assertEquals(1, fake.violations().size(), fake.violations().toString());
    assertTrue(fake.violations().get(0).contains("upload_id"), fake.violations().toString());
  }

  @Test
  void filesApi3_requiresAContentLength() throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());

    send(fake, "PUT", RIG_FILES + "?part_number=1&upload_id=upload-rig", "x", AUTH);

    assertEquals(1, fake.violations().size(), fake.violations().toString());
    assertTrue(fake.violations().get(0).contains("Content-Length"), fake.violations().toString());
  }

  @Test
  void partPuts_requireAContentLength() throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
    send(fake, "POST", FILES + "?action=initiate-upload", "", AUTH);
    send(
        fake,
        "POST",
        "http://localhost/api/2.0/fs/create-upload-part-urls",
        "{\"session_token\":\"token-offload\",\"start_part_number\":1,\"count\":1}",
        AUTH);

    send(fake, "PUT", "https://cloud.example.com/part/1", "x", noHeaders());
    send(
        fake,
        "PUT",
        "https://proxy.example.com/api/2.0/fs/files/Volumes/catalog/schema/volume/file.bin"
            + "?upload_type=multipart&session_token=token-dp&part_number=1",
        "x",
        AUTH);

    assertEquals(2, fake.violations().size(), fake.violations().toString());
    assertTrue(fake.violations().get(0).contains("offload.part"), fake.violations().toString());
    assertTrue(fake.violations().get(1).contains("dp.part"), fake.violations().toString());
  }

  private static Map<String, String> noHeaders() {
    return Collections.emptyMap();
  }

  private static Response send(
      FilesExtFakeServer fake, String method, String url, String body, Map<String, String> headers)
      throws IOException {
    Request request =
        body.isEmpty()
            ? new Request(method, url)
            : new Request(method, url, new ByteArrayInputStream(body.getBytes(UTF_8)));
    request.withHeaders(headers);
    return fake.execute(request);
  }

  private static String read(Response response) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buf = new byte[1024];
    try (InputStream in = response.getBody()) {
      for (int n; (n = in.read(buf)) >= 0; ) {
        out.write(buf, 0, n);
      }
    }
    return new String(out.toByteArray(), UTF_8);
  }
}

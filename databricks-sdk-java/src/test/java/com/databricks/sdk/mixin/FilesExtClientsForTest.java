package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.databricks.sdk.mixin.FilesExtEndpointClients.FilesApiClient;
import com.databricks.sdk.mixin.FilesExtEndpointClients.FilesApiV3Client;
import com.databricks.sdk.mixin.FilesExtEndpointClients.TransferClient;
import com.databricks.sdk.mixin.FilesExtFakeServer.Fault;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * FilesExt.clientsFor, the one place transfers branch on the endpoint kind: each kind gets its
 * client, and a mixed list walks across them with credentials only where they belong.
 */
public class FilesExtClientsForTest {
  private static final String PATH = "/Volumes/catalog/schema/volume/file.bin";
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);

  private final FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
  private final FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
  private final FilesExt files;

  public FilesExtClientsForTest() {
    DatabricksConfig config =
        new DatabricksConfig()
            .setHost("http://localhost")
            .setCredentialsProvider(new DummyCredentialsProvider())
            .setHttpClient(fake);
    files = new FilesExt(new ApiClient(config), config);
    files.tuning().timer = new FilesExtClientHarness.ConcurrentFakeTimer();
  }

  private static FilesExtEndpoint proxy() {
    return new FilesExtEndpoint(Kind.FILES_API_V2, "http://proxy.example.com", true);
  }

  private static FilesExtEndpoint rig() {
    return new FilesExtEndpoint(Kind.FILES_API_V3, "https://rig.example.com", true);
  }

  private static FilesExtEndpoint presigned() {
    return new FilesExtEndpoint(Kind.IO_OFFLOAD, "http://localhost", true);
  }

  private static FilesExtEndpoint workspace() {
    return new FilesExtEndpoint(Kind.FILES_API_V2, "http://localhost", false);
  }

  @Test
  void eachKind_getsItsOwnClient_onAnyHost() {
    List<TransferClient> clients =
        files.clientsFor(
            Arrays.asList(
                rig(),
                proxy(),
                presigned(),
                workspace(),
                new FilesExtEndpoint(Kind.IO_OFFLOAD, "https://elsewhere.example.com", true)));

    List<Class<?>> kinds = new ArrayList<>();
    for (TransferClient c : clients) {
      kinds.add(c.getClass());
    }
    // A 2.0 endpoint must never get the 3.0 client, nor the other way round.
    assertEquals(
        Arrays.asList(
            FilesApiV3Client.class,
            FilesApiClient.class,
            FilesExtPresigned.PresignedClient.class,
            FilesApiClient.class,
            FilesExtPresigned.PresignedClient.class),
        kinds);
  }

  private void upload(List<FilesExtEndpoint> list, byte[] data) throws IOException {
    FilesExtUploadWalk.upload(
        files.clientsFor(list),
        FilesExtUploadData.fromStream(new ByteArrayInputStream(data)),
        PATH,
        null,
        4,
        1,
        false,
        null,
        4);
  }

  @Test
  void aServerList_walksFromAFailingProxyToPresigned_withCredentialsOnlyWhereTheyBelong()
      throws IOException {
    cfg.faults.put("dp.initiate", FilesExtFakeServer.always(Fault.status(500)));

    upload(Arrays.asList(proxy(), presigned(), workspace()), TEN);

    assertArrayEquals(TEN, fake.storedFile());
    assertEquals(Arrays.asList("dp", "offload"), fake.endpointsTouched());
    assertEquals(Collections.emptyList(), fake.violations());
    assertNull(fake.credentialViolation());
  }

  @Test
  void aServerList_usesTheRigFirst() throws IOException {
    upload(Arrays.asList(rig(), presigned(), workspace()), TEN);

    assertArrayEquals(TEN, fake.storedFile());
    assertEquals(Collections.singletonList("rig"), fake.endpointsTouched());
    assertEquals(Collections.emptyList(), fake.violations());
    assertNull(fake.credentialViolation());
  }

  @Test
  void aServerList_downloadsFromTheProxy() throws IOException {
    cfg.downloadContent = TEN;
    ByteArrayOutputStream out = new ByteArrayOutputStream();

    try (InputStream in =
        new FilesExtDownload.WalkingDownloadStream(
            files.clientsFor(Arrays.asList(proxy(), presigned(), workspace())), PATH)) {
      byte[] buffer = new byte[4];
      for (int n; (n = in.read(buffer)) >= 0; ) {
        out.write(buffer, 0, n);
      }
    }

    assertArrayEquals(TEN, out.toByteArray());
    assertEquals(Collections.singletonList("dp"), fake.endpointsTouched());
    assertNull(fake.credentialViolation());
  }
}

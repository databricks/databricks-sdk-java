package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DummyCredentialsProvider;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * The hidden discovery switch: on by default, so the workspace's list is walked, and the built-in
 * order is used when the workspace gives no usable list; false, the workspace is never asked; and
 * the extension's off switch wins over it.
 */
public class FilesExtDiscoverySwitchTest {
  private static final String PATH = "/Volumes/catalog/schema/volume/file.bin";
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);

  @TempDir Path tempDir;

  /** A server list with the storage proxy first. */
  private static List<Object> proxyFirst() {
    Map<String, Object> proxy = new LinkedHashMap<>();
    proxy.put("api", "FILES_API");
    proxy.put("api_version", "2.0");
    proxy.put("scheme", "http");
    proxy.put("hostname", "proxy.example.com");
    proxy.put("multipart_upload_supported", true);
    Map<String, Object> workspace = new LinkedHashMap<>();
    workspace.put("api", "FILES_API");
    workspace.put("api_version", "2.0");
    workspace.put("scheme", "http");
    workspace.put("hostname", "localhost");
    workspace.put("multipart_upload_supported", false);
    return Arrays.asList(proxy, workspace);
  }

  private FilesExt files(FilesExtFakeServer fake, String... profileKeys) throws IOException {
    DatabricksConfig config =
        new DatabricksConfig()
            .setHost("http://localhost")
            .setCredentialsProvider(new DummyCredentialsProvider())
            .setHttpClient(fake);
    // Always a profile of the test's own, so that no developer's ~/.databrickscfg applies.
    List<String> lines = new ArrayList<>(Arrays.asList("[files]", "host = http://localhost"));
    lines.addAll(Arrays.asList(profileKeys));
    Path file = Files.write(tempDir.resolve("databrickscfg"), lines);
    config.setConfigFile(file.toString()).setProfile("files");
    FilesExt files = new FilesExt(new ApiClient(config), config);
    files.tuning().timer = new FilesExtClientHarness.ConcurrentFakeTimer();
    return files;
  }

  @Test
  void onByDefault_theWorkspacesListIsWalked() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.endpoints = proxyFirst();
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake);

    files.upload(PATH, new ByteArrayInputStream(TEN));

    assertArrayEquals(TEN, fake.storedFile());
    assertEquals(Integer.valueOf(1), fake.counts().get("endpoints"));
    assertEquals(Collections.singletonList("dp"), fake.endpointsTouched());
    assertNull(fake.credentialViolation());
  }

  @Test
  void false_theWorkspaceIsNeverAsked_andTheBuiltInOrderIsUsed() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.endpoints = proxyFirst();
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake, "experimental_files_ext_enable_endpoints_api = false");

    files.upload(PATH, new ByteArrayInputStream(TEN));

    assertArrayEquals(TEN, fake.storedFile());
    assertNull(fake.counts().get("endpoints"));
    assertFalse(fake.endpointsTouched().contains("dp"));
  }

  /** How the workspace fails to give a usable list. */
  enum DiscoveryFailure {
    NOT_SERVED,
    SERVER_ERROR,
    CONNECTION_ERROR,
    MALFORMED
  }

  @ParameterizedTest
  @EnumSource(DiscoveryFailure.class)
  void onByDefault_discoveryFails_theBuiltInOrderIsUsed(DiscoveryFailure failure)
      throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.downloadContent = TEN;
    switch (failure) {
      case NOT_SERVED:
        cfg.endpoints = null;
        break;
      case SERVER_ERROR:
        cfg.endpoints = proxyFirst();
        cfg.faults.put(
            "endpoints", FilesExtFakeServer.always(FilesExtFakeServer.Fault.status(500)));
        break;
      case CONNECTION_ERROR:
        cfg.endpoints = proxyFirst();
        cfg.faults.put(
            "endpoints", FilesExtFakeServer.always(FilesExtFakeServer.Fault.connection()));
        break;
      default:
        cfg.endpoints = Collections.singletonList("not an endpoint");
    }
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake);

    files.upload(PATH, new ByteArrayInputStream(TEN));
    ByteArrayOutputStream read = new ByteArrayOutputStream();
    try (InputStream in = files.download(PATH).getContents()) {
      for (int b; (b = in.read()) >= 0; ) {
        read.write(b);
      }
    }

    assertArrayEquals(TEN, fake.storedFile());
    assertArrayEquals(TEN, read.toByteArray());
    assertTrue(fake.counts().containsKey("endpoints"), fake.counts().toString());
    assertFalse(fake.endpointsTouched().contains("dp"));
    assertNull(fake.credentialViolation());
  }

  @Test
  void on_theWorkspacesListIsWalked() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.endpoints = proxyFirst();
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake, "experimental_files_ext_enable_endpoints_api = true");

    files.upload(PATH, new ByteArrayInputStream(TEN));

    assertArrayEquals(TEN, fake.storedFile());
    assertEquals(Integer.valueOf(1), fake.counts().get("endpoints"));
    assertEquals(Collections.singletonList("dp"), fake.endpointsTouched());
    assertNull(fake.credentialViolation());
  }

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  void theOffSwitchWins_nothingIsAsked(boolean discoveryExplicitlyOn) throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.endpoints = proxyFirst();
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    List<String> keys = new ArrayList<>();
    keys.add("disable_experimental_files_api_client = true");
    if (discoveryExplicitlyOn) {
      keys.add("experimental_files_ext_enable_endpoints_api = true");
    }
    FilesExt files = files(fake, keys.toArray(new String[0]));

    files.upload(PATH, new ByteArrayInputStream(TEN));

    // The generated single request, as with the off switch alone.
    assertArrayEquals(TEN, fake.storedFile());
    assertEquals(Collections.singletonMap("floor.single", 1), fake.counts());
  }

  @Test
  void on_twoTransfersOnOneFilesExt_askOnce() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.endpoints = proxyFirst();
    cfg.downloadContent = TEN;
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake, "experimental_files_ext_enable_endpoints_api = true");

    files.upload(PATH, new ByteArrayInputStream(TEN));
    try (InputStream in = files.download(PATH).getContents()) {
      while (in.read() >= 0) {}
    }

    // The list is kept for its TTL: one request for both.
    assertEquals(Integer.valueOf(1), fake.counts().get("endpoints"));
  }

  @Test
  void discoveryOn_readsBothSwitches_andTheOffSwitchWins() throws IOException {
    String on = "experimental_files_ext_enable_endpoints_api = true";
    String no = "experimental_files_ext_enable_endpoints_api = false";
    String off = "disable_experimental_files_api_client = true";
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());

    assertTrue(FilesExt.discoveryOn(resolved(fake)));
    assertTrue(FilesExt.discoveryOn(resolved(fake, on)));
    assertFalse(FilesExt.discoveryOn(resolved(fake, no)));
    assertFalse(FilesExt.discoveryOn(resolved(fake, off)));
    assertFalse(FilesExt.discoveryOn(resolved(fake, on, off)));
  }

  private DatabricksConfig resolved(FilesExtFakeServer fake, String... profileKeys)
      throws IOException {
    List<String> lines = new ArrayList<>(Arrays.asList("[files]", "host = http://localhost"));
    lines.addAll(Arrays.asList(profileKeys));
    Path file = Files.write(Files.createTempFile(tempDir, "resolved", ""), lines);
    DatabricksConfig config =
        new DatabricksConfig()
            .setHost("http://localhost")
            .setCredentialsProvider(new DummyCredentialsProvider())
            .setHttpClient(fake)
            .setConfigFile(file.toString())
            .setProfile("files");
    new ApiClient(config);
    return config;
  }
}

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

/**
 * The hidden discovery switch: off by default, so the built-in order is used and the workspace is
 * never asked; on, the workspace's list is walked; and the extension's off switch wins over it.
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
  void offByDefault_theWorkspaceIsNeverAsked_andTheBuiltInOrderIsUsed() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.endpoints = proxyFirst();
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake);

    files.upload(PATH, new ByteArrayInputStream(TEN));

    assertArrayEquals(TEN, fake.storedFile());
    assertNull(fake.counts().get("endpoints"));
    assertFalse(fake.endpointsTouched().contains("dp"));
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

  @Test
  void theOffSwitchWins_nothingIsAsked() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.endpoints = proxyFirst();
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files =
        files(
            fake,
            "experimental_files_ext_enable_endpoints_api = true",
            "disable_experimental_files_api_client = true");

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
    String off = "disable_experimental_files_api_client = true";
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());

    assertFalse(FilesExt.discoveryOn(resolved(fake)));
    assertTrue(FilesExt.discoveryOn(resolved(fake, on)));
    assertFalse(FilesExt.discoveryOn(resolved(fake, on, off)));
  }

  private DatabricksConfig resolved(FilesExtFakeServer fake, String... profileKeys)
      throws IOException {
    List<String> lines = new ArrayList<>(Arrays.asList("[files]", "host = http://localhost"));
    lines.addAll(Arrays.asList(profileKeys));
    Path file = Files.write(tempDir.resolve("resolved-" + profileKeys.length), lines);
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

package com.databricks.sdk.mixin;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.error.platform.PermissionDenied;
import com.databricks.sdk.mixin.FilesExtFakeServer.Fault;
import com.databricks.sdk.mixin.FilesExtFakeServer.FaultFunction;
import com.databricks.sdk.service.files.DownloadRequest;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Uploads and downloads through FilesExt's public methods against {@link FilesExtFakeServer}, as a
 * user sees them: whether the transfer succeeds, the bytes stored or read, and which endpoint
 * served it. Small files go to the workspace in one request, larger ones in presigned parts, and a
 * transfer moves to the next endpoint when one is down before it commits.
 */
@Timeout(value = 60, unit = TimeUnit.SECONDS)
public class FilesExtTransferTest {
  private static final String PATH = "/Volumes/catalog/schema/volume/file.bin";

  /** The part size, and the size above which a transfer goes in parts. */
  private static final int PART = 1024;

  private static final int SMALL = 100;
  private static final int SEVERAL_PARTS = 4 * PART + 100;

  /** Where an upload reads from: one per FilesExt upload overload. */
  enum Source {
    FILE,
    CHANNEL,
    STREAM
  }

  /** How a download is read. */
  enum Mode {
    STREAM,
    TO_FILE,
    PARALLEL
  }

  @TempDir Path tempDir;

  private static byte[] payload(int size) {
    byte[] data = new byte[size];
    new Random(size).nextBytes(data);
    return data;
  }

  private static FaultFunction down() {
    return FilesExtFakeServer.always(Fault.connection());
  }

  /** The workspace answers 403 to presigned transfers. */
  private static void presignedForbidden(FilesExtFakeServer.Config cfg) {
    for (String op : Arrays.asList("offload.get", "offload.part", "offload.single")) {
      cfg.faults.put(op, FilesExtFakeServer.always(Fault.status(403)));
    }
  }

  private static void presignedDown(FilesExtFakeServer.Config cfg) {
    cfg.faults.put("offload.get", down());
    cfg.faults.put("offload.part", down());
  }

  private static void workspaceDown(FilesExtFakeServer.Config cfg) {
    cfg.faults.put("floor.get", down());
    cfg.faults.put("floor.single", down());
  }

  private static void proxyDown(FilesExtFakeServer.Config cfg) {
    for (String op :
        Arrays.asList(
            "dp.initiate", "dp.part", "dp.complete", "dp.abort", "dp.single", "dp.get", "probe")) {
      cfg.faults.put(op, down());
    }
  }

  private static Map<String, Object> entry(
      String api, String version, String scheme, String host, boolean multipart) {
    Map<String, Object> entry = new LinkedHashMap<>();
    entry.put("api", api);
    if (version != null) {
      entry.put("api_version", version);
    }
    entry.put("scheme", scheme);
    entry.put("hostname", host);
    entry.put("multipart_upload_supported", multipart);
    return entry;
  }

  /** A server list: {@code first}, then presigned and the workspace on the workspace host. */
  private static List<Object> serverList(Map<String, Object> first) {
    List<Object> list = new ArrayList<>();
    if (first != null) {
      list.add(first);
    }
    list.add(entry("IO_OFFLOAD", null, "http", "localhost", true));
    list.add(entry("FILES_API", "2.0", "http", "localhost", false));
    return list;
  }

  private static List<Object> proxyFirst(FilesExtFakeServer.Config cfg) {
    return serverList(entry("FILES_API", "2.0", "http", cfg.storageProxyHost, true));
  }

  private static List<Object> rigFirst(FilesExtFakeServer.Config cfg) {
    return serverList(entry("FILES_API", "3.0", "https", cfg.rigHost, true));
  }

  /** A FilesExt over {@code fake}, with endpoint discovery on if the fake serves a list. */
  private FilesExt files(FilesExtFakeServer fake, boolean discovery) throws IOException {
    // Always a profile of the test's own, so that no developer's ~/.databrickscfg applies.
    Path profile =
        Files.write(
            tempDir.resolve("databrickscfg"),
            Arrays.asList(
                "[files]",
                "host = http://localhost",
                "experimental_files_ext_enable_endpoints_api = " + discovery));
    DatabricksConfig config =
        new DatabricksConfig()
            .setHost("http://localhost")
            .setCredentialsProvider(new DummyCredentialsProvider())
            .setHttpClient(fake)
            .setConfigFile(profile.toString())
            .setProfile("files");
    FilesExt files = new FilesExt(new ApiClient(config), config);
    files.tuning().timer = new FilesExtClientHarness.ConcurrentFakeTimer();
    files.tuning().minMultipartSize = PART;
    files.tuning().downloadPartSize = PART;
    files.tuning().downloadMinParallelSize = PART;
    return files;
  }

  private void upload(FilesExt files, Source source, boolean parallel, byte[] data)
      throws IOException {
    FilesExt.UploadOptions options =
        FilesExt.UploadOptions.builder().partSize(PART).useParallel(parallel).build();
    Path local = tempDir.resolve("source.bin");
    switch (source) {
      case FILE:
        Files.write(local, data);
        files.upload(PATH, local, options);
        break;
      case CHANNEL:
        Files.write(local, data);
        try (SeekableByteChannel channel = Files.newByteChannel(local, StandardOpenOption.READ)) {
          files.upload(PATH, channel, options);
        }
        break;
      default:
        try (InputStream in = new ByteArrayInputStream(data)) {
          files.upload(PATH, in, options);
        }
    }
  }

  /** Uploads {@code data} and returns the fake, after checking the requests broke no rule. */
  private FilesExtFakeServer uploaded(
      FilesExtFakeServer.Config cfg, Source source, boolean parallel, byte[] data)
      throws IOException {
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    upload(files(fake, cfg.endpoints != null), source, parallel, data);
    assertRulesKept(fake);
    return fake;
  }

  private static void assertRulesKept(FilesExtFakeServer fake) {
    assertNull(fake.credentialViolation());
    assertEquals(Collections.emptyList(), fake.violations());
  }

  static Stream<Arguments> sourcesAndModes() {
    List<Arguments> cases = new ArrayList<>();
    for (Source source : Source.values()) {
      cases.add(Arguments.of(source, false));
      cases.add(Arguments.of(source, true));
    }
    return cases.stream();
  }

  @ParameterizedTest
  @MethodSource("sourcesAndModes")
  void upload_storesSmallFilesOnTheWorkspace_andLargerOnesInPresignedParts(
      Source source, boolean parallel) throws IOException {
    for (int size : new int[] {0, SMALL, PART, SEVERAL_PARTS}) {
      byte[] data = payload(size);

      FilesExtFakeServer fake = uploaded(new FilesExtFakeServer.Config(), source, parallel, data);

      assertArrayEquals(data, fake.storedFile(), "size " + size);
      assertEquals(
          Collections.singletonList(size < PART ? "floor" : "offload"),
          fake.storedBy(),
          "size " + size);
    }
  }

  @ParameterizedTest
  @MethodSource("sourcesAndModes")
  void upload_presignedDownOrForbidden_theWorkspaceStoresIt(Source source, boolean parallel)
      throws IOException {
    byte[] data = payload(SEVERAL_PARTS);
    FilesExtFakeServer.Config down = new FilesExtFakeServer.Config();
    presignedDown(down);
    FilesExtFakeServer.Config forbidden = new FilesExtFakeServer.Config();
    presignedForbidden(forbidden);

    for (FilesExtFakeServer.Config cfg : Arrays.asList(down, forbidden)) {
      FilesExtFakeServer fake = uploaded(cfg, source, parallel, data);

      assertArrayEquals(data, fake.storedFile());
      assertEquals(Collections.singletonList("floor"), fake.storedBy());
    }
  }

  @ParameterizedTest
  @MethodSource("sourcesAndModes")
  void upload_everyEndpointDown_failsAndStoresNothing(Source source, boolean parallel)
      throws IOException {
    for (int size : new int[] {SMALL, SEVERAL_PARTS}) {
      FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
      presignedDown(cfg);
      workspaceDown(cfg);
      FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
      FilesExt files = files(fake, false);

      assertThrows(DatabricksException.class, () -> upload(files, source, parallel, payload(size)));

      assertNull(fake.storedFile(), "size " + size);
    }
  }

  @ParameterizedTest
  @MethodSource("sourcesAndModes")
  void upload_aPartFailingAfterTheUploadStarted_failsWithoutMovingToTheWorkspace(
      Source source, boolean parallel) throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.faults.put("offload.part", call -> call == 1 ? null : Fault.connection());
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake, false);

    assertThrows(
        DatabricksException.class, () -> upload(files, source, parallel, payload(SEVERAL_PARTS)));

    assertNull(fake.storedFile());
    assertEquals(Collections.singletonList("offload"), fake.endpointsTouched());
  }

  @ParameterizedTest
  @EnumSource(Source.class)
  void upload_withDiscovery_theServersFirstEndpointStoresIt(Source source) throws IOException {
    for (int size : new int[] {SMALL, SEVERAL_PARTS}) {
      byte[] data = payload(size);
      FilesExtFakeServer.Config proxy = new FilesExtFakeServer.Config();
      proxy.endpoints = proxyFirst(proxy);
      FilesExtFakeServer.Config rig = new FilesExtFakeServer.Config();
      rig.endpoints = rigFirst(rig);

      assertEquals(
          Collections.singletonList("dp"),
          uploaded(proxy, source, true, data).storedBy(),
          "size " + size);
      assertEquals(
          Collections.singletonList("rig"),
          uploaded(rig, source, true, data).storedBy(),
          "size " + size);
    }
  }

  @ParameterizedTest
  @EnumSource(Source.class)
  void upload_withDiscovery_theProxyDown_presignedOrTheWorkspaceStoresIt(Source source)
      throws IOException {
    for (int size : new int[] {SMALL, SEVERAL_PARTS}) {
      byte[] data = payload(size);
      FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
      cfg.endpoints = proxyFirst(cfg);
      proxyDown(cfg);

      FilesExtFakeServer fake = uploaded(cfg, source, true, data);

      assertArrayEquals(data, fake.storedFile(), "size " + size);
      assertEquals(
          Collections.singletonList(size < PART ? "floor" : "offload"),
          fake.storedBy(),
          "size " + size);
    }
  }

  private byte[] download(FilesExt files, Mode mode) throws IOException {
    if (mode == Mode.STREAM) {
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      try (InputStream in = files.download(new DownloadRequest().setFilePath(PATH)).getContents()) {
        byte[] buf = new byte[8192];
        for (int n; (n = in.read(buf)) >= 0; ) {
          out.write(buf, 0, n);
        }
      }
      return out.toByteArray();
    }
    Path destination = destination();
    files.downloadTo(
        PATH,
        destination,
        FilesExt.DownloadToOptions.builder().useParallel(mode == Mode.PARALLEL).build());
    return Files.readAllBytes(destination);
  }

  private Path destination() {
    return tempDir.resolve("downloaded.bin");
  }

  /** Downloads a file of {@code size} and returns the fake, after checking the bytes read. */
  private FilesExtFakeServer downloaded(FilesExtFakeServer.Config cfg, Mode mode, int size)
      throws IOException {
    byte[] data = payload(size);
    cfg.downloadContent = data;
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    Files.deleteIfExists(destination());

    assertArrayEquals(data, download(files(fake, cfg.endpoints != null), mode), "size " + size);

    assertRulesKept(fake);
    return fake;
  }

  /** The endpoint that served a download: the last one it reached. */
  private static String servedBy(FilesExtFakeServer fake) {
    List<String> touched = fake.endpointsTouched();
    return touched.get(touched.size() - 1);
  }

  @ParameterizedTest
  @EnumSource(Mode.class)
  void download_readsTheBytesFromPresigned(Mode mode) throws IOException {
    for (int size : new int[] {0, SMALL, PART, SEVERAL_PARTS}) {
      assertEquals(
          "offload",
          servedBy(downloaded(new FilesExtFakeServer.Config(), mode, size)),
          "size " + size);
    }
  }

  @ParameterizedTest
  @EnumSource(Mode.class)
  void download_presignedDownOrForbidden_theWorkspaceServesIt(Mode mode) throws IOException {
    FilesExtFakeServer.Config down = new FilesExtFakeServer.Config();
    presignedDown(down);
    FilesExtFakeServer.Config forbidden = new FilesExtFakeServer.Config();
    presignedForbidden(forbidden);

    assertEquals("floor", servedBy(downloaded(down, mode, SEVERAL_PARTS)));
    assertEquals("floor", servedBy(downloaded(forbidden, mode, SEVERAL_PARTS)));
  }

  @ParameterizedTest
  @EnumSource(Mode.class)
  void download_withDiscovery_theServersFirstEndpointServesIt(Mode mode) throws IOException {
    FilesExtFakeServer.Config proxy = new FilesExtFakeServer.Config();
    proxy.endpoints = proxyFirst(proxy);
    FilesExtFakeServer.Config rig = new FilesExtFakeServer.Config();
    rig.endpoints = rigFirst(rig);

    assertEquals("dp", servedBy(downloaded(proxy, mode, SEVERAL_PARTS)));
    assertEquals("rig", servedBy(downloaded(rig, mode, SEVERAL_PARTS)));
  }

  @ParameterizedTest
  @EnumSource(Mode.class)
  void download_forbiddenOnTheOnlyEndpoint_failsWithPermissionDenied(Mode mode) throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.endpoints = new ArrayList<>(serverList(null).subList(0, 1));
    presignedForbidden(cfg);
    cfg.downloadContent = payload(SEVERAL_PARTS);
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake, true);

    DatabricksException e = assertThrows(DatabricksException.class, () -> download(files, mode));

    assertTrue(hasCause(e, PermissionDenied.class), e.toString());
    if (mode != Mode.STREAM) {
      assertFalse(Files.exists(destination()));
    }
  }

  @ParameterizedTest
  @EnumSource(
      value = Mode.class,
      names = {"STREAM", "TO_FILE"})
  void download_brokenAndNotResumable_failsAndLeavesNoNewFile(Mode mode) throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.faults.put(
        "offload.get", call -> call == 1 ? Fault.breakAfter(PART + PART / 2) : Fault.connection());
    cfg.downloadContent = payload(SEVERAL_PARTS);
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake, false);

    if (mode == Mode.STREAM) {
      // Past the first byte, the stream's read throws, caused by the SDK error.
      IOException e = assertThrows(IOException.class, () -> download(files, mode));
      assertInstanceOf(DatabricksException.class, e.getCause());
    } else {
      assertThrows(DatabricksException.class, () -> download(files, mode));
      assertFalse(Files.exists(destination()));
    }
  }

  @Test
  void download_aRangeFailingAfterTheDownloadStarted_failsAndLeavesNoNewFile() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.faults.put("offload.get", call -> call == 1 ? null : Fault.connection());
    cfg.downloadContent = payload(SEVERAL_PARTS);
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = files(fake, false);

    assertThrows(DatabricksException.class, () -> download(files, Mode.PARALLEL));

    assertFalse(Files.exists(destination()));
  }

  private static boolean hasCause(Throwable error, Class<? extends Throwable> type) {
    for (Throwable t = error; t != null; t = t.getCause()) {
      if (type.isInstance(t)) {
        return true;
      }
    }
    return false;
  }
}

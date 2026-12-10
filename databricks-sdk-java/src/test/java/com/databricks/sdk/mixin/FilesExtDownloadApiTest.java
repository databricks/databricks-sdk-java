package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.error.platform.NotFound;
import com.databricks.sdk.mixin.FilesExtFakeServer.Fault;
import com.databricks.sdk.service.files.DownloadRequest;
import com.databricks.sdk.service.files.DownloadResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * FilesExt's download API: the override, downloadTo and its options, the local-file errors and the
 * off switch, against the {@link FilesExtFakeServer}.
 */
public class FilesExtDownloadApiTest {
  private static final String PATH = "/Volumes/catalog/schema/volume/file.bin";
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);

  @TempDir Path tempDir;

  private static DatabricksConfig config(FilesExtFakeServer fake) {
    return new DatabricksConfig()
        .setHost("http://localhost")
        .setCredentialsProvider(new DummyCredentialsProvider())
        .setHttpClient(fake);
  }

  /** A FilesExt with the extension over the fake, serving {@code content}, on a fake clock. */
  private static final class Rig {
    final FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    final FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    final FilesExt files;

    Rig(byte[] content) {
      cfg.downloadContent = content;
      DatabricksConfig config = config(fake);
      files = new FilesExt(new ApiClient(config), config);
      files.tuning().timer = new FilesExtClientHarness.ConcurrentFakeTimer();
      files.tuning().downloadPartSize = 4;
      files.tuning().downloadMinParallelSize = 4;
    }
  }

  private static byte[] readAll(InputStream in) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buffer = new byte[3];
    for (int n; (n = in.read(buffer)) >= 0; ) {
      out.write(buffer, 0, n);
    }
    return out.toByteArray();
  }

  private List<String> names() throws IOException {
    try (Stream<Path> files = Files.list(tempDir)) {
      return files.map(p -> p.getFileName().toString()).sorted().collect(Collectors.toList());
    }
  }

  @Test
  void overriddenDownload_streamsThroughTheExtension_withTheFirstEndpointsMetadata()
      throws IOException {
    Rig rig = new Rig(TEN);

    DownloadResponse response = rig.files.download(PATH);

    assertEquals(Long.valueOf(10), response.getContentLength());
    assertEquals("application/octet-stream", response.getContentType());
    assertEquals(rig.cfg.lastModified, response.getLastModified());
    try (InputStream in = response.getContents()) {
      assertArrayEquals(TEN, readAll(in));
    }
    assertEquals(Integer.valueOf(1), rig.fake.counts().get("offload.download-url"));
    assertEquals(Integer.valueOf(1), rig.fake.counts().get("offload.get"));
    assertEquals(Collections.emptyList(), rig.fake.violations());
  }

  @Test
  void overriddenDownload_resumesABreak_onTheSameEndpoint() throws IOException {
    Rig rig = new Rig(TEN);
    rig.cfg.faults.put("offload.get", FilesExtFakeServer.onCalls(Fault.breakAfter(4), 1));

    try (InputStream in =
        rig.files.download(new DownloadRequest().setFilePath(PATH)).getContents()) {
      assertArrayEquals(TEN, readAll(in));
    }

    assertEquals(Arrays.asList("", "bytes=4-"), rig.fake.ranges("offload"));
  }

  @Test
  void downloadTo_aNewFile_isWrittenWhole_andLeavesNoTempFile() throws IOException {
    Rig rig = new Rig(TEN);
    Path destination = tempDir.resolve("out.bin");

    rig.files.downloadTo(PATH, destination);

    assertArrayEquals(TEN, Files.readAllBytes(destination));
    assertEquals(Collections.singletonList("out.bin"), names());
    assertEquals(Collections.singletonList(""), rig.fake.ranges("offload"));
    assertNull(rig.fake.counts().get("workspace.head"));
  }

  @Test
  void downloadTo_inParallel_readsTheMetadata_andWritesRangesInPlace() throws IOException {
    Rig rig = new Rig(TEN);
    Path destination = tempDir.resolve("out.bin");

    rig.files.downloadTo(
        PATH,
        destination,
        FilesExt.DownloadToOptions.builder().useParallel(true).parallelism(2).build());

    assertArrayEquals(TEN, Files.readAllBytes(destination));
    assertEquals(Collections.singletonList("out.bin"), names());
    assertEquals(Integer.valueOf(1), rig.fake.counts().get("workspace.head"));
    List<String> ranges = rig.fake.ranges("offload");
    Collections.sort(ranges);
    assertEquals(Arrays.asList("bytes=0-3", "bytes=4-7", "bytes=8-9"), ranges);
  }

  static Stream<Arguments> parallelSplits() {
    String lastModified = "Thu, 28 Nov 2024 16:39:14 GMT";
    // A two-byte UTF-8 character across the boundary of the first two 4-byte ranges: the ranges
    // come back as stored, so it is split like any other file.
    byte[] json = "[\"a\u00e9\u00e9\"]".getBytes(UTF_8);
    List<String> tenInRanges = Arrays.asList("bytes=0-3", "bytes=4-7", "bytes=8-9");
    List<String> whole = Collections.singletonList("");
    return Stream.of(
        Arguments.of(
            "a file with a Last-Modified is split", TEN, null, lastModified, null, tenInRanges),
        Arguments.of("a file without one is downloaded whole", TEN, null, null, null, whole),
        Arguments.of(
            "a file within the threshold is downloaded whole", TEN, null, lastModified, 10, whole),
        Arguments.of(
            "a file stored as JSON is split",
            json,
            "application/json",
            lastModified,
            null,
            Arrays.asList("bytes=0-3", "bytes=4-7", "bytes=8-8")));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("parallelSplits")
  void downloadTo_inParallel_splitsAFileOnlyWhenItCanBePinnedAndIsOverTheThreshold(
      String name,
      byte[] content,
      String contentType,
      String lastModified,
      Integer minParallelSize,
      List<String> wantRanges)
      throws IOException {
    Rig rig = new Rig(content);
    if (contentType != null) {
      rig.cfg.downloadContentType = contentType;
    }
    rig.cfg.lastModified = lastModified;
    if (minParallelSize != null) {
      rig.files.tuning().downloadMinParallelSize = minParallelSize;
    }
    Path destination = tempDir.resolve("out.bin");

    rig.files.downloadTo(
        PATH,
        destination,
        FilesExt.DownloadToOptions.builder().useParallel(true).parallelism(2).build());

    List<String> ranges = rig.fake.ranges("offload");
    Collections.sort(ranges);
    assertEquals(
        Arrays.asList(true, wantRanges),
        Arrays.asList(Arrays.equals(content, Files.readAllBytes(destination)), ranges));
  }

  @Test
  void downloadTo_inParallel_toADevice_isSequential_withoutTheMetadata() {
    Path devNull = Paths.get("/dev/null");
    assumeTrue(Files.exists(devNull));
    Rig rig = new Rig(TEN);

    rig.files.downloadTo(
        PATH, devNull, FilesExt.DownloadToOptions.builder().useParallel(true).build());

    assertNull(rig.fake.counts().get("workspace.head"));
    assertEquals(Collections.singletonList(""), rig.fake.ranges("offload"));
  }

  @Test
  void downloadTo_withoutOverwrite_anExistingFile_failsBeforeAnyRequest() throws IOException {
    Rig rig = new Rig(TEN);
    Path destination = Files.write(tempDir.resolve("out.bin"), "old".getBytes(UTF_8));

    DatabricksException e =
        assertThrows(
            DatabricksException.class,
            () ->
                rig.files.downloadTo(
                    PATH,
                    destination,
                    FilesExt.DownloadToOptions.builder().overwrite(false).build()));

    assertTrue(e.getMessage().startsWith("IO error: "), e.getMessage());
    FileAlreadyExistsException cause =
        assertInstanceOf(FileAlreadyExistsException.class, e.getCause());
    assertEquals(destination.toString(), cause.getFile());
    assertEquals(Collections.emptyMap(), rig.fake.counts());
    assertArrayEquals("old".getBytes(UTF_8), Files.readAllBytes(destination));
  }

  @Test
  void downloadTo_aDirectory_failsBeforeAnyRequest() throws IOException {
    Rig rig = new Rig(TEN);
    Path directory = Files.createDirectory(tempDir.resolve("downloads"));

    DatabricksException e =
        assertThrows(DatabricksException.class, () -> rig.files.downloadTo(PATH, directory));

    FileSystemException cause = assertInstanceOf(FileSystemException.class, e.getCause());
    assertEquals(directory.toString(), cause.getFile());
    assertEquals("is a directory", cause.getReason());
    assertEquals(Collections.emptyMap(), rig.fake.counts());
    assertEquals(Collections.singletonList("downloads"), names());
  }

  @Test
  void downloadTo_anotherLocalFailure_carriesItsOriginalError() {
    Rig rig = new Rig(TEN);
    Path destination = tempDir.resolve("missing").resolve("out.bin");

    DatabricksException e =
        assertThrows(DatabricksException.class, () -> rig.files.downloadTo(PATH, destination));

    assertTrue(e.getMessage().startsWith("IO error: "), e.getMessage());
    assertInstanceOf(NoSuchFileException.class, e.getCause());
  }

  @Test
  void downloadTo_aRemoteError_isTheSdksOwn_andLeavesNoTempFile() throws IOException {
    Rig rig = new Rig(TEN);
    rig.cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(404)));
    rig.cfg.faults.put("floor.get", FilesExtFakeServer.always(Fault.status(404)));

    assertThrows(NotFound.class, () -> rig.files.downloadTo(PATH, tempDir.resolve("out.bin")));

    assertEquals(Collections.emptyList(), names());
  }

  @ParameterizedTest(name = "parallel={0}")
  @ValueSource(booleans = {false, true})
  void downloadTo_aNewFile_failingAfterTheFirstByte_leavesNothingBehind(boolean parallel)
      throws IOException {
    Rig rig = new Rig(TEN);
    // The first body breaks after a byte is written, and every later request is refused.
    rig.cfg.faults.put("offload.get", call -> call == 1 ? Fault.breakAfter(1) : Fault.status(403));

    assertThrows(
        DatabricksException.class,
        () ->
            rig.files.downloadTo(
                PATH,
                tempDir.resolve("out.bin"),
                FilesExt.DownloadToOptions.builder().useParallel(parallel).parallelism(2).build()));

    assertEquals(Collections.emptyList(), names());
  }

  @Test
  void downloadTo_inParallel_onWindows_isSequential() throws IOException {
    Rig rig = new Rig(TEN);
    Path destination = tempDir.resolve("out.bin");
    String osName = System.getProperty("os.name");
    System.setProperty("os.name", "Windows 11");
    try {
      rig.files.downloadTo(
          PATH, destination, FilesExt.DownloadToOptions.builder().useParallel(true).build());
    } finally {
      System.setProperty("os.name", osName);
    }

    assertArrayEquals(TEN, Files.readAllBytes(destination));
    assertNull(rig.fake.counts().get("workspace.head"));
    assertEquals(Collections.singletonList(""), rig.fake.ranges("offload"));
  }

  @Test
  void downloadTo_failingBeforeTheFirstByte_leavesAnExistingFileAsItWas() throws IOException {
    Rig rig = new Rig(TEN);
    rig.cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(404)));
    rig.cfg.faults.put("floor.get", FilesExtFakeServer.always(Fault.status(404)));
    Path destination = Files.write(tempDir.resolve("out.bin"), "old".getBytes(UTF_8));

    for (boolean parallel : new boolean[] {false, true}) {
      assertThrows(
          NotFound.class,
          () ->
              rig.files.downloadTo(
                  PATH,
                  destination,
                  FilesExt.DownloadToOptions.builder().useParallel(parallel).build()));
      assertArrayEquals("old".getBytes(UTF_8), Files.readAllBytes(destination));
    }
    assertEquals(Collections.singletonList("out.bin"), names());
  }

  @Test
  void downloadTo_aLocalWriteFailure_afterCommit_carriesItsOriginalError() {
    Path devFull = Paths.get("/dev/full");
    assumeTrue(Files.exists(devFull));
    Rig rig = new Rig(TEN);

    DatabricksException e =
        assertThrows(DatabricksException.class, () -> rig.files.downloadTo(PATH, devFull));

    assertTrue(e.getMessage().startsWith("IO error: "), e.getMessage());
    assertInstanceOf(IOException.class, e.getCause());
    // No endpoint would fix a local failure: the download raised rather than walked.
    assertNull(rig.fake.counts().get("floor.get"));
  }

  @Test
  void downloadTo_aDestinationOnAnotherFileSystem_isRejected() throws IOException {
    Path zip = tempDir.resolve("archive.zip");
    URI uri = URI.create("jar:" + zip.toUri());
    try (FileSystem zipFs =
        FileSystems.newFileSystem(uri, Collections.singletonMap("create", "true"))) {
      Rig rig = new Rig(TEN);

      assertThrows(
          IllegalArgumentException.class,
          () -> rig.files.downloadTo(PATH, zipFs.getPath("/out.bin")));
      assertEquals(Collections.emptyMap(), rig.fake.counts());
    }
  }

  @Test
  void offSwitchInTheProfile_downloadFallsBack_andDownloadToThrows() throws IOException {
    Path profiles =
        Files.write(
            tempDir.resolve("databrickscfg"),
            Arrays.asList(
                "[files]",
                "host = http://localhost",
                "token = dapi-test",
                "disable_experimental_files_api_client = true"));
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.downloadContent = TEN;
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    DatabricksConfig config =
        new DatabricksConfig()
            .setConfigFile(profiles.toString())
            .setProfile("files")
            .setHttpClient(fake);
    FilesExt files = new FilesExt(new ApiClient(config), config);

    try (InputStream in = files.download(PATH).getContents()) {
      assertArrayEquals(TEN, readAll(in));
    }
    // The generated single GET.
    assertEquals(Collections.singletonMap("floor.get", 1), fake.counts());

    UnsupportedOperationException e =
        assertThrows(
            UnsupportedOperationException.class,
            () -> files.downloadTo(PATH, tempDir.resolve("out.bin")));
    assertEquals(
        "Experimental files API features are disabled, downloadTo(String, Path,"
            + " DownloadToOptions) is not supported. Please use download instead.",
        e.getMessage());
    assertEquals(Collections.singletonMap("floor.get", 1), fake.counts());
    assertFalse(Files.exists(tempDir.resolve("out.bin")));
  }

  @Test
  void withoutTheExtension_bothUseTheGeneratedDownload() throws IOException {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.downloadContent = TEN;
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    FilesExt files = new FilesExt(new ApiClient(config(fake)));
    Path destination = tempDir.resolve("out.bin");

    try (InputStream in = files.download(PATH).getContents()) {
      assertArrayEquals(TEN, readAll(in));
    }
    files.downloadTo(PATH, destination);

    assertArrayEquals(TEN, Files.readAllBytes(destination));
    assertEquals(Collections.singletonMap("floor.get", 2), fake.counts());
    assertEquals(Collections.singletonList("out.bin"), names());
  }

  @Test
  void options_haveTheirDefaults_andBoundParallelism() {
    FilesExt.DownloadToOptions defaults = FilesExt.DownloadToOptions.builder().build();
    assertTrue(defaults.getOverwrite());
    assertFalse(defaults.getUseParallel());
    assertEquals(10, defaults.getParallelism());
    assertEquals(64, FilesExt.DownloadToOptions.builder().parallelism(64).build().getParallelism());
    for (int bad : new int[] {0, 65}) {
      IllegalArgumentException e =
          assertThrows(
              IllegalArgumentException.class,
              () -> FilesExt.DownloadToOptions.builder().parallelism(bad).build());
      assertEquals("parallelism must be between 1 and 64", e.getMessage());
    }
  }

  @Test
  void withoutTheExtension_aBrokenConnection_isTheSdksOwnError_andLeavesNoTempFile() {
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.downloadContent = TEN;
    cfg.faults.put("floor.get", FilesExtFakeServer.always(Fault.breakAfter(4)));
    FilesExt files = new FilesExt(new ApiClient(config(new FilesExtFakeServer(cfg))));

    DatabricksError e =
        assertThrows(
            DatabricksError.class, () -> files.downloadTo(PATH, tempDir.resolve("out.bin")));

    assertEquals("IO_ERROR", e.getErrorCode());
    assertTrue(e.getCause() instanceof IOException);
    assertFalse(Files.exists(tempDir.resolve("out.bin")));
  }
}

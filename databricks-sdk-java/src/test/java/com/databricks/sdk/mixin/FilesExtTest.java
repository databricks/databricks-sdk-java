package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import com.databricks.sdk.WorkspaceClient;
import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.core.logging.ILoggerFactory;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.core.logging.Slf4jLoggerFactory;
import com.databricks.sdk.core.utils.FakeTimer;
import com.databricks.sdk.service.files.DownloadRequest;
import com.databricks.sdk.service.files.FilesAPI;
import com.databricks.sdk.service.files.FilesService;
import com.databricks.sdk.service.files.UploadRequest;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * How a {@link FilesExt} is built decides whether it has the transfer extension, and with it the
 * single-attempt workspace client. The user's own client and config keep their retries either way.
 */
public class FilesExtTest {
  private static final String HOST = "http://localhost";
  private static final String FILE = "/Volumes/catalog/schema/volume/file.bin";
  private static final String FILES_PATH = "/api/2.0/fs/files" + FILE;

  @Test
  void builtWithTheConfig_sendsExtensionCallsOnce() {
    FakeServer server = new FakeServer();
    DatabricksConfig config = config(server);
    // What new WorkspaceClient(config) does, retries on as the user configured them.
    ApiClient apiClient = new ApiClient(config);
    int metadataFetches = server.metadataFetches();

    FilesExt files = new FilesExt(apiClient, config);
    server.answers(503, 200);

    assertTrue(files.hasTransferExtension());
    // Building it does not resolve the config again, which would fetch host metadata again.
    assertEquals(metadataFetches, server.metadataFetches());
    assertThrows(
        DatabricksError.class,
        () -> files.singleAttemptApiClient().execute(new Request("GET", FILES_PATH), Void.class));
    assertEquals(1, server.fileRequests());
    // The user's config still retries.
    assertFalse(config.getDisableRetries());
  }

  @Test
  void builtWithTheConfig_leavesTheUsersClientRetrying() throws IOException {
    FakeServer server = new FakeServer();
    DatabricksConfig config = config(server);
    ApiClient userClient = new ApiClient(config, new FakeTimer());
    new FilesExt(userClient, config);
    server.answers(503, 200);

    userClient.execute(new Request("GET", FILES_PATH), Void.class);

    assertEquals(2, server.fileRequests());
  }

  @Test
  void builtFromACustomApiClient_keepsTheGeneratedPathAndItsRetries() throws IOException {
    FakeServer server = new FakeServer();
    // A custom client, here with its own timer, which a FilesExt cannot copy without its retries.
    ApiClient custom = new ApiClient(config(server), new FakeTimer());
    FilesExt files = new FilesExt(custom);
    server.answers(503, 200);

    files.download(new DownloadRequest().setFilePath(FILE)).getContents().close();

    assertFalse(files.hasTransferExtension());
    // The generated download, retried once by the custom client's own retries.
    assertEquals(Collections.nCopies(2, "GET " + FILES_PATH), server.fileRequestLog());
  }

  @Test
  void builtOverAMock_callsTheMockAsBefore() {
    FilesService service = mock(FilesService.class);
    UploadRequest request =
        new UploadRequest().setFilePath(FILE).setContents(new ByteArrayInputStream(new byte[3]));

    FilesExt direct = new FilesExt(service);
    direct.upload(request);
    FilesExt.of(new WorkspaceClient(true).withFilesImpl(service)).upload(request);

    assertFalse(direct.hasTransferExtension());
    verify(service, times(2)).upload(request);
  }

  @Test
  void of_returnsTheFilesExtOfTheWorkspaceClient() {
    FilesExt files = new FilesExt(mock(FilesService.class));

    assertSame(files, FilesExt.of(new WorkspaceClient(true).withFilesAPI(files)));
  }

  static List<Arguments> of_rejects() {
    return Arrays.asList(
        Arguments.of(
            "a FilesAPI without a FilesService",
            (Supplier<WorkspaceClient>)
                () -> new WorkspaceClient(true).withFilesAPI(mock(FilesAPI.class)),
            "workspaceClient.files() has no FilesService; tests that call FilesExt.of(w) should"
                + " inject mock(FilesExt.class) with withFilesAPI"),
        Arguments.of(
            // WorkspaceClient(mock, apiClient) builds no services.
            "a WorkspaceClient without files",
            (Supplier<WorkspaceClient>)
                () -> new WorkspaceClient(true, new ApiClient(config(new FakeServer()))),
            "workspaceClient.files() is not set; set it with withFilesAPI or withFilesImpl"));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource
  void of_rejects(String name, Supplier<WorkspaceClient> workspaceClient, String message) {
    WorkspaceClient w = workspaceClient.get();

    IllegalStateException e = assertThrows(IllegalStateException.class, () -> FilesExt.of(w));

    assertEquals(message, e.getMessage());
  }

  @Test
  void builtWithAnotherConfig_hasNoExtensionAndWarns() {
    ApiClient apiClient = new ApiClient(config(new FakeServer()));
    DatabricksConfig other = config(new FakeServer());

    List<String> warnings =
        captureWarnings(() -> assertFalse(new FilesExt(apiClient, other).hasTransferExtension()));

    assertEquals(
        Collections.singletonList(
            "The Files transfer extension is off, using the generated upload and download: the"
                + " config is not the one the API client was built from: they have different HTTP"
                + " clients"),
        warnings);
  }

  @Test
  void builtWhenTheSingleAttemptClientCannotBeBuilt_hasNoExtensionAndWarns() {
    DatabricksConfig config = new FailsForFilesExtConfig();
    config
        .setHost(HOST)
        .setCredentialsProvider(new DummyCredentialsProvider())
        .setHttpClient(new FakeServer());
    ApiClient apiClient = new ApiClient(config);

    List<String> warnings =
        captureWarnings(() -> assertFalse(new FilesExt(apiClient, config).hasTransferExtension()));

    assertEquals(
        Collections.singletonList(
            "The Files transfer extension is off, using the generated upload and download: its"
                + " single-attempt API client could not be built: java.lang.IllegalStateException:"
                + " simulated failure building the single-attempt client"),
        warnings);
  }

  /** A config that fails only when FilesExt builds its single-attempt client from it. */
  static final class FailsForFilesExtConfig extends DatabricksConfig {
    @Override
    public Integer getDebugTruncateBytes() {
      for (StackTraceElement frame : new Throwable().getStackTrace()) {
        if (frame.getClassName().equals(FilesExt.class.getName())) {
          throw new IllegalStateException("simulated failure building the single-attempt client");
        }
      }
      return super.getDebugTruncateBytes();
    }
  }

  /** Runs {@code body} with a logger factory that records warnings, and returns them. */
  private static List<String> captureWarnings(Runnable body) {
    List<String> warnings = Collections.synchronizedList(new ArrayList<String>());
    LoggerFactory.setDefault(new CapturingLoggerFactory(warnings));
    try {
      body.run();
    } finally {
      LoggerFactory.setDefault(Slf4jLoggerFactory.INSTANCE);
    }
    return new ArrayList<>(warnings);
  }

  private static final class CapturingLoggerFactory implements ILoggerFactory {
    private final List<String> warnings;

    CapturingLoggerFactory(List<String> warnings) {
      this.warnings = warnings;
    }

    @Override
    public Logger getLogger(Class<?> type) {
      return getLogger(type.getName());
    }

    @Override
    public Logger getLogger(String name) {
      return new Logger() {
        @Override
        public void debug(String msg) {}

        @Override
        public void debug(String format, Object... args) {}

        @Override
        public void debug(Supplier<String> msgSupplier) {}

        @Override
        public void info(String msg) {}

        @Override
        public void info(String format, Object... args) {}

        @Override
        public void info(Supplier<String> msgSupplier) {}

        @Override
        public void warn(String msg) {
          warnings.add(msg);
        }

        @Override
        public void warn(String format, Object... args) {
          // Each {} takes the next argument, as SLF4J formats it.
          StringBuilder message = new StringBuilder();
          int from = 0;
          for (Object arg : args) {
            int at = format.indexOf("{}", from);
            if (at < 0) {
              break;
            }
            message.append(format, from, at).append(arg);
            from = at + 2;
          }
          warnings.add(message.append(format.substring(from)).toString());
        }

        @Override
        public void warn(Supplier<String> msgSupplier) {
          warnings.add(msgSupplier.get());
        }

        @Override
        public void error(String msg) {}

        @Override
        public void error(String format, Object... args) {}

        @Override
        public void error(Supplier<String> msgSupplier) {}
      };
    }
  }

  @Test
  void workspaceClient_buildsAFilesExtWithTheExtension() {
    WorkspaceClient w = new WorkspaceClient(config(new FakeServer()));

    assertTrue(w.files() instanceof FilesExt, w.files().getClass().getName());
    assertTrue(((FilesExt) w.files()).hasTransferExtension());
    assertSame(w.files(), FilesExt.of(w));
  }

  /** An upload whose data cannot be read: each row fails a different upload overload. */
  interface FailingUpload {
    void run(FilesExt files) throws IOException;
  }

  static Stream<Arguments> localReadFailures() {
    Path missing = Paths.get("does-not-exist", "file.bin");
    return Stream.of(
        Arguments.of(
            "upload(UploadRequest)",
            (FailingUpload)
                files ->
                    files.upload(
                        new UploadRequest()
                            .setFilePath(FilesExtClientHarness.PATH)
                            .setContents(new FailingStream())),
            Arrays.asList("IO_ERROR", 523, "IOException", "test read failure", true)),
        Arguments.of(
            "upload(String, InputStream)",
            (FailingUpload) files -> files.upload(FilesExtClientHarness.PATH, new FailingStream()),
            Arrays.asList("IO_ERROR", 523, "IOException", "test read failure", true)),
        Arguments.of(
            "upload(String, Path), a missing file",
            (FailingUpload) files -> files.upload(FilesExtClientHarness.PATH, missing),
            Arrays.asList("IO_ERROR", 523, "NoSuchFileException", missing.toString(), true)),
        Arguments.of(
            "upload(String, SeekableByteChannel), failing to read",
            (FailingUpload)
                files -> files.upload(FilesExtClientHarness.PATH, new FailingChannel(false)),
            Arrays.asList("IO_ERROR", 523, "IOException", "test read failure", true)),
        Arguments.of(
            "upload(String, SeekableByteChannel), failing to give its size",
            (FailingUpload)
                files -> files.upload(FilesExtClientHarness.PATH, new FailingChannel(true)),
            Arrays.asList("IO_ERROR", 523, "IOException", "test size failure", true)));
  }

  /**
   * A local read failure is a {@link DatabricksError}, as the generated upload reports it, so a
   * caller catching that type sees it whichever path the upload takes.
   */
  @ParameterizedTest(name = "{0}")
  @MethodSource("localReadFailures")
  void workspaceClient_aLocalReadFailure_isADatabricksError(
      String name, FailingUpload upload, List<Object> want) {
    // This fake reads each request body, as a server does: a small channel is read only then.
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
    FilesExt files = (FilesExt) new WorkspaceClient(config(fake)).files();

    DatabricksError e = assertThrows(DatabricksError.class, () -> upload.run(files));

    Throwable root = e;
    while (root.getCause() != null) {
      root = root.getCause();
    }
    assertEquals(
        want,
        Arrays.asList(
            e.getErrorCode(),
            e.getStatusCode(),
            root.getClass().getSimpleName(),
            root.getMessage(),
            fake.storedFile() == null));
  }

  private static final class FailingStream extends InputStream {
    @Override
    public int read() throws IOException {
      throw new IOException("test read failure");
    }
  }

  /** A channel of four bytes whose reads fail, or whose size does. */
  private static final class FailingChannel implements SeekableByteChannel {
    private final boolean failSize;
    private long position;

    FailingChannel(boolean failSize) {
      this.failSize = failSize;
    }

    @Override
    public int read(ByteBuffer dst) throws IOException {
      throw new IOException("test read failure");
    }

    @Override
    public int write(ByteBuffer src) {
      throw new UnsupportedOperationException();
    }

    @Override
    public long position() {
      return position;
    }

    @Override
    public SeekableByteChannel position(long newPosition) {
      position = newPosition;
      return this;
    }

    @Override
    public long size() throws IOException {
      if (failSize) {
        throw new IOException("test size failure");
      }
      return 4;
    }

    @Override
    public SeekableByteChannel truncate(long size) {
      throw new UnsupportedOperationException();
    }

    @Override
    public boolean isOpen() {
      return true;
    }

    @Override
    public void close() {}
  }

  @Test
  void workspaceClient_withTheDefaultHttpClient_buildsTheExtensionWithoutAWarning() {
    // No setHttpClient: the client the config builds is the one the API client sends through.
    DatabricksConfig config =
        new DatabricksConfig().setHost(HOST).setCredentialsProvider(new DummyCredentialsProvider());
    WorkspaceClient[] w = new WorkspaceClient[1];

    List<String> warnings = captureWarnings(() -> w[0] = new WorkspaceClient(config));

    assertTrue(((FilesExt) w[0].files()).hasTransferExtension());
    assertEquals(Collections.emptyList(), warnings);
  }

  @Test
  void workspaceClient_offSwitchInTheProfile_sendsTheGeneratedSingleRequests() throws IOException {
    Path profiles = Files.createTempFile("databrickscfg", "");
    try {
      Files.write(
          profiles,
          Arrays.asList(
              "[files]",
              "host = " + HOST,
              "token = dapi-test",
              "disable_experimental_files_api_client = true"));
      FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
      byte[] content = "0123456789".getBytes(UTF_8);
      cfg.downloadContent = content;
      FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
      WorkspaceClient w =
          new WorkspaceClient(
              new DatabricksConfig()
                  .setConfigFile(profiles.toString())
                  .setProfile("files")
                  .setHttpClient(fake));

      w.files()
          .upload(
              new UploadRequest()
                  .setFilePath(FilesExtClientHarness.PATH)
                  .setContents(new ByteArrayInputStream(content)));
      byte[] read;
      try (InputStream in = w.files().download(FilesExtClientHarness.PATH).getContents()) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[4];
        for (int n; (n = in.read(buffer)) >= 0; ) {
          out.write(buffer, 0, n);
        }
        read = out.toByteArray();
      }

      assertArrayEquals(content, read);
      assertArrayEquals(content, fake.storedFile());
      // One generated PUT and one GET: no endpoint discovery, presigned URL or multipart call.
      Map<String, Integer> expected = new TreeMap<>();
      expected.put("floor.get", 1);
      expected.put("floor.single", 1);
      assertEquals(expected, new TreeMap<>(fake.counts()));
    } finally {
      Files.delete(profiles);
    }
  }

  @Test
  void workspaceClient_isBuiltEvenIfTheExtensionCannotBe() {
    // Every WorkspaceClient builds a FilesExt; a failure in the extension must not fail the client.
    DatabricksConfig config = new FailsForFilesExtConfig();
    config
        .setHost(HOST)
        .setCredentialsProvider(new DummyCredentialsProvider())
        .setHttpClient(new FakeServer());

    List<String> warnings = new ArrayList<>();
    WorkspaceClient[] w = new WorkspaceClient[1];
    warnings.addAll(captureWarnings(() -> w[0] = new WorkspaceClient(config)));

    assertTrue(w[0].files() instanceof FilesExt, w[0].files().getClass().getName());
    assertFalse(((FilesExt) w[0].files()).hasTransferExtension());
    assertEquals(1, warnings.size(), warnings.toString());
  }

  @Test
  void workspaceClient_withFilesImpl_buildsAFilesExtOverTheMock() {
    FilesService service = mock(FilesService.class);

    WorkspaceClient w = new WorkspaceClient(true).withFilesImpl(service);

    assertTrue(w.files() instanceof FilesExt, w.files().getClass().getName());
    assertFalse(((FilesExt) w.files()).hasTransferExtension());
    assertSame(service, w.files().impl());
  }

  @Test
  void workspaceClient_keepsTheGeneratedSignatures() throws NoSuchMethodException {
    // Code compiled against files() returning FilesAPI, or calling withFilesAPI(FilesAPI), keeps
    // linking.
    assertEquals(FilesAPI.class, WorkspaceClient.class.getMethod("files").getReturnType());
    assertEquals(
        WorkspaceClient.class,
        WorkspaceClient.class.getMethod("withFilesAPI", FilesAPI.class).getReturnType());
  }

  private static DatabricksConfig config(HttpClient httpClient) {
    return new DatabricksConfig()
        .setHost(HOST)
        .setCredentialsProvider(new DummyCredentialsProvider())
        .setHttpClient(httpClient);
  }

  /**
   * Answers the Files API with queued statuses (200 once the queue is empty) and the host-metadata
   * request with 404, recording every request.
   */
  private static final class FakeServer implements HttpClient {
    private final Deque<Integer> statuses = new ArrayDeque<>();
    private final List<String> log = Collections.synchronizedList(new ArrayList<String>());

    void answers(Integer... queued) {
      Collections.addAll(statuses, queued);
    }

    int metadataFetches() {
      return Collections.frequency(log, "GET /.well-known/databricks-config");
    }

    List<String> fileRequestLog() {
      List<String> files = new ArrayList<>();
      synchronized (log) {
        for (String r : log) {
          if (r.contains("/api/2.0/fs/files")) {
            files.add(r);
          }
        }
      }
      return files;
    }

    int fileRequests() {
      return fileRequestLog().size();
    }

    @Override
    public Response execute(Request in) throws IOException {
      String path = in.getUri().getPath();
      log.add(in.getMethod() + " " + path);
      Integer status =
          path.startsWith("/api/2.0/fs/files") ? statuses.poll() : Integer.valueOf(404);
      int code = status == null ? 200 : status;
      String body =
          code == 200 ? "" : "{\"error_code\": \"TEMPORARILY_UNAVAILABLE\", \"message\": \"no\"}";
      Map<String, List<String>> headers =
          Collections.singletonMap("Content-Type", Collections.singletonList("application/json"));
      return new Response(
          in,
          in.getUri().toURL(),
          code,
          "status " + code,
          headers,
          new ByteArrayInputStream(body.getBytes(UTF_8)));
    }
  }
}

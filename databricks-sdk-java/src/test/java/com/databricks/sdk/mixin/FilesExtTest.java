package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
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
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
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

package com.databricks.sdk.mixin;

import com.databricks.sdk.WorkspaceClient;
import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.core.retry.NoRetryStrategyPicker;
import com.databricks.sdk.core.utils.SystemTimer;
import com.databricks.sdk.core.utils.Timer;
import com.databricks.sdk.service.files.DownloadRequest;
import com.databricks.sdk.service.files.DownloadResponse;
import com.databricks.sdk.service.files.FilesAPI;
import com.databricks.sdk.service.files.FilesService;
import com.databricks.sdk.service.files.GetMetadataResponse;
import com.databricks.sdk.service.files.UploadRequest;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.channels.Channels;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The Files API, with the client of the Files transfer extension. Use {@link #of(WorkspaceClient)}
 * to reach the methods that {@code workspaceClient.files()} does not declare. Its uploads send a
 * file of any size, in parts and in parallel, and its downloads resume a download that breaks off.
 * They go through the endpoints the workspace lists, such as the storage proxy and Files API 3.0,
 * or else through presigned URLs and the workspace's Files API.
 *
 * <p>The extension needs the client's {@link DatabricksConfig}. A {@code FilesExt} built with one
 * has a copy of the API client that sends each workspace call once, and retries the extension's
 * calls itself. A {@code FilesExt} built without one, from an {@link ApiClient} alone or from a
 * mock {@link FilesService}, has no extension: the classic {@link ApiClient} cannot be copied
 * without its retries.
 */
public class FilesExt extends FilesAPI {
  /**
   * The environment variable that turns the transfer extension off: the Files API then uses the
   * generated single-request upload and download, and the methods only {@code FilesExt} declares
   * throw.
   */
  static final String DISABLE_ENV = "DATABRICKS_DISABLE_EXPERIMENTAL_FILES_API_CLIENT";

  /**
   * The environment variable that turns endpoint discovery off when false; see {@link
   * #discoveryOn}.
   */
  static final String ENABLE_ENDPOINTS_ENV =
      "DATABRICKS_EXPERIMENTAL_FILES_EXT_ENABLE_ENDPOINTS_API";

  /**
   * The workspace API client the transfer extension sends through, one attempt per call, or null if
   * this {@code FilesExt} has no extension.
   */
  private final ApiClient singleAttemptApiClient;

  /** The resolved configuration of the extension, or null without one. */
  private final DatabricksConfig config;

  private final Tuning tuning = new Tuning();

  /**
   * Which endpoints keep failing, one per direction: an endpoint can fail downloads and still take
   * uploads, and the order decides how an upload sends its data (multipart or a single shot), not
   * only where.
   */
  private final FilesExtEndpointHealth downloadHealth =
      new FilesExtEndpointHealth(() -> tuning.clock, tuning);

  private final FilesExtEndpointHealth uploadHealth =
      new FilesExtEndpointHealth(() -> tuning.clock, tuning);

  /**
   * The endpoints, resolved on the first transfer: the list the workspace gives unless discovery is
   * turned off, otherwise the built-in order, presigned URLs then the workspace's Files API.
   */
  private volatile FilesExtEndpoints endpoints;

  /** A {@code FilesExt} without the transfer extension: see the class documentation. */
  public FilesExt(ApiClient apiClient) {
    super(apiClient);
    this.singleAttemptApiClient = null;
    this.config = null;
  }

  /**
   * A {@code FilesExt} with the transfer extension, as {@code WorkspaceClient} builds it; use
   * {@link #of(WorkspaceClient)} to get one. {@code config} must be the configuration {@code
   * apiClient} was built from, or the generated calls and the extension's would use different
   * clients.
   *
   * <p>It never throws for the extension, which must not fail what works without it. If {@code
   * config} gives another HTTP client than {@code apiClient} has, or its single-attempt client
   * cannot be built, it logs a warning and has no extension.
   */
  public FilesExt(ApiClient apiClient, DatabricksConfig config) {
    super(apiClient);
    this.singleAttemptApiClient = singleAttemptApiClientOrNull(apiClient, config);
    this.config = singleAttemptApiClient == null ? null : resolved(config);
  }

  /** A {@code FilesExt} over a mock, without the transfer extension. */
  public FilesExt(FilesService mock) {
    super(mock);
    this.singleAttemptApiClient = null;
    this.config = null;
  }

  /**
   * Returns {@code workspaceClient.files()} as a {@code FilesExt}: the same object if it is one,
   * otherwise one over the same {@link FilesService}, which has no transfer extension.
   */
  public static FilesExt of(WorkspaceClient workspaceClient) {
    FilesAPI files = workspaceClient.files();
    if (files == null) {
      throw new IllegalStateException(
          "workspaceClient.files() is not set; set it with withFilesAPI or withFilesImpl");
    }
    if (files instanceof FilesExt) {
      return (FilesExt) files;
    }
    FilesService service = files.impl();
    if (service == null) {
      throw new IllegalStateException(
          "workspaceClient.files() has no FilesService; tests that call FilesExt.of(w) should"
              + " inject mock(FilesExt.class) with withFilesAPI");
    }
    return new FilesExt(service);
  }

  /** Whether transfers use the extension rather than the generated single-request path. */
  boolean hasTransferExtension() {
    return singleAttemptApiClient != null;
  }

  /**
   * Whether the extension is turned off for this configuration: the hidden switch {@value
   * #DISABLE_ENV}, or its profile key, as the configuration reads them.
   */
  static boolean extensionDisabled(DatabricksConfig config) {
    return config.getDisableExperimentalFilesApiClient();
  }

  /**
   * Whether the extension asks the workspace for its endpoints: the hidden switch {@value
   * #ENABLE_ENDPOINTS_ENV}, or its profile key, on by default. The off switch wins: with the
   * extension off, nothing is asked. Read once, on the first transfer.
   */
  static boolean discoveryOn(DatabricksConfig config) {
    return config.getExperimentalFilesExtEnableEndpointsApi() && !extensionDisabled(config);
  }

  /** Whether this upload or download goes through the extension. */
  private boolean extensionOn() {
    return singleAttemptApiClient != null && !extensionDisabled(config);
  }

  /**
   * Uploads a file of any size: multipart, and in parallel unless turned off, retried and moved to
   * the next endpoint before commit. The contents are read once, and kept only as far as needed to
   * send them again: a parallel upload holds up to the parallelism times the part size in memory.
   * The contents are closed once the upload ends, whether it succeeds or fails, as the generated
   * upload closes them. Their size is unknown, so they are cut into 10 MiB parts: for a file over
   * about 100 GiB, use {@link #upload(String, Path, UploadOptions)} or a channel instead, whose
   * known size picks larger parts. With the extension off, or without it, this is the generated
   * single-request upload.
   */
  @Override
  public void upload(UploadRequest request) {
    InputStream contents = request.getContents();
    try {
      if (!extensionOn() || contents == null) {
        super.upload(request);
        return;
      }
      UploadOptions options = UploadOptions.builder().overwrite(request.getOverwrite()).build();
      transfer(request.getFilePath(), FilesExtUploadData.fromStream(contents), options);
    } finally {
      closeQuietly(contents);
    }
  }

  /**
   * Uploads a stream with the default options; see {@link #upload(String, InputStream,
   * UploadOptions)}.
   */
  public void upload(String filePath, InputStream contents) {
    upload(filePath, contents, UploadOptions.builder().build());
  }

  /**
   * Uploads a one-pass stream, read from where it is: the bytes are kept only as far as needed to
   * send them again, so a large stream is uploaded once it commits: a parallel upload holds up to
   * the parallelism times the part size in memory. The stream stays open whether the upload
   * succeeds or fails: the caller owns it and closes it. Its size is unknown, so it is cut into 10
   * MiB parts: for a file over about 100 GiB, upload a {@link Path} or a channel instead. With the
   * extension turned off, or without it, this is the generated single-request upload.
   */
  public void upload(String filePath, InputStream contents, UploadOptions options) {
    if (!extensionOn()) {
      generatedUpload(filePath, new NonClosingStream(contents), options);
      return;
    }
    transfer(filePath, FilesExtUploadData.fromStream(contents), options);
  }

  /**
   * Uploads a local file with the default options; see {@link #upload(String, Path,
   * UploadOptions)}.
   */
  public void upload(String filePath, Path source) {
    upload(filePath, source, UploadOptions.builder().build());
  }

  /**
   * Uploads a local file, read again from the start if the upload moves to another endpoint.
   *
   * @throws UnsupportedOperationException if the extension is turned off
   */
  public void upload(String filePath, Path source, UploadOptions options) {
    if (singleAttemptApiClient != null && extensionDisabled(config)) {
      throw new UnsupportedOperationException(
          "Experimental files API features are disabled, upload(String, Path, UploadOptions) is"
              + " not supported. Please use upload instead.");
    }
    if (singleAttemptApiClient == null) {
      try (InputStream in = Files.newInputStream(source)) {
        generatedUpload(filePath, in, options);
      } catch (IOException e) {
        throw localReadFailure(e);
      }
      return;
    }
    try {
      transfer(filePath, FilesExtUploadData.fromFile(source), options);
    } catch (IOException e) {
      throw localReadFailure(e);
    }
  }

  /**
   * Uploads a seekable channel with the default options; see {@link #upload(String,
   * SeekableByteChannel, UploadOptions)}.
   */
  public void upload(String filePath, SeekableByteChannel contents) {
    upload(filePath, contents, UploadOptions.builder().build());
  }

  /**
   * Uploads a seekable channel from its current position to its end, positioned there again if the
   * upload moves to another endpoint. The bytes before the position are not uploaded. The channel
   * stays open, at an unspecified position. With the extension turned off, or without it, this is
   * the generated single-request upload.
   */
  public void upload(String filePath, SeekableByteChannel contents, UploadOptions options) {
    if (!extensionOn()) {
      generatedUpload(filePath, new NonClosingStream(Channels.newInputStream(contents)), options);
      return;
    }
    try {
      transfer(filePath, FilesExtUploadData.fromChannel(contents), options);
    } catch (IOException e) {
      throw localReadFailure(e);
    }
  }

  /**
   * Downloads a file as a stream, read from the endpoints in order: a dropped connection resumes
   * from where it broke off, guarded by the file's {@code Last-Modified}, and an endpoint that
   * fails before the first byte gives way to the next. The metadata is the first answering
   * endpoint's. A failure to open the download throws the SDK error. Once the contents are
   * returned, a failure that ends the download is thrown from their {@code read} as an {@link
   * IOException} caused by the SDK error, or as an {@link java.io.InterruptedIOException} if the
   * reading thread was interrupted. Close the contents to release the connection. With the
   * extension off, or without it, this is the generated single request.
   */
  @Override
  public DownloadResponse download(DownloadRequest request) {
    if (!extensionOn()) {
      return super.download(request);
    }
    FilesExtDownload.WalkingDownloadStream stream = downloadStream(request.getFilePath());
    return new DownloadResponse()
        .setContentLength(stream.contentLengthOrNull())
        .setContentType(stream.contentTypeOrNull())
        .setLastModified(stream.lastModifiedOrNull())
        .setContents(stream);
  }

  /**
   * Downloads a file to a local path with the default options; see {@link #downloadTo(String, Path,
   * DownloadToOptions)}.
   */
  public void downloadTo(String filePath, Path destination) {
    downloadTo(filePath, destination, DownloadToOptions.builder().build());
  }

  /**
   * Downloads a file straight to a local path, of any size. A new destination is written to a temp
   * file next to it and moved into place once complete, so a failed download leaves nothing behind;
   * an existing one is written in place, and is left as it was if the download fails before its
   * first byte. With {@code useParallel}, a large file is downloaded in ranges on parallel threads.
   *
   * @throws DatabricksException "IO error: ..." for a local failure, caused by the {@code java.nio}
   *     exception: {@link FileAlreadyExistsException} when overwrite is off and the destination
   *     exists, or {@link FileSystemException} when it is a directory, both checked before any
   *     request; other local failures, such as a missing parent directory, may come after the
   *     metadata request of a parallel download
   * @throws UnsupportedOperationException if the extension is turned off
   */
  public void downloadTo(String filePath, Path destination, DownloadToOptions options) {
    if (singleAttemptApiClient != null && extensionDisabled(config)) {
      throw new UnsupportedOperationException(
          "Experimental files API features are disabled, downloadTo(String, Path,"
              + " DownloadToOptions) is not supported. Please use download instead.");
    }
    if (destination.getFileSystem() != FileSystems.getDefault()) {
      throw new IllegalArgumentException(
          "The destination must be on the default file system: " + destination);
    }
    try {
      // Best effort: nothing stops another writer from creating the file after this check.
      if (!options.overwrite && Files.exists(destination)) {
        throw new FileAlreadyExistsException(destination.toString());
      }
      if (Files.isDirectory(destination)) {
        throw new FileSystemException(destination.toString(), null, "is a directory");
      }
      if (singleAttemptApiClient == null) {
        generatedDownloadTo(filePath, destination, options);
      } else {
        transferTo(filePath, destination, options);
      }
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    } catch (UncheckedIOException e) {
      throw new DatabricksException("IO error: " + e.getCause().getMessage(), e.getCause());
    }
  }

  /** Downloads over the endpoint walk, in ranges if parallel. */
  private void transferTo(String filePath, Path destination, DownloadToOptions options)
      throws IOException {
    boolean parallel = options.useParallel;
    if (parallel && !FilesExtDownloadDestination.takesRanges(destination)) {
      LoggerFactory.getLogger(FilesExt.class)
          .debug("{} is not a regular file, so it is downloaded sequentially", destination);
      parallel = false;
    }
    if (parallel && System.getProperty("os.name", "").startsWith("Windows")) {
      LoggerFactory.getLogger(FilesExt.class)
          .warn(
              "Parallel download is not supported on Windows. Falling back to sequential download.");
      parallel = false;
    }
    List<FilesExtDownload.ByteRange> ranges =
        Collections.singletonList(new FilesExtDownload.ByteRange(0, null));
    Long size = null;
    String lastModified = null;
    if (parallel) {
      GetMetadataResponse metadata = getMetadata(filePath);
      lastModified = metadata.getLastModified();
      long partSize = tuning.downloadPartSize;
      Long length = metadata.getContentLength();
      // A file under the threshold, or that fits one range, is downloaded whole: a range covering
      // the whole file may be answered with 200 instead of 206. So is one without a Last-Modified:
      // its ranges could not be pinned to one version.
      if (length != null
          && length > Math.max(tuning.downloadMinParallelSize, partSize)
          && lastModified != null) {
        size = length;
        ranges = FilesExtDownload.splitIntoRanges(length, partSize);
      }
    }
    int parallelism = size == null ? 1 : options.parallelism;
    List<FilesExtDownload.ByteRange> chosen = ranges;
    String guard = lastModified;
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, size);
    try {
      FilesExtEndpointHealth.Order order = downloadHealth.order(transferEndpoints());
      FilesExtRetry.walkEndpoints(
          clientsFor(order.endpoints),
          (client, status) ->
              FilesExtDownload.downloadRanges(
                  client, status, filePath, chosen, guard, target, parallelism),
          () -> true,
          () -> {},
          FilesExtDownload.RETRIES_BEFORE_COMMIT,
          onDone(downloadHealth, order));
      target.finish();
    } catch (IOException | RuntimeException | Error e) {
      target.discard();
      throw e;
    }
  }

  /** Without the extension: the generated single request, written as the extension writes. */
  private void generatedDownloadTo(String filePath, Path destination, DownloadToOptions options)
      throws IOException {
    if (options.useParallel) {
      LoggerFactory.getLogger(FilesExt.class)
          .warn(
              "The Files transfer extension is off for this download, so it is one request: only"
                  + " the overwrite option applies");
    }
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, null);
    try {
      DownloadResponse response = super.download(new DownloadRequest().setFilePath(filePath));
      if (response.getContents() != null) {
        try (InputStream in = response.getContents()) {
          byte[] buffer = new byte[FilesExtDownload.READ_BUFFER_SIZE];
          long offset = 0;
          while (true) {
            int n;
            try {
              n = in.read(buffer);
            } catch (IOException e) {
              // The connection broke, not the local file: the SDK's own I/O error.
              throw FilesExtRetry.unwrap(e);
            }
            if (n < 0) {
              break;
            }
            target.writeAt(offset, buffer, n);
            offset += n;
          }
        }
      }
      target.finish();
    } catch (IOException | RuntimeException | Error e) {
      target.discard();
      throw e;
    }
  }

  /** Without the extension: the generated single-request upload, which only takes overwrite. */
  private void generatedUpload(String filePath, InputStream contents, UploadOptions options) {
    if (options.partSize != null || options.parallelism != null || !options.useParallel) {
      LoggerFactory.getLogger(FilesExt.class)
          .warn(
              "The Files transfer extension is off for this upload, so it is one request: only"
                  + " the overwrite option applies");
    }
    super.upload(
        new UploadRequest()
            .setFilePath(filePath)
            .setContents(contents)
            .setOverwrite(options.overwrite));
  }

  /** Uploads the data over the endpoint walk. */
  private void transfer(String filePath, FilesExtUploadData data, UploadOptions options) {
    FilesExtUploadPlan.PartSizing sizing;
    try {
      sizing = FilesExtUploadPlan.partSizing(data.sizeOrNull(), options.partSize);
    } catch (RuntimeException e) {
      closeQuietly(data);
      throw e;
    }
    Integer parallelism = parallelism(options, sizing.partSize);
    try {
      // The walk owns the data from here, and closes it.
      FilesExtUploadWalk.upload(
          () -> {
            List<FilesExtEndpoint> every = uploadEndpoints();
            FilesExtEndpointHealth.Order order = uploadHealth.order(every);
            return new FilesExtUploadWalk.Order(
                clientsFor(order.endpoints),
                order.endpoints.size(),
                every.size(),
                () -> clientsFor(every),
                onDone(uploadHealth, order));
          },
          data,
          filePath,
          options.overwrite,
          sizing.partSize,
          sizing.batchSize,
          options.useParallel,
          parallelism,
          tuning.minMultipartSize);
    } catch (IOException e) {
      throw localReadFailure(e);
    }
  }

  /**
   * The parts uploaded at once, or null for a sequential upload. An explicit parallelism is kept.
   * The default is capped so that at most {@link FilesExtUploadPlan#MAX_DEFAULT_BYTES_IN_FLIGHT} of
   * parts are held at once: a part is held in memory, and ten 1 GiB parts would need 10 GiB.
   */
  static Integer parallelism(UploadOptions options, int partSize) {
    if (!options.useParallel) {
      return null;
    }
    if (options.parallelism != null) {
      return options.parallelism;
    }
    long fit = FilesExtUploadPlan.MAX_DEFAULT_BYTES_IN_FLIGHT / partSize;
    return (int) Math.max(1, Math.min(FilesExtUploadPlan.DEFAULT_PARALLELISM, fit));
  }

  /**
   * A local failure to read the data to upload, as the generated upload reports one, so a caller
   * catching {@link DatabricksError} sees it through either path.
   */
  private static DatabricksError localReadFailure(IOException e) {
    return new DatabricksError("IO_ERROR", 523, e);
  }

  private static void closeQuietly(InputStream contentsOrNull) {
    if (contentsOrNull == null) {
      return;
    }
    try {
      contentsOrNull.close();
    } catch (IOException e) {
      LoggerFactory.getLogger(FilesExt.class).debug("Closing the upload contents failed: {}", e);
    }
  }

  private static void closeQuietly(FilesExtUploadData data) {
    try {
      data.close();
    } catch (IOException e) {
      LoggerFactory.getLogger(FilesExt.class).debug("Closing the upload source failed: {}", e);
    }
  }

  /**
   * The endpoints an upload walks, in order. A list with only IO_OFFLOAD gets the Files API on the
   * workspace host, which every workspace serves: small and empty files need a single shot, which
   * presigned URLs can't take.
   */
  List<FilesExtEndpoint> uploadEndpoints() {
    List<FilesExtEndpoint> list = transferEndpoints();
    boolean onlyOffload = true;
    for (FilesExtEndpoint e : list) {
      onlyOffload &= e.kind() == FilesExtEndpoint.Kind.IO_OFFLOAD;
    }
    if (onlyOffload) {
      list.add(
          new FilesExtEndpoint(
              FilesExtEndpoint.Kind.FILES_API_V2, FilesExtEndpoints.workspaceHost(config), false));
    }
    return list;
  }

  /** The endpoints a transfer walks, best first: a copy the caller may change. */
  List<FilesExtEndpoint> transferEndpoints() {
    FilesExtEndpoints current = endpoints;
    if (current == null) {
      synchronized (this) {
        if (endpoints == null) {
          endpoints = new FilesExtEndpoints(config, discoveryOn(config));
        }
        current = endpoints;
      }
    }
    return new ArrayList<>(current.resolve());
  }

  /**
   * One client per endpoint, built per transfer: the only place transfers branch on the endpoint
   * kind.
   */
  List<FilesExtEndpointClients.TransferClient> clientsFor(List<FilesExtEndpoint> list) {
    FilesExtEndpointClients.Transfer transfer =
        new FilesExtEndpointClients.Transfer(
            singleAttemptApiClient,
            workspaceResponses(),
            config.getHttpClient(),
            FilesExtEndpoints.workspaceHost(config),
            singleAttemptApiClient.workspaceId(),
            tuning.timer,
            tuning.clock,
            tuning.retryTimeout,
            config);
    List<FilesExtEndpointClients.TransferClient> clients = new ArrayList<>();
    for (FilesExtEndpoint endpoint : list) {
      switch (endpoint.kind()) {
        case IO_OFFLOAD:
          clients.add(new FilesExtPresigned.PresignedClient(transfer, endpoint));
          break;
        case FILES_API_V2:
          clients.add(new FilesExtEndpointClients.FilesApiClient(transfer, endpoint));
          break;
        case FILES_API_V3:
          clients.add(new FilesExtEndpointClients.FilesApiV3Client(transfer, endpoint));
          break;
        default:
          LoggerFactory.getLogger(FilesExt.class)
              .debug("Skipping {} at {}: no client for it", endpoint.kind(), endpoint.baseUrl());
      }
    }
    return clients;
  }

  /** The walking stream of a download, ordered and reported on by the download health. */
  private FilesExtDownload.WalkingDownloadStream downloadStream(String filePath) {
    FilesExtEndpointHealth.Order order = downloadHealth.order(transferEndpoints());
    return new FilesExtDownload.WalkingDownloadStream(
        clientsFor(order.endpoints), filePath, onDone(downloadHealth, order));
  }

  /**
   * The callback that feeds a finished transfer back to the endpoint health it was ordered by: a
   * failure for each endpoint it walked past, a success for the one that took it, and the probes of
   * the endpoints it never tried handed back.
   */
  private static <C> FilesExtRetry.OnTransferDone<C> onDone(
      FilesExtEndpointHealth health, FilesExtEndpointHealth.Order order) {
    return (walkedPast, tried) -> {
      // Reported after the transfer committed, so it never throws for a client it can't map.
      for (C client : walkedPast) {
        FilesExtEndpoint endpoint = endpointOf(client);
        if (endpoint != null) {
          health.recordFailure(endpoint, order.probes.get(endpoint));
        }
      }
      FilesExtEndpoint took = endpointOf(tried.get(tried.size() - 1));
      if (took != null) {
        health.recordSuccess(took);
      }
      Set<FilesExtEndpoint> triedEndpoints = new HashSet<>();
      for (C client : tried) {
        triedEndpoints.add(endpointOf(client));
      }
      for (Map.Entry<FilesExtEndpoint, Long> probe : order.probes.entrySet()) {
        if (!triedEndpoints.contains(probe.getKey())) {
          health.returnProbe(probe.getKey(), probe.getValue());
        }
      }
    };
  }

  /** The endpoint a client serves: every client clientsFor builds serves one listed endpoint. */
  private static FilesExtEndpoint endpointOf(Object client) {
    return client instanceof FilesExtEndpointClients.TransferClient
        ? ((FilesExtEndpointClients.TransferClient) client).endpoint()
        : null;
  }

  FilesExtEndpointHealth downloadHealth() {
    return downloadHealth;
  }

  FilesExtEndpointHealth uploadHealth() {
    return uploadHealth;
  }

  /** The extension's internal tunables, which tests set. */
  Tuning tuning() {
    return tuning;
  }

  /** The transfer defaults and the clock, as internal tunables. */
  static final class Tuning implements FilesExtEndpointHealth.Thresholds {
    volatile Timer timer = new SystemTimer();
    volatile Clock clock = Clock.systemUTC();
    volatile Duration retryTimeout = Duration.ofSeconds(300);
    volatile int minMultipartSize = FilesExtUploadPlan.MIN_MULTIPART_SIZE;
    // The range size of a parallel download, and the smallest file downloaded in parallel.
    volatile long downloadPartSize = 10L * 1024 * 1024;
    volatile long downloadMinParallelSize = 50L * 1024 * 1024;
    // When to skip an endpoint that keeps failing, and its first and longest cool-off; 0 turns
    // skipping off.
    volatile int skipAfterFailures = 3;
    volatile Duration skipInitialCoolOff = Duration.ofMinutes(2);
    volatile Duration skipMaxCoolOff = Duration.ofMinutes(30);

    @Override
    public int skipAfterFailures() {
      return skipAfterFailures;
    }

    @Override
    public Duration initialCoolOff() {
      return skipInitialCoolOff;
    }

    @Override
    public Duration maxCoolOff() {
      return skipMaxCoolOff;
    }
  }

  /**
   * The options of an upload: overwrite, part size, and parallel parts, which are on by default.
   */
  public static final class UploadOptions {
    final Boolean overwrite;
    final Integer partSize;
    final boolean useParallel;
    final Integer parallelism;

    private UploadOptions(Builder b) {
      this.overwrite = b.overwrite;
      this.partSize = b.partSize;
      this.useParallel = b.useParallel;
      this.parallelism = b.parallelism;
    }

    public static Builder builder() {
      return new Builder();
    }

    /** Whether an existing file is replaced, or null for the server's default. */
    public Boolean getOverwrite() {
      return overwrite;
    }

    /** The part size in bytes, or null to pick one from the size. */
    public Integer getPartSize() {
      return partSize;
    }

    public boolean getUseParallel() {
      return useParallel;
    }

    /** The number of parallel parts, or null for the default of 10. */
    public Integer getParallelism() {
      return parallelism;
    }

    public static final class Builder {
      private Boolean overwrite;
      private Integer partSize;
      private boolean useParallel = true;
      private Integer parallelism;

      private Builder() {}

      public Builder overwrite(Boolean overwrite) {
        this.overwrite = overwrite;
        return this;
      }

      /** At most 1 GiB, the largest part a Java array holds. */
      public Builder partSize(int partSize) {
        this.partSize = partSize;
        return this;
      }

      public Builder useParallel(boolean useParallel) {
        this.useParallel = useParallel;
        return this;
      }

      public Builder parallelism(int parallelism) {
        this.parallelism = parallelism;
        return this;
      }

      /**
       * @throws IllegalArgumentException if parallelism is set without parallel parts, or is not
       *     positive
       */
      public UploadOptions build() {
        if (parallelism != null && !useParallel) {
          throw new IllegalArgumentException("parallelism can only be set if useParallel is true");
        }
        if (parallelism != null && parallelism < 1) {
          throw new IllegalArgumentException("parallelism must be positive: " + parallelism);
        }
        if (partSize != null) {
          // The same check as the upload's, so that an upload without the extension rejects it too.
          FilesExtUploadPlan.partSizing(null, partSize);
        }
        return new UploadOptions(this);
      }
    }
  }

  /**
   * The options of a download to a local path: overwrite, on by default, and parallel ranges, off
   * by default.
   */
  public static final class DownloadToOptions {
    /** The parallelism of a parallel download that sets none. */
    static final int DEFAULT_PARALLELISM = 10;

    static final int MAX_PARALLELISM = 64;

    final boolean overwrite;
    final boolean useParallel;
    final int parallelism;

    private DownloadToOptions(Builder b) {
      this.overwrite = b.overwrite;
      this.useParallel = b.useParallel;
      this.parallelism = b.parallelism;
    }

    public static Builder builder() {
      return new Builder();
    }

    /** Whether an existing destination is replaced; true by default. */
    public boolean getOverwrite() {
      return overwrite;
    }

    public boolean getUseParallel() {
      return useParallel;
    }

    /** The number of parallel ranges, 10 by default. */
    public int getParallelism() {
      return parallelism;
    }

    public static final class Builder {
      private boolean overwrite = true;
      private boolean useParallel;
      private int parallelism = DEFAULT_PARALLELISM;

      private Builder() {}

      public Builder overwrite(boolean overwrite) {
        this.overwrite = overwrite;
        return this;
      }

      public Builder useParallel(boolean useParallel) {
        this.useParallel = useParallel;
        return this;
      }

      /** From 1 to 64. */
      public Builder parallelism(int parallelism) {
        this.parallelism = parallelism;
        return this;
      }

      /**
       * @throws IllegalArgumentException if parallelism is not between 1 and 64
       */
      public DownloadToOptions build() {
        if (parallelism < 1 || parallelism > MAX_PARALLELISM) {
          throw new IllegalArgumentException("parallelism must be between 1 and 64");
        }
        return new DownloadToOptions(this);
      }
    }
  }

  /** A stream over the caller's channel whose close leaves the channel open. */
  private static final class NonClosingStream extends FilterInputStream {
    NonClosingStream(InputStream in) {
      super(in);
    }

    @Override
    public void close() {}
  }

  /** The workspace API client of the transfer extension, or null without one. */
  ApiClient singleAttemptApiClient() {
    return singleAttemptApiClient;
  }

  /** What the single-attempt workspace client's responses said, or null without the extension. */
  FilesExtResponseRecorder workspaceResponses() {
    return singleAttemptApiClient == null
        ? null
        : (FilesExtResponseRecorder) singleAttemptApiClient.getHttpClient();
  }

  /**
   * A copy of the API client {@code config} gives that sends each call once. The user's own client
   * and config keep their retries.
   */
  private static ApiClient singleAttemptApiClientOrNull(
      ApiClient apiClient, DatabricksConfig config) {
    try {
      DatabricksConfig resolved = resolved(config);
      if (apiClient.getHttpClient() != resolved.getHttpClient()) {
        warnWithoutExtension(
            "the config is not the one the API client was built from: they have different HTTP"
                + " clients");
        return null;
      }
      return singleAttemptApiClient(resolved);
    } catch (RuntimeException e) {
      warnWithoutExtension("its single-attempt API client could not be built: " + e);
      return null;
    }
  }

  private static void warnWithoutExtension(String reason) {
    // Looked up here, not held in a field, so that the logger factory in use applies.
    LoggerFactory.getLogger(FilesExt.class)
        .warn(
            "The Files transfer extension is off, using the generated upload and download: {}",
            reason);
  }

  private static ApiClient singleAttemptApiClient(DatabricksConfig resolved) {
    return new ApiClient.Builder()
        .withDatabricksConfig(resolved)
        .withHttpClient(new FilesExtResponseRecorder(resolved.getHttpClient()))
        .withRetryStrategyPicker(new NoRetryStrategyPicker())
        .build();
  }

  private static DatabricksConfig resolved(DatabricksConfig config) {
    // ApiClient(config) has resolved it already; resolving again would fetch host metadata again.
    return config.getHttpClient() == null ? config.resolve() : config;
  }
}

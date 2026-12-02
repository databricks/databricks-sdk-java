package com.databricks.sdk.mixin;

import com.databricks.sdk.WorkspaceClient;
import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.core.retry.NoRetryStrategyPicker;
import com.databricks.sdk.service.files.FilesAPI;
import com.databricks.sdk.service.files.FilesService;

/**
 * The Files API, with the client of the Files transfer extension. Use {@link #of(WorkspaceClient)}
 * to reach the methods that {@code workspaceClient.files()} does not declare. Upload and download
 * are the generated single-request calls.
 *
 * <p>The extension needs the client's {@link DatabricksConfig}. A {@code FilesExt} built with one
 * has a copy of the API client that sends each workspace call once. A {@code FilesExt} built
 * without one, from an {@link ApiClient} alone or from a mock {@link FilesService}, has no
 * extension: the classic {@link ApiClient} cannot be copied without its retries.
 */
public class FilesExt extends FilesAPI {
  /**
   * The workspace API client the transfer extension sends through, one attempt per call, or null if
   * this {@code FilesExt} has no extension.
   */
  private final ApiClient singleAttemptApiClient;

  /** A {@code FilesExt} without the transfer extension: see the class documentation. */
  public FilesExt(ApiClient apiClient) {
    super(apiClient);
    this.singleAttemptApiClient = null;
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
  }

  /** A {@code FilesExt} over a mock, without the transfer extension. */
  public FilesExt(FilesService mock) {
    super(mock);
    this.singleAttemptApiClient = null;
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

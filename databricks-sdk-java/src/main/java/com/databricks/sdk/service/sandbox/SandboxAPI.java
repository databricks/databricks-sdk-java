// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.sandbox;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * Create, manage, and control the lifecycle of sandboxes -- isolated, pre-configured, low-latency
 * Serverless compute environments for running code.
 */
@Generated
public class SandboxAPI {
  private static final Logger LOG = LoggerFactory.getLogger(SandboxAPI.class);

  private final SandboxService impl;

  /** Regular-use constructor */
  public SandboxAPI(ApiClient apiClient) {
    impl = new SandboxImpl(apiClient);
  }

  /** Constructor for mocks */
  public SandboxAPI(SandboxService mock) {
    impl = mock;
  }

  /** Creates a directory, including missing parent directories by default. */
  public CreateDirectoryResponse createDirectory(CreateDirectoryRequest request) {
    return impl.createDirectory(request);
  }

  /**
   * Creates a sandbox with the given `sandbox_id` and starts provisioning it asynchronously. The
   * response includes the sandbox's current state in `status.state`. If the state is
   * `SANDBOX_STATE_RUNNING`, you can run commands immediately. If the state is
   * `SANDBOX_STATE_PENDING`, you can poll GetSandbox to check when the sandbox is running. A
   * sandbox that fails to provision ends in `SANDBOX_STATE_STOPPED`. Returns ALREADY_EXISTS if a
   * sandbox with the same ID already exists in the workspace.
   */
  public Sandbox createSandbox(CreateSandboxRequest request) {
    return impl.createSandbox(request);
  }

  /**
   * Deletes a file or directory. Set `recursive` to delete a non-empty directory. Succeeds if the
   * file or directory does not exist.
   */
  public DeletePathResponse deletePath(DeletePathRequest request) {
    return impl.deletePath(request);
  }

  public void deleteSandbox(String name) {
    deleteSandbox(new DeleteSandboxRequest().setName(name));
  }

  /**
   * Deletes a sandbox, including the data in its home directory. A pending or running sandbox is
   * stopped first and is removed once the teardown completes, after which GetSandbox returns
   * NOT_FOUND. Deleting a sandbox that is already being deleted succeeds.
   */
  public void deleteSandbox(DeleteSandboxRequest request) {
    impl.deleteSandbox(request);
  }

  public DownloadFileResponse downloadFile(String parent, String path) {
    return downloadFile(new DownloadFileRequest().setParent(parent).setPath(path));
  }

  /**
   * Downloads a file as raw bytes. Supports byte ranges and conditional requests. Stopped sandboxes
   * with persistence enabled start automatically. Symbolic links are followed.
   */
  public DownloadFileResponse downloadFile(DownloadFileRequest request) {
    return impl.downloadFile(request);
  }

  /**
   * Runs a command in the sandbox and blocks until it exits, returning the captured stdout, stderr
   * and exit code in a single response.
   *
   * <p>Captures the first 512 KiB of stdout and stderr independently, measured as raw bytes before
   * UTF-8 conversion. Excess output is discarded and truncated is set without stopping the command.
   *
   * <p>Requests are limited to 55 seconds. Use streaming command execution for longer-running
   * commands.
   */
  public ExecuteCommandSyncResponse executeCommandSync(ExecuteCommandSyncRequest request) {
    return impl.executeCommandSync(request);
  }

  public GetMetadataResponse getMetadata(String parent, String path) {
    return getMetadata(new GetMetadataRequest().setParent(parent).setPath(path));
  }

  /** Gets file or directory metadata. For a symbolic link, returns the link's own metadata. */
  public GetMetadataResponse getMetadata(GetMetadataRequest request) {
    return impl.getMetadata(request);
  }

  public Sandbox getSandbox(String name) {
    return getSandbox(new GetSandboxRequest().setName(name));
  }

  /** Retrieves a Sandbox by name. */
  public Sandbox getSandbox(GetSandboxRequest request) {
    return impl.getSandbox(request);
  }

  public ListCommandsResponse listCommands(String parent) {
    return listCommands(new ListCommandsRequest().setParent(parent));
  }

  /** Lists the tracked command executions (running and completed) in a sandbox, newest first. */
  public ListCommandsResponse listCommands(ListCommandsRequest request) {
    return impl.listCommands(request);
  }

  public Iterable<SandboxFileInfo> listDirectoryContents(String parent, String path) {
    return listDirectoryContents(
        new ListDirectoryContentsRequest().setParent(parent).setPath(path));
  }

  /**
   * Lists a directory's immediate children in UTF-8 name order. Later pages may reflect concurrent
   * changes.
   */
  public Iterable<SandboxFileInfo> listDirectoryContents(ListDirectoryContentsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listDirectoryContents,
        ListDirectoryContentsResponse::getContents,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Lists the sandboxes in the workspace that are visible to the caller, including stopped
   * sandboxes. Sandboxes that are being deleted are not returned.
   */
  public Iterable<Sandbox> listSandboxes(ListSandboxesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listSandboxes,
        ListSandboxesResponse::getSandboxes,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Renames a file or directory. The destination must not exist and must be on the same filesystem.
   */
  public RenamePathResponse renamePath(RenamePathRequest request) {
    return impl.renamePath(request);
  }

  /**
   * Starts a stopped sandbox with persistence enabled, restoring its home directory. Call
   * GetSandbox until the state is `SANDBOX_STATE_RUNNING` or, if startup fails,
   * `SANDBOX_STATE_STOPPED`.
   */
  public Sandbox startSandbox(StartSandboxRequest request) {
    return impl.startSandbox(request);
  }

  /**
   * Stops a sandbox with persistence enabled, preserving its home directory for the next start.
   * Other local changes are discarded. Call GetSandbox until the state is `SANDBOX_STATE_STOPPED`.
   * Succeeds if the sandbox is already stopped or stopping.
   */
  public Sandbox stopSandbox(StopSandboxRequest request) {
    return impl.stopSandbox(request);
  }

  /**
   * Updates mutable fields on an existing Sandbox. Allowlisted update_mask paths today:
   * display_name, spec.compute.inactivity_timeout. Returns INVALID_PARAMETER_VALUE for empty masks
   * or unknown paths; NOT_FOUND if the sandbox does not exist.
   */
  public Sandbox updateSandbox(UpdateSandboxRequest request) {
    return impl.updateSandbox(request);
  }

  /**
   * Uploads raw bytes to a file, creating missing parent directories and replacing existing
   * contents by default. Stopped sandboxes with persistence enabled start automatically. Returns
   * 201 Created for a new file or 204 No Content for a replacement.
   */
  public void uploadFile(UploadFileRequest request) {
    impl.uploadFile(request);
  }

  public SandboxService impl() {
    return impl;
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.sandbox;

import com.databricks.sdk.support.Generated;

/**
 * Create, manage, and control the lifecycle of sandboxes -- isolated, pre-configured, low-latency
 * Serverless compute environments for running code.
 *
 * <p>This is the high-level interface, that contains generated methods.
 *
 * <p>Evolving: this interface is under development. Method signatures may change.
 */
@Generated
public interface SandboxService {
  /** Creates a directory, including missing parent directories by default. */
  CreateDirectoryResponse createDirectory(CreateDirectoryRequest createDirectoryRequest);

  /**
   * Creates a sandbox with the given `sandbox_id` and starts provisioning it asynchronously. The
   * response includes the sandbox's current state in `status.state`. If the state is
   * `SANDBOX_STATE_RUNNING`, you can run commands immediately. If the state is
   * `SANDBOX_STATE_PENDING`, you can poll GetSandbox to check when the sandbox is running. A
   * sandbox that fails to provision ends in `SANDBOX_STATE_STOPPED`. Returns ALREADY_EXISTS if a
   * sandbox with the same ID already exists in the workspace.
   */
  Sandbox createSandbox(CreateSandboxRequest createSandboxRequest);

  /**
   * Deletes a file or directory. Set `recursive` to delete a non-empty directory. Succeeds if the
   * file or directory does not exist.
   */
  DeletePathResponse deletePath(DeletePathRequest deletePathRequest);

  /**
   * Deletes a sandbox, including the data in its home directory. A pending or running sandbox is
   * stopped first and is removed once the teardown completes, after which GetSandbox returns
   * NOT_FOUND. Deleting a sandbox that is already being deleted succeeds.
   */
  void deleteSandbox(DeleteSandboxRequest deleteSandboxRequest);

  /**
   * Downloads a file as raw bytes. Supports byte ranges and conditional requests. Stopped sandboxes
   * with persistence enabled start automatically. Symbolic links are followed.
   */
  DownloadFileResponse downloadFile(DownloadFileRequest downloadFileRequest);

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
  ExecuteCommandSyncResponse executeCommandSync(
      ExecuteCommandSyncRequest executeCommandSyncRequest);

  /** Gets file or directory metadata. For a symbolic link, returns the link's own metadata. */
  GetMetadataResponse getMetadata(GetMetadataRequest getMetadataRequest);

  /** Retrieves a Sandbox by name. */
  Sandbox getSandbox(GetSandboxRequest getSandboxRequest);

  /** Lists the tracked command executions (running and completed) in a sandbox, newest first. */
  ListCommandsResponse listCommands(ListCommandsRequest listCommandsRequest);

  /**
   * Lists a directory's immediate children in UTF-8 name order. Later pages may reflect concurrent
   * changes.
   */
  ListDirectoryContentsResponse listDirectoryContents(
      ListDirectoryContentsRequest listDirectoryContentsRequest);

  /**
   * Lists the sandboxes in the workspace that are visible to the caller, including stopped
   * sandboxes. Sandboxes that are being deleted are not returned.
   */
  ListSandboxesResponse listSandboxes(ListSandboxesRequest listSandboxesRequest);

  /**
   * Renames a file or directory. The destination must not exist and must be on the same filesystem.
   */
  RenamePathResponse renamePath(RenamePathRequest renamePathRequest);

  /**
   * Starts a stopped sandbox with persistence enabled, restoring its home directory. Call
   * GetSandbox until the state is `SANDBOX_STATE_RUNNING` or, if startup fails,
   * `SANDBOX_STATE_STOPPED`.
   */
  Sandbox startSandbox(StartSandboxRequest startSandboxRequest);

  /**
   * Stops a sandbox with persistence enabled, preserving its home directory for the next start.
   * Other local changes are discarded. Call GetSandbox until the state is `SANDBOX_STATE_STOPPED`.
   * Succeeds if the sandbox is already stopped or stopping.
   */
  Sandbox stopSandbox(StopSandboxRequest stopSandboxRequest);

  /**
   * Updates mutable fields on an existing Sandbox. Allowlisted update_mask paths today:
   * display_name, spec.compute.inactivity_timeout. Returns INVALID_PARAMETER_VALUE for empty masks
   * or unknown paths; NOT_FOUND if the sandbox does not exist.
   */
  Sandbox updateSandbox(UpdateSandboxRequest updateSandboxRequest);

  /**
   * Uploads raw bytes to a file, creating missing parent directories and replacing existing
   * contents by default. Stopped sandboxes with persistence enabled start automatically. Returns
   * 201 Created for a new file or 204 No Content for a replacement.
   */
  void uploadFile(UploadFileRequest uploadFileRequest);
}

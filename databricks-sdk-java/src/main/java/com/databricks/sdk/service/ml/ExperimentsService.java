// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;

/**
 * Experiments are the primary unit of organization in MLflow; all MLflow runs belong to an
 * experiment. Each experiment lets you visualize, search, and compare runs, as well as download run
 * artifacts or metadata for analysis in other tools. Experiments are maintained in a Databricks
 * hosted MLflow tracking server.
 *
 * <p>Experiments are located in the workspace file tree. You manage experiments using the same
 * tools you use to manage other workspace objects such as folders, notebooks, and libraries.
 *
 * <p>This is the high-level interface, that contains generated methods.
 *
 * <p>Evolving: this interface is under development. Method signatures may change.
 */
@Generated
public interface ExperimentsService {
  /**
   * Cancels an issue detection run that is running, whoever started it, and returns the run. The
   * caller needs CAN_EDIT on the experiment. The run stops once its agent's session ends, which can
   * take a moment; Issues it filed before then are kept. Cancelling a run that has already ended
   * returns it unchanged.
   */
  CancelIssueDetectionRunResponse cancelIssueDetectionRun(
      CancelIssueDetectionRunRequest cancelIssueDetectionRunRequest);

  /**
   * Creates an experiment with a name. Returns the ID of the newly created experiment. Validates
   * that another experiment with the same name does not already exist and fails if another
   * experiment with the same name already exists.
   *
   * <p>Throws `RESOURCE_ALREADY_EXISTS` if an experiment with the given name exists. Note: In some
   * contexts, this error may be remapped to `ALREADY_EXISTS`. To be safe, clients should check for
   * both error codes.
   */
  CreateExperimentResponse createExperiment(CreateExperiment createExperiment);

  /**
   * Creates an issue in an experiment. An experiment can have at most 500 Issues, of any status;
   * creating one more fails with RESOURCE_EXHAUSTED, and deleting Issues makes room.
   */
  Issue createIssue(CreateIssueRequest createIssueRequest);

  /** Create a logged model. */
  CreateLoggedModelResponse createLoggedModel(CreateLoggedModelRequest createLoggedModelRequest);

  /**
   * Creates a new run within an experiment. A run is usually a single execution of a machine
   * learning or data ETL pipeline. MLflow uses runs to track the params, metrics, and tags
   * associated with a single execution.
   */
  CreateRunResponse createRun(CreateRun createRun);

  /**
   * Marks an experiment and associated metadata, runs, metrics, params, and tags for deletion. If
   * the experiment uses FileStore, artifacts associated with the experiment are also deleted. Only
   * workspace experiments can be deleted through this method.
   */
  void deleteExperiment(DeleteExperiment deleteExperiment);

  /**
   * Deletes an issue. Fails if assessments on the experiment's Unity Catalog traces reference it,
   * unless `force` is set to delete them too. An assessment written shortly before the request
   * might not be found yet, so it is neither checked nor deleted.
   */
  void deleteIssue(DeleteIssueRequest deleteIssueRequest);

  /** Delete a logged model. */
  void deleteLoggedModel(DeleteLoggedModelRequest deleteLoggedModelRequest);

  /** Delete a tag on a logged model. */
  void deleteLoggedModelTag(DeleteLoggedModelTagRequest deleteLoggedModelTagRequest);

  /** Marks a run for deletion. */
  void deleteRun(DeleteRun deleteRun);

  /**
   * Bulk delete runs in an experiment that were created prior to or at the specified timestamp.
   * Deletes at most max_runs per request. See the cloud-specific MLflow runs documentation for a
   * Python client example.
   */
  DeleteRunsResponse deleteRuns(DeleteRuns deleteRuns);

  /**
   * Deletes a tag on a run. Tags are run metadata that can be updated during a run and after a run
   * completes.
   */
  void deleteTag(DeleteTag deleteTag);

  /**
   * Starts an issue detection run over the experiment's traces, and returns the run as soon as it
   * starts, before its analysis finishes. A Genie Code agent analyzes the traces as the caller,
   * which might take a long time. The run is a Jobs run, and files its findings as Issues. The
   * caller needs CAN_EDIT on the experiment, which must store its traces in Unity Catalog;
   * otherwise this fails with BAD_REQUEST. The caller also needs SELECT on the trace tables and
   * MODIFY on the table that stores the traces' assessments, plus USE CATALOG and USE SCHEMA on
   * their catalogs and schemas; otherwise this fails with PERMISSION_DENIED before any run starts.
   * An experiment can have several runs at once. Retrying a request with the same
   * `idempotency_token` returns the run the first request started.
   */
  DetectIssuesResponse detectIssues(DetectIssuesRequest detectIssuesRequest);

  /** Finalize a logged model. */
  FinalizeLoggedModelResponse finalizeLoggedModel(
      FinalizeLoggedModelRequest finalizeLoggedModelRequest);

  /**
   * Gets metadata for an experiment.
   *
   * <p>This endpoint will return deleted experiments, but prefers the active experiment if an
   * active and deleted experiment share the same name. If multiple deleted experiments share the
   * same name, the API will return one of them.
   *
   * <p>Throws `RESOURCE_DOES_NOT_EXIST` if no experiment with the specified name exists.
   */
  GetExperimentByNameResponse getByName(GetByNameRequest getByNameRequest);

  /** Gets metadata for an experiment. This method works on deleted experiments. */
  GetExperimentResponse getExperiment(GetExperimentRequest getExperimentRequest);

  /** Gets a list of all values for the specified metric for a given run. */
  GetMetricHistoryResponse getHistory(GetHistoryRequest getHistoryRequest);

  /** Gets an issue. */
  Issue getIssue(GetIssueRequest getIssueRequest);

  /**
   * Gets an issue detection run, which anyone who can read the experiment can see, whoever started
   * it.
   */
  IssueDetectionRun getIssueDetectionRun(GetIssueDetectionRunRequest getIssueDetectionRunRequest);

  /** Get a logged model. */
  GetLoggedModelResponse getLoggedModel(GetLoggedModelRequest getLoggedModelRequest);

  /** Gets the permission levels that a user can have on an object. */
  GetExperimentPermissionLevelsResponse getPermissionLevels(
      GetExperimentPermissionLevelsRequest getExperimentPermissionLevelsRequest);

  /**
   * Gets the permissions of an experiment. Experiments can inherit permissions from their root
   * object.
   */
  ExperimentPermissions getPermissions(
      GetExperimentPermissionsRequest getExperimentPermissionsRequest);

  /**
   * Gets the metadata, metrics, params, and tags for a run. In the case where multiple metrics with
   * the same key are logged for a run, return only the value with the latest timestamp.
   *
   * <p>If there are multiple values with the latest timestamp, return the maximum of these values.
   */
  GetRunResponse getRun(GetRunRequest getRunRequest);

  /**
   * List artifacts for a run. Takes an optional `artifact_path` prefix which if specified, the
   * response contains only artifacts with the specified prefix. A maximum of 1000 artifacts will be
   * retrieved for UC Volumes. Please call `/api/2.0/fs/directories{directory_path}` for listing
   * artifacts in UC Volumes, which supports pagination. See [List directory contents | Files
   * API](/api/workspace/files/listdirectorycontents).
   */
  ListArtifactsResponse listArtifacts(ListArtifactsRequest listArtifactsRequest);

  /** Gets a list of all experiments, ordered by creation time with the newest first. */
  ListExperimentsResponse listExperiments(ListExperimentsRequest listExperimentsRequest);

  /**
   * Logs a batch of metrics, params, and tags for a run. If any data failed to be persisted, the
   * server will respond with an error (non-200 status code).
   *
   * <p>In case of error (due to internal server error or an invalid request), partial data may be
   * written.
   *
   * <p>You can write metrics, params, and tags in interleaving fashion, but within a given entity
   * type are guaranteed to follow the order specified in the request body.
   *
   * <p>The overwrite behavior for metrics, params, and tags is as follows:
   *
   * <p>* Metrics: metric values are never overwritten. Logging a metric (key, value, timestamp)
   * appends to the set of values for the metric with the provided key.
   *
   * <p>* Tags: tag values can be overwritten by successive writes to the same tag key. That is, if
   * multiple tag values with the same key are provided in the same API request, the last-provided
   * tag value is written. Logging the same tag (key, value) is permitted. Specifically, logging a
   * tag is idempotent.
   *
   * <p>* Parameters: once written, param values cannot be changed (attempting to overwrite a param
   * value will result in an error). However, logging the same param (key, value) is permitted.
   * Specifically, logging a param is idempotent.
   *
   * <p>Request Limits ------------------------------- A single JSON-serialized API request may be
   * up to 1 MB in size and contain:
   *
   * <p>* No more than 1000 metrics, params, and tags in total
   *
   * <p>* Up to 1000 metrics
   *
   * <p>* Up to 100 params
   *
   * <p>* Up to 100 tags
   *
   * <p>For example, a valid request might contain 900 metrics, 50 params, and 50 tags, but logging
   * 900 metrics, 50 params, and 51 tags is invalid.
   *
   * <p>The following limits also apply to metric, param, and tag keys and values:
   *
   * <p>* Metric keys, param keys, and tag keys can be up to 250 characters in length
   *
   * <p>* Parameter and tag values can be up to 250 characters in length
   */
  void logBatch(LogBatch logBatch);

  /** Logs inputs, such as datasets and models, to an MLflow Run. */
  void logInputs(LogInputs logInputs);

  /**
   * Logs params for a logged model. A param is a key-value pair (string key, string value).
   * Examples include hyperparameters used for ML model training. A param can be logged only once
   * for a logged model, and attempting to overwrite an existing param with a different value will
   * result in an error.
   */
  void logLoggedModelParams(LogLoggedModelParamsRequest logLoggedModelParamsRequest);

  /**
   * Log a metric for a run. A metric is a key-value pair (string key, float value) with an
   * associated timestamp. Examples include the various metrics that represent ML model accuracy. A
   * metric can be logged multiple times.
   */
  void logMetric(LogMetric logMetric);

  /**
   * **Note:** the [Create a logged model](/api/workspace/experiments/createloggedmodel) API
   * replaces this endpoint.
   *
   * <p>Log a model to an MLflow Run.
   */
  void logModel(LogModel logModel);

  /** Logs outputs, such as models, from an MLflow Run. */
  void logOutputs(LogOutputsRequest logOutputsRequest);

  /**
   * Logs a param used for a run. A param is a key-value pair (string key, string value). Examples
   * include hyperparameters used for ML model training and constant dates and values used in an ETL
   * pipeline. A param can be logged only once for a run.
   */
  void logParam(LogParam logParam);

  /**
   * Restore an experiment marked for deletion. This also restores associated metadata, runs,
   * metrics, params, and tags. If experiment uses FileStore, underlying artifacts associated with
   * experiment are also restored.
   *
   * <p>Only workspace experiments can be restored through this method.
   *
   * <p>Throws `RESOURCE_DOES_NOT_EXIST` if experiment was never created or was permanently deleted.
   */
  void restoreExperiment(RestoreExperiment restoreExperiment);

  /**
   * Restores a deleted run. This also restores associated metadata, runs, metrics, params, and
   * tags.
   *
   * <p>Throws `RESOURCE_DOES_NOT_EXIST` if the run was never created or was permanently deleted.
   */
  void restoreRun(RestoreRun restoreRun);

  /**
   * Bulk restore runs in an experiment that were deleted no earlier than the specified timestamp.
   * Restores at most max_runs per request. See the cloud-specific MLflow runs documentation for a
   * Python client example.
   */
  RestoreRunsResponse restoreRuns(RestoreRuns restoreRuns);

  /** Searches for experiments that satisfy specified search criteria. */
  SearchExperimentsResponse searchExperiments(SearchExperiments searchExperiments);

  /** Searches the issues in an experiment, filtered and sorted. */
  SearchIssuesResponse searchIssues(SearchIssuesRequest searchIssuesRequest);

  /** Search for Logged Models that satisfy specified search criteria. */
  SearchLoggedModelsResponse searchLoggedModels(
      SearchLoggedModelsRequest searchLoggedModelsRequest);

  /**
   * Searches for runs that satisfy expressions.
   *
   * <p>Search expressions can use metric, param, and tag keys.
   */
  SearchRunsResponse searchRuns(SearchRuns searchRuns);

  /** Sets a tag on an experiment. Experiment tags are metadata that can be updated. */
  void setExperimentTag(SetExperimentTag setExperimentTag);

  /** Set tags for a logged model. */
  void setLoggedModelTags(SetLoggedModelTagsRequest setLoggedModelTagsRequest);

  /**
   * Sets permissions on an object, replacing existing permissions if they exist. Deletes all direct
   * permissions if none are specified. Objects can inherit permissions from their root object.
   */
  ExperimentPermissions setPermissions(ExperimentPermissionsRequest experimentPermissionsRequest);

  /**
   * Sets a tag on a run. Tags are run metadata that can be updated during a run and after a run
   * completes.
   */
  void setTag(SetTag setTag);

  /**
   * Updates experiment metadata. Only workspace experiments can be updated; a notebook experiment
   * takes its name from its notebook.
   */
  void updateExperiment(UpdateExperiment updateExperiment);

  /** Updates the fields of an issue named in `update_mask`. */
  Issue updateIssue(UpdateIssueRequest updateIssueRequest);

  /**
   * Updates the permissions on an experiment. Experiments can inherit permissions from their root
   * object.
   */
  ExperimentPermissions updatePermissions(
      ExperimentPermissionsRequest experimentPermissionsRequest);

  /** Updates run metadata. */
  UpdateRunResponse updateRun(UpdateRun updateRun);
}

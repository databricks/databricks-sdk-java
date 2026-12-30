// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.ml;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * Experiments are the primary unit of organization in MLflow; all MLflow runs belong to an
 * experiment. Each experiment lets you visualize, search, and compare runs, as well as download run
 * artifacts or metadata for analysis in other tools. Experiments are maintained in a Databricks
 * hosted MLflow tracking server.
 *
 * <p>Experiments are located in the workspace file tree. You manage experiments using the same
 * tools you use to manage other workspace objects such as folders, notebooks, and libraries.
 */
@Generated
public class ExperimentsAPI {
  private static final Logger LOG = LoggerFactory.getLogger(ExperimentsAPI.class);

  private final ExperimentsService impl;

  /** Regular-use constructor */
  public ExperimentsAPI(ApiClient apiClient) {
    impl = new ExperimentsImpl(apiClient);
  }

  /** Constructor for mocks */
  public ExperimentsAPI(ExperimentsService mock) {
    impl = mock;
  }

  /**
   * Cancels an issue detection run that is running, whoever started it, and returns the run. The
   * caller needs CAN_EDIT on the experiment. The run stops once its agent's session ends, which can
   * take a moment; Issues it filed before then are kept. Cancelling a run that has already ended
   * returns it unchanged.
   */
  public CancelIssueDetectionRunResponse cancelIssueDetectionRun(
      CancelIssueDetectionRunRequest request) {
    return impl.cancelIssueDetectionRun(request);
  }

  /**
   * Creates an experiment with a name. Returns the ID of the newly created experiment. Validates
   * that another experiment with the same name does not already exist and fails if another
   * experiment with the same name already exists.
   *
   * <p>Throws `RESOURCE_ALREADY_EXISTS` if an experiment with the given name exists. Note: In some
   * contexts, this error may be remapped to `ALREADY_EXISTS`. To be safe, clients should check for
   * both error codes.
   */
  public CreateExperimentResponse createExperiment(CreateExperiment request) {
    return impl.createExperiment(request);
  }

  /**
   * Creates an issue in an experiment. An experiment can have at most 500 Issues, of any status;
   * creating one more fails with RESOURCE_EXHAUSTED, and deleting Issues makes room.
   */
  public Issue createIssue(CreateIssueRequest request) {
    return impl.createIssue(request);
  }

  /** Create a logged model. */
  public CreateLoggedModelResponse createLoggedModel(CreateLoggedModelRequest request) {
    return impl.createLoggedModel(request);
  }

  /**
   * Creates a new run within an experiment. A run is usually a single execution of a machine
   * learning or data ETL pipeline. MLflow uses runs to track the params, metrics, and tags
   * associated with a single execution.
   */
  public CreateRunResponse createRun(CreateRun request) {
    return impl.createRun(request);
  }

  /**
   * Marks an experiment and associated metadata, runs, metrics, params, and tags for deletion. If
   * the experiment uses FileStore, artifacts associated with the experiment are also deleted. Only
   * workspace experiments can be deleted through this method.
   */
  public void deleteExperiment(DeleteExperiment request) {
    impl.deleteExperiment(request);
  }

  public void deleteIssue(String name) {
    deleteIssue(new DeleteIssueRequest().setName(name));
  }

  /**
   * Deletes an issue. Fails if assessments on the experiment's Unity Catalog traces reference it,
   * unless `force` is set to delete them too. An assessment written shortly before the request
   * might not be found yet, so it is neither checked nor deleted.
   */
  public void deleteIssue(DeleteIssueRequest request) {
    impl.deleteIssue(request);
  }

  public void deleteLoggedModel(String modelId) {
    deleteLoggedModel(new DeleteLoggedModelRequest().setModelId(modelId));
  }

  /** Delete a logged model. */
  public void deleteLoggedModel(DeleteLoggedModelRequest request) {
    impl.deleteLoggedModel(request);
  }

  public void deleteLoggedModelTag(String modelId, String tagKey) {
    deleteLoggedModelTag(new DeleteLoggedModelTagRequest().setModelId(modelId).setTagKey(tagKey));
  }

  /** Delete a tag on a logged model. */
  public void deleteLoggedModelTag(DeleteLoggedModelTagRequest request) {
    impl.deleteLoggedModelTag(request);
  }

  /** Marks a run for deletion. */
  public void deleteRun(DeleteRun request) {
    impl.deleteRun(request);
  }

  /**
   * Bulk delete runs in an experiment that were created prior to or at the specified timestamp.
   * Deletes at most max_runs per request. See the cloud-specific MLflow runs documentation for a
   * Python client example.
   */
  public DeleteRunsResponse deleteRuns(DeleteRuns request) {
    return impl.deleteRuns(request);
  }

  /**
   * Deletes a tag on a run. Tags are run metadata that can be updated during a run and after a run
   * completes.
   */
  public void deleteTag(DeleteTag request) {
    impl.deleteTag(request);
  }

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
  public DetectIssuesResponse detectIssues(DetectIssuesRequest request) {
    return impl.detectIssues(request);
  }

  /** Finalize a logged model. */
  public FinalizeLoggedModelResponse finalizeLoggedModel(FinalizeLoggedModelRequest request) {
    return impl.finalizeLoggedModel(request);
  }

  public GetExperimentByNameResponse getByName(String experimentName) {
    return getByName(new GetByNameRequest().setExperimentName(experimentName));
  }

  /**
   * Gets metadata for an experiment.
   *
   * <p>This endpoint will return deleted experiments, but prefers the active experiment if an
   * active and deleted experiment share the same name. If multiple deleted experiments share the
   * same name, the API will return one of them.
   *
   * <p>Throws `RESOURCE_DOES_NOT_EXIST` if no experiment with the specified name exists.
   */
  public GetExperimentByNameResponse getByName(GetByNameRequest request) {
    return impl.getByName(request);
  }

  public GetExperimentResponse getExperiment(String experimentId) {
    return getExperiment(new GetExperimentRequest().setExperimentId(experimentId));
  }

  /** Gets metadata for an experiment. This method works on deleted experiments. */
  public GetExperimentResponse getExperiment(GetExperimentRequest request) {
    return impl.getExperiment(request);
  }

  public Iterable<Metric> getHistory(String metricKey) {
    return getHistory(new GetHistoryRequest().setMetricKey(metricKey));
  }

  /** Gets a list of all values for the specified metric for a given run. */
  public Iterable<Metric> getHistory(GetHistoryRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::getHistory,
        GetMetricHistoryResponse::getMetrics,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Issue getIssue(String name) {
    return getIssue(new GetIssueRequest().setName(name));
  }

  /** Gets an issue. */
  public Issue getIssue(GetIssueRequest request) {
    return impl.getIssue(request);
  }

  public IssueDetectionRun getIssueDetectionRun(String name) {
    return getIssueDetectionRun(new GetIssueDetectionRunRequest().setName(name));
  }

  /**
   * Gets an issue detection run, which anyone who can read the experiment can see, whoever started
   * it.
   */
  public IssueDetectionRun getIssueDetectionRun(GetIssueDetectionRunRequest request) {
    return impl.getIssueDetectionRun(request);
  }

  public GetLoggedModelResponse getLoggedModel(String modelId) {
    return getLoggedModel(new GetLoggedModelRequest().setModelId(modelId));
  }

  /** Get a logged model. */
  public GetLoggedModelResponse getLoggedModel(GetLoggedModelRequest request) {
    return impl.getLoggedModel(request);
  }

  public GetExperimentPermissionLevelsResponse getPermissionLevels(String experimentId) {
    return getPermissionLevels(
        new GetExperimentPermissionLevelsRequest().setExperimentId(experimentId));
  }

  /** Gets the permission levels that a user can have on an object. */
  public GetExperimentPermissionLevelsResponse getPermissionLevels(
      GetExperimentPermissionLevelsRequest request) {
    return impl.getPermissionLevels(request);
  }

  public ExperimentPermissions getPermissions(String experimentId) {
    return getPermissions(new GetExperimentPermissionsRequest().setExperimentId(experimentId));
  }

  /**
   * Gets the permissions of an experiment. Experiments can inherit permissions from their root
   * object.
   */
  public ExperimentPermissions getPermissions(GetExperimentPermissionsRequest request) {
    return impl.getPermissions(request);
  }

  public GetRunResponse getRun(String runId) {
    return getRun(new GetRunRequest().setRunId(runId));
  }

  /**
   * Gets the metadata, metrics, params, and tags for a run. In the case where multiple metrics with
   * the same key are logged for a run, return only the value with the latest timestamp.
   *
   * <p>If there are multiple values with the latest timestamp, return the maximum of these values.
   */
  public GetRunResponse getRun(GetRunRequest request) {
    return impl.getRun(request);
  }

  /**
   * List artifacts for a run. Takes an optional `artifact_path` prefix which if specified, the
   * response contains only artifacts with the specified prefix. A maximum of 1000 artifacts will be
   * retrieved for UC Volumes. Please call `/api/2.0/fs/directories{directory_path}` for listing
   * artifacts in UC Volumes, which supports pagination. See [List directory contents | Files
   * API](/api/workspace/files/listdirectorycontents).
   */
  public Iterable<FileInfo> listArtifacts(ListArtifactsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listArtifacts,
        ListArtifactsResponse::getFiles,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /** Gets a list of all experiments, ordered by creation time with the newest first. */
  public Iterable<Experiment> listExperiments(ListExperimentsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listExperiments,
        ListExperimentsResponse::getExperiments,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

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
  public void logBatch(LogBatch request) {
    impl.logBatch(request);
  }

  /** Logs inputs, such as datasets and models, to an MLflow Run. */
  public void logInputs(LogInputs request) {
    impl.logInputs(request);
  }

  /**
   * Logs params for a logged model. A param is a key-value pair (string key, string value).
   * Examples include hyperparameters used for ML model training. A param can be logged only once
   * for a logged model, and attempting to overwrite an existing param with a different value will
   * result in an error.
   */
  public void logLoggedModelParams(LogLoggedModelParamsRequest request) {
    impl.logLoggedModelParams(request);
  }

  /**
   * Log a metric for a run. A metric is a key-value pair (string key, float value) with an
   * associated timestamp. Examples include the various metrics that represent ML model accuracy. A
   * metric can be logged multiple times.
   */
  public void logMetric(LogMetric request) {
    impl.logMetric(request);
  }

  /**
   * **Note:** the [Create a logged model](/api/workspace/experiments/createloggedmodel) API
   * replaces this endpoint.
   *
   * <p>Log a model to an MLflow Run.
   */
  public void logModel(LogModel request) {
    impl.logModel(request);
  }

  /** Logs outputs, such as models, from an MLflow Run. */
  public void logOutputs(LogOutputsRequest request) {
    impl.logOutputs(request);
  }

  /**
   * Logs a param used for a run. A param is a key-value pair (string key, string value). Examples
   * include hyperparameters used for ML model training and constant dates and values used in an ETL
   * pipeline. A param can be logged only once for a run.
   */
  public void logParam(LogParam request) {
    impl.logParam(request);
  }

  /**
   * Restore an experiment marked for deletion. This also restores associated metadata, runs,
   * metrics, params, and tags. If experiment uses FileStore, underlying artifacts associated with
   * experiment are also restored.
   *
   * <p>Only workspace experiments can be restored through this method.
   *
   * <p>Throws `RESOURCE_DOES_NOT_EXIST` if experiment was never created or was permanently deleted.
   */
  public void restoreExperiment(RestoreExperiment request) {
    impl.restoreExperiment(request);
  }

  /**
   * Restores a deleted run. This also restores associated metadata, runs, metrics, params, and
   * tags.
   *
   * <p>Throws `RESOURCE_DOES_NOT_EXIST` if the run was never created or was permanently deleted.
   */
  public void restoreRun(RestoreRun request) {
    impl.restoreRun(request);
  }

  /**
   * Bulk restore runs in an experiment that were deleted no earlier than the specified timestamp.
   * Restores at most max_runs per request. See the cloud-specific MLflow runs documentation for a
   * Python client example.
   */
  public RestoreRunsResponse restoreRuns(RestoreRuns request) {
    return impl.restoreRuns(request);
  }

  /** Searches for experiments that satisfy specified search criteria. */
  public Iterable<Experiment> searchExperiments(SearchExperiments request) {
    return Paginator.newTokenPagination(
        request,
        impl::searchExperiments,
        SearchExperimentsResponse::getExperiments,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /** Searches the issues in an experiment, filtered and sorted. */
  public Iterable<Issue> searchIssues(SearchIssuesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::searchIssues,
        SearchIssuesResponse::getIssues,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /** Search for Logged Models that satisfy specified search criteria. */
  public SearchLoggedModelsResponse searchLoggedModels(SearchLoggedModelsRequest request) {
    return impl.searchLoggedModels(request);
  }

  /**
   * Searches for runs that satisfy expressions.
   *
   * <p>Search expressions can use metric, param, and tag keys.
   */
  public Iterable<Run> searchRuns(SearchRuns request) {
    return Paginator.newTokenPagination(
        request,
        impl::searchRuns,
        SearchRunsResponse::getRuns,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /** Sets a tag on an experiment. Experiment tags are metadata that can be updated. */
  public void setExperimentTag(SetExperimentTag request) {
    impl.setExperimentTag(request);
  }

  /** Set tags for a logged model. */
  public void setLoggedModelTags(SetLoggedModelTagsRequest request) {
    impl.setLoggedModelTags(request);
  }

  /**
   * Sets permissions on an object, replacing existing permissions if they exist. Deletes all direct
   * permissions if none are specified. Objects can inherit permissions from their root object.
   */
  public ExperimentPermissions setPermissions(ExperimentPermissionsRequest request) {
    return impl.setPermissions(request);
  }

  /**
   * Sets a tag on a run. Tags are run metadata that can be updated during a run and after a run
   * completes.
   */
  public void setTag(SetTag request) {
    impl.setTag(request);
  }

  /**
   * Updates experiment metadata. Only workspace experiments can be updated; a notebook experiment
   * takes its name from its notebook.
   */
  public void updateExperiment(UpdateExperiment request) {
    impl.updateExperiment(request);
  }

  /** Updates the fields of an issue named in `update_mask`. */
  public Issue updateIssue(UpdateIssueRequest request) {
    return impl.updateIssue(request);
  }

  /**
   * Updates the permissions on an experiment. Experiments can inherit permissions from their root
   * object.
   */
  public ExperimentPermissions updatePermissions(ExperimentPermissionsRequest request) {
    return impl.updatePermissions(request);
  }

  /** Updates run metadata. */
  public UpdateRunResponse updateRun(UpdateRun request) {
    return impl.updateRun(request);
  }

  public ExperimentsService impl() {
    return impl;
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;

@Generated
public class UpdateInfo {
  /** What triggered this update. */
  @JsonProperty("cause")
  private UpdateInfoCause cause;

  /** The ID of the cluster that the update is running on. */
  @JsonProperty("cluster_id")
  private String clusterId;

  /**
   * The pipeline configuration with system defaults applied where unspecified by the user. Not
   * returned by ListUpdates.
   */
  @JsonProperty("config")
  private PipelineSpec config;

  /** The time when this update was created. */
  @JsonProperty("creation_time")
  private Long creationTime;

  /** If true, this update will reset all tables before running. */
  @JsonProperty("full_refresh")
  private Boolean fullRefresh;

  /**
   * A list of tables to update with fullRefresh. If both refresh_selection and
   * full_refresh_selection are empty, this is a full graph update. Full Refresh on a table means
   * that the states of the table will be reset before the refresh.
   */
  @JsonProperty("full_refresh_selection")
  private Collection<String> fullRefreshSelection;

  /** A list of file paths that identify the tables to update with a full refresh. */
  @JsonProperty("full_refresh_selection_by_path")
  private Collection<String> fullRefreshSelectionByPath;

  /**
   * Indicates whether the update is either part of a continuous job run, or running in legacy
   * continuous pipeline mode. Returned only for GetUpdate; not populated in ListUpdates responses.
   */
  @JsonProperty("mode")
  private UpdateMode mode;

  /** Key/value map of parameters used to initiate the update */
  @JsonProperty("parameters")
  private Map<String, String> parameters;

  /** The ID of the pipeline. */
  @JsonProperty("pipeline_id")
  private String pipelineId;

  /**
   * A list of tables to update without fullRefresh. If both refresh_selection and
   * full_refresh_selection are empty, this is a full graph update. Full Refresh on a table means
   * that the states of the table will be reset before the refresh.
   */
  @JsonProperty("refresh_selection")
  private Collection<String> refreshSelection;

  /** A list of file paths that identify the tables to update. */
  @JsonProperty("refresh_selection_by_path")
  private Collection<String> refreshSelectionByPath;

  /** The update state. */
  @JsonProperty("state")
  private UpdateInfoState state;

  /** If true, this update is a test-only update. False or absent for other updates. */
  @JsonProperty("test_only")
  private Boolean testOnly;

  /** The ID of this update. */
  @JsonProperty("update_id")
  private String updateId;

  /**
   * If true, this update only validates the correctness of pipeline source code but does not
   * materialize or publish any datasets.
   */
  @JsonProperty("validate_only")
  private Boolean validateOnly;

  public UpdateInfo setCause(UpdateInfoCause cause) {
    this.cause = cause;
    return this;
  }

  public UpdateInfoCause getCause() {
    return cause;
  }

  public UpdateInfo setClusterId(String clusterId) {
    this.clusterId = clusterId;
    return this;
  }

  public String getClusterId() {
    return clusterId;
  }

  public UpdateInfo setConfig(PipelineSpec config) {
    this.config = config;
    return this;
  }

  public PipelineSpec getConfig() {
    return config;
  }

  public UpdateInfo setCreationTime(Long creationTime) {
    this.creationTime = creationTime;
    return this;
  }

  public Long getCreationTime() {
    return creationTime;
  }

  public UpdateInfo setFullRefresh(Boolean fullRefresh) {
    this.fullRefresh = fullRefresh;
    return this;
  }

  public Boolean getFullRefresh() {
    return fullRefresh;
  }

  public UpdateInfo setFullRefreshSelection(Collection<String> fullRefreshSelection) {
    this.fullRefreshSelection = fullRefreshSelection;
    return this;
  }

  public Collection<String> getFullRefreshSelection() {
    return fullRefreshSelection;
  }

  public UpdateInfo setFullRefreshSelectionByPath(Collection<String> fullRefreshSelectionByPath) {
    this.fullRefreshSelectionByPath = fullRefreshSelectionByPath;
    return this;
  }

  public Collection<String> getFullRefreshSelectionByPath() {
    return fullRefreshSelectionByPath;
  }

  public UpdateInfo setMode(UpdateMode mode) {
    this.mode = mode;
    return this;
  }

  public UpdateMode getMode() {
    return mode;
  }

  public UpdateInfo setParameters(Map<String, String> parameters) {
    this.parameters = parameters;
    return this;
  }

  public Map<String, String> getParameters() {
    return parameters;
  }

  public UpdateInfo setPipelineId(String pipelineId) {
    this.pipelineId = pipelineId;
    return this;
  }

  public String getPipelineId() {
    return pipelineId;
  }

  public UpdateInfo setRefreshSelection(Collection<String> refreshSelection) {
    this.refreshSelection = refreshSelection;
    return this;
  }

  public Collection<String> getRefreshSelection() {
    return refreshSelection;
  }

  public UpdateInfo setRefreshSelectionByPath(Collection<String> refreshSelectionByPath) {
    this.refreshSelectionByPath = refreshSelectionByPath;
    return this;
  }

  public Collection<String> getRefreshSelectionByPath() {
    return refreshSelectionByPath;
  }

  public UpdateInfo setState(UpdateInfoState state) {
    this.state = state;
    return this;
  }

  public UpdateInfoState getState() {
    return state;
  }

  public UpdateInfo setTestOnly(Boolean testOnly) {
    this.testOnly = testOnly;
    return this;
  }

  public Boolean getTestOnly() {
    return testOnly;
  }

  public UpdateInfo setUpdateId(String updateId) {
    this.updateId = updateId;
    return this;
  }

  public String getUpdateId() {
    return updateId;
  }

  public UpdateInfo setValidateOnly(Boolean validateOnly) {
    this.validateOnly = validateOnly;
    return this;
  }

  public Boolean getValidateOnly() {
    return validateOnly;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UpdateInfo that = (UpdateInfo) o;
    return Objects.equals(cause, that.cause)
        && Objects.equals(clusterId, that.clusterId)
        && Objects.equals(config, that.config)
        && Objects.equals(creationTime, that.creationTime)
        && Objects.equals(fullRefresh, that.fullRefresh)
        && Objects.equals(fullRefreshSelection, that.fullRefreshSelection)
        && Objects.equals(fullRefreshSelectionByPath, that.fullRefreshSelectionByPath)
        && Objects.equals(mode, that.mode)
        && Objects.equals(parameters, that.parameters)
        && Objects.equals(pipelineId, that.pipelineId)
        && Objects.equals(refreshSelection, that.refreshSelection)
        && Objects.equals(refreshSelectionByPath, that.refreshSelectionByPath)
        && Objects.equals(state, that.state)
        && Objects.equals(testOnly, that.testOnly)
        && Objects.equals(updateId, that.updateId)
        && Objects.equals(validateOnly, that.validateOnly);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        cause,
        clusterId,
        config,
        creationTime,
        fullRefresh,
        fullRefreshSelection,
        fullRefreshSelectionByPath,
        mode,
        parameters,
        pipelineId,
        refreshSelection,
        refreshSelectionByPath,
        state,
        testOnly,
        updateId,
        validateOnly);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdateInfo.class)
        .add("cause", cause)
        .add("clusterId", clusterId)
        .add("config", config)
        .add("creationTime", creationTime)
        .add("fullRefresh", fullRefresh)
        .add("fullRefreshSelection", fullRefreshSelection)
        .add("fullRefreshSelectionByPath", fullRefreshSelectionByPath)
        .add("mode", mode)
        .add("parameters", parameters)
        .add("pipelineId", pipelineId)
        .add("refreshSelection", refreshSelection)
        .add("refreshSelectionByPath", refreshSelectionByPath)
        .add("state", state)
        .add("testOnly", testOnly)
        .add("updateId", updateId)
        .add("validateOnly", validateOnly)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;

@Generated
public class StartUpdate {
  /** What triggered this update, as recorded in the update's `cause`. Defaults to `API_CALL`. */
  @JsonProperty("cause")
  private StartUpdateCause cause;

  /**
   * Whether the update is started in the development mode. This is recommended for interactive
   * development and testing. Reuses compute for faster iteration and disables automatic retries.
   * Not recommended for production.
   */
  @JsonProperty("development")
  private Boolean development;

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

  /** Key/value map of parameters to pass to the pipeline execution */
  @JsonProperty("parameters")
  private Map<String, String> parameters;

  /** The ID of the pipeline to start an update for. */
  @JsonIgnore private String pipelineId;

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

  /**
   * A list of repair requests to fix broken destination tables in a CDC managed ingestion pipeline.
   * Each request specifies a repair action and the tables it applies to. When repair requests are
   * specified, `full_refresh` must be false and `full_refresh_selection` must be empty.
   * `refresh_selection` can name tables to refresh or use `"*"` to refresh all tables. Other
   * selection fields must be empty. A table listed in both `refresh_selection` and
   * `tables_to_repair` receives the requested repair.
   */
  @JsonProperty("repair_requests")
  private Collection<RepairRequest> repairRequests;

  /**
   * A list of predicate overrides for replace_where flows in this update. Only replace_where flows
   * may be specified. Flows not listed use their original predicate.
   */
  @JsonProperty("replace_where_overrides")
  private Collection<ReplaceWhereOverride> replaceWhereOverrides;

  /**
   * A list of flows for which this update should reset the streaming checkpoint. This selection
   * will not clear the data in the flow's target table. Flows in this list may also appear in
   * refresh_selection and full_refresh_selection.
   */
  @JsonProperty("reset_checkpoint_selection")
  private Collection<String> resetCheckpointSelection;

  /**
   * The information about the requested rewind operation. If specified this is a rewind mode
   * update.
   */
  @JsonProperty("rewind_spec")
  private RewindSpec rewindSpec;

  /**
   * If true, this is a test-only update: it runs the pipeline's tests and does not update the
   * pipeline's datasets. Requires a triggered pipeline with `testing.sources` declared. A failing
   * test does not stop the other tests. The update is `COMPLETED` if at least one test is collected
   * and no test fails or errors (skipped tests count as collected). Otherwise the update is
   * `FAILED`, including when no tests are collected. Cannot be combined with `full_refresh`,
   * `refresh_selection`, `full_refresh_selection`, `validate_only`, or `explore_only`. Use
   * `test_options.test_selection` to select tests rather than pipeline tables.
   */
  @JsonProperty("test_only")
  private Boolean testOnly;

  /**
   * Options for selecting the tests that this test-only update runs. Requires `test_only`. When
   * absent, every test in the pipeline's test sources runs.
   */
  @JsonProperty("test_options")
  private PipelineTestOptions testOptions;

  /**
   * If true, this update only validates the correctness of pipeline source code but does not
   * materialize or publish any datasets.
   */
  @JsonProperty("validate_only")
  private Boolean validateOnly;

  public StartUpdate setCause(StartUpdateCause cause) {
    this.cause = cause;
    return this;
  }

  public StartUpdateCause getCause() {
    return cause;
  }

  public StartUpdate setDevelopment(Boolean development) {
    this.development = development;
    return this;
  }

  public Boolean getDevelopment() {
    return development;
  }

  public StartUpdate setFullRefresh(Boolean fullRefresh) {
    this.fullRefresh = fullRefresh;
    return this;
  }

  public Boolean getFullRefresh() {
    return fullRefresh;
  }

  public StartUpdate setFullRefreshSelection(Collection<String> fullRefreshSelection) {
    this.fullRefreshSelection = fullRefreshSelection;
    return this;
  }

  public Collection<String> getFullRefreshSelection() {
    return fullRefreshSelection;
  }

  public StartUpdate setFullRefreshSelectionByPath(Collection<String> fullRefreshSelectionByPath) {
    this.fullRefreshSelectionByPath = fullRefreshSelectionByPath;
    return this;
  }

  public Collection<String> getFullRefreshSelectionByPath() {
    return fullRefreshSelectionByPath;
  }

  public StartUpdate setParameters(Map<String, String> parameters) {
    this.parameters = parameters;
    return this;
  }

  public Map<String, String> getParameters() {
    return parameters;
  }

  public StartUpdate setPipelineId(String pipelineId) {
    this.pipelineId = pipelineId;
    return this;
  }

  public String getPipelineId() {
    return pipelineId;
  }

  public StartUpdate setRefreshSelection(Collection<String> refreshSelection) {
    this.refreshSelection = refreshSelection;
    return this;
  }

  public Collection<String> getRefreshSelection() {
    return refreshSelection;
  }

  public StartUpdate setRefreshSelectionByPath(Collection<String> refreshSelectionByPath) {
    this.refreshSelectionByPath = refreshSelectionByPath;
    return this;
  }

  public Collection<String> getRefreshSelectionByPath() {
    return refreshSelectionByPath;
  }

  public StartUpdate setRepairRequests(Collection<RepairRequest> repairRequests) {
    this.repairRequests = repairRequests;
    return this;
  }

  public Collection<RepairRequest> getRepairRequests() {
    return repairRequests;
  }

  public StartUpdate setReplaceWhereOverrides(
      Collection<ReplaceWhereOverride> replaceWhereOverrides) {
    this.replaceWhereOverrides = replaceWhereOverrides;
    return this;
  }

  public Collection<ReplaceWhereOverride> getReplaceWhereOverrides() {
    return replaceWhereOverrides;
  }

  public StartUpdate setResetCheckpointSelection(Collection<String> resetCheckpointSelection) {
    this.resetCheckpointSelection = resetCheckpointSelection;
    return this;
  }

  public Collection<String> getResetCheckpointSelection() {
    return resetCheckpointSelection;
  }

  public StartUpdate setRewindSpec(RewindSpec rewindSpec) {
    this.rewindSpec = rewindSpec;
    return this;
  }

  public RewindSpec getRewindSpec() {
    return rewindSpec;
  }

  public StartUpdate setTestOnly(Boolean testOnly) {
    this.testOnly = testOnly;
    return this;
  }

  public Boolean getTestOnly() {
    return testOnly;
  }

  public StartUpdate setTestOptions(PipelineTestOptions testOptions) {
    this.testOptions = testOptions;
    return this;
  }

  public PipelineTestOptions getTestOptions() {
    return testOptions;
  }

  public StartUpdate setValidateOnly(Boolean validateOnly) {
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
    StartUpdate that = (StartUpdate) o;
    return Objects.equals(cause, that.cause)
        && Objects.equals(development, that.development)
        && Objects.equals(fullRefresh, that.fullRefresh)
        && Objects.equals(fullRefreshSelection, that.fullRefreshSelection)
        && Objects.equals(fullRefreshSelectionByPath, that.fullRefreshSelectionByPath)
        && Objects.equals(parameters, that.parameters)
        && Objects.equals(pipelineId, that.pipelineId)
        && Objects.equals(refreshSelection, that.refreshSelection)
        && Objects.equals(refreshSelectionByPath, that.refreshSelectionByPath)
        && Objects.equals(repairRequests, that.repairRequests)
        && Objects.equals(replaceWhereOverrides, that.replaceWhereOverrides)
        && Objects.equals(resetCheckpointSelection, that.resetCheckpointSelection)
        && Objects.equals(rewindSpec, that.rewindSpec)
        && Objects.equals(testOnly, that.testOnly)
        && Objects.equals(testOptions, that.testOptions)
        && Objects.equals(validateOnly, that.validateOnly);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        cause,
        development,
        fullRefresh,
        fullRefreshSelection,
        fullRefreshSelectionByPath,
        parameters,
        pipelineId,
        refreshSelection,
        refreshSelectionByPath,
        repairRequests,
        replaceWhereOverrides,
        resetCheckpointSelection,
        rewindSpec,
        testOnly,
        testOptions,
        validateOnly);
  }

  @Override
  public String toString() {
    return new ToStringer(StartUpdate.class)
        .add("cause", cause)
        .add("development", development)
        .add("fullRefresh", fullRefresh)
        .add("fullRefreshSelection", fullRefreshSelection)
        .add("fullRefreshSelectionByPath", fullRefreshSelectionByPath)
        .add("parameters", parameters)
        .add("pipelineId", pipelineId)
        .add("refreshSelection", refreshSelection)
        .add("refreshSelectionByPath", refreshSelectionByPath)
        .add("repairRequests", repairRequests)
        .add("replaceWhereOverrides", replaceWhereOverrides)
        .add("resetCheckpointSelection", resetCheckpointSelection)
        .add("rewindSpec", rewindSpec)
        .add("testOnly", testOnly)
        .add("testOptions", testOptions)
        .add("validateOnly", validateOnly)
        .toString();
  }
}

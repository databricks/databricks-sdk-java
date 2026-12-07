// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Objects;

/** An issue detection run, which a Genie Code agent carries out as a Jobs run. */
@Generated
public class IssueDetectionRun {
  /** The time the run ended. It is set once the run is SUCCEEDED, FAILED or CANCELED. */
  @JsonProperty("end_time")
  private Timestamp endTime;

  /** The reason the run FAILED. It is unset otherwise. */
  @JsonProperty("error_message")
  private String errorMessage;

  /**
   * The run's Jobs run ID. The Issues the run files have source_type ADHOC_RUN and source_id
   * `jobs:<job_run_id>`.
   */
  @JsonProperty("job_run_id")
  private String jobRunId;

  /**
   * The run's resource name, as `experiments/{experiment}/issue-detection-runs/{job_run_id}`, where
   * `{experiment}` is the experiment ID and `{job_run_id}` is the run's Jobs run ID. For example,
   * `experiments/1234567890/issue-detection-runs/987654321`.
   */
  @JsonProperty("name")
  private String name;

  /** The time the run started, which can be before its agent begins analyzing traces. */
  @JsonProperty("start_time")
  private Timestamp startTime;

  /** The run's current state. */
  @JsonProperty("state")
  private IssueDetectionRunState state;

  public IssueDetectionRun setEndTime(Timestamp endTime) {
    this.endTime = endTime;
    return this;
  }

  public Timestamp getEndTime() {
    return endTime;
  }

  public IssueDetectionRun setErrorMessage(String errorMessage) {
    this.errorMessage = errorMessage;
    return this;
  }

  public String getErrorMessage() {
    return errorMessage;
  }

  public IssueDetectionRun setJobRunId(String jobRunId) {
    this.jobRunId = jobRunId;
    return this;
  }

  public String getJobRunId() {
    return jobRunId;
  }

  public IssueDetectionRun setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public IssueDetectionRun setStartTime(Timestamp startTime) {
    this.startTime = startTime;
    return this;
  }

  public Timestamp getStartTime() {
    return startTime;
  }

  public IssueDetectionRun setState(IssueDetectionRunState state) {
    this.state = state;
    return this;
  }

  public IssueDetectionRunState getState() {
    return state;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    IssueDetectionRun that = (IssueDetectionRun) o;
    return Objects.equals(endTime, that.endTime)
        && Objects.equals(errorMessage, that.errorMessage)
        && Objects.equals(jobRunId, that.jobRunId)
        && Objects.equals(name, that.name)
        && Objects.equals(startTime, that.startTime)
        && Objects.equals(state, that.state);
  }

  @Override
  public int hashCode() {
    return Objects.hash(endTime, errorMessage, jobRunId, name, startTime, state);
  }

  @Override
  public String toString() {
    return new ToStringer(IssueDetectionRun.class)
        .add("endTime", endTime)
        .add("errorMessage", errorMessage)
        .add("jobRunId", jobRunId)
        .add("name", name)
        .add("startTime", startTime)
        .add("state", state)
        .toString();
  }
}

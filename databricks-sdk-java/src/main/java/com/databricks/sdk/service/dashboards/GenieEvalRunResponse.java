// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.dashboards;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * A benchmark evaluation run, which records one evaluation result per benchmark question. Poll the
 * run until its status is terminal, then list its results. All evaluation run methods require CAN
 * EDIT permission on the Agent.
 */
@Generated
public class GenieEvalRunResponse {
  /** Timestamp when the run was created, in milliseconds since the epoch. */
  @JsonProperty("created_timestamp")
  private Long createdTimestamp;

  /** The unique identifier for the evaluation run. */
  @JsonProperty("eval_run_id")
  private String evalRunId;

  /**
   * Status of the run, derived from its results. The run is RUNNING while any question has not
   * finished, and DONE once every question has finished, whether it was assessed or failed.
   * EVALUATION_CANCELLED means the run was cancelled, and EVALUATION_TIMEOUT means its background
   * job stopped, before every question finished. DONE, EVALUATION_CANCELLED and EVALUATION_TIMEOUT
   * are terminal. NOT_STARTED and EVALUATION_FAILED appear only on results.
   */
  @JsonProperty("eval_run_status")
  private EvaluationStatusType evalRunStatus;

  /** The mode Genie used to answer the benchmark questions. */
  @JsonProperty("execution_mode")
  private GenieEvalExecutionMode executionMode;

  /** Timestamp when the run was last updated, in milliseconds since the epoch. */
  @JsonProperty("last_updated_timestamp")
  private Long lastUpdatedTimestamp;

  /** Number of questions whose result is assessed GOOD, including results assessed manually. */
  @JsonProperty("num_correct")
  private Long numCorrect;

  /**
   * Number of finished questions, whether assessed (DONE) or failed (EVALUATION_FAILED). Cancelled
   * and timed-out questions are not counted.
   */
  @JsonProperty("num_done")
  private Long numDone;

  /** Number of finished questions assessed NEEDS_REVIEW and not yet reviewed manually. */
  @JsonProperty("num_needs_review")
  private Long numNeedsReview;

  /** Number of questions in the run. */
  @JsonProperty("num_questions")
  private Long numQuestions;

  /** ID of the user who started the run. */
  @JsonProperty("run_by_user")
  private Long runByUser;

  public GenieEvalRunResponse setCreatedTimestamp(Long createdTimestamp) {
    this.createdTimestamp = createdTimestamp;
    return this;
  }

  public Long getCreatedTimestamp() {
    return createdTimestamp;
  }

  public GenieEvalRunResponse setEvalRunId(String evalRunId) {
    this.evalRunId = evalRunId;
    return this;
  }

  public String getEvalRunId() {
    return evalRunId;
  }

  public GenieEvalRunResponse setEvalRunStatus(EvaluationStatusType evalRunStatus) {
    this.evalRunStatus = evalRunStatus;
    return this;
  }

  public EvaluationStatusType getEvalRunStatus() {
    return evalRunStatus;
  }

  public GenieEvalRunResponse setExecutionMode(GenieEvalExecutionMode executionMode) {
    this.executionMode = executionMode;
    return this;
  }

  public GenieEvalExecutionMode getExecutionMode() {
    return executionMode;
  }

  public GenieEvalRunResponse setLastUpdatedTimestamp(Long lastUpdatedTimestamp) {
    this.lastUpdatedTimestamp = lastUpdatedTimestamp;
    return this;
  }

  public Long getLastUpdatedTimestamp() {
    return lastUpdatedTimestamp;
  }

  public GenieEvalRunResponse setNumCorrect(Long numCorrect) {
    this.numCorrect = numCorrect;
    return this;
  }

  public Long getNumCorrect() {
    return numCorrect;
  }

  public GenieEvalRunResponse setNumDone(Long numDone) {
    this.numDone = numDone;
    return this;
  }

  public Long getNumDone() {
    return numDone;
  }

  public GenieEvalRunResponse setNumNeedsReview(Long numNeedsReview) {
    this.numNeedsReview = numNeedsReview;
    return this;
  }

  public Long getNumNeedsReview() {
    return numNeedsReview;
  }

  public GenieEvalRunResponse setNumQuestions(Long numQuestions) {
    this.numQuestions = numQuestions;
    return this;
  }

  public Long getNumQuestions() {
    return numQuestions;
  }

  public GenieEvalRunResponse setRunByUser(Long runByUser) {
    this.runByUser = runByUser;
    return this;
  }

  public Long getRunByUser() {
    return runByUser;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    GenieEvalRunResponse that = (GenieEvalRunResponse) o;
    return Objects.equals(createdTimestamp, that.createdTimestamp)
        && Objects.equals(evalRunId, that.evalRunId)
        && Objects.equals(evalRunStatus, that.evalRunStatus)
        && Objects.equals(executionMode, that.executionMode)
        && Objects.equals(lastUpdatedTimestamp, that.lastUpdatedTimestamp)
        && Objects.equals(numCorrect, that.numCorrect)
        && Objects.equals(numDone, that.numDone)
        && Objects.equals(numNeedsReview, that.numNeedsReview)
        && Objects.equals(numQuestions, that.numQuestions)
        && Objects.equals(runByUser, that.runByUser);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        createdTimestamp,
        evalRunId,
        evalRunStatus,
        executionMode,
        lastUpdatedTimestamp,
        numCorrect,
        numDone,
        numNeedsReview,
        numQuestions,
        runByUser);
  }

  @Override
  public String toString() {
    return new ToStringer(GenieEvalRunResponse.class)
        .add("createdTimestamp", createdTimestamp)
        .add("evalRunId", evalRunId)
        .add("evalRunStatus", evalRunStatus)
        .add("executionMode", executionMode)
        .add("lastUpdatedTimestamp", lastUpdatedTimestamp)
        .add("numCorrect", numCorrect)
        .add("numDone", numDone)
        .add("numNeedsReview", numNeedsReview)
        .add("numQuestions", numQuestions)
        .add("runByUser", runByUser)
        .toString();
  }
}

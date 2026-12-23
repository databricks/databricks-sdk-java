// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.dashboards;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

@Generated
public class GenieCreateEvalRunRequest {
  /**
   * IDs of the benchmark questions to evaluate. When empty, every benchmark question for the Agent
   * is evaluated.
   */
  @JsonProperty("benchmark_question_ids")
  private Collection<String> benchmarkQuestionIds;

  /**
   * The mode Genie uses to answer the benchmark questions. The request is rejected if the requested
   * execution mode is not available for the workspace.
   */
  @JsonProperty("execution_mode")
  private GenieEvalExecutionMode executionMode;

  /** The ID associated with the Genie space where the evaluations will be executed. */
  @JsonIgnore private String spaceId;

  public GenieCreateEvalRunRequest setBenchmarkQuestionIds(
      Collection<String> benchmarkQuestionIds) {
    this.benchmarkQuestionIds = benchmarkQuestionIds;
    return this;
  }

  public Collection<String> getBenchmarkQuestionIds() {
    return benchmarkQuestionIds;
  }

  public GenieCreateEvalRunRequest setExecutionMode(GenieEvalExecutionMode executionMode) {
    this.executionMode = executionMode;
    return this;
  }

  public GenieEvalExecutionMode getExecutionMode() {
    return executionMode;
  }

  public GenieCreateEvalRunRequest setSpaceId(String spaceId) {
    this.spaceId = spaceId;
    return this;
  }

  public String getSpaceId() {
    return spaceId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    GenieCreateEvalRunRequest that = (GenieCreateEvalRunRequest) o;
    return Objects.equals(benchmarkQuestionIds, that.benchmarkQuestionIds)
        && Objects.equals(executionMode, that.executionMode)
        && Objects.equals(spaceId, that.spaceId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(benchmarkQuestionIds, executionMode, spaceId);
  }

  @Override
  public String toString() {
    return new ToStringer(GenieCreateEvalRunRequest.class)
        .add("benchmarkQuestionIds", benchmarkQuestionIds)
        .add("executionMode", executionMode)
        .add("spaceId", spaceId)
        .toString();
  }
}

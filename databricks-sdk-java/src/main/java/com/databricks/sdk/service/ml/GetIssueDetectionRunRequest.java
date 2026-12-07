// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class GetIssueDetectionRunRequest {
  /**
   * The run to get, as `experiments/{experiment}/issue-detection-runs/{job_run_id}`, where
   * `{experiment}` is the experiment ID and `{job_run_id}` is the run's Jobs run ID. For example,
   * `experiments/1234567890/issue-detection-runs/987654321`.
   */
  @JsonIgnore private String name;

  public GetIssueDetectionRunRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    GetIssueDetectionRunRequest that = (GetIssueDetectionRunRequest) o;
    return Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name);
  }

  @Override
  public String toString() {
    return new ToStringer(GetIssueDetectionRunRequest.class).add("name", name).toString();
  }
}

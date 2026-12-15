// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Identifies assets to exclude from monitoring. */
@Generated
public class ExcludeAssetSelector {
  /** ID of a job to exclude. Supports up to 100 job exclusions per scope. */
  @JsonProperty("job_id")
  private String jobId;

  public ExcludeAssetSelector setJobId(String jobId) {
    this.jobId = jobId;
    return this;
  }

  public String getJobId() {
    return jobId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ExcludeAssetSelector that = (ExcludeAssetSelector) o;
    return Objects.equals(jobId, that.jobId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(jobId);
  }

  @Override
  public String toString() {
    return new ToStringer(ExcludeAssetSelector.class).add("jobId", jobId).toString();
  }
}

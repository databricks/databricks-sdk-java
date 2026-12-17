// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.jobs;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.Objects;

/** Settings that override job defaults for runs started by this trigger. */
@Generated
public class TriggerConfigurationOverrides {
  /**
   * Job parameter values keyed by name. Keys must be defined on the job. Omitted parameters inherit
   * their job defaults. Values support the dynamic value references available for this trigger
   * type.
   */
  @JsonProperty("job_parameters")
  private Map<String, String> jobParameters;

  public TriggerConfigurationOverrides setJobParameters(Map<String, String> jobParameters) {
    this.jobParameters = jobParameters;
    return this;
  }

  public Map<String, String> getJobParameters() {
    return jobParameters;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    TriggerConfigurationOverrides that = (TriggerConfigurationOverrides) o;
    return Objects.equals(jobParameters, that.jobParameters);
  }

  @Override
  public int hashCode() {
    return Objects.hash(jobParameters);
  }

  @Override
  public String toString() {
    return new ToStringer(TriggerConfigurationOverrides.class)
        .add("jobParameters", jobParameters)
        .toString();
  }
}

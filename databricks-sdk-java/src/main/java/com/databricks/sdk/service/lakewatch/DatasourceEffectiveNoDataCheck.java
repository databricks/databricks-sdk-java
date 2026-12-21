// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Duration;
import java.util.Objects;

/**
 * The no-data check settings in effect for the datasource: the requested settings, with the default
 * filled in for each value left unset.
 */
@Generated
public class DatasourceEffectiveNoDataCheck {
  /**
   * Whether the check is on for the datasource. False when the check was turned off, is off by
   * default for the datasource, or is not supported by it. It reports the settings in effect, not
   * whether a check is running right now.
   */
  @JsonProperty("enabled")
  private Boolean enabled;

  /**
   * How long the datasource can go without new data before the check reports it: the requested
   * `health_checks.no_data_check.threshold`, or 24 hours if none was requested. Always a whole
   * number of hours.
   */
  @JsonProperty("threshold")
  private Duration threshold;

  public DatasourceEffectiveNoDataCheck setEnabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  public Boolean getEnabled() {
    return enabled;
  }

  public DatasourceEffectiveNoDataCheck setThreshold(Duration threshold) {
    this.threshold = threshold;
    return this;
  }

  public Duration getThreshold() {
    return threshold;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    DatasourceEffectiveNoDataCheck that = (DatasourceEffectiveNoDataCheck) o;
    return Objects.equals(enabled, that.enabled) && Objects.equals(threshold, that.threshold);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled, threshold);
  }

  @Override
  public String toString() {
    return new ToStringer(DatasourceEffectiveNoDataCheck.class)
        .add("enabled", enabled)
        .add("threshold", threshold)
        .toString();
  }
}

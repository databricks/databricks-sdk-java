// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Duration;
import java.util.Objects;

/**
 * Settings for the no-data check. The check runs every hour. It raises a critical system error when
 * the datasource has received no new data for longer than `threshold`, and a medium system error
 * when the check cannot run, for example because it cannot read the datasource's tables. Returned
 * exactly as supplied; the settings in effect are reported in
 * `effective_health_checks.no_data_check`.
 */
@Generated
public class DatasourceHealthNoDataCheck {
  /**
   * Whether the check runs. If unset, the datasource keeps its default: on for a supported
   * datasource created after the check became available in its workspace, and off otherwise.
   * Setting it to `true` on a datasource the check does not support is rejected.
   */
  @JsonProperty("enabled")
  private Boolean enabled;

  /**
   * How long the datasource can go without new data before the check reports it, measured from the
   * later of the last data received and the datasource's creation. Must be a whole number of hours
   * from 1 to 720 (30 days), inclusive; any other value, including one with minutes or seconds, is
   * rejected. If unset, the threshold is 24 hours. The check reports at its first hourly run after
   * the threshold passes.
   */
  @JsonProperty("threshold")
  private Duration threshold;

  public DatasourceHealthNoDataCheck setEnabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  public Boolean getEnabled() {
    return enabled;
  }

  public DatasourceHealthNoDataCheck setThreshold(Duration threshold) {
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
    DatasourceHealthNoDataCheck that = (DatasourceHealthNoDataCheck) o;
    return Objects.equals(enabled, that.enabled) && Objects.equals(threshold, that.threshold);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled, threshold);
  }

  @Override
  public String toString() {
    return new ToStringer(DatasourceHealthNoDataCheck.class)
        .add("enabled", enabled)
        .add("threshold", threshold)
        .toString();
  }
}

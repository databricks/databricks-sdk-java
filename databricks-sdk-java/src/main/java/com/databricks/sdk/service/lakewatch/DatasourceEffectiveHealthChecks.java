// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** The health check settings in effect for a datasource. */
@Generated
public class DatasourceEffectiveHealthChecks {
  /**
   * The no-data check settings in effect, with defaults filled in for any value
   * `health_checks.no_data_check` leaves unset.
   */
  @JsonProperty("no_data_check")
  private DatasourceEffectiveNoDataCheck noDataCheck;

  public DatasourceEffectiveHealthChecks setNoDataCheck(
      DatasourceEffectiveNoDataCheck noDataCheck) {
    this.noDataCheck = noDataCheck;
    return this;
  }

  public DatasourceEffectiveNoDataCheck getNoDataCheck() {
    return noDataCheck;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    DatasourceEffectiveHealthChecks that = (DatasourceEffectiveHealthChecks) o;
    return Objects.equals(noDataCheck, that.noDataCheck);
  }

  @Override
  public int hashCode() {
    return Objects.hash(noDataCheck);
  }

  @Override
  public String toString() {
    return new ToStringer(DatasourceEffectiveHealthChecks.class)
        .add("noDataCheck", noDataCheck)
        .toString();
  }
}

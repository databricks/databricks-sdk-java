// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Health check settings for a datasource. Only the no-data check, configured in `no_data_check`, is
 * available.
 */
@Generated
public class DatasourceHealth {
  /**
   * The requested no-data check settings, returned exactly as supplied. A value left unset uses the
   * default that `effective_health_checks.no_data_check` reports.
   */
  @JsonProperty("no_data_check")
  private DatasourceHealthNoDataCheck noDataCheck;

  public DatasourceHealth setNoDataCheck(DatasourceHealthNoDataCheck noDataCheck) {
    this.noDataCheck = noDataCheck;
    return this;
  }

  public DatasourceHealthNoDataCheck getNoDataCheck() {
    return noDataCheck;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    DatasourceHealth that = (DatasourceHealth) o;
    return Objects.equals(noDataCheck, that.noDataCheck);
  }

  @Override
  public int hashCode() {
    return Objects.hash(noDataCheck);
  }

  @Override
  public String toString() {
    return new ToStringer(DatasourceHealth.class).add("noDataCheck", noDataCheck).toString();
  }
}

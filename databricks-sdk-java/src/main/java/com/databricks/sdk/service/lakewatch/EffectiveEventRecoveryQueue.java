// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Event recovery settings currently in effect for a datasource. */
@Generated
public class EffectiveEventRecoveryQueue {
  /**
   * Whether event recovery is in effect for the datasource. False when event recovery is turned off
   * or off by default for the datasource, or when the datasource does not support it. True for a
   * datasource with no parsers even when it retains nothing, as described for
   * `EventRecoveryQueue.enabled`.
   */
  @JsonProperty("enabled")
  private Boolean enabled;

  /**
   * Recovery table, assigned when event recovery is first enabled. The table and its records are
   * retained when event recovery is disabled or the datasource is deleted. Turning event recovery
   * on again writes to this table while the datasource stays in the same schema. Renaming the
   * datasource does not change this table's name. Get, create and update report its catalog and
   * schema under their current names, so they follow renames of the datasource's catalog and
   * schema; list reports the names stored when the table was assigned.
   */
  @JsonProperty("table")
  private TableName table;

  public EffectiveEventRecoveryQueue setEnabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  public Boolean getEnabled() {
    return enabled;
  }

  public EffectiveEventRecoveryQueue setTable(TableName table) {
    this.table = table;
    return this;
  }

  public TableName getTable() {
    return table;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EffectiveEventRecoveryQueue that = (EffectiveEventRecoveryQueue) o;
    return Objects.equals(enabled, that.enabled) && Objects.equals(table, that.table);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled, table);
  }

  @Override
  public String toString() {
    return new ToStringer(EffectiveEventRecoveryQueue.class)
        .add("enabled", enabled)
        .add("table", table)
        .toString();
  }
}

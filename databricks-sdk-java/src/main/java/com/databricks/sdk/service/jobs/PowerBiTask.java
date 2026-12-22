// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.jobs;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

@Generated
public class PowerBiTask {
  /** The resource name of the UC connection to authenticate from Databricks to Power BI */
  @JsonProperty("connection_resource_name")
  private String connectionResourceName;

  /**
   * Incremental refresh policy applied to all IMPORT mode tables in the model. Windows and mode are
   * shared; partition columns are set per-table on PowerBiTable.
   */
  @JsonProperty("incremental_refresh_config")
  private IncrementalRefreshConfig incrementalRefreshConfig;

  /** The semantic model to update */
  @JsonProperty("power_bi_model")
  private PowerBiModel powerBiModel;

  /** Whether the model should be refreshed after the update */
  @JsonProperty("refresh_after_update")
  private Boolean refreshAfterUpdate;

  /** The tables to publish to the semantic model, or, for a data refresh, the tables to refresh. */
  @JsonProperty("tables")
  private Collection<PowerBiTable> tables;

  /** The SQL warehouse ID to use as the Power BI data source */
  @JsonProperty("warehouse_id")
  private String warehouseId;

  public PowerBiTask setConnectionResourceName(String connectionResourceName) {
    this.connectionResourceName = connectionResourceName;
    return this;
  }

  public String getConnectionResourceName() {
    return connectionResourceName;
  }

  public PowerBiTask setIncrementalRefreshConfig(
      IncrementalRefreshConfig incrementalRefreshConfig) {
    this.incrementalRefreshConfig = incrementalRefreshConfig;
    return this;
  }

  public IncrementalRefreshConfig getIncrementalRefreshConfig() {
    return incrementalRefreshConfig;
  }

  public PowerBiTask setPowerBiModel(PowerBiModel powerBiModel) {
    this.powerBiModel = powerBiModel;
    return this;
  }

  public PowerBiModel getPowerBiModel() {
    return powerBiModel;
  }

  public PowerBiTask setRefreshAfterUpdate(Boolean refreshAfterUpdate) {
    this.refreshAfterUpdate = refreshAfterUpdate;
    return this;
  }

  public Boolean getRefreshAfterUpdate() {
    return refreshAfterUpdate;
  }

  public PowerBiTask setTables(Collection<PowerBiTable> tables) {
    this.tables = tables;
    return this;
  }

  public Collection<PowerBiTable> getTables() {
    return tables;
  }

  public PowerBiTask setWarehouseId(String warehouseId) {
    this.warehouseId = warehouseId;
    return this;
  }

  public String getWarehouseId() {
    return warehouseId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    PowerBiTask that = (PowerBiTask) o;
    return Objects.equals(connectionResourceName, that.connectionResourceName)
        && Objects.equals(incrementalRefreshConfig, that.incrementalRefreshConfig)
        && Objects.equals(powerBiModel, that.powerBiModel)
        && Objects.equals(refreshAfterUpdate, that.refreshAfterUpdate)
        && Objects.equals(tables, that.tables)
        && Objects.equals(warehouseId, that.warehouseId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        connectionResourceName,
        incrementalRefreshConfig,
        powerBiModel,
        refreshAfterUpdate,
        tables,
        warehouseId);
  }

  @Override
  public String toString() {
    return new ToStringer(PowerBiTask.class)
        .add("connectionResourceName", connectionResourceName)
        .add("incrementalRefreshConfig", incrementalRefreshConfig)
        .add("powerBiModel", powerBiModel)
        .add("refreshAfterUpdate", refreshAfterUpdate)
        .add("tables", tables)
        .add("warehouseId", warehouseId)
        .toString();
  }
}

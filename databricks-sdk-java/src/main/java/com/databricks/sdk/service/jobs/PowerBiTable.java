// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.jobs;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class PowerBiTable {
  /** The catalog name in Databricks */
  @JsonProperty("catalog")
  private String catalog;

  /**
   * The column used for Power BI's "detect data changes" polling expression on this table. When the
   * task's IncrementalRefreshConfig.detect_data_changes is true, Power BI evaluates
   * MAX(this_column) per partition and skips partitions whose value hasn't changed since the
   * previous refresh. Falls back to incremental_refresh_datetime_column when unset, which is fine
   * for the common case where the partition column is also a good change-detection signal. Set this
   * explicitly when you want to partition on one column (e.g., event_date) but detect changes on
   * another (e.g., last_modified_at).
   */
  @JsonProperty("detect_data_changes_column")
  private String detectDataChangesColumn;

  /**
   * The datetime column used for incremental refresh partitioning on this table. e.g.,
   * "order_date", "updated_at" Only applicable when the task has incremental_refresh_config set and
   * this table uses IMPORT storage mode.
   */
  @JsonProperty("incremental_refresh_datetime_column")
  private String incrementalRefreshDatetimeColumn;

  /** The table name in Databricks */
  @JsonProperty("name")
  private String name;

  /** The schema name in Databricks */
  @JsonProperty("schema")
  private String schema;

  /** The Power BI storage mode of the table */
  @JsonProperty("storage_mode")
  private StorageMode storageMode;

  public PowerBiTable setCatalog(String catalog) {
    this.catalog = catalog;
    return this;
  }

  public String getCatalog() {
    return catalog;
  }

  public PowerBiTable setDetectDataChangesColumn(String detectDataChangesColumn) {
    this.detectDataChangesColumn = detectDataChangesColumn;
    return this;
  }

  public String getDetectDataChangesColumn() {
    return detectDataChangesColumn;
  }

  public PowerBiTable setIncrementalRefreshDatetimeColumn(String incrementalRefreshDatetimeColumn) {
    this.incrementalRefreshDatetimeColumn = incrementalRefreshDatetimeColumn;
    return this;
  }

  public String getIncrementalRefreshDatetimeColumn() {
    return incrementalRefreshDatetimeColumn;
  }

  public PowerBiTable setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public PowerBiTable setSchema(String schema) {
    this.schema = schema;
    return this;
  }

  public String getSchema() {
    return schema;
  }

  public PowerBiTable setStorageMode(StorageMode storageMode) {
    this.storageMode = storageMode;
    return this;
  }

  public StorageMode getStorageMode() {
    return storageMode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    PowerBiTable that = (PowerBiTable) o;
    return Objects.equals(catalog, that.catalog)
        && Objects.equals(detectDataChangesColumn, that.detectDataChangesColumn)
        && Objects.equals(incrementalRefreshDatetimeColumn, that.incrementalRefreshDatetimeColumn)
        && Objects.equals(name, that.name)
        && Objects.equals(schema, that.schema)
        && Objects.equals(storageMode, that.storageMode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        catalog,
        detectDataChangesColumn,
        incrementalRefreshDatetimeColumn,
        name,
        schema,
        storageMode);
  }

  @Override
  public String toString() {
    return new ToStringer(PowerBiTable.class)
        .add("catalog", catalog)
        .add("detectDataChangesColumn", detectDataChangesColumn)
        .add("incrementalRefreshDatetimeColumn", incrementalRefreshDatetimeColumn)
        .add("name", name)
        .add("schema", schema)
        .add("storageMode", storageMode)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.postgres;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.FieldMask;
import java.util.Objects;

@Generated
public class UpdateSyncedTableRequest {
  /**
   * The full resource name of the synced table, where (catalog, schema, table) are the Unity
   * Catalog names of the synced table.
   *
   * <p>Format: "synced_tables/{catalog}.{schema}.{table}".
   *
   * <p>For the corresponding source table in Unity Catalog, look for the "source_table_full_name"
   * attribute.
   */
  @JsonIgnore private String name;

  /** */
  @JsonProperty("synced_table")
  private SyncedTable syncedTable;

  /** The list of fields to update. Updatable paths include spec.accelerated_sync and *. */
  @JsonIgnore
  @QueryParam("update_mask")
  private FieldMask updateMask;

  public UpdateSyncedTableRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public UpdateSyncedTableRequest setSyncedTable(SyncedTable syncedTable) {
    this.syncedTable = syncedTable;
    return this;
  }

  public SyncedTable getSyncedTable() {
    return syncedTable;
  }

  public UpdateSyncedTableRequest setUpdateMask(FieldMask updateMask) {
    this.updateMask = updateMask;
    return this;
  }

  public FieldMask getUpdateMask() {
    return updateMask;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UpdateSyncedTableRequest that = (UpdateSyncedTableRequest) o;
    return Objects.equals(name, that.name)
        && Objects.equals(syncedTable, that.syncedTable)
        && Objects.equals(updateMask, that.updateMask);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, syncedTable, updateMask);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdateSyncedTableRequest.class)
        .add("name", name)
        .add("syncedTable", syncedTable)
        .add("updateMask", updateMask)
        .toString();
  }
}

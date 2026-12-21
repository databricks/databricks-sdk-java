// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Objects;

/** Global distribution freshness of one shared asset in one region. */
@Generated
public class AssetGlobalDistributionStatus {
  /** Type of the shared asset, for example "TABLE" or "VIEW". */
  @JsonProperty("data_object_type")
  private SharedDataObjectDataObjectType dataObjectType;

  /**
   * Completion time of the last successful copy to the region; unset if the asset has never been
   * fully copied there. For a view, the oldest last_replicated_time among its base tables, and
   * unset if any base table has never been copied or the view reads no tables. The view's base
   * tables are copied independently, so this is a lower bound rather than a consistent snapshot.
   */
  @JsonProperty("last_replicated_time")
  private Timestamp lastReplicatedTime;

  /**
   * Delta version of the table copy in the region after the last successful copy. Set only for
   * tables; unset for views and other assets without a Delta version.
   */
  @JsonProperty("replica_table_version")
  private Long replicaTableVersion;

  /** The name the asset is shared as within the share, for example "schema.table". */
  @JsonProperty("shared_as")
  private String sharedAs;

  /** Where the asset stands in Global Distribution for the region. */
  @JsonProperty("state")
  private AssetGlobalDistributionStatusState state;

  public AssetGlobalDistributionStatus setDataObjectType(
      SharedDataObjectDataObjectType dataObjectType) {
    this.dataObjectType = dataObjectType;
    return this;
  }

  public SharedDataObjectDataObjectType getDataObjectType() {
    return dataObjectType;
  }

  public AssetGlobalDistributionStatus setLastReplicatedTime(Timestamp lastReplicatedTime) {
    this.lastReplicatedTime = lastReplicatedTime;
    return this;
  }

  public Timestamp getLastReplicatedTime() {
    return lastReplicatedTime;
  }

  public AssetGlobalDistributionStatus setReplicaTableVersion(Long replicaTableVersion) {
    this.replicaTableVersion = replicaTableVersion;
    return this;
  }

  public Long getReplicaTableVersion() {
    return replicaTableVersion;
  }

  public AssetGlobalDistributionStatus setSharedAs(String sharedAs) {
    this.sharedAs = sharedAs;
    return this;
  }

  public String getSharedAs() {
    return sharedAs;
  }

  public AssetGlobalDistributionStatus setState(AssetGlobalDistributionStatusState state) {
    this.state = state;
    return this;
  }

  public AssetGlobalDistributionStatusState getState() {
    return state;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AssetGlobalDistributionStatus that = (AssetGlobalDistributionStatus) o;
    return Objects.equals(dataObjectType, that.dataObjectType)
        && Objects.equals(lastReplicatedTime, that.lastReplicatedTime)
        && Objects.equals(replicaTableVersion, that.replicaTableVersion)
        && Objects.equals(sharedAs, that.sharedAs)
        && Objects.equals(state, that.state);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataObjectType, lastReplicatedTime, replicaTableVersion, sharedAs, state);
  }

  @Override
  public String toString() {
    return new ToStringer(AssetGlobalDistributionStatus.class)
        .add("dataObjectType", dataObjectType)
        .add("lastReplicatedTime", lastReplicatedTime)
        .add("replicaTableVersion", replicaTableVersion)
        .add("sharedAs", sharedAs)
        .add("state", state)
        .toString();
  }
}

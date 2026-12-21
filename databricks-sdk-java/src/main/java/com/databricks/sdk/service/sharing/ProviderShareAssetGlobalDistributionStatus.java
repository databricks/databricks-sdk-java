// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Objects;

/** Global distribution freshness of one received asset in the caller's metastore region. */
@Generated
public class ProviderShareAssetGlobalDistributionStatus {
  /** Type of the shared asset, for example "TABLE" or "VIEW". */
  @JsonProperty("data_object_type")
  private SharedDataObjectDataObjectType dataObjectType;

  /**
   * Completion time of the last successful copy to the region; unset for a view that reads no
   * tables. For a view, the oldest last_replicated_time among its base tables, which are copied
   * independently, so this is a lower bound rather than a consistent snapshot.
   */
  @JsonProperty("last_replicated_time")
  private Timestamp lastReplicatedTime;

  /** The name the asset is shared as within the share, for example "schema.table". */
  @JsonProperty("shared_as")
  private String sharedAs;

  /** Where the asset stands in Global Distribution for the caller's region. */
  @JsonProperty("state")
  private AssetGlobalDistributionStatusState state;

  public ProviderShareAssetGlobalDistributionStatus setDataObjectType(
      SharedDataObjectDataObjectType dataObjectType) {
    this.dataObjectType = dataObjectType;
    return this;
  }

  public SharedDataObjectDataObjectType getDataObjectType() {
    return dataObjectType;
  }

  public ProviderShareAssetGlobalDistributionStatus setLastReplicatedTime(
      Timestamp lastReplicatedTime) {
    this.lastReplicatedTime = lastReplicatedTime;
    return this;
  }

  public Timestamp getLastReplicatedTime() {
    return lastReplicatedTime;
  }

  public ProviderShareAssetGlobalDistributionStatus setSharedAs(String sharedAs) {
    this.sharedAs = sharedAs;
    return this;
  }

  public String getSharedAs() {
    return sharedAs;
  }

  public ProviderShareAssetGlobalDistributionStatus setState(
      AssetGlobalDistributionStatusState state) {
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
    ProviderShareAssetGlobalDistributionStatus that =
        (ProviderShareAssetGlobalDistributionStatus) o;
    return Objects.equals(dataObjectType, that.dataObjectType)
        && Objects.equals(lastReplicatedTime, that.lastReplicatedTime)
        && Objects.equals(sharedAs, that.sharedAs)
        && Objects.equals(state, that.state);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataObjectType, lastReplicatedTime, sharedAs, state);
  }

  @Override
  public String toString() {
    return new ToStringer(ProviderShareAssetGlobalDistributionStatus.class)
        .add("dataObjectType", dataObjectType)
        .add("lastReplicatedTime", lastReplicatedTime)
        .add("sharedAs", sharedAs)
        .add("state", state)
        .toString();
  }
}

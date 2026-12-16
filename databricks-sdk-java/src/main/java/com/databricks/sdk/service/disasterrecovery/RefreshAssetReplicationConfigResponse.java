// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.disasterrecovery;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** The result of RefreshAssetReplicationConfig. */
@Generated
public class RefreshAssetReplicationConfigResponse {
  /** The failover group after the call. With validate_only, the group as it is now. */
  @JsonProperty("failover_group")
  private FailoverGroup failoverGroup;

  public RefreshAssetReplicationConfigResponse setFailoverGroup(FailoverGroup failoverGroup) {
    this.failoverGroup = failoverGroup;
    return this;
  }

  public FailoverGroup getFailoverGroup() {
    return failoverGroup;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RefreshAssetReplicationConfigResponse that = (RefreshAssetReplicationConfigResponse) o;
    return Objects.equals(failoverGroup, that.failoverGroup);
  }

  @Override
  public int hashCode() {
    return Objects.hash(failoverGroup);
  }

  @Override
  public String toString() {
    return new ToStringer(RefreshAssetReplicationConfigResponse.class)
        .add("failoverGroup", failoverGroup)
        .toString();
  }
}

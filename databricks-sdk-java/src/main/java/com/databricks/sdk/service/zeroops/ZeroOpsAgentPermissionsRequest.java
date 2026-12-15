// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

@Generated
public class ZeroOpsAgentPermissionsRequest {
  /** */
  @JsonProperty("access_control_list")
  private Collection<ZeroOpsAgentAccessControlRequest> accessControlList;

  /** The ZeroOps agent for which to get or manage permissions. */
  @JsonIgnore private String agentId;

  public ZeroOpsAgentPermissionsRequest setAccessControlList(
      Collection<ZeroOpsAgentAccessControlRequest> accessControlList) {
    this.accessControlList = accessControlList;
    return this;
  }

  public Collection<ZeroOpsAgentAccessControlRequest> getAccessControlList() {
    return accessControlList;
  }

  public ZeroOpsAgentPermissionsRequest setAgentId(String agentId) {
    this.agentId = agentId;
    return this;
  }

  public String getAgentId() {
    return agentId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ZeroOpsAgentPermissionsRequest that = (ZeroOpsAgentPermissionsRequest) o;
    return Objects.equals(accessControlList, that.accessControlList)
        && Objects.equals(agentId, that.agentId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accessControlList, agentId);
  }

  @Override
  public String toString() {
    return new ToStringer(ZeroOpsAgentPermissionsRequest.class)
        .add("accessControlList", accessControlList)
        .add("agentId", agentId)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class GetZeroOpsAgentPermissionLevelsRequest {
  /** The ZeroOps agent for which to get or manage permissions. */
  @JsonIgnore private String agentId;

  public GetZeroOpsAgentPermissionLevelsRequest setAgentId(String agentId) {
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
    GetZeroOpsAgentPermissionLevelsRequest that = (GetZeroOpsAgentPermissionLevelsRequest) o;
    return Objects.equals(agentId, that.agentId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(agentId);
  }

  @Override
  public String toString() {
    return new ToStringer(GetZeroOpsAgentPermissionLevelsRequest.class)
        .add("agentId", agentId)
        .toString();
  }
}

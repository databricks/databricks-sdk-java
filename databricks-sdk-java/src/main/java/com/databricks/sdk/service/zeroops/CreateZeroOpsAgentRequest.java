// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class CreateZeroOpsAgentRequest {
  /** The configuration for the new agent. Its `name` and output-only fields are ignored. */
  @JsonProperty("zero_ops_agent")
  private ZeroOpsAgent zeroOpsAgent;

  /**
   * Optional client-chosen ID: 1-63 lowercase ASCII letters, digits, or hyphens; for example,
   * `daily-monitor` produces `agents/daily-monitor`. If you omit the ID, the server generates one.
   * If the ID is already in use, the API returns either `ALREADY_EXISTS` or
   * `RESOURCE_ALREADY_EXISTS`.
   */
  @JsonIgnore
  @QueryParam("zero_ops_agent_id")
  private String zeroOpsAgentId;

  public CreateZeroOpsAgentRequest setZeroOpsAgent(ZeroOpsAgent zeroOpsAgent) {
    this.zeroOpsAgent = zeroOpsAgent;
    return this;
  }

  public ZeroOpsAgent getZeroOpsAgent() {
    return zeroOpsAgent;
  }

  public CreateZeroOpsAgentRequest setZeroOpsAgentId(String zeroOpsAgentId) {
    this.zeroOpsAgentId = zeroOpsAgentId;
    return this;
  }

  public String getZeroOpsAgentId() {
    return zeroOpsAgentId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CreateZeroOpsAgentRequest that = (CreateZeroOpsAgentRequest) o;
    return Objects.equals(zeroOpsAgent, that.zeroOpsAgent)
        && Objects.equals(zeroOpsAgentId, that.zeroOpsAgentId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(zeroOpsAgent, zeroOpsAgentId);
  }

  @Override
  public String toString() {
    return new ToStringer(CreateZeroOpsAgentRequest.class)
        .add("zeroOpsAgent", zeroOpsAgent)
        .add("zeroOpsAgentId", zeroOpsAgentId)
        .toString();
  }
}

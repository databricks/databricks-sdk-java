// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class CreateZeroOpsAgentRequest {
  /** The configuration for the new agent. Its `name` and output-only fields are ignored. */
  @JsonProperty("zero_ops_agent")
  private ZeroOpsAgent zeroOpsAgent;

  public CreateZeroOpsAgentRequest setZeroOpsAgent(ZeroOpsAgent zeroOpsAgent) {
    this.zeroOpsAgent = zeroOpsAgent;
    return this;
  }

  public ZeroOpsAgent getZeroOpsAgent() {
    return zeroOpsAgent;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CreateZeroOpsAgentRequest that = (CreateZeroOpsAgentRequest) o;
    return Objects.equals(zeroOpsAgent, that.zeroOpsAgent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(zeroOpsAgent);
  }

  @Override
  public String toString() {
    return new ToStringer(CreateZeroOpsAgentRequest.class)
        .add("zeroOpsAgent", zeroOpsAgent)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.FieldMask;
import java.util.Objects;

@Generated
public class UpdateZeroOpsAgentRequest {
  /**
   * The agent's immutable resource name, in the format `agents/{zero_ops_agent_id}`. Ignored when
   * creating an agent; identifies the agent when updating it.
   */
  @JsonIgnore private String name;

  /**
   * Required, non-empty paths relative to `ZeroOpsAgent`. Supports `*` for full replacement of
   * mutable configuration. Repeated fields are replaced as a whole. If an optional field is
   * included in `update_mask` but omitted from the request, it is cleared. Fields outside the mask
   * are unchanged. Output-only fields and their paths are ignored. Unknown fields, unknown paths,
   * and identifier changes return `INVALID_PARAMETER_VALUE`.
   *
   * <p>Required configuration must remain valid after the update. Existing `job_id` and `schema`
   * selectors that reference deleted or inaccessible assets don't block updates, including when the
   * client sends an updated scope. New references are rejected if the asset doesn't exist or the
   * caller doesn't have access to it. Note that if the run-as identity loses access to an asset,
   * the agent won't investigate any new issues with that asset, even if it remains in scope.
   */
  @JsonIgnore
  @QueryParam("update_mask")
  private FieldMask updateMask;

  /**
   * The agent configuration with the desired changes. Set `name` to identify the existing agent and
   * `update_mask` to select the fields to update.
   */
  @JsonProperty("zero_ops_agent")
  private ZeroOpsAgent zeroOpsAgent;

  public UpdateZeroOpsAgentRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public UpdateZeroOpsAgentRequest setUpdateMask(FieldMask updateMask) {
    this.updateMask = updateMask;
    return this;
  }

  public FieldMask getUpdateMask() {
    return updateMask;
  }

  public UpdateZeroOpsAgentRequest setZeroOpsAgent(ZeroOpsAgent zeroOpsAgent) {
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
    UpdateZeroOpsAgentRequest that = (UpdateZeroOpsAgentRequest) o;
    return Objects.equals(name, that.name)
        && Objects.equals(updateMask, that.updateMask)
        && Objects.equals(zeroOpsAgent, that.zeroOpsAgent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, updateMask, zeroOpsAgent);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdateZeroOpsAgentRequest.class)
        .add("name", name)
        .add("updateMask", updateMask)
        .add("zeroOpsAgent", zeroOpsAgent)
        .toString();
  }
}

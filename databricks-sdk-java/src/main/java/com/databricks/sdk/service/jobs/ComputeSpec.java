// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.jobs;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * ComputeSpec: compute configuration — accelerator type and total accelerator count across all
 * nodes.
 */
@Generated
public class ComputeSpec {
  /**
   * Total number of accelerators across all nodes. Must be a positive multiple of the per-node
   * accelerator count encoded in `accelerator_type`. For example, `GPU_8xH100` with
   * `accelerator_count: 16` allocates 2 nodes (8 GPUs per node).
   */
  @JsonProperty("accelerator_count")
  private Long acceleratorCount;

  /**
   * ID of the GPU Pool to use for this deployment. The pool must be accessible in the workspace and
   * support the requested accelerator type. An invalid or inaccessible pool is rejected and the
   * workload will not fall back to on-demand capacity. When omitted, the workspace's default
   * capacity selection applies.
   */
  @JsonProperty("accelerator_pool_id")
  private String acceleratorPoolId;

  /**
   * Hardware accelerator type (for example, `GPU_1xA10` or `GPU_8xH100`). The number of
   * accelerators per node is encoded in the enum value — `GPU_8xH100` means 8 H100 GPUs per node.
   */
  @JsonProperty("accelerator_type")
  private ComputeSpecAcceleratorType acceleratorType;

  /**
   * Legacy alias for `accelerator_pool_id`. Use `accelerator_pool_id` for new configurations. If
   * both fields are set, they must contain the same ID.
   */
  @JsonProperty("provisioned_capacity_id")
  private String provisionedCapacityId;

  public ComputeSpec setAcceleratorCount(Long acceleratorCount) {
    this.acceleratorCount = acceleratorCount;
    return this;
  }

  public Long getAcceleratorCount() {
    return acceleratorCount;
  }

  public ComputeSpec setAcceleratorPoolId(String acceleratorPoolId) {
    this.acceleratorPoolId = acceleratorPoolId;
    return this;
  }

  public String getAcceleratorPoolId() {
    return acceleratorPoolId;
  }

  public ComputeSpec setAcceleratorType(ComputeSpecAcceleratorType acceleratorType) {
    this.acceleratorType = acceleratorType;
    return this;
  }

  public ComputeSpecAcceleratorType getAcceleratorType() {
    return acceleratorType;
  }

  public ComputeSpec setProvisionedCapacityId(String provisionedCapacityId) {
    this.provisionedCapacityId = provisionedCapacityId;
    return this;
  }

  public String getProvisionedCapacityId() {
    return provisionedCapacityId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ComputeSpec that = (ComputeSpec) o;
    return Objects.equals(acceleratorCount, that.acceleratorCount)
        && Objects.equals(acceleratorPoolId, that.acceleratorPoolId)
        && Objects.equals(acceleratorType, that.acceleratorType)
        && Objects.equals(provisionedCapacityId, that.provisionedCapacityId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        acceleratorCount, acceleratorPoolId, acceleratorType, provisionedCapacityId);
  }

  @Override
  public String toString() {
    return new ToStringer(ComputeSpec.class)
        .add("acceleratorCount", acceleratorCount)
        .add("acceleratorPoolId", acceleratorPoolId)
        .add("acceleratorType", acceleratorType)
        .add("provisionedCapacityId", provisionedCapacityId)
        .toString();
  }
}

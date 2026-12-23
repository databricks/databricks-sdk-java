// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.jobs;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class Compute {
  /**
   * ID of the GPU Pool to run on, `AUTO` to let AI Runtime pick an accessible pool for the
   * accelerator type, or `ON_DEMAND` for on-demand capacity. Requires `hardware_accelerator`; a
   * named pool must be accessible in the workspace and support that accelerator type. An invalid or
   * inaccessible pool, or `AUTO` with no usable pool, fails the run rather than falling back to
   * on-demand capacity. When omitted, the notebook's or workspace's GPU pool setting applies.
   */
  @JsonProperty("accelerator_pool_id")
  private String acceleratorPoolId;

  /** Hardware accelerator configuration for Serverless GPU workloads. */
  @JsonProperty("hardware_accelerator")
  private com.databricks.sdk.service.compute.HardwareAcceleratorType hardwareAccelerator;

  public Compute setAcceleratorPoolId(String acceleratorPoolId) {
    this.acceleratorPoolId = acceleratorPoolId;
    return this;
  }

  public String getAcceleratorPoolId() {
    return acceleratorPoolId;
  }

  public Compute setHardwareAccelerator(
      com.databricks.sdk.service.compute.HardwareAcceleratorType hardwareAccelerator) {
    this.hardwareAccelerator = hardwareAccelerator;
    return this;
  }

  public com.databricks.sdk.service.compute.HardwareAcceleratorType getHardwareAccelerator() {
    return hardwareAccelerator;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Compute that = (Compute) o;
    return Objects.equals(acceleratorPoolId, that.acceleratorPoolId)
        && Objects.equals(hardwareAccelerator, that.hardwareAccelerator);
  }

  @Override
  public int hashCode() {
    return Objects.hash(acceleratorPoolId, hardwareAccelerator);
  }

  @Override
  public String toString() {
    return new ToStringer(Compute.class)
        .add("acceleratorPoolId", acceleratorPoolId)
        .add("hardwareAccelerator", hardwareAccelerator)
        .toString();
  }
}

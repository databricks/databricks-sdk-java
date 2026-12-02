// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sandbox;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Duration;
import java.util.Objects;

@Generated
public class ComputeSpec {
  /**
   * Requested vCPUs, for example 8. If this is unset and memory_mib is set, the sandbox gets one
   * vCPU per 4096 MiB. Currently, CPU must be a whole number and CPU and memory must match a
   * supported regional configuration at this ratio. Supported only for Lakebox MicroVM sandboxes.
   * Cannot be combined with sandbox_size. Both fields are create-only. Reads return both resolved
   * values for explicitly sized sandboxes.
   */
  @JsonProperty("cpu")
  private Double cpu;

  /**
   * Idle time after which the sandbox is automatically stopped. Unset or 0 disables inactivity
   * auto-stop. Negative values are rejected. Can be changed on an existing sandbox with
   * UpdateSandbox.
   */
  @JsonProperty("inactivity_timeout")
  private Duration inactivityTimeout;

  /**
   * Requested memory in MiB. If this is unset and cpu is set, the sandbox gets 4096 MiB per vCPU.
   * The same restrictions apply as for cpu.
   */
  @JsonProperty("memory_mib")
  private Long memoryMib;

  public ComputeSpec setCpu(Double cpu) {
    this.cpu = cpu;
    return this;
  }

  public Double getCpu() {
    return cpu;
  }

  public ComputeSpec setInactivityTimeout(Duration inactivityTimeout) {
    this.inactivityTimeout = inactivityTimeout;
    return this;
  }

  public Duration getInactivityTimeout() {
    return inactivityTimeout;
  }

  public ComputeSpec setMemoryMib(Long memoryMib) {
    this.memoryMib = memoryMib;
    return this;
  }

  public Long getMemoryMib() {
    return memoryMib;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ComputeSpec that = (ComputeSpec) o;
    return Objects.equals(cpu, that.cpu)
        && Objects.equals(inactivityTimeout, that.inactivityTimeout)
        && Objects.equals(memoryMib, that.memoryMib);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cpu, inactivityTimeout, memoryMib);
  }

  @Override
  public String toString() {
    return new ToStringer(ComputeSpec.class)
        .add("cpu", cpu)
        .add("inactivityTimeout", inactivityTimeout)
        .add("memoryMib", memoryMib)
        .toString();
  }
}

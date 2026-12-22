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
   * Number of vCPUs, set at creation. See [compute sizes].
   *
   * <p>[compute sizes]: https://docs.databricks.com/en/compute/serverless/sandbox#compute-size
   */
  @JsonProperty("cpu")
  private Double cpu;

  /**
   * Idle time after which the sandbox is automatically stopped. Unset or 0 disables inactivity
   * auto-stop. Otherwise the minimum is 30s; shorter and negative values are rejected. Can be
   * changed on an existing sandbox with UpdateSandbox.
   */
  @JsonProperty("inactivity_timeout")
  private Duration inactivityTimeout;

  /**
   * Memory in MiB, set at creation. See [compute sizes].
   *
   * <p>[compute sizes]: https://docs.databricks.com/en/compute/serverless/sandbox#compute-size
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

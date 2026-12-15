// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sandbox;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class SandboxSpec {
  /** Compute settings requested for the sandbox, such as the inactivity timeout. */
  @JsonProperty("compute")
  private ComputeSpec compute;

  /** Software environment for the sandbox, such as the container image it runs. */
  @JsonProperty("environment")
  private EnvironmentSpec environment;

  /**
   * The sandbox's Databricks credentials. Omit this field to give the sandbox a workspace access
   * token with your permissions. List `api_scopes` to limit that token to specific APIs. Set it
   * with no `api_scopes` for a sandbox with no Databricks credentials. This setting is fixed when
   * the sandbox is created.
   */
  @JsonProperty("identity")
  private IdentitySpec identity;

  /** Network configuration requested for the sandbox. */
  @JsonProperty("network")
  private NetworkSpec network;

  /** Persistence configuration requested for the sandbox at creation time. */
  @JsonProperty("storage")
  private StorageSpec storage;

  public SandboxSpec setCompute(ComputeSpec compute) {
    this.compute = compute;
    return this;
  }

  public ComputeSpec getCompute() {
    return compute;
  }

  public SandboxSpec setEnvironment(EnvironmentSpec environment) {
    this.environment = environment;
    return this;
  }

  public EnvironmentSpec getEnvironment() {
    return environment;
  }

  public SandboxSpec setIdentity(IdentitySpec identity) {
    this.identity = identity;
    return this;
  }

  public IdentitySpec getIdentity() {
    return identity;
  }

  public SandboxSpec setNetwork(NetworkSpec network) {
    this.network = network;
    return this;
  }

  public NetworkSpec getNetwork() {
    return network;
  }

  public SandboxSpec setStorage(StorageSpec storage) {
    this.storage = storage;
    return this;
  }

  public StorageSpec getStorage() {
    return storage;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    SandboxSpec that = (SandboxSpec) o;
    return Objects.equals(compute, that.compute)
        && Objects.equals(environment, that.environment)
        && Objects.equals(identity, that.identity)
        && Objects.equals(network, that.network)
        && Objects.equals(storage, that.storage);
  }

  @Override
  public int hashCode() {
    return Objects.hash(compute, environment, identity, network, storage);
  }

  @Override
  public String toString() {
    return new ToStringer(SandboxSpec.class)
        .add("compute", compute)
        .add("environment", environment)
        .add("identity", identity)
        .add("network", network)
        .add("storage", storage)
        .toString();
  }
}

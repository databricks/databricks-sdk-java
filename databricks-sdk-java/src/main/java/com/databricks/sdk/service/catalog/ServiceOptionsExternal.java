// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Duration;
import java.util.Objects;

/** A policy evaluated by an external provider, called through a Unity Catalog connection. */
@Generated
public class ServiceOptionsExternal {
  /**
   * Resource name of the Unity Catalog connection used to call the external provider, in the form
   * `connections/{catalog}.{schema}.{connection}`.
   */
  @JsonProperty("connection_name")
  private String connectionName;

  /**
   * Whether the referenced connection has been deleted or can no longer be found. If its name can
   * no longer be determined, `connection_name` is empty.
   */
  @JsonProperty("is_deleted")
  private Boolean isDeleted;

  /** Subpath appended to the connection's base URL. If unset, `/` is used. */
  @JsonProperty("path")
  private String path;

  /** Provider-specific configuration supplied on every evaluation, as a JSON object. */
  @JsonProperty("policy_config")
  private String policyConfig;

  /** Maximum external evaluation time, from 1ms to 10s. If unset, 5 seconds is used. */
  @JsonProperty("timeout")
  private Duration timeout;

  public ServiceOptionsExternal setConnectionName(String connectionName) {
    this.connectionName = connectionName;
    return this;
  }

  public String getConnectionName() {
    return connectionName;
  }

  public ServiceOptionsExternal setIsDeleted(Boolean isDeleted) {
    this.isDeleted = isDeleted;
    return this;
  }

  public Boolean getIsDeleted() {
    return isDeleted;
  }

  public ServiceOptionsExternal setPath(String path) {
    this.path = path;
    return this;
  }

  public String getPath() {
    return path;
  }

  public ServiceOptionsExternal setPolicyConfig(String policyConfig) {
    this.policyConfig = policyConfig;
    return this;
  }

  public String getPolicyConfig() {
    return policyConfig;
  }

  public ServiceOptionsExternal setTimeout(Duration timeout) {
    this.timeout = timeout;
    return this;
  }

  public Duration getTimeout() {
    return timeout;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsExternal that = (ServiceOptionsExternal) o;
    return Objects.equals(connectionName, that.connectionName)
        && Objects.equals(isDeleted, that.isDeleted)
        && Objects.equals(path, that.path)
        && Objects.equals(policyConfig, that.policyConfig)
        && Objects.equals(timeout, that.timeout);
  }

  @Override
  public int hashCode() {
    return Objects.hash(connectionName, isDeleted, path, policyConfig, timeout);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsExternal.class)
        .add("connectionName", connectionName)
        .add("isDeleted", isDeleted)
        .add("path", path)
        .add("policyConfig", policyConfig)
        .add("timeout", timeout)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sandbox;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Storage configuration for the sandbox. */
@Generated
public class StorageSpec {
  /**
   * Whether sandbox files persist across stop and start. If omitted, the service selects a default
   * for the workspace and sandbox creator. This setting is fixed when the sandbox is created. When
   * false, no persistent volume is allocated, and StopSandbox and StartSandbox are unavailable. Use
   * CreateSandbox and DeleteSandbox for these sandboxes.
   */
  @JsonProperty("persistence_enabled")
  private Boolean persistenceEnabled;

  public StorageSpec setPersistenceEnabled(Boolean persistenceEnabled) {
    this.persistenceEnabled = persistenceEnabled;
    return this;
  }

  public Boolean getPersistenceEnabled() {
    return persistenceEnabled;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    StorageSpec that = (StorageSpec) o;
    return Objects.equals(persistenceEnabled, that.persistenceEnabled);
  }

  @Override
  public int hashCode() {
    return Objects.hash(persistenceEnabled);
  }

  @Override
  public String toString() {
    return new ToStringer(StorageSpec.class)
        .add("persistenceEnabled", persistenceEnabled)
        .toString();
  }
}

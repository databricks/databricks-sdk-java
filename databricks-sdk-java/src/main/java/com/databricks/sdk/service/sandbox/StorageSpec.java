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
   * Whether the home directory persists when the sandbox stops. Set at creation. See [storage].
   *
   * <p>[storage]: https://docs.databricks.com/en/compute/serverless/sandbox#storage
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

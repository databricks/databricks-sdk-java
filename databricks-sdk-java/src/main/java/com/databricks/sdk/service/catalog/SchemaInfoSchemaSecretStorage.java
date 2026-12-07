// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Configures how secrets in a schema are stored. */
@Generated
public class SchemaInfoSchemaSecretStorage {
  /**
   * To bind external storage, set storage_type to STORAGE_TYPE_EXTERNAL and supply the
   * secret-manager connection name. Omit the name for managed storage. Reads return the
   * connection's current name when available. Updates resolve a supplied name at update time.
   */
  @JsonProperty("connection_name")
  private String connectionName;

  /** Whether secrets are managed by Databricks or imported from an external secret manager. */
  @JsonProperty("storage_type")
  private SchemaInfoSchemaSecretStorageStorageType storageType;

  public SchemaInfoSchemaSecretStorage setConnectionName(String connectionName) {
    this.connectionName = connectionName;
    return this;
  }

  public String getConnectionName() {
    return connectionName;
  }

  public SchemaInfoSchemaSecretStorage setStorageType(
      SchemaInfoSchemaSecretStorageStorageType storageType) {
    this.storageType = storageType;
    return this;
  }

  public SchemaInfoSchemaSecretStorageStorageType getStorageType() {
    return storageType;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    SchemaInfoSchemaSecretStorage that = (SchemaInfoSchemaSecretStorage) o;
    return Objects.equals(connectionName, that.connectionName)
        && Objects.equals(storageType, that.storageType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(connectionName, storageType);
  }

  @Override
  public String toString() {
    return new ToStringer(SchemaInfoSchemaSecretStorage.class)
        .add("connectionName", connectionName)
        .add("storageType", storageType)
        .toString();
  }
}

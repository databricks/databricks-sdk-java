// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.Objects;

@Generated
public class UpdateSchema {
  /** User-provided free-form text description. */
  @JsonProperty("comment")
  private String comment;

  /**
   * Dropped objects in the schema remain recoverable for this number of hours before they are
   * permanently purged. The value must be 0 or within the range allowed for the metastore. Schemas
   * that do not set their own value inherit the parent catalog's value.
   */
  @JsonProperty("custom_max_retention_hours")
  private Long customMaxRetentionHours;

  /**
   * Whether predictive optimization is enabled for this schema and the objects under it. Valid
   * values are ENABLE, DISABLE, and INHERIT, where INHERIT applies the parent catalog's setting.
   * New schemas start as INHERIT. It cannot be set when creating a schema; use the update method
   * instead.
   */
  @JsonProperty("enable_predictive_optimization")
  private EnablePredictiveOptimization enablePredictiveOptimization;

  /** Full name of the schema, in the form catalog_name.schema_name. */
  @JsonIgnore private String fullName;

  /** New name for the schema. */
  @JsonProperty("new_name")
  private String newName;

  /**
   * The user or group that owns the schema. The creator becomes the owner, and the owner can be
   * changed only through the update method.
   */
  @JsonProperty("owner")
  private String owner;

  /** A map of key-value properties attached to the securable. */
  @JsonProperty("properties")
  private Map<String, String> properties;

  /**
   * Secret storage for a schema directly under a catalog. Create returns the resolved storage,
   * defaulting to managed when omitted. Nested schemas reject this setting and omit it on Create. A
   * full GetSchema returns the external binding or a recorded explicit MANAGED selection. It omits
   * an implicit managed default.
   *
   * <p>On update, omitting this field preserves the binding. An empty object or
   * STORAGE_TYPE_UNSPECIFIED without a connection name resets storage to the managed default. To
   * request managed storage explicitly, set storage_type to STORAGE_TYPE_MANAGED. Switching from
   * managed to external checks that the schema's secret store is empty. After switching between
   * external connections, earlier imports can remain visible until reconciliation. Switching to
   * managed hides imported Unity Catalog entries. Reads can remove those entries, and remaining
   * entries can prevent switching back. Reimport creates new entries with new IDs, so direct grants
   * must be reapplied. Values remain in the external secret manager.
   */
  @JsonProperty("secret_storage")
  private SchemaInfoSchemaSecretStorage secretStorage;

  public UpdateSchema setComment(String comment) {
    this.comment = comment;
    return this;
  }

  public String getComment() {
    return comment;
  }

  public UpdateSchema setCustomMaxRetentionHours(Long customMaxRetentionHours) {
    this.customMaxRetentionHours = customMaxRetentionHours;
    return this;
  }

  public Long getCustomMaxRetentionHours() {
    return customMaxRetentionHours;
  }

  public UpdateSchema setEnablePredictiveOptimization(
      EnablePredictiveOptimization enablePredictiveOptimization) {
    this.enablePredictiveOptimization = enablePredictiveOptimization;
    return this;
  }

  public EnablePredictiveOptimization getEnablePredictiveOptimization() {
    return enablePredictiveOptimization;
  }

  public UpdateSchema setFullName(String fullName) {
    this.fullName = fullName;
    return this;
  }

  public String getFullName() {
    return fullName;
  }

  public UpdateSchema setNewName(String newName) {
    this.newName = newName;
    return this;
  }

  public String getNewName() {
    return newName;
  }

  public UpdateSchema setOwner(String owner) {
    this.owner = owner;
    return this;
  }

  public String getOwner() {
    return owner;
  }

  public UpdateSchema setProperties(Map<String, String> properties) {
    this.properties = properties;
    return this;
  }

  public Map<String, String> getProperties() {
    return properties;
  }

  public UpdateSchema setSecretStorage(SchemaInfoSchemaSecretStorage secretStorage) {
    this.secretStorage = secretStorage;
    return this;
  }

  public SchemaInfoSchemaSecretStorage getSecretStorage() {
    return secretStorage;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UpdateSchema that = (UpdateSchema) o;
    return Objects.equals(comment, that.comment)
        && Objects.equals(customMaxRetentionHours, that.customMaxRetentionHours)
        && Objects.equals(enablePredictiveOptimization, that.enablePredictiveOptimization)
        && Objects.equals(fullName, that.fullName)
        && Objects.equals(newName, that.newName)
        && Objects.equals(owner, that.owner)
        && Objects.equals(properties, that.properties)
        && Objects.equals(secretStorage, that.secretStorage);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        comment,
        customMaxRetentionHours,
        enablePredictiveOptimization,
        fullName,
        newName,
        owner,
        properties,
        secretStorage);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdateSchema.class)
        .add("comment", comment)
        .add("customMaxRetentionHours", customMaxRetentionHours)
        .add("enablePredictiveOptimization", enablePredictiveOptimization)
        .add("fullName", fullName)
        .add("newName", newName)
        .add("owner", owner)
        .add("properties", properties)
        .add("secretStorage", secretStorage)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.serving;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class PtServedModel {
  /**
   * Whether burst scaling is enabled. When enabled (default), the endpoint can automatically scale
   * up beyond provisioned capacity to handle traffic spikes. When disabled, the endpoint maintains
   * fixed capacity at provisioned_model_units.
   */
  @JsonProperty("burst_scaling_enabled")
  private Boolean burstScalingEnabled;

  /**
   * The name of the entity to be served. The entity may be a model in the Databricks Model
   * Registry, a model in the Unity Catalog (UC), or a function of type FEATURE_SPEC in the UC. If
   * it is a UC object, the full name of the object should be given in the form of
   * **catalog_name.schema_name.model_name**.
   */
  @JsonProperty("entity_name")
  private String entityName;

  /** The version of the model in Unity Catalog to be served. */
  @JsonProperty("entity_version")
  private String entityVersion;

  /**
   * The name of a served entity. It must be unique across an endpoint. A served entity name can
   * consist of alphanumeric characters, dashes, and underscores. If not specified for an external
   * model, this field defaults to external_model.name, with '.' and ':' replaced with '-', and if
   * not specified for other entities, it defaults to entity_name-entity_version.
   */
  @JsonProperty("name")
  private String name;

  /**
   * The number of model units to be provisioned. Dedicated inference requires positive capacity and
   * does not support scale-to-zero. It is the fixed capacity, or the minimum capacity when
   * max_provisioned_model_units is set.
   */
  @JsonProperty("provisioned_model_units")
  private Long provisionedModelUnits;

  /**
   * Commitment term to purchase for this served entity; its presence marks the entity as reserved
   * (vs on-demand) PT. Valid on create and on update (purchases a commitment for a scale-up).
   */
  @JsonProperty("pt_term")
  private CommitmentTerm ptTerm;

  public PtServedModel setBurstScalingEnabled(Boolean burstScalingEnabled) {
    this.burstScalingEnabled = burstScalingEnabled;
    return this;
  }

  public Boolean getBurstScalingEnabled() {
    return burstScalingEnabled;
  }

  public PtServedModel setEntityName(String entityName) {
    this.entityName = entityName;
    return this;
  }

  public String getEntityName() {
    return entityName;
  }

  public PtServedModel setEntityVersion(String entityVersion) {
    this.entityVersion = entityVersion;
    return this;
  }

  public String getEntityVersion() {
    return entityVersion;
  }

  public PtServedModel setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public PtServedModel setProvisionedModelUnits(Long provisionedModelUnits) {
    this.provisionedModelUnits = provisionedModelUnits;
    return this;
  }

  public Long getProvisionedModelUnits() {
    return provisionedModelUnits;
  }

  public PtServedModel setPtTerm(CommitmentTerm ptTerm) {
    this.ptTerm = ptTerm;
    return this;
  }

  public CommitmentTerm getPtTerm() {
    return ptTerm;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    PtServedModel that = (PtServedModel) o;
    return Objects.equals(burstScalingEnabled, that.burstScalingEnabled)
        && Objects.equals(entityName, that.entityName)
        && Objects.equals(entityVersion, that.entityVersion)
        && Objects.equals(name, that.name)
        && Objects.equals(provisionedModelUnits, that.provisionedModelUnits)
        && Objects.equals(ptTerm, that.ptTerm);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        burstScalingEnabled, entityName, entityVersion, name, provisionedModelUnits, ptTerm);
  }

  @Override
  public String toString() {
    return new ToStringer(PtServedModel.class)
        .add("burstScalingEnabled", burstScalingEnabled)
        .add("entityName", entityName)
        .add("entityVersion", entityVersion)
        .add("name", name)
        .add("provisionedModelUnits", provisionedModelUnits)
        .add("ptTerm", ptTerm)
        .toString();
  }
}

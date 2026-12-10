// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.FieldMask;
import java.util.Objects;

@Generated
public class UpdateModelProviderServiceRequest {
  /**
   * Optimistic concurrency token from the most recent read. When set, the update succeeds only if
   * the resource has not changed. Leave unset for an unconditional update. For REST requests,
   * URL-encode the base64 string returned by the API when setting the `etag` query parameter.
   */
  @JsonIgnore
  @QueryParam("etag")
  private String etag;

  /**
   * The model provider service with the updated field values. `name` identifies the resource
   * (`model-provider-services/{catalog}.{schema}.{model_provider_service}`); only fields listed in
   * `update_mask` are applied.
   */
  @JsonProperty("model_provider_service")
  private ModelProviderService modelProviderService;

  /**
   * Resource name of the provider service. Format:
   * `model-provider-services/{catalog}.{schema}.{model_provider_service}`. Each `{...}` component
   * is capped at 255 characters individually. The server derives the name on Create from `parent`
   * and `model_provider_service_id`; it is required and immutable on Update, Get, and Delete.
   */
  @JsonIgnore private String name;

  /**
   * Fields to update. Use `config` to replace the configuration's supported fields. The replacement
   * must include every required field. Omitted optional fields in the published schema are cleared,
   * except for the authentication binding behavior described below. To preserve sibling fields, use
   * granular paths: `comment`; `config.provider` to replace the active provider-specific value (for
   * example, `config.openai`; the mask path remains `config.provider`); `config.allow_all_targets`,
   * `config.targets`, `config.forward_headers`, `config.forward_query_parameters`,
   * `config.forward_unmanaged_paths`, `config.rate_limits`,
   * `config.pricing.default_discount_basis_points`, or `config.inference_table`. For a pricing
   * update, an explicitly empty `pricing` object clears the discount but retains the object;
   * omitting `pricing` clears it. `config.pricing` is not a supported mask path. The provider type
   * is immutable. A `config` or `config.provider` replacement that carries no authentication
   * material preserves the existing authentication binding; input-only plaintext does not need to
   * be read back and re-sent for metadata-only updates. When destination credential re-entry
   * enforcement is enabled, changing the destination while retaining an owned bearer Connection
   * requires explicitly re-entering the credential in the provider configuration. Re-entering the
   * same credential is allowed.
   */
  @JsonIgnore
  @QueryParam("update_mask")
  private FieldMask updateMask;

  public UpdateModelProviderServiceRequest setEtag(String etag) {
    this.etag = etag;
    return this;
  }

  public String getEtag() {
    return etag;
  }

  public UpdateModelProviderServiceRequest setModelProviderService(
      ModelProviderService modelProviderService) {
    this.modelProviderService = modelProviderService;
    return this;
  }

  public ModelProviderService getModelProviderService() {
    return modelProviderService;
  }

  public UpdateModelProviderServiceRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public UpdateModelProviderServiceRequest setUpdateMask(FieldMask updateMask) {
    this.updateMask = updateMask;
    return this;
  }

  public FieldMask getUpdateMask() {
    return updateMask;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UpdateModelProviderServiceRequest that = (UpdateModelProviderServiceRequest) o;
    return Objects.equals(etag, that.etag)
        && Objects.equals(modelProviderService, that.modelProviderService)
        && Objects.equals(name, that.name)
        && Objects.equals(updateMask, that.updateMask);
  }

  @Override
  public int hashCode() {
    return Objects.hash(etag, modelProviderService, name, updateMask);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdateModelProviderServiceRequest.class)
        .add("etag", etag)
        .add("modelProviderService", modelProviderService)
        .add("name", name)
        .add("updateMask", updateMask)
        .toString();
  }
}

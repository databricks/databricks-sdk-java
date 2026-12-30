// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class GetMaterializedFeatureRequest {
  /** The ID of the materialized feature. */
  @JsonIgnore private String materializedFeatureId;

  /** Which readiness details to return. */
  @JsonIgnore
  @QueryParam("view")
  private MaterializationView view;

  public GetMaterializedFeatureRequest setMaterializedFeatureId(String materializedFeatureId) {
    this.materializedFeatureId = materializedFeatureId;
    return this;
  }

  public String getMaterializedFeatureId() {
    return materializedFeatureId;
  }

  public GetMaterializedFeatureRequest setView(MaterializationView view) {
    this.view = view;
    return this;
  }

  public MaterializationView getView() {
    return view;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    GetMaterializedFeatureRequest that = (GetMaterializedFeatureRequest) o;
    return Objects.equals(materializedFeatureId, that.materializedFeatureId)
        && Objects.equals(view, that.view);
  }

  @Override
  public int hashCode() {
    return Objects.hash(materializedFeatureId, view);
  }

  @Override
  public String toString() {
    return new ToStringer(GetMaterializedFeatureRequest.class)
        .add("materializedFeatureId", materializedFeatureId)
        .add("view", view)
        .toString();
  }
}

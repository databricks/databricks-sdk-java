// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class GetMaterializationSetRequest {
  /** The ID of the materialization set. */
  @JsonIgnore private String materializationSetId;

  /** Which readiness details to return. */
  @JsonIgnore
  @QueryParam("view")
  private MaterializationView view;

  public GetMaterializationSetRequest setMaterializationSetId(String materializationSetId) {
    this.materializationSetId = materializationSetId;
    return this;
  }

  public String getMaterializationSetId() {
    return materializationSetId;
  }

  public GetMaterializationSetRequest setView(MaterializationView view) {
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
    GetMaterializationSetRequest that = (GetMaterializationSetRequest) o;
    return Objects.equals(materializationSetId, that.materializationSetId)
        && Objects.equals(view, that.view);
  }

  @Override
  public int hashCode() {
    return Objects.hash(materializationSetId, view);
  }

  @Override
  public String toString() {
    return new ToStringer(GetMaterializationSetRequest.class)
        .add("materializationSetId", materializationSetId)
        .add("view", view)
        .toString();
  }
}

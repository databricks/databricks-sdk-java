// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class GetEndpointRequest {
  /**
   * Whether to add Target QPS recommendations (`guidance.target_qps_recommendation` and
   * `guidance.target_qps_increase`) to the endpoint's guidance. Recommendations are computed only
   * for some Standard endpoints.
   */
  @JsonIgnore
  @QueryParam("include_target_qps_recommendation")
  private Boolean includeTargetQpsRecommendation;

  /**
   * Whether to compute and return the endpoint's `warnings`; see `Endpoint.warnings` for when they
   * are returned. Defaults to false because computing warnings adds work to the request.
   */
  @JsonIgnore
  @QueryParam("include_warnings")
  private Boolean includeWarnings;

  /**
   * Full resource name of the endpoint. Format: `workspaces/{workspace_id}/endpoints/{endpoint_id}`
   */
  @JsonIgnore private String name;

  public GetEndpointRequest setIncludeTargetQpsRecommendation(
      Boolean includeTargetQpsRecommendation) {
    this.includeTargetQpsRecommendation = includeTargetQpsRecommendation;
    return this;
  }

  public Boolean getIncludeTargetQpsRecommendation() {
    return includeTargetQpsRecommendation;
  }

  public GetEndpointRequest setIncludeWarnings(Boolean includeWarnings) {
    this.includeWarnings = includeWarnings;
    return this;
  }

  public Boolean getIncludeWarnings() {
    return includeWarnings;
  }

  public GetEndpointRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    GetEndpointRequest that = (GetEndpointRequest) o;
    return Objects.equals(includeTargetQpsRecommendation, that.includeTargetQpsRecommendation)
        && Objects.equals(includeWarnings, that.includeWarnings)
        && Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(includeTargetQpsRecommendation, includeWarnings, name);
  }

  @Override
  public String toString() {
    return new ToStringer(GetEndpointRequest.class)
        .add("includeTargetQpsRecommendation", includeTargetQpsRecommendation)
        .add("includeWarnings", includeWarnings)
        .add("name", name)
        .toString();
  }
}

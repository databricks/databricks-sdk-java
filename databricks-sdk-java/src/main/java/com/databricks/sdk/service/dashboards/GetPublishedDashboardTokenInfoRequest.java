// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.dashboards;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Collection;
import java.util.Objects;

@Generated
public class GetPublishedDashboardTokenInfoRequest {
  /** UUID identifying the published dashboard. */
  @JsonIgnore private String dashboardId;

  /**
   * Value to carry in the token for this viewer, such as a tenant or region key. Dashboard dataset
   * queries can reference it as `__aibi_external_value` to filter data per viewer. The combined
   * size of `external_value` and `external_viewer_id` must be less than 1 KB.
   */
  @JsonIgnore
  @QueryParam("external_value")
  private String externalValue;

  /**
   * Identifier of the viewer in the external application. It is recorded in dashboard audit logs,
   * so it should be unique per viewer and must not contain personally identifiable information.
   */
  @JsonIgnore
  @QueryParam("external_viewer_id")
  private String externalViewerId;

  /**
   * IDs of the serving endpoints that the dashboard's datasets query, such as through `ai_query`.
   * For each ID, the response's `authorization_details` include a grant that lets the minted token
   * query that endpoint. Only dashboards published with individual data permissions need this
   * field. Dashboards published with shared data permissions query endpoints with the publisher's
   * credentials, so omit this field for those dashboards.
   *
   * <p>Each ID is the 32-character `id` field returned by `GET /api/2.0/serving-endpoints/{name}`.
   * Foundation Model API endpoints don't have an ID and don't need to be listed. Repeat the query
   * parameter once per ID. Duplicate IDs count once, and at most 10 distinct IDs are allowed.
   *
   * <p>The service principal that mints the token must have `CAN_QUERY` on every listed endpoint,
   * or the OAuth token request fails. Set this field from your server's configuration, not from
   * viewer input.
   */
  @JsonIgnore
  @QueryParam("serving_endpoint_ids")
  private Collection<String> servingEndpointIds;

  public GetPublishedDashboardTokenInfoRequest setDashboardId(String dashboardId) {
    this.dashboardId = dashboardId;
    return this;
  }

  public String getDashboardId() {
    return dashboardId;
  }

  public GetPublishedDashboardTokenInfoRequest setExternalValue(String externalValue) {
    this.externalValue = externalValue;
    return this;
  }

  public String getExternalValue() {
    return externalValue;
  }

  public GetPublishedDashboardTokenInfoRequest setExternalViewerId(String externalViewerId) {
    this.externalViewerId = externalViewerId;
    return this;
  }

  public String getExternalViewerId() {
    return externalViewerId;
  }

  public GetPublishedDashboardTokenInfoRequest setServingEndpointIds(
      Collection<String> servingEndpointIds) {
    this.servingEndpointIds = servingEndpointIds;
    return this;
  }

  public Collection<String> getServingEndpointIds() {
    return servingEndpointIds;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    GetPublishedDashboardTokenInfoRequest that = (GetPublishedDashboardTokenInfoRequest) o;
    return Objects.equals(dashboardId, that.dashboardId)
        && Objects.equals(externalValue, that.externalValue)
        && Objects.equals(externalViewerId, that.externalViewerId)
        && Objects.equals(servingEndpointIds, that.servingEndpointIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dashboardId, externalValue, externalViewerId, servingEndpointIds);
  }

  @Override
  public String toString() {
    return new ToStringer(GetPublishedDashboardTokenInfoRequest.class)
        .add("dashboardId", dashboardId)
        .add("externalValue", externalValue)
        .add("externalViewerId", externalViewerId)
        .add("servingEndpointIds", servingEndpointIds)
        .toString();
  }
}

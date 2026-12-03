// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.iamv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListMeTransitiveParentGroupsRequest {
  /**
   * Omitted or zero defaults to 1,000. Values above 1,000 are clamped to 1,000. Negative values
   * return an INVALID_PARAMETER_VALUE error.
   */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /**
   * Cursor from a prior page. Use it with the same parent and request context to continue the
   * listing; the page size may change between requests.
   */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  /**
   * The parent Me view. Use accounts/{account_id}/me on an account host or me on a workspace host.
   */
  @JsonIgnore private String parent;

  public ListMeTransitiveParentGroupsRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListMeTransitiveParentGroupsRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListMeTransitiveParentGroupsRequest setParent(String parent) {
    this.parent = parent;
    return this;
  }

  public String getParent() {
    return parent;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListMeTransitiveParentGroupsRequest that = (ListMeTransitiveParentGroupsRequest) o;
    return Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(parent, that.parent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageSize, pageToken, parent);
  }

  @Override
  public String toString() {
    return new ToStringer(ListMeTransitiveParentGroupsRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("parent", parent)
        .toString();
  }
}

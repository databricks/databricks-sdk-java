// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.iamv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListMeTransitiveParentGroupsProxyRequest {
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

  /** The parent Me view: me. */
  @JsonIgnore private String parent;

  public ListMeTransitiveParentGroupsProxyRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListMeTransitiveParentGroupsProxyRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListMeTransitiveParentGroupsProxyRequest setParent(String parent) {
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
    ListMeTransitiveParentGroupsProxyRequest that = (ListMeTransitiveParentGroupsProxyRequest) o;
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
    return new ToStringer(ListMeTransitiveParentGroupsProxyRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("parent", parent)
        .toString();
  }
}

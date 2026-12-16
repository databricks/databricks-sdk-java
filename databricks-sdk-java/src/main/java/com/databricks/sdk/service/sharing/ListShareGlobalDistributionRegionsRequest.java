// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListShareGlobalDistributionRegionsRequest {
  /** Maximum number of regions to return, at most 100. If unset or 0, the server uses 100. */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /** Token from a previous response's next_page_token, used to fetch the next page. */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  /** Name of the share. */
  @JsonIgnore private String shareName;

  public ListShareGlobalDistributionRegionsRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListShareGlobalDistributionRegionsRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListShareGlobalDistributionRegionsRequest setShareName(String shareName) {
    this.shareName = shareName;
    return this;
  }

  public String getShareName() {
    return shareName;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListShareGlobalDistributionRegionsRequest that = (ListShareGlobalDistributionRegionsRequest) o;
    return Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(shareName, that.shareName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageSize, pageToken, shareName);
  }

  @Override
  public String toString() {
    return new ToStringer(ListShareGlobalDistributionRegionsRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("shareName", shareName)
        .toString();
  }
}

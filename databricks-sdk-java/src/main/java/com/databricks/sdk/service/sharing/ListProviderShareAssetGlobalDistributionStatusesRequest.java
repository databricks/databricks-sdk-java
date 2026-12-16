// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListProviderShareAssetGlobalDistributionStatusesRequest {
  /** Maximum number of statuses to return, at most 100. If unset or 0, the server uses 100. */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /** Token from a previous response's next_page_token, used to fetch the next page. */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  /** Name of the provider that shares the share. */
  @JsonIgnore private String providerName;

  /** Name of the share. */
  @JsonIgnore private String shareName;

  public ListProviderShareAssetGlobalDistributionStatusesRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListProviderShareAssetGlobalDistributionStatusesRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListProviderShareAssetGlobalDistributionStatusesRequest setProviderName(
      String providerName) {
    this.providerName = providerName;
    return this;
  }

  public String getProviderName() {
    return providerName;
  }

  public ListProviderShareAssetGlobalDistributionStatusesRequest setShareName(String shareName) {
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
    ListProviderShareAssetGlobalDistributionStatusesRequest that =
        (ListProviderShareAssetGlobalDistributionStatusesRequest) o;
    return Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(providerName, that.providerName)
        && Objects.equals(shareName, that.shareName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageSize, pageToken, providerName, shareName);
  }

  @Override
  public String toString() {
    return new ToStringer(ListProviderShareAssetGlobalDistributionStatusesRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("providerName", providerName)
        .add("shareName", shareName)
        .toString();
  }
}

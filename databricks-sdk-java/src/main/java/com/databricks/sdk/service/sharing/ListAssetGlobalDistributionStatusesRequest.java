// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListAssetGlobalDistributionStatusesRequest {
  /** Cloud of the global distribution region: one of "aws", "azure", or "gcp". Case-insensitive. */
  @JsonIgnore
  @QueryParam("cloud")
  private String cloud;

  /** Maximum number of statuses to return, at most 100. If unset or 0, the server uses 100. */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /** Token from a previous response's next_page_token, used to fetch the next page. */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  /** Cloud region the share is distributed to, for example "us-west-2". Case-insensitive. */
  @JsonIgnore
  @QueryParam("region")
  private String region;

  /** Name of the share. */
  @JsonIgnore private String shareName;

  public ListAssetGlobalDistributionStatusesRequest setCloud(String cloud) {
    this.cloud = cloud;
    return this;
  }

  public String getCloud() {
    return cloud;
  }

  public ListAssetGlobalDistributionStatusesRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListAssetGlobalDistributionStatusesRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListAssetGlobalDistributionStatusesRequest setRegion(String region) {
    this.region = region;
    return this;
  }

  public String getRegion() {
    return region;
  }

  public ListAssetGlobalDistributionStatusesRequest setShareName(String shareName) {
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
    ListAssetGlobalDistributionStatusesRequest that =
        (ListAssetGlobalDistributionStatusesRequest) o;
    return Objects.equals(cloud, that.cloud)
        && Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(region, that.region)
        && Objects.equals(shareName, that.shareName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cloud, pageSize, pageToken, region, shareName);
  }

  @Override
  public String toString() {
    return new ToStringer(ListAssetGlobalDistributionStatusesRequest.class)
        .add("cloud", cloud)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("region", region)
        .add("shareName", shareName)
        .toString();
  }
}

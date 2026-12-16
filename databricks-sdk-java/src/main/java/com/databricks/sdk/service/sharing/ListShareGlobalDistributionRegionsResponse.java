// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** One page of ready regions a share is distributed to. */
@Generated
public class ListShareGlobalDistributionRegionsResponse {
  /** Token to pass as page_token to fetch the next page. Absent if there are no more pages. */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  /**
   * Ready regions the share is distributed to, sorted by cloud then region. A region still being
   * set up is not listed.
   */
  @JsonProperty("share_global_distribution_regions")
  private Collection<ShareGlobalDistributionRegion> shareGlobalDistributionRegions;

  public ListShareGlobalDistributionRegionsResponse setNextPageToken(String nextPageToken) {
    this.nextPageToken = nextPageToken;
    return this;
  }

  public String getNextPageToken() {
    return nextPageToken;
  }

  public ListShareGlobalDistributionRegionsResponse setShareGlobalDistributionRegions(
      Collection<ShareGlobalDistributionRegion> shareGlobalDistributionRegions) {
    this.shareGlobalDistributionRegions = shareGlobalDistributionRegions;
    return this;
  }

  public Collection<ShareGlobalDistributionRegion> getShareGlobalDistributionRegions() {
    return shareGlobalDistributionRegions;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListShareGlobalDistributionRegionsResponse that =
        (ListShareGlobalDistributionRegionsResponse) o;
    return Objects.equals(nextPageToken, that.nextPageToken)
        && Objects.equals(shareGlobalDistributionRegions, that.shareGlobalDistributionRegions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nextPageToken, shareGlobalDistributionRegions);
  }

  @Override
  public String toString() {
    return new ToStringer(ListShareGlobalDistributionRegionsResponse.class)
        .add("nextPageToken", nextPageToken)
        .add("shareGlobalDistributionRegions", shareGlobalDistributionRegions)
        .toString();
  }
}

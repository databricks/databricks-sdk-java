// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** One page of asset global distribution statuses. */
@Generated
public class ListAssetGlobalDistributionStatusesResponse {
  /**
   * One status per asset in the share, ordered by shared_as then data_object_type. Assets not yet
   * copied to the region have no last_replicated_time; a page may be short even with a token.
   */
  @JsonProperty("asset_global_distribution_statuses")
  private Collection<AssetGlobalDistributionStatus> assetGlobalDistributionStatuses;

  /** Token to pass as page_token to fetch the next page. Absent if there are no more pages. */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  public ListAssetGlobalDistributionStatusesResponse setAssetGlobalDistributionStatuses(
      Collection<AssetGlobalDistributionStatus> assetGlobalDistributionStatuses) {
    this.assetGlobalDistributionStatuses = assetGlobalDistributionStatuses;
    return this;
  }

  public Collection<AssetGlobalDistributionStatus> getAssetGlobalDistributionStatuses() {
    return assetGlobalDistributionStatuses;
  }

  public ListAssetGlobalDistributionStatusesResponse setNextPageToken(String nextPageToken) {
    this.nextPageToken = nextPageToken;
    return this;
  }

  public String getNextPageToken() {
    return nextPageToken;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListAssetGlobalDistributionStatusesResponse that =
        (ListAssetGlobalDistributionStatusesResponse) o;
    return Objects.equals(assetGlobalDistributionStatuses, that.assetGlobalDistributionStatuses)
        && Objects.equals(nextPageToken, that.nextPageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(assetGlobalDistributionStatuses, nextPageToken);
  }

  @Override
  public String toString() {
    return new ToStringer(ListAssetGlobalDistributionStatusesResponse.class)
        .add("assetGlobalDistributionStatuses", assetGlobalDistributionStatuses)
        .add("nextPageToken", nextPageToken)
        .toString();
  }
}

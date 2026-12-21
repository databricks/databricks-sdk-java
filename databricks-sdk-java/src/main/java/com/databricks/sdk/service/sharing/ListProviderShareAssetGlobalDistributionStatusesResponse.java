// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** One page of asset global distribution statuses for a received share. */
@Generated
public class ListProviderShareAssetGlobalDistributionStatusesResponse {
  /**
   * One status per table or view in the share that has been copied to the caller's region, has
   * nothing to copy, or is a table whose first copy is pending, ordered by shared_as then
   * data_object_type. Other assets are omitted, so a page may be short or empty even with a token.
   * Empty when the share isn't globally distributed to the region.
   */
  @JsonProperty("asset_global_distribution_statuses")
  private Collection<ProviderShareAssetGlobalDistributionStatus> assetGlobalDistributionStatuses;

  /**
   * Whether the share is globally distributed to the caller's region. True means every status on
   * this page is conclusive, so assets missing from asset_global_distribution_statuses haven't been
   * copied yet; false means the share isn't distributed there. Unset when nothing can be concluded:
   * the provider couldn't say whether the share is distributed, its copy in the region is still
   * being provisioned, an asset has no id to look up, or some view statuses couldn't be determined,
   * so a missing asset may still be copied.
   */
  @JsonProperty("global_distribution_enabled")
  private Boolean globalDistributionEnabled;

  /** Token to pass as page_token to fetch the next page. Absent if there are no more pages. */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  public ListProviderShareAssetGlobalDistributionStatusesResponse
      setAssetGlobalDistributionStatuses(
          Collection<ProviderShareAssetGlobalDistributionStatus> assetGlobalDistributionStatuses) {
    this.assetGlobalDistributionStatuses = assetGlobalDistributionStatuses;
    return this;
  }

  public Collection<ProviderShareAssetGlobalDistributionStatus>
      getAssetGlobalDistributionStatuses() {
    return assetGlobalDistributionStatuses;
  }

  public ListProviderShareAssetGlobalDistributionStatusesResponse setGlobalDistributionEnabled(
      Boolean globalDistributionEnabled) {
    this.globalDistributionEnabled = globalDistributionEnabled;
    return this;
  }

  public Boolean getGlobalDistributionEnabled() {
    return globalDistributionEnabled;
  }

  public ListProviderShareAssetGlobalDistributionStatusesResponse setNextPageToken(
      String nextPageToken) {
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
    ListProviderShareAssetGlobalDistributionStatusesResponse that =
        (ListProviderShareAssetGlobalDistributionStatusesResponse) o;
    return Objects.equals(assetGlobalDistributionStatuses, that.assetGlobalDistributionStatuses)
        && Objects.equals(globalDistributionEnabled, that.globalDistributionEnabled)
        && Objects.equals(nextPageToken, that.nextPageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(assetGlobalDistributionStatuses, globalDistributionEnabled, nextPageToken);
  }

  @Override
  public String toString() {
    return new ToStringer(ListProviderShareAssetGlobalDistributionStatusesResponse.class)
        .add("assetGlobalDistributionStatuses", assetGlobalDistributionStatuses)
        .add("globalDistributionEnabled", globalDistributionEnabled)
        .add("nextPageToken", nextPageToken)
        .toString();
  }
}

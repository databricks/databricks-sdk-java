// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.iamv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Response to listing the principal's transitive parent groups. */
@Generated
public class ListMeTransitiveParentGroupsResponse {
  /** The direct and inherited parent groups visible in the current request context. */
  @JsonProperty("me_transitive_parent_groups")
  private Collection<MeTransitiveParentGroup> meTransitiveParentGroups;

  /** A token for the next page. Omitted when there are no more groups. */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  public ListMeTransitiveParentGroupsResponse setMeTransitiveParentGroups(
      Collection<MeTransitiveParentGroup> meTransitiveParentGroups) {
    this.meTransitiveParentGroups = meTransitiveParentGroups;
    return this;
  }

  public Collection<MeTransitiveParentGroup> getMeTransitiveParentGroups() {
    return meTransitiveParentGroups;
  }

  public ListMeTransitiveParentGroupsResponse setNextPageToken(String nextPageToken) {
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
    ListMeTransitiveParentGroupsResponse that = (ListMeTransitiveParentGroupsResponse) o;
    return Objects.equals(meTransitiveParentGroups, that.meTransitiveParentGroups)
        && Objects.equals(nextPageToken, that.nextPageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(meTransitiveParentGroups, nextPageToken);
  }

  @Override
  public String toString() {
    return new ToStringer(ListMeTransitiveParentGroupsResponse.class)
        .add("meTransitiveParentGroups", meTransitiveParentGroups)
        .add("nextPageToken", nextPageToken)
        .toString();
  }
}

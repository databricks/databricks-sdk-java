// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** A page of ZeroOps Agents the caller can view, with a token for the next page. */
@Generated
public class ListZeroOpsAgentsResponse {
  /**
   * Pass this token as `page_token` in the next request to continue listing. At most 4,096 ASCII
   * characters. Empty only when there are no more results.
   */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  /** Agents with their full configuration. Result order is not guaranteed. */
  @JsonProperty("zero_ops_agents")
  private Collection<ZeroOpsAgent> zeroOpsAgents;

  public ListZeroOpsAgentsResponse setNextPageToken(String nextPageToken) {
    this.nextPageToken = nextPageToken;
    return this;
  }

  public String getNextPageToken() {
    return nextPageToken;
  }

  public ListZeroOpsAgentsResponse setZeroOpsAgents(Collection<ZeroOpsAgent> zeroOpsAgents) {
    this.zeroOpsAgents = zeroOpsAgents;
    return this;
  }

  public Collection<ZeroOpsAgent> getZeroOpsAgents() {
    return zeroOpsAgents;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListZeroOpsAgentsResponse that = (ListZeroOpsAgentsResponse) o;
    return Objects.equals(nextPageToken, that.nextPageToken)
        && Objects.equals(zeroOpsAgents, that.zeroOpsAgents);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nextPageToken, zeroOpsAgents);
  }

  @Override
  public String toString() {
    return new ToStringer(ListZeroOpsAgentsResponse.class)
        .add("nextPageToken", nextPageToken)
        .add("zeroOpsAgents", zeroOpsAgents)
        .toString();
  }
}

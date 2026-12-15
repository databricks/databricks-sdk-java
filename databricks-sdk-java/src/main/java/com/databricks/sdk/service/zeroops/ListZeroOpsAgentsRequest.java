// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListZeroOpsAgentsRequest {
  /**
   * Maximum number of agents to return. If `page_size` is omitted or set to 0, the default is 20.
   * Values greater than 100 are reduced to 100; negative values return `INVALID_PARAMETER_VALUE`.
   * The service may return fewer results, including zero, with a next-page token.
   */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /**
   * The `next_page_token` returned by the previous list response. Omit it to retrieve the first
   * page. Tokens are opaque and at most 4,096 ASCII characters. Use the same workspace, caller, and
   * request parameters; only `page_size` may change. Invalid or expired tokens return
   * `INVALID_PARAMETER_VALUE`; restart listing without a token. Tokens grant no access.
   */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  public ListZeroOpsAgentsRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListZeroOpsAgentsRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListZeroOpsAgentsRequest that = (ListZeroOpsAgentsRequest) o;
    return Objects.equals(pageSize, that.pageSize) && Objects.equals(pageToken, that.pageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageSize, pageToken);
  }

  @Override
  public String toString() {
    return new ToStringer(ListZeroOpsAgentsRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .toString();
  }
}

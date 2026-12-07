// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.cleanrooms;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListCleanRoomAutoApprovalRulesRequest {
  /** The name identifies the clean room containing the rule. */
  @JsonIgnore private String cleanRoomName;

  /**
   * The value limits the number of rules to return. The default is 100, and the value must be
   * greater than zero.
   */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /**
   * The token comes from next_page_token in the previous response. Omit it to retrieve the first
   * page.
   */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  public ListCleanRoomAutoApprovalRulesRequest setCleanRoomName(String cleanRoomName) {
    this.cleanRoomName = cleanRoomName;
    return this;
  }

  public String getCleanRoomName() {
    return cleanRoomName;
  }

  public ListCleanRoomAutoApprovalRulesRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListCleanRoomAutoApprovalRulesRequest setPageToken(String pageToken) {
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
    ListCleanRoomAutoApprovalRulesRequest that = (ListCleanRoomAutoApprovalRulesRequest) o;
    return Objects.equals(cleanRoomName, that.cleanRoomName)
        && Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cleanRoomName, pageSize, pageToken);
  }

  @Override
  public String toString() {
    return new ToStringer(ListCleanRoomAutoApprovalRulesRequest.class)
        .add("cleanRoomName", cleanRoomName)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .toString();
  }
}

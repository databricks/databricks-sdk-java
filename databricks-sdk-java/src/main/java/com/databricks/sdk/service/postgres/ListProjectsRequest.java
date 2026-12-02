// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.postgres;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListProjectsRequest {
  /**
   * The requested number of projects in one page. Cannot be negative. If not set or 0, the default
   * is 10. A value above 100 is lowered to 100 without an error. A page can contain fewer projects,
   * or none, while `next_page_token` is set; keep reading pages until `next_page_token` is empty. A
   * page can contain more projects than this number when several projects were created at the same
   * time.
   */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /** Page token from a previous response. If not provided, returns the first page. */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  /**
   * Whether to include soft-deleted projects in the response. When true, soft-deleted projects are
   * included alongside active projects. Hard-deleted and already-purged projects are never
   * returned.
   */
  @JsonIgnore
  @QueryParam("show_deleted")
  private Boolean showDeleted;

  public ListProjectsRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListProjectsRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListProjectsRequest setShowDeleted(Boolean showDeleted) {
    this.showDeleted = showDeleted;
    return this;
  }

  public Boolean getShowDeleted() {
    return showDeleted;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListProjectsRequest that = (ListProjectsRequest) o;
    return Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(showDeleted, that.showDeleted);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageSize, pageToken, showDeleted);
  }

  @Override
  public String toString() {
    return new ToStringer(ListProjectsRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("showDeleted", showDeleted)
        .toString();
  }
}

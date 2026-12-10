// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.workspacefilesv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListObjectsRequest {
  /**
   * Maximum number of objects to return. If unset or 0, defaults to 100. Values above 1000 are
   * lowered to 1000, and negative values return `INVALID_PARAMETER_VALUE`. The service may return
   * fewer objects than this value, even when more pages remain.
   */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /**
   * Page token from a previous ListObjects call. Provide this to retrieve the next page. `parent`
   * must match the call that returned the token.
   */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  /**
   * Absolute path of the directory to list, for example `/Users/user@example.com/project`. A file
   * or notebook returns `INVALID_PARAMETER_VALUE`.
   */
  @JsonIgnore
  @QueryParam("parent")
  private String parent;

  public ListObjectsRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListObjectsRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListObjectsRequest setParent(String parent) {
    this.parent = parent;
    return this;
  }

  public String getParent() {
    return parent;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListObjectsRequest that = (ListObjectsRequest) o;
    return Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(parent, that.parent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageSize, pageToken, parent);
  }

  @Override
  public String toString() {
    return new ToStringer(ListObjectsRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("parent", parent)
        .toString();
  }
}

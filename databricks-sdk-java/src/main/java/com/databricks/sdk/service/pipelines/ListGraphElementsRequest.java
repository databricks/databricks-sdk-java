// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListGraphElementsRequest {
  /**
   * Maximum number of elements to return in one page. The server picks a default when unset and
   * caps larger values.
   */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /**
   * Page token from a previous response's next_page_token. pipeline_id and update_id must match the
   * request that returned the token.
   */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  /** ID of the pipeline. */
  @JsonIgnore private String pipelineId;

  /** ID of the pipeline update. The update must have completed. */
  @JsonIgnore private String updateId;

  public ListGraphElementsRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListGraphElementsRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListGraphElementsRequest setPipelineId(String pipelineId) {
    this.pipelineId = pipelineId;
    return this;
  }

  public String getPipelineId() {
    return pipelineId;
  }

  public ListGraphElementsRequest setUpdateId(String updateId) {
    this.updateId = updateId;
    return this;
  }

  public String getUpdateId() {
    return updateId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListGraphElementsRequest that = (ListGraphElementsRequest) o;
    return Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(pipelineId, that.pipelineId)
        && Objects.equals(updateId, that.updateId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageSize, pageToken, pipelineId, updateId);
  }

  @Override
  public String toString() {
    return new ToStringer(ListGraphElementsRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("pipelineId", pipelineId)
        .add("updateId", updateId)
        .toString();
  }
}

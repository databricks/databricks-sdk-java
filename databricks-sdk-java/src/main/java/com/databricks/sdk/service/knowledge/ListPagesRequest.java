// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.knowledge;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListPagesRequest {
  /**
   * Filter clauses with double-quoted values, joined by uppercase `AND`. Each field may appear
   * once: - `domain = "domains/{domain_id}"` includes that domain and its subdomains. - `state =
   * "DRAFT"` or `state = "PUBLISHED"` matches that state exactly. For example: `domain =
   * "domains/{domain_id}" AND state = "PUBLISHED"`. Other fields and operators are not supported.
   * An omitted or blank filter lists visible pages across the account, subject to ListPages
   * permissions.
   */
  @JsonIgnore
  @QueryParam("filter")
  private String filter;

  /**
   * Maximum number of pages to return, from 1 to 100. Defaults to 50 when omitted. The server may
   * return fewer.
   */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /**
   * Opaque `next_page_token` from a previous ListPages response. Omit on the first request; pass it
   * unchanged and keep the same filter when continuing.
   */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  public ListPagesRequest setFilter(String filter) {
    this.filter = filter;
    return this;
  }

  public String getFilter() {
    return filter;
  }

  public ListPagesRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListPagesRequest setPageToken(String pageToken) {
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
    ListPagesRequest that = (ListPagesRequest) o;
    return Objects.equals(filter, that.filter)
        && Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(filter, pageSize, pageToken);
  }

  @Override
  public String toString() {
    return new ToStringer(ListPagesRequest.class)
        .add("filter", filter)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .toString();
  }
}

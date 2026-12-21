// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.knowledge;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Response for ListPages. */
@Generated
public class ListPagesResponse {
  /**
   * Opaque continuation token. Pass as `page_token` to continue, even if this response contains
   * fewer than `page_size` pages or no pages. An absent or empty token means there are no more
   * results.
   */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  /**
   * The requested pages. Each page includes only `name`, `display_name`, `domain`, `state`, and
   * `update_time`. Use GetPage for the full resource. The list can be empty even when
   * `next_page_token` is present.
   */
  @JsonProperty("pages")
  private Collection<Page> pages;

  public ListPagesResponse setNextPageToken(String nextPageToken) {
    this.nextPageToken = nextPageToken;
    return this;
  }

  public String getNextPageToken() {
    return nextPageToken;
  }

  public ListPagesResponse setPages(Collection<Page> pages) {
    this.pages = pages;
    return this;
  }

  public Collection<Page> getPages() {
    return pages;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListPagesResponse that = (ListPagesResponse) o;
    return Objects.equals(nextPageToken, that.nextPageToken) && Objects.equals(pages, that.pages);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nextPageToken, pages);
  }

  @Override
  public String toString() {
    return new ToStringer(ListPagesResponse.class)
        .add("nextPageToken", nextPageToken)
        .add("pages", pages)
        .toString();
  }
}

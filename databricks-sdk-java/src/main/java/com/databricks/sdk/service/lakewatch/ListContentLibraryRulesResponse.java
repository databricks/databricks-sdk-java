// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** A page of Content Library rules. */
@Generated
public class ListContentLibraryRulesResponse {
  /** Contains the rules on this page. List omits `template`. */
  @JsonProperty("content_library_rules")
  private Collection<ContentLibraryRule> contentLibraryRules;

  /** Cursor for the next page, absent on the final page. */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  public ListContentLibraryRulesResponse setContentLibraryRules(
      Collection<ContentLibraryRule> contentLibraryRules) {
    this.contentLibraryRules = contentLibraryRules;
    return this;
  }

  public Collection<ContentLibraryRule> getContentLibraryRules() {
    return contentLibraryRules;
  }

  public ListContentLibraryRulesResponse setNextPageToken(String nextPageToken) {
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
    ListContentLibraryRulesResponse that = (ListContentLibraryRulesResponse) o;
    return Objects.equals(contentLibraryRules, that.contentLibraryRules)
        && Objects.equals(nextPageToken, that.nextPageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(contentLibraryRules, nextPageToken);
  }

  @Override
  public String toString() {
    return new ToStringer(ListContentLibraryRulesResponse.class)
        .add("contentLibraryRules", contentLibraryRules)
        .add("nextPageToken", nextPageToken)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Response of ListGraphElements. */
@Generated
public class ListGraphElementsResponse {
  /**
   * The graph elements. Across the pages of one request, each element is returned exactly once. An
   * element's inputs can reference elements on any page.
   */
  @JsonProperty("graph_elements")
  private Collection<GraphElement> graphElements;

  /** Token to retrieve the next page of elements. Unset on the last page. */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  public ListGraphElementsResponse setGraphElements(Collection<GraphElement> graphElements) {
    this.graphElements = graphElements;
    return this;
  }

  public Collection<GraphElement> getGraphElements() {
    return graphElements;
  }

  public ListGraphElementsResponse setNextPageToken(String nextPageToken) {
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
    ListGraphElementsResponse that = (ListGraphElementsResponse) o;
    return Objects.equals(graphElements, that.graphElements)
        && Objects.equals(nextPageToken, that.nextPageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(graphElements, nextPageToken);
  }

  @Override
  public String toString() {
    return new ToStringer(ListGraphElementsResponse.class)
        .add("graphElements", graphElements)
        .add("nextPageToken", nextPageToken)
        .toString();
  }
}

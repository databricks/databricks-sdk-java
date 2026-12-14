// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.workspacefilesv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** One page of the objects in a workspace directory, and a token for the next page. */
@Generated
public class ListObjectsResponse {
  /** Token for the next page. Empty when there are no more objects. */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  /** Objects in the directory that the caller can read. The order is not guaranteed. */
  @JsonProperty("objects")
  private Collection<ObjectInfo> objects;

  public ListObjectsResponse setNextPageToken(String nextPageToken) {
    this.nextPageToken = nextPageToken;
    return this;
  }

  public String getNextPageToken() {
    return nextPageToken;
  }

  public ListObjectsResponse setObjects(Collection<ObjectInfo> objects) {
    this.objects = objects;
    return this;
  }

  public Collection<ObjectInfo> getObjects() {
    return objects;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListObjectsResponse that = (ListObjectsResponse) o;
    return Objects.equals(nextPageToken, that.nextPageToken)
        && Objects.equals(objects, that.objects);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nextPageToken, objects);
  }

  @Override
  public String toString() {
    return new ToStringer(ListObjectsResponse.class)
        .add("nextPageToken", nextPageToken)
        .add("objects", objects)
        .toString();
  }
}

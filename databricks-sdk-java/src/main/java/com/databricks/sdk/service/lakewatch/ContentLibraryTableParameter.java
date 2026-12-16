// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** One table placeholder a library rule declares. */
@Generated
public class ContentLibraryTableParameter {
  /** Friendly label for the placeholder. */
  @JsonProperty("display_name")
  private String displayName;

  /** Parser IDs whose tables may satisfy this placeholder. Always non-empty. */
  @JsonProperty("parser_ids")
  private Collection<String> parserIds;

  public ContentLibraryTableParameter setDisplayName(String displayName) {
    this.displayName = displayName;
    return this;
  }

  public String getDisplayName() {
    return displayName;
  }

  public ContentLibraryTableParameter setParserIds(Collection<String> parserIds) {
    this.parserIds = parserIds;
    return this;
  }

  public Collection<String> getParserIds() {
    return parserIds;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ContentLibraryTableParameter that = (ContentLibraryTableParameter) o;
    return Objects.equals(displayName, that.displayName)
        && Objects.equals(parserIds, that.parserIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(displayName, parserIds);
  }

  @Override
  public String toString() {
    return new ToStringer(ContentLibraryTableParameter.class)
        .add("displayName", displayName)
        .add("parserIds", parserIds)
        .toString();
  }
}

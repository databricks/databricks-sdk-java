// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * Selects assets with a matching tag. Keys and values are case-sensitive. Surrounding whitespace is
 * removed when the agent is saved. Equivalent tag rules are rejected as duplicates. An unset value
 * and an empty value are treated as equivalent.
 */
@Generated
public class TagSelector {
  /** Specifies the tag key, which must contain 1-127 characters. */
  @JsonProperty("key")
  private String key;

  /**
   * Asset types to select. If empty, selects every type supported by this selector, including types
   * added in the future. Specify types to restrict selection to that set. Duplicate and unsupported
   * values are rejected.
   */
  @JsonProperty("resource_types")
  private Collection<TagSelectorResourceType> resourceTypes;

  /**
   * Specifies the tag value, which can contain at most 256 characters. If the value is unset or
   * empty, the selector matches any value for the specified key.
   */
  @JsonProperty("value")
  private String value;

  public TagSelector setKey(String key) {
    this.key = key;
    return this;
  }

  public String getKey() {
    return key;
  }

  public TagSelector setResourceTypes(Collection<TagSelectorResourceType> resourceTypes) {
    this.resourceTypes = resourceTypes;
    return this;
  }

  public Collection<TagSelectorResourceType> getResourceTypes() {
    return resourceTypes;
  }

  public TagSelector setValue(String value) {
    this.value = value;
    return this;
  }

  public String getValue() {
    return value;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    TagSelector that = (TagSelector) o;
    return Objects.equals(key, that.key)
        && Objects.equals(resourceTypes, that.resourceTypes)
        && Objects.equals(value, that.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(key, resourceTypes, value);
  }

  @Override
  public String toString() {
    return new ToStringer(TagSelector.class)
        .add("key", key)
        .add("resourceTypes", resourceTypes)
        .add("value", value)
        .toString();
  }
}

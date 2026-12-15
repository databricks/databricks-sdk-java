// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * Selects all eligible assets that the agent's execution identity can access, limited to the
 * specified resource types.
 */
@Generated
public class AllAccessibleSelector {
  /**
   * Asset types to select. If empty, selects every type supported by this selector, including types
   * added in the future. Specify types to restrict selection to that set. Duplicate and unsupported
   * values are invalid.
   */
  @JsonProperty("resource_types")
  private Collection<AllAccessibleSelectorResourceType> resourceTypes;

  public AllAccessibleSelector setResourceTypes(
      Collection<AllAccessibleSelectorResourceType> resourceTypes) {
    this.resourceTypes = resourceTypes;
    return this;
  }

  public Collection<AllAccessibleSelectorResourceType> getResourceTypes() {
    return resourceTypes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AllAccessibleSelector that = (AllAccessibleSelector) o;
    return Objects.equals(resourceTypes, that.resourceTypes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(resourceTypes);
  }

  @Override
  public String toString() {
    return new ToStringer(AllAccessibleSelector.class)
        .add("resourceTypes", resourceTypes)
        .toString();
  }
}

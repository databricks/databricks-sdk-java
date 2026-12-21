// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * A Databricks-managed partner platform identified by name (e.g., "databricks-slack-app",
 * "powerbi"). Customers reference a partner by name; Databricks keeps the underlying application
 * identifiers or IP ranges current.
 */
@Generated
public class CustomerFacingIngressNetworkPolicyManagedClientApplication {
  /** Name of the partner platform. Examples include "databricks-slack-app" and "powerbi". */
  @JsonProperty("name")
  private String name;

  /**
   * Partner regions to allow, e.g., ["EastUS", "WestEurope"]. Only supported for partners that
   * connect from published IP ranges; must be empty for partners that connect through a
   * Databricks-hosted integration, such as Slack and Microsoft Teams. Each region must belong to
   * the partner named in `name`. Region casing matches the partner's source, so values are stored
   * verbatim, not lowercased.
   */
  @JsonProperty("regions")
  private Collection<String> regions;

  public CustomerFacingIngressNetworkPolicyManagedClientApplication setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public CustomerFacingIngressNetworkPolicyManagedClientApplication setRegions(
      Collection<String> regions) {
    this.regions = regions;
    return this;
  }

  public Collection<String> getRegions() {
    return regions;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CustomerFacingIngressNetworkPolicyManagedClientApplication that =
        (CustomerFacingIngressNetworkPolicyManagedClientApplication) o;
    return Objects.equals(name, that.name) && Objects.equals(regions, that.regions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, regions);
  }

  @Override
  public String toString() {
    return new ToStringer(CustomerFacingIngressNetworkPolicyManagedClientApplication.class)
        .add("name", name)
        .add("regions", regions)
        .toString();
  }
}

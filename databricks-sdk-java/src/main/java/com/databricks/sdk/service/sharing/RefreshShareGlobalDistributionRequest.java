// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

/**
 * Requests an on-demand Global Distribution refresh for a share the caller can update. Returns
 * after acceptance without waiting for the refresh to finish. Rate limited per share.
 */
@Generated
public class RefreshShareGlobalDistributionRequest {
  /** The resource name of the share, in the format shares/{share_name}. */
  @JsonIgnore private String name;

  public RefreshShareGlobalDistributionRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RefreshShareGlobalDistributionRequest that = (RefreshShareGlobalDistributionRequest) o;
    return Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name);
  }

  @Override
  public String toString() {
    return new ToStringer(RefreshShareGlobalDistributionRequest.class).add("name", name).toString();
  }
}

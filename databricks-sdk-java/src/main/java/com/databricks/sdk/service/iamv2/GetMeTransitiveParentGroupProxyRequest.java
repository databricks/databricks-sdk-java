// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.iamv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class GetMeTransitiveParentGroupProxyRequest {
  /** The parent group name: me/transitive-parent-groups/{group_id}. */
  @JsonIgnore private String name;

  public GetMeTransitiveParentGroupProxyRequest setName(String name) {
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
    GetMeTransitiveParentGroupProxyRequest that = (GetMeTransitiveParentGroupProxyRequest) o;
    return Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name);
  }

  @Override
  public String toString() {
    return new ToStringer(GetMeTransitiveParentGroupProxyRequest.class)
        .add("name", name)
        .toString();
  }
}

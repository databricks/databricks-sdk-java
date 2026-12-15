// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sandbox;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Identity configuration for the sandbox: the credentials/tokens it is provisioned with. */
@Generated
public class IdentitySpec {
  /**
   * API scopes for the sandbox's workspace access token, such as `sql` or `workspace`. Each scope
   * must already be in your token. The sandbox mounts `/Workspace` only if the list includes
   * `workspace`, and `/Volumes` only if it includes `unity-catalog`. Supported only for Lakebox
   * sandboxes. This setting is fixed when the sandbox is created.
   */
  @JsonProperty("api_scopes")
  private Collection<String> apiScopes;

  public IdentitySpec setApiScopes(Collection<String> apiScopes) {
    this.apiScopes = apiScopes;
    return this;
  }

  public Collection<String> getApiScopes() {
    return apiScopes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    IdentitySpec that = (IdentitySpec) o;
    return Objects.equals(apiScopes, that.apiScopes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(apiScopes);
  }

  @Override
  public String toString() {
    return new ToStringer(IdentitySpec.class).add("apiScopes", apiScopes).toString();
  }
}

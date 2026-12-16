// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.disasterrecovery;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Request to add the default asset types that a failover group doesn't have yet. */
@Generated
public class RefreshAssetReplicationConfigRequest {
  /**
   * The fully qualified resource name of the failover group to refresh. Format:
   * accounts/{account_id}/failover-groups/{failover_group_id}.
   */
  @JsonIgnore private String name;

  /** When true, checks the request without applying the change. */
  @JsonProperty("validate_only")
  private Boolean validateOnly;

  public RefreshAssetReplicationConfigRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public RefreshAssetReplicationConfigRequest setValidateOnly(Boolean validateOnly) {
    this.validateOnly = validateOnly;
    return this;
  }

  public Boolean getValidateOnly() {
    return validateOnly;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RefreshAssetReplicationConfigRequest that = (RefreshAssetReplicationConfigRequest) o;
    return Objects.equals(name, that.name) && Objects.equals(validateOnly, that.validateOnly);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, validateOnly);
  }

  @Override
  public String toString() {
    return new ToStringer(RefreshAssetReplicationConfigRequest.class)
        .add("name", name)
        .add("validateOnly", validateOnly)
        .toString();
  }
}

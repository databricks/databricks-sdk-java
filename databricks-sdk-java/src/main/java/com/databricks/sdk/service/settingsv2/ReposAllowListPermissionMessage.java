// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settingsv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class ReposAllowListPermissionMessage {
  /** */
  @JsonProperty("permission")
  private ReposAllowListPermissionMessagePermission permission;

  public ReposAllowListPermissionMessage setPermission(
      ReposAllowListPermissionMessagePermission permission) {
    this.permission = permission;
    return this;
  }

  public ReposAllowListPermissionMessagePermission getPermission() {
    return permission;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ReposAllowListPermissionMessage that = (ReposAllowListPermissionMessage) o;
    return Objects.equals(permission, that.permission);
  }

  @Override
  public int hashCode() {
    return Objects.hash(permission);
  }

  @Override
  public String toString() {
    return new ToStringer(ReposAllowListPermissionMessage.class)
        .add("permission", permission)
        .toString();
  }
}

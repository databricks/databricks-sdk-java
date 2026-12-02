// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.iam;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * A RestrictedSharingGroup is a group on the workspace's restrict sharing list. The group must
 * belong to the caller's account. A user or service principal acting as the group, or as a group
 * nested under it, can't share workspace assets owned by that group. Users and service principals
 * acting as their own identities aren't affected.
 */
@Generated
public class RestrictedSharingGroup {
  /** The display name of the restricted group. */
  @JsonProperty("group_display_name")
  private String groupDisplayName;

  /**
   * The resource name of the restricted sharing group. Format:
   * `restricted-sharing-groups/{restricted_sharing_group_id}` Example:
   * `restricted-sharing-groups/123`
   */
  @JsonProperty("name")
  private String name;

  /**
   * The numeric id of the restricted group. The group must belong to the caller's account and can't
   * be a system group.
   */
  @JsonProperty("restricted_sharing_group_id")
  private String restrictedSharingGroupId;

  public RestrictedSharingGroup setGroupDisplayName(String groupDisplayName) {
    this.groupDisplayName = groupDisplayName;
    return this;
  }

  public String getGroupDisplayName() {
    return groupDisplayName;
  }

  public RestrictedSharingGroup setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public RestrictedSharingGroup setRestrictedSharingGroupId(String restrictedSharingGroupId) {
    this.restrictedSharingGroupId = restrictedSharingGroupId;
    return this;
  }

  public String getRestrictedSharingGroupId() {
    return restrictedSharingGroupId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RestrictedSharingGroup that = (RestrictedSharingGroup) o;
    return Objects.equals(groupDisplayName, that.groupDisplayName)
        && Objects.equals(name, that.name)
        && Objects.equals(restrictedSharingGroupId, that.restrictedSharingGroupId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(groupDisplayName, name, restrictedSharingGroupId);
  }

  @Override
  public String toString() {
    return new ToStringer(RestrictedSharingGroup.class)
        .add("groupDisplayName", groupDisplayName)
        .add("name", name)
        .add("restrictedSharingGroupId", restrictedSharingGroupId)
        .toString();
  }
}

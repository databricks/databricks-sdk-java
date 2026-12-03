// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.iamv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A direct or inherited parent group of the principal in the current request context. */
@Generated
public class MeTransitiveParentGroup {
  /** The account ID of the parent group. */
  @JsonProperty("account_id")
  private String accountId;

  /** The external ID of the parent group in the customer's identity provider, if present. */
  @JsonProperty("external_id")
  private String externalId;

  /** The internal ID of the parent group. */
  @JsonProperty("group_id")
  private String groupId;

  /** The name of the parent group. */
  @JsonProperty("group_name")
  private String groupName;

  /**
   * The parent group resource name, in the format
   * accounts/{account_id}/me/transitive-parent-groups/{group_id} on an account host or
   * me/transitive-parent-groups/{group_id} on a workspace host.
   */
  @JsonProperty("name")
  private String name;

  public MeTransitiveParentGroup setAccountId(String accountId) {
    this.accountId = accountId;
    return this;
  }

  public String getAccountId() {
    return accountId;
  }

  public MeTransitiveParentGroup setExternalId(String externalId) {
    this.externalId = externalId;
    return this;
  }

  public String getExternalId() {
    return externalId;
  }

  public MeTransitiveParentGroup setGroupId(String groupId) {
    this.groupId = groupId;
    return this;
  }

  public String getGroupId() {
    return groupId;
  }

  public MeTransitiveParentGroup setGroupName(String groupName) {
    this.groupName = groupName;
    return this;
  }

  public String getGroupName() {
    return groupName;
  }

  public MeTransitiveParentGroup setName(String name) {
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
    MeTransitiveParentGroup that = (MeTransitiveParentGroup) o;
    return Objects.equals(accountId, that.accountId)
        && Objects.equals(externalId, that.externalId)
        && Objects.equals(groupId, that.groupId)
        && Objects.equals(groupName, that.groupName)
        && Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountId, externalId, groupId, groupName, name);
  }

  @Override
  public String toString() {
    return new ToStringer(MeTransitiveParentGroup.class)
        .add("accountId", accountId)
        .add("externalId", externalId)
        .add("groupId", groupId)
        .add("groupName", groupName)
        .add("name", name)
        .toString();
  }
}

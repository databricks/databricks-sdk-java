// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.iamv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;

/**
 * This API allows retrieving information about the current user, service principal, or group whose
 * permissions are being used to make the request.
 */
@Generated
public class Me {
  /**
   * The user's given and family names joined with a space, when available. This field is absent for
   * groups and service principals.
   */
  @JsonProperty("display_name")
  private String displayName;

  /** The principal is a group. */
  @JsonProperty("group")
  private Group group;

  /**
   * Identity attributes for a user or service principal, with each key mapped to a list of strings.
   * Includes allowed predefined and custom attributes with stored values. Unset attributes are
   * omitted; groups have an empty map. Country uses an ISO 3166-1 alpha-2 code, and manager
   * contains the IdP-provided value without user resolution.
   */
  @JsonProperty("identity_attributes")
  private Map<String, Collection<JsonNode>> identityAttributes;

  /**
   * The Me resource name, in the format accounts/{account_id}/me on an account host or me on a
   * workspace host.
   */
  @JsonProperty("name")
  private String name;

  /** The principal is a service principal. */
  @JsonProperty("service_principal")
  private ServicePrincipal servicePrincipal;

  /** The principal is a user. */
  @JsonProperty("user")
  private User user;

  public Me setDisplayName(String displayName) {
    this.displayName = displayName;
    return this;
  }

  public String getDisplayName() {
    return displayName;
  }

  public Me setGroup(Group group) {
    this.group = group;
    return this;
  }

  public Group getGroup() {
    return group;
  }

  public Me setIdentityAttributes(Map<String, Collection<JsonNode>> identityAttributes) {
    this.identityAttributes = identityAttributes;
    return this;
  }

  public Map<String, Collection<JsonNode>> getIdentityAttributes() {
    return identityAttributes;
  }

  public Me setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public Me setServicePrincipal(ServicePrincipal servicePrincipal) {
    this.servicePrincipal = servicePrincipal;
    return this;
  }

  public ServicePrincipal getServicePrincipal() {
    return servicePrincipal;
  }

  public Me setUser(User user) {
    this.user = user;
    return this;
  }

  public User getUser() {
    return user;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Me that = (Me) o;
    return Objects.equals(displayName, that.displayName)
        && Objects.equals(group, that.group)
        && Objects.equals(identityAttributes, that.identityAttributes)
        && Objects.equals(name, that.name)
        && Objects.equals(servicePrincipal, that.servicePrincipal)
        && Objects.equals(user, that.user);
  }

  @Override
  public int hashCode() {
    return Objects.hash(displayName, group, identityAttributes, name, servicePrincipal, user);
  }

  @Override
  public String toString() {
    return new ToStringer(Me.class)
        .add("displayName", displayName)
        .add("group", group)
        .add("identityAttributes", identityAttributes)
        .add("name", name)
        .add("servicePrincipal", servicePrincipal)
        .add("user", user)
        .toString();
  }
}

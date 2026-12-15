// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Selects assets configured to run as a particular user or service principal. */
@Generated
public class RunAsSelector {
  /**
   * Asset types to select. If empty, selects every type supported by this selector, including types
   * added in the future. Specify types to restrict selection to that set. Duplicate and unsupported
   * values are rejected.
   */
  @JsonProperty("resource_types")
  private Collection<RunAsSelectorResourceType> resourceTypes;

  /** Service principal application ID (UUID). */
  @JsonProperty("service_principal_name")
  private String servicePrincipalName;

  /** Workspace user's email address, at most 320 characters. */
  @JsonProperty("user_name")
  private String userName;

  public RunAsSelector setResourceTypes(Collection<RunAsSelectorResourceType> resourceTypes) {
    this.resourceTypes = resourceTypes;
    return this;
  }

  public Collection<RunAsSelectorResourceType> getResourceTypes() {
    return resourceTypes;
  }

  public RunAsSelector setServicePrincipalName(String servicePrincipalName) {
    this.servicePrincipalName = servicePrincipalName;
    return this;
  }

  public String getServicePrincipalName() {
    return servicePrincipalName;
  }

  public RunAsSelector setUserName(String userName) {
    this.userName = userName;
    return this;
  }

  public String getUserName() {
    return userName;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RunAsSelector that = (RunAsSelector) o;
    return Objects.equals(resourceTypes, that.resourceTypes)
        && Objects.equals(servicePrincipalName, that.servicePrincipalName)
        && Objects.equals(userName, that.userName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(resourceTypes, servicePrincipalName, userName);
  }

  @Override
  public String toString() {
    return new ToStringer(RunAsSelector.class)
        .add("resourceTypes", resourceTypes)
        .add("servicePrincipalName", servicePrincipalName)
        .add("userName", userName)
        .toString();
  }
}

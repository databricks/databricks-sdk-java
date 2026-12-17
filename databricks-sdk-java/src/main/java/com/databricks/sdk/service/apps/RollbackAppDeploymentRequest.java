// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.apps;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class RollbackAppDeploymentRequest {
  /** The id of the succeeded deployment to roll back to. */
  @JsonProperty("deployment_id")
  private String deploymentId;

  /** The name of the app to roll back. */
  @JsonIgnore private String name;

  public RollbackAppDeploymentRequest setDeploymentId(String deploymentId) {
    this.deploymentId = deploymentId;
    return this;
  }

  public String getDeploymentId() {
    return deploymentId;
  }

  public RollbackAppDeploymentRequest setName(String name) {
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
    RollbackAppDeploymentRequest that = (RollbackAppDeploymentRequest) o;
    return Objects.equals(deploymentId, that.deploymentId) && Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(deploymentId, name);
  }

  @Override
  public String toString() {
    return new ToStringer(RollbackAppDeploymentRequest.class)
        .add("deploymentId", deploymentId)
        .add("name", name)
        .toString();
  }
}

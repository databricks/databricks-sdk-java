// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.bundledeployments;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** A request to update operations in a single version atomically. */
@Generated
public class BatchUpdateOperationsRequest {
  /** The parent version. Format: deployments/{deployment_id}/versions/{version_id} */
  @JsonIgnore private String parent;

  /**
   * Provide between 1 and 20 updates. Operations must be distinct and belong to parent. Clients
   * should keep the total serialized request size below 1 MiB.
   */
  @JsonProperty("requests")
  private Collection<UpdateOperationRequest> requests;

  public BatchUpdateOperationsRequest setParent(String parent) {
    this.parent = parent;
    return this;
  }

  public String getParent() {
    return parent;
  }

  public BatchUpdateOperationsRequest setRequests(Collection<UpdateOperationRequest> requests) {
    this.requests = requests;
    return this;
  }

  public Collection<UpdateOperationRequest> getRequests() {
    return requests;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    BatchUpdateOperationsRequest that = (BatchUpdateOperationsRequest) o;
    return Objects.equals(parent, that.parent) && Objects.equals(requests, that.requests);
  }

  @Override
  public int hashCode() {
    return Objects.hash(parent, requests);
  }

  @Override
  public String toString() {
    return new ToStringer(BatchUpdateOperationsRequest.class)
        .add("parent", parent)
        .add("requests", requests)
        .toString();
  }
}

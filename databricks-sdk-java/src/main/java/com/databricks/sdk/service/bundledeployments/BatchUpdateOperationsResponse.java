// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.bundledeployments;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** The response contains updated operations in request order after every update succeeds. */
@Generated
public class BatchUpdateOperationsResponse {
  /**
   * The updated operations in the same order as the requests. Like UpdateOperation, returned
   * operations omit state; read it from Resources.
   */
  @JsonProperty("operations")
  private Collection<Operation> operations;

  public BatchUpdateOperationsResponse setOperations(Collection<Operation> operations) {
    this.operations = operations;
    return this;
  }

  public Collection<Operation> getOperations() {
    return operations;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    BatchUpdateOperationsResponse that = (BatchUpdateOperationsResponse) o;
    return Objects.equals(operations, that.operations);
  }

  @Override
  public int hashCode() {
    return Objects.hash(operations);
  }

  @Override
  public String toString() {
    return new ToStringer(BatchUpdateOperationsResponse.class)
        .add("operations", operations)
        .toString();
  }
}

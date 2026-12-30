// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Readiness of a materialized feature or materialization set. */
@Generated
public class MaterializationReadiness {
  /** Why the state is FAILED. */
  @JsonProperty("message")
  private String message;

  /** The readiness state. */
  @JsonProperty("state")
  private MaterializationReadinessState state;

  public MaterializationReadiness setMessage(String message) {
    this.message = message;
    return this;
  }

  public String getMessage() {
    return message;
  }

  public MaterializationReadiness setState(MaterializationReadinessState state) {
    this.state = state;
    return this;
  }

  public MaterializationReadinessState getState() {
    return state;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    MaterializationReadiness that = (MaterializationReadiness) o;
    return Objects.equals(message, that.message) && Objects.equals(state, that.state);
  }

  @Override
  public int hashCode() {
    return Objects.hash(message, state);
  }

  @Override
  public String toString() {
    return new ToStringer(MaterializationReadiness.class)
        .add("message", message)
        .add("state", state)
        .toString();
  }
}

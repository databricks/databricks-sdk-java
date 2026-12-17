// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * Advisory warning about an AI Search endpoint: a non-fatal condition that can limit the endpoint's
 * query throughput, such as an index that can't use the network-optimized query route.
 */
@Generated
public class EndpointWarning {
  /** Full names of the indexes the warning applies to, limited to indexes the caller can access. */
  @JsonProperty("index_names")
  private Collection<String> indexNames;

  /** Human-readable detail about the warning, when available. */
  @JsonProperty("message")
  private String message;

  /** Status code categorizing the warning. */
  @JsonProperty("status_code")
  private WarningStatusCode statusCode;

  public EndpointWarning setIndexNames(Collection<String> indexNames) {
    this.indexNames = indexNames;
    return this;
  }

  public Collection<String> getIndexNames() {
    return indexNames;
  }

  public EndpointWarning setMessage(String message) {
    this.message = message;
    return this;
  }

  public String getMessage() {
    return message;
  }

  public EndpointWarning setStatusCode(WarningStatusCode statusCode) {
    this.statusCode = statusCode;
    return this;
  }

  public WarningStatusCode getStatusCode() {
    return statusCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EndpointWarning that = (EndpointWarning) o;
    return Objects.equals(indexNames, that.indexNames)
        && Objects.equals(message, that.message)
        && Objects.equals(statusCode, that.statusCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(indexNames, message, statusCode);
  }

  @Override
  public String toString() {
    return new ToStringer(EndpointWarning.class)
        .add("indexNames", indexNames)
        .add("message", message)
        .add("statusCode", statusCode)
        .toString();
  }
}

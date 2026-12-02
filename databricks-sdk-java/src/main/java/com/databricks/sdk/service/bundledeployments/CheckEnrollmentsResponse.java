// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.bundledeployments;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.Objects;

/**
 * Reports, for each requested feature that the service recognizes, whether the calling workspace is
 * enrolled in it.
 */
@Generated
public class CheckEnrollmentsResponse {
  /**
   * Whether the workspace is enrolled in each requested feature that the service recognizes, keyed
   * by feature name. A feature the service does not recognize is omitted; clients must treat a
   * missing key as not enrolled.
   */
  @JsonProperty("enrollments")
  private Map<String, Boolean> enrollments;

  public CheckEnrollmentsResponse setEnrollments(Map<String, Boolean> enrollments) {
    this.enrollments = enrollments;
    return this;
  }

  public Map<String, Boolean> getEnrollments() {
    return enrollments;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CheckEnrollmentsResponse that = (CheckEnrollmentsResponse) o;
    return Objects.equals(enrollments, that.enrollments);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enrollments);
  }

  @Override
  public String toString() {
    return new ToStringer(CheckEnrollmentsResponse.class)
        .add("enrollments", enrollments)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.bundledeployments;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Collection;
import java.util.Objects;

@Generated
public class CheckEnrollmentsRequest {
  /**
   * Names of the features to check, for example `record_history_auto`. Provide at least 1 and at
   * most 100 names. Duplicates are ignored.
   */
  @JsonIgnore
  @QueryParam("features")
  private Collection<String> features;

  public CheckEnrollmentsRequest setFeatures(Collection<String> features) {
    this.features = features;
    return this;
  }

  public Collection<String> getFeatures() {
    return features;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CheckEnrollmentsRequest that = (CheckEnrollmentsRequest) o;
    return Objects.equals(features, that.features);
  }

  @Override
  public int hashCode() {
    return Objects.hash(features);
  }

  @Override
  public String toString() {
    return new ToStringer(CheckEnrollmentsRequest.class).add("features", features).toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A data classifier that detects one category of sensitive data. */
@Generated
public class ServiceOptionsBuiltinSensitiveDataClassifier {
  /**
   * Resource name of a built-in data classifier, in the form
   * `classifiers/system.data_classification.{classifier}`, such as
   * `classifiers/system.data_classification.us_ssn`. The classifier name must be lowercase.
   */
  @JsonProperty("classifier_name")
  private String classifierName;

  public ServiceOptionsBuiltinSensitiveDataClassifier setClassifierName(String classifierName) {
    this.classifierName = classifierName;
    return this;
  }

  public String getClassifierName() {
    return classifierName;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsBuiltinSensitiveDataClassifier that =
        (ServiceOptionsBuiltinSensitiveDataClassifier) o;
    return Objects.equals(classifierName, that.classifierName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(classifierName);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsBuiltinSensitiveDataClassifier.class)
        .add("classifierName", classifierName)
        .toString();
  }
}

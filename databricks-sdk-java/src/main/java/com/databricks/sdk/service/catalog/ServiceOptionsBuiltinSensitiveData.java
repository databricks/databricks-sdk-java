// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Detects selected categories of sensitive data in requests or responses. */
@Generated
public class ServiceOptionsBuiltinSensitiveData {
  /**
   * Action taken when a selected data category is detected: BLOCK, MASK, or ASK. ASK is supported
   * only for MCP services and only in the PRE_CALL phase.
   */
  @JsonProperty("action")
  private ServiceOptionsAction action;

  /**
   * One to 15 data classifiers to apply. Classifier names must be unique. A PATCH request that
   * selects only `service.builtin.sensitive_data.action` in the update mask can omit this field.
   * The policy keeps its stored classifiers.
   */
  @JsonProperty("classifiers")
  private Collection<ServiceOptionsBuiltinSensitiveDataClassifier> classifiers;

  public ServiceOptionsBuiltinSensitiveData setAction(ServiceOptionsAction action) {
    this.action = action;
    return this;
  }

  public ServiceOptionsAction getAction() {
    return action;
  }

  public ServiceOptionsBuiltinSensitiveData setClassifiers(
      Collection<ServiceOptionsBuiltinSensitiveDataClassifier> classifiers) {
    this.classifiers = classifiers;
    return this;
  }

  public Collection<ServiceOptionsBuiltinSensitiveDataClassifier> getClassifiers() {
    return classifiers;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsBuiltinSensitiveData that = (ServiceOptionsBuiltinSensitiveData) o;
    return Objects.equals(action, that.action) && Objects.equals(classifiers, that.classifiers);
  }

  @Override
  public int hashCode() {
    return Objects.hash(action, classifiers);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsBuiltinSensitiveData.class)
        .add("action", action)
        .add("classifiers", classifiers)
        .toString();
  }
}

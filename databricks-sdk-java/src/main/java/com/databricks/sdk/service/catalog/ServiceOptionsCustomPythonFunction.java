// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.Objects;

/** A Python Unity Catalog function that evaluates the policy event. */
@Generated
public class ServiceOptionsCustomPythonFunction {
  /**
   * Configuration supplied to the Python function as its `config` argument. Up to 32 entries with
   * keys of up to 256 characters; the serialized configuration must not exceed 8 KiB.
   */
  @JsonProperty("config")
  private Map<String, String> config;

  /**
   * Resource name of the existing Python Unity Catalog function, in the form
   * `functions/{catalog}.{schema}.{function}`.
   */
  @JsonProperty("function_name")
  private String functionName;

  /**
   * Whether the referenced function has been deleted or can no longer be found. If its name can no
   * longer be determined, `function_name` is empty.
   */
  @JsonProperty("is_deleted")
  private Boolean isDeleted;

  public ServiceOptionsCustomPythonFunction setConfig(Map<String, String> config) {
    this.config = config;
    return this;
  }

  public Map<String, String> getConfig() {
    return config;
  }

  public ServiceOptionsCustomPythonFunction setFunctionName(String functionName) {
    this.functionName = functionName;
    return this;
  }

  public String getFunctionName() {
    return functionName;
  }

  public ServiceOptionsCustomPythonFunction setIsDeleted(Boolean isDeleted) {
    this.isDeleted = isDeleted;
    return this;
  }

  public Boolean getIsDeleted() {
    return isDeleted;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsCustomPythonFunction that = (ServiceOptionsCustomPythonFunction) o;
    return Objects.equals(config, that.config)
        && Objects.equals(functionName, that.functionName)
        && Objects.equals(isDeleted, that.isDeleted);
  }

  @Override
  public int hashCode() {
    return Objects.hash(config, functionName, isDeleted);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsCustomPythonFunction.class)
        .add("config", config)
        .add("functionName", functionName)
        .add("isDeleted", isDeleted)
        .toString();
  }
}

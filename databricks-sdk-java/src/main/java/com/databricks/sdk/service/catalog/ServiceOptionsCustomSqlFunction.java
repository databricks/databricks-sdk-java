// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * A SQL Unity Catalog function that evaluates the policy event. Model-service events expose
 * `context.message`; MCP-service events expose `context.tool`.
 */
@Generated
public class ServiceOptionsCustomSqlFunction {
  /**
   * Resource name of the existing Unity Catalog function, in the form
   * `functions/{catalog}.{schema}.{function}`. The function must take one VARIANT parameter
   * (`event`) or two (`event`, `config`) and return VARIANT or STRUCT.
   */
  @JsonProperty("function_name")
  private String functionName;

  /**
   * Whether the referenced function has been deleted or can no longer be found. If its name can no
   * longer be determined, `function_name` is empty.
   */
  @JsonProperty("is_deleted")
  private Boolean isDeleted;

  public ServiceOptionsCustomSqlFunction setFunctionName(String functionName) {
    this.functionName = functionName;
    return this;
  }

  public String getFunctionName() {
    return functionName;
  }

  public ServiceOptionsCustomSqlFunction setIsDeleted(Boolean isDeleted) {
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
    ServiceOptionsCustomSqlFunction that = (ServiceOptionsCustomSqlFunction) o;
    return Objects.equals(functionName, that.functionName)
        && Objects.equals(isDeleted, that.isDeleted);
  }

  @Override
  public int hashCode() {
    return Objects.hash(functionName, isDeleted);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsCustomSqlFunction.class)
        .add("functionName", functionName)
        .add("isDeleted", isDeleted)
        .toString();
  }
}

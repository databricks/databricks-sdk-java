// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * A user-defined policy. Exactly one of `llm_judge`, `sql_function`, or `python_function` is
 * required.
 */
@Generated
public class ServiceOptionsCustom {
  /** A Unity Catalog model service that evaluates requests or responses against your prompt. */
  @JsonProperty("llm_judge")
  private ServiceOptionsCustomLlmJudge llmJudge;

  /** A Python Unity Catalog function. */
  @JsonProperty("python_function")
  private ServiceOptionsCustomPythonFunction pythonFunction;

  /** A SQL Unity Catalog function. */
  @JsonProperty("sql_function")
  private ServiceOptionsCustomSqlFunction sqlFunction;

  public ServiceOptionsCustom setLlmJudge(ServiceOptionsCustomLlmJudge llmJudge) {
    this.llmJudge = llmJudge;
    return this;
  }

  public ServiceOptionsCustomLlmJudge getLlmJudge() {
    return llmJudge;
  }

  public ServiceOptionsCustom setPythonFunction(ServiceOptionsCustomPythonFunction pythonFunction) {
    this.pythonFunction = pythonFunction;
    return this;
  }

  public ServiceOptionsCustomPythonFunction getPythonFunction() {
    return pythonFunction;
  }

  public ServiceOptionsCustom setSqlFunction(ServiceOptionsCustomSqlFunction sqlFunction) {
    this.sqlFunction = sqlFunction;
    return this;
  }

  public ServiceOptionsCustomSqlFunction getSqlFunction() {
    return sqlFunction;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsCustom that = (ServiceOptionsCustom) o;
    return Objects.equals(llmJudge, that.llmJudge)
        && Objects.equals(pythonFunction, that.pythonFunction)
        && Objects.equals(sqlFunction, that.sqlFunction);
  }

  @Override
  public int hashCode() {
    return Objects.hash(llmJudge, pythonFunction, sqlFunction);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsCustom.class)
        .add("llmJudge", llmJudge)
        .add("pythonFunction", pythonFunction)
        .add("sqlFunction", sqlFunction)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A Databricks-provided policy. Exactly one option is required. */
@Generated
public class ServiceOptionsBuiltin {
  /** A Databricks-provided LLM judge. */
  @JsonProperty("llm_judge")
  private ServiceOptionsBuiltinLlmJudge llmJudge;

  /** Deterministic sensitive-data detection. */
  @JsonProperty("sensitive_data")
  private ServiceOptionsBuiltinSensitiveData sensitiveData;

  public ServiceOptionsBuiltin setLlmJudge(ServiceOptionsBuiltinLlmJudge llmJudge) {
    this.llmJudge = llmJudge;
    return this;
  }

  public ServiceOptionsBuiltinLlmJudge getLlmJudge() {
    return llmJudge;
  }

  public ServiceOptionsBuiltin setSensitiveData(ServiceOptionsBuiltinSensitiveData sensitiveData) {
    this.sensitiveData = sensitiveData;
    return this;
  }

  public ServiceOptionsBuiltinSensitiveData getSensitiveData() {
    return sensitiveData;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsBuiltin that = (ServiceOptionsBuiltin) o;
    return Objects.equals(llmJudge, that.llmJudge)
        && Objects.equals(sensitiveData, that.sensitiveData);
  }

  @Override
  public int hashCode() {
    return Objects.hash(llmJudge, sensitiveData);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsBuiltin.class)
        .add("llmJudge", llmJudge)
        .add("sensitiveData", sensitiveData)
        .toString();
  }
}

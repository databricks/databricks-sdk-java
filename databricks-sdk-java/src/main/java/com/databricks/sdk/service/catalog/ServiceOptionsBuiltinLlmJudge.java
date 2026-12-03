// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A Databricks-provided LLM judge that checks requests or responses for a guardrail. */
@Generated
public class ServiceOptionsBuiltinLlmJudge {
  /** Databricks-provided guardrail to run. */
  @JsonProperty("guardrail")
  private ServiceOptionsBuiltinLlmJudgeGuardrail guardrail;

  /**
   * Whether the referenced model service has been deleted or can no longer be found. If its name
   * can no longer be determined, `model_service_name` is empty.
   */
  @JsonProperty("is_deleted")
  private Boolean isDeleted;

  /**
   * Resource name of the model service that evaluates the request or response, in the form
   * `model-services/{catalog}.{schema}.{model_service}`.
   */
  @JsonProperty("model_service_name")
  private String modelServiceName;

  public ServiceOptionsBuiltinLlmJudge setGuardrail(
      ServiceOptionsBuiltinLlmJudgeGuardrail guardrail) {
    this.guardrail = guardrail;
    return this;
  }

  public ServiceOptionsBuiltinLlmJudgeGuardrail getGuardrail() {
    return guardrail;
  }

  public ServiceOptionsBuiltinLlmJudge setIsDeleted(Boolean isDeleted) {
    this.isDeleted = isDeleted;
    return this;
  }

  public Boolean getIsDeleted() {
    return isDeleted;
  }

  public ServiceOptionsBuiltinLlmJudge setModelServiceName(String modelServiceName) {
    this.modelServiceName = modelServiceName;
    return this;
  }

  public String getModelServiceName() {
    return modelServiceName;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsBuiltinLlmJudge that = (ServiceOptionsBuiltinLlmJudge) o;
    return Objects.equals(guardrail, that.guardrail)
        && Objects.equals(isDeleted, that.isDeleted)
        && Objects.equals(modelServiceName, that.modelServiceName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(guardrail, isDeleted, modelServiceName);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsBuiltinLlmJudge.class)
        .add("guardrail", guardrail)
        .add("isDeleted", isDeleted)
        .add("modelServiceName", modelServiceName)
        .toString();
  }
}

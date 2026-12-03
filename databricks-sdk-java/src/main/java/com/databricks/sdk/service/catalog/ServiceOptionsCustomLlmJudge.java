// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A Unity Catalog model service that evaluates requests or responses against your prompt. */
@Generated
public class ServiceOptionsCustomLlmJudge {
  /**
   * Action taken when the judge detects a violation: BLOCK or ASK. ASK is supported only for MCP
   * services and only in the PRE_CALL phase.
   */
  @JsonProperty("action")
  private ServiceOptionsAction action;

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

  /** Policy prompt evaluated by the LLM judge. Must not exceed 8 KiB. */
  @JsonProperty("prompt")
  private String prompt;

  public ServiceOptionsCustomLlmJudge setAction(ServiceOptionsAction action) {
    this.action = action;
    return this;
  }

  public ServiceOptionsAction getAction() {
    return action;
  }

  public ServiceOptionsCustomLlmJudge setIsDeleted(Boolean isDeleted) {
    this.isDeleted = isDeleted;
    return this;
  }

  public Boolean getIsDeleted() {
    return isDeleted;
  }

  public ServiceOptionsCustomLlmJudge setModelServiceName(String modelServiceName) {
    this.modelServiceName = modelServiceName;
    return this;
  }

  public String getModelServiceName() {
    return modelServiceName;
  }

  public ServiceOptionsCustomLlmJudge setPrompt(String prompt) {
    this.prompt = prompt;
    return this;
  }

  public String getPrompt() {
    return prompt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsCustomLlmJudge that = (ServiceOptionsCustomLlmJudge) o;
    return Objects.equals(action, that.action)
        && Objects.equals(isDeleted, that.isDeleted)
        && Objects.equals(modelServiceName, that.modelServiceName)
        && Objects.equals(prompt, that.prompt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(action, isDeleted, modelServiceName, prompt);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsCustomLlmJudge.class)
        .add("action", action)
        .add("isDeleted", isDeleted)
        .add("modelServiceName", modelServiceName)
        .add("prompt", prompt)
        .toString();
  }
}

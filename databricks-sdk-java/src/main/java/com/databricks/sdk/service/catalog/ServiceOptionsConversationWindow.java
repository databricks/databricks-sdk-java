// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Limits the conversation history supplied to the policy evaluator. */
@Generated
public class ServiceOptionsConversationWindow {
  /**
   * Maximum number of recent conversation turns made available to the evaluator, from 1 to 100.
   * Unset means the entire conversation.
   */
  @JsonProperty("max_turns")
  private Long maxTurns;

  public ServiceOptionsConversationWindow setMaxTurns(Long maxTurns) {
    this.maxTurns = maxTurns;
    return this;
  }

  public Long getMaxTurns() {
    return maxTurns;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptionsConversationWindow that = (ServiceOptionsConversationWindow) o;
    return Objects.equals(maxTurns, that.maxTurns);
  }

  @Override
  public int hashCode() {
    return Objects.hash(maxTurns);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptionsConversationWindow.class)
        .add("maxTurns", maxTurns)
        .toString();
  }
}

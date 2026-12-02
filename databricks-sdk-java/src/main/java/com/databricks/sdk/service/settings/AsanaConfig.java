// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Configures an Asana destination. Each notification either creates a task in a project or runs an
 * Asana rule. Databricks authenticates with an Asana personal access token, so the token's user
 * needs access to the project, rule and task.
 */
@Generated
public class AsanaConfig {
  /**
   * [Input-Only] Asana personal access token used to authenticate notifications. Use a token from a
   * dedicated Asana user that can access only the target project, rule and task.
   */
  @JsonProperty("personal_access_token")
  private String personalAccessToken;

  /** [Output-Only] Whether personal access token is set. */
  @JsonProperty("personal_access_token_set")
  private Boolean personalAccessTokenSet;

  /** Runs an existing Asana rule for each notification. */
  @JsonProperty("rule_trigger")
  private AsanaRuleTriggerTarget ruleTrigger;

  /** Creates a task in an Asana project for each notification. */
  @JsonProperty("task_creation")
  private AsanaTaskCreationTarget taskCreation;

  public AsanaConfig setPersonalAccessToken(String personalAccessToken) {
    this.personalAccessToken = personalAccessToken;
    return this;
  }

  public String getPersonalAccessToken() {
    return personalAccessToken;
  }

  public AsanaConfig setPersonalAccessTokenSet(Boolean personalAccessTokenSet) {
    this.personalAccessTokenSet = personalAccessTokenSet;
    return this;
  }

  public Boolean getPersonalAccessTokenSet() {
    return personalAccessTokenSet;
  }

  public AsanaConfig setRuleTrigger(AsanaRuleTriggerTarget ruleTrigger) {
    this.ruleTrigger = ruleTrigger;
    return this;
  }

  public AsanaRuleTriggerTarget getRuleTrigger() {
    return ruleTrigger;
  }

  public AsanaConfig setTaskCreation(AsanaTaskCreationTarget taskCreation) {
    this.taskCreation = taskCreation;
    return this;
  }

  public AsanaTaskCreationTarget getTaskCreation() {
    return taskCreation;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AsanaConfig that = (AsanaConfig) o;
    return Objects.equals(personalAccessToken, that.personalAccessToken)
        && Objects.equals(personalAccessTokenSet, that.personalAccessTokenSet)
        && Objects.equals(ruleTrigger, that.ruleTrigger)
        && Objects.equals(taskCreation, that.taskCreation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(personalAccessToken, personalAccessTokenSet, ruleTrigger, taskCreation);
  }

  @Override
  public String toString() {
    return new ToStringer(AsanaConfig.class)
        .add("personalAccessToken", personalAccessToken)
        .add("personalAccessTokenSet", personalAccessTokenSet)
        .add("ruleTrigger", ruleTrigger)
        .add("taskCreation", taskCreation)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settingsv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * User Preference represents a user-specific setting scoped to an individual user within an
 * account. Unlike workspace or account settings that apply to all users, user preferences allow
 * personal customization (e.g., UI theme, editor preferences) without affecting other users.
 */
@Generated
public class UserPreference {
  /**
   * Holds the value that the user set for a boolean preference. Each preference uses either
   * `boolean_val` or `string_val`, depending on its type. Responses omit the user-set value when
   * the user has not set one.
   */
  @JsonProperty("boolean_val")
  private BooleanMessage booleanVal;

  /**
   * Holds the value that takes effect for a boolean preference. The server evaluates it from the
   * user-set value and the preference's policy, so it can differ from `boolean_val`. When the user
   * has not set a value, it reflects the preference's default.
   */
  @JsonProperty("effective_boolean_val")
  private BooleanMessage effectiveBooleanVal;

  /** Holds the value that takes effect for a string preference, as evaluated by the server. */
  @JsonProperty("effective_string_val")
  private StringMessage effectiveStringVal;

  /**
   * Identifies the user preference. The "List user preferences and their metadata" method returns
   * the valid names.
   */
  @JsonProperty("name")
  private String name;

  /** Holds the value that the user set for a string preference. */
  @JsonProperty("string_val")
  private StringMessage stringVal;

  /**
   * Identifies the user that the preference belongs to. The value is the numeric account user ID
   * that the Account Users API (https://docs.databricks.com/api/account/accountusersv2/list)
   * returns.
   */
  @JsonProperty("user_id")
  private String userId;

  public UserPreference setBooleanVal(BooleanMessage booleanVal) {
    this.booleanVal = booleanVal;
    return this;
  }

  public BooleanMessage getBooleanVal() {
    return booleanVal;
  }

  public UserPreference setEffectiveBooleanVal(BooleanMessage effectiveBooleanVal) {
    this.effectiveBooleanVal = effectiveBooleanVal;
    return this;
  }

  public BooleanMessage getEffectiveBooleanVal() {
    return effectiveBooleanVal;
  }

  public UserPreference setEffectiveStringVal(StringMessage effectiveStringVal) {
    this.effectiveStringVal = effectiveStringVal;
    return this;
  }

  public StringMessage getEffectiveStringVal() {
    return effectiveStringVal;
  }

  public UserPreference setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public UserPreference setStringVal(StringMessage stringVal) {
    this.stringVal = stringVal;
    return this;
  }

  public StringMessage getStringVal() {
    return stringVal;
  }

  public UserPreference setUserId(String userId) {
    this.userId = userId;
    return this;
  }

  public String getUserId() {
    return userId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UserPreference that = (UserPreference) o;
    return Objects.equals(booleanVal, that.booleanVal)
        && Objects.equals(effectiveBooleanVal, that.effectiveBooleanVal)
        && Objects.equals(effectiveStringVal, that.effectiveStringVal)
        && Objects.equals(name, that.name)
        && Objects.equals(stringVal, that.stringVal)
        && Objects.equals(userId, that.userId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        booleanVal, effectiveBooleanVal, effectiveStringVal, name, stringVal, userId);
  }

  @Override
  public String toString() {
    return new ToStringer(UserPreference.class)
        .add("booleanVal", booleanVal)
        .add("effectiveBooleanVal", effectiveBooleanVal)
        .add("effectiveStringVal", effectiveStringVal)
        .add("name", name)
        .add("stringVal", stringVal)
        .add("userId", userId)
        .toString();
  }
}

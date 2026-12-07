// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Configures an AWS EventBridge destination. Databricks assumes the customer IAM role to publish
 * notifications to the event bus. Both ARNs must belong to the same AWS account.
 */
@Generated
public class EventBridgeConfig {
  /**
   * ARN of the AWS EventBridge event bus that receives notifications. The region is derived from
   * this ARN.
   */
  @JsonProperty("event_bus_arn")
  private String eventBusArn;

  /**
   * ARN of the customer IAM role Databricks assumes to publish to the event bus. Configure its
   * trust policy before using the destination.
   */
  @JsonProperty("role_arn")
  private String roleArn;

  public EventBridgeConfig setEventBusArn(String eventBusArn) {
    this.eventBusArn = eventBusArn;
    return this;
  }

  public String getEventBusArn() {
    return eventBusArn;
  }

  public EventBridgeConfig setRoleArn(String roleArn) {
    this.roleArn = roleArn;
    return this;
  }

  public String getRoleArn() {
    return roleArn;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EventBridgeConfig that = (EventBridgeConfig) o;
    return Objects.equals(eventBusArn, that.eventBusArn) && Objects.equals(roleArn, that.roleArn);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventBusArn, roleArn);
  }

  @Override
  public String toString() {
    return new ToStringer(EventBridgeConfig.class)
        .add("eventBusArn", eventBusArn)
        .add("roleArn", roleArn)
        .toString();
  }
}

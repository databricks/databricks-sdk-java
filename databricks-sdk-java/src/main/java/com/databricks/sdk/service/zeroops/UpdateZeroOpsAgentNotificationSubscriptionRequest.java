// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.FieldMask;
import java.util.Objects;

@Generated
public class UpdateZeroOpsAgentNotificationSubscriptionRequest {
  /**
   * The notification subscription's resource name, in the format
   * `agents/{zero_ops_agent_id}/notificationSubscription`.
   */
  @JsonIgnore private String name;

  /** Must be `*` or `event_subscriptions`. Either replaces the whole `event_subscriptions` list. */
  @JsonIgnore
  @QueryParam("update_mask")
  private FieldMask updateMask;

  /**
   * The complete notification subscription. Set `name` to identify the agent's notification
   * subscription. An empty `event_subscriptions` list disables notifications.
   */
  @JsonProperty("zero_ops_agent_notification_subscription")
  private ZeroOpsAgentNotificationSubscription zeroOpsAgentNotificationSubscription;

  public UpdateZeroOpsAgentNotificationSubscriptionRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public UpdateZeroOpsAgentNotificationSubscriptionRequest setUpdateMask(FieldMask updateMask) {
    this.updateMask = updateMask;
    return this;
  }

  public FieldMask getUpdateMask() {
    return updateMask;
  }

  public UpdateZeroOpsAgentNotificationSubscriptionRequest setZeroOpsAgentNotificationSubscription(
      ZeroOpsAgentNotificationSubscription zeroOpsAgentNotificationSubscription) {
    this.zeroOpsAgentNotificationSubscription = zeroOpsAgentNotificationSubscription;
    return this;
  }

  public ZeroOpsAgentNotificationSubscription getZeroOpsAgentNotificationSubscription() {
    return zeroOpsAgentNotificationSubscription;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UpdateZeroOpsAgentNotificationSubscriptionRequest that =
        (UpdateZeroOpsAgentNotificationSubscriptionRequest) o;
    return Objects.equals(name, that.name)
        && Objects.equals(updateMask, that.updateMask)
        && Objects.equals(
            zeroOpsAgentNotificationSubscription, that.zeroOpsAgentNotificationSubscription);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, updateMask, zeroOpsAgentNotificationSubscription);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdateZeroOpsAgentNotificationSubscriptionRequest.class)
        .add("name", name)
        .add("updateMask", updateMask)
        .add("zeroOpsAgentNotificationSubscription", zeroOpsAgentNotificationSubscription)
        .toString();
  }
}

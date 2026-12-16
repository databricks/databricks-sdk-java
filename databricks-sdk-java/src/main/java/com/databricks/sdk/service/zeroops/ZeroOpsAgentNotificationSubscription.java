// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * Configures who receives notifications for each ZeroOps event type. Each agent has one
 * notification subscription resource, initially with no receivers configured.
 */
@Generated
public class ZeroOpsAgentNotificationSubscription {
  /**
   * Receivers for each event type. Each event type may appear only once. An empty list disables
   * notifications.
   */
  @JsonProperty("event_subscriptions")
  private Collection<EventSubscription> eventSubscriptions;

  /**
   * The notification subscription's resource name, in the format
   * `agents/{zero_ops_agent_id}/notificationSubscription`.
   */
  @JsonProperty("name")
  private String name;

  public ZeroOpsAgentNotificationSubscription setEventSubscriptions(
      Collection<EventSubscription> eventSubscriptions) {
    this.eventSubscriptions = eventSubscriptions;
    return this;
  }

  public Collection<EventSubscription> getEventSubscriptions() {
    return eventSubscriptions;
  }

  public ZeroOpsAgentNotificationSubscription setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ZeroOpsAgentNotificationSubscription that = (ZeroOpsAgentNotificationSubscription) o;
    return Objects.equals(eventSubscriptions, that.eventSubscriptions)
        && Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventSubscriptions, name);
  }

  @Override
  public String toString() {
    return new ToStringer(ZeroOpsAgentNotificationSubscription.class)
        .add("eventSubscriptions", eventSubscriptions)
        .add("name", name)
        .toString();
  }
}

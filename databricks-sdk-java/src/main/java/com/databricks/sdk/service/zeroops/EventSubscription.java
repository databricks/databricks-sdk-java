// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Receivers to notify when one type of ZeroOps event occurs. */
@Generated
public class EventSubscription {
  /** The event that triggers notifications. */
  @JsonProperty("event_type")
  private NotificationEventType eventType;

  /**
   * A list of 1 to 25 unique notification destinations. To stop notifying everyone about this event
   * type, remove its entry.
   */
  @JsonProperty("receivers")
  private Collection<Receiver> receivers;

  public EventSubscription setEventType(NotificationEventType eventType) {
    this.eventType = eventType;
    return this;
  }

  public NotificationEventType getEventType() {
    return eventType;
  }

  public EventSubscription setReceivers(Collection<Receiver> receivers) {
    this.receivers = receivers;
    return this;
  }

  public Collection<Receiver> getReceivers() {
    return receivers;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EventSubscription that = (EventSubscription) o;
    return Objects.equals(eventType, that.eventType) && Objects.equals(receivers, that.receivers);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventType, receivers);
  }

  @Override
  public String toString() {
    return new ToStringer(EventSubscription.class)
        .add("eventType", eventType)
        .add("receivers", receivers)
        .toString();
  }
}

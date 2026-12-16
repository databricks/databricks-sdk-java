// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class GetZeroOpsAgentNotificationSubscriptionRequest {
  /**
   * The notification subscription to retrieve, identified by the resource name
   * `agents/{zero_ops_agent_id}/notificationSubscription`.
   */
  @JsonIgnore private String name;

  public GetZeroOpsAgentNotificationSubscriptionRequest setName(String name) {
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
    GetZeroOpsAgentNotificationSubscriptionRequest that =
        (GetZeroOpsAgentNotificationSubscriptionRequest) o;
    return Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name);
  }

  @Override
  public String toString() {
    return new ToStringer(GetZeroOpsAgentNotificationSubscriptionRequest.class)
        .add("name", name)
        .toString();
  }
}

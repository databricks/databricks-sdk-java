// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * Manage Genie ZeroOps Agents. ZeroOps Agents run in the background to discover issues, investigate
 * root causes, and propose fixes to keep data and AI assets healthy.
 */
@Generated
public class ZeroOpsAPI {
  private static final Logger LOG = LoggerFactory.getLogger(ZeroOpsAPI.class);

  private final ZeroOpsService impl;

  /** Regular-use constructor */
  public ZeroOpsAPI(ApiClient apiClient) {
    impl = new ZeroOpsImpl(apiClient);
  }

  /** Constructor for mocks */
  public ZeroOpsAPI(ZeroOpsService mock) {
    impl = mock;
  }

  /**
   * Creates a ZeroOps Agent with the specified monitoring configuration. The creator receives the
   * `CAN_MANAGE` permission. New agents have no notifications configured.
   *
   * <p>To make creation idempotent, specify `zero_ops_agent_id` and reuse it on retries. If an
   * agent with that ID already exists, the request fails and leaves the agent unchanged. If you
   * omit the ID, a retry can create another agent.
   *
   * <p>The agent must run as the caller or as a service principal on which the caller has the
   * `CAN_USE` permission.
   */
  public ZeroOpsAgent createZeroOpsAgent(CreateZeroOpsAgentRequest request) {
    return impl.createZeroOpsAgent(request);
  }

  public void deleteZeroOpsAgent(String name) {
    deleteZeroOpsAgent(new DeleteZeroOpsAgentRequest().setName(name));
  }

  /**
   * Removes a ZeroOps Agent. Its insights will no longer be available. Monitored assets are
   * unaffected.
   *
   * <p>The caller must have the `CAN_MANAGE` permission on the agent to call this API.
   */
  public void deleteZeroOpsAgent(DeleteZeroOpsAgentRequest request) {
    impl.deleteZeroOpsAgent(request);
  }

  public GetZeroOpsAgentPermissionLevelsResponse getPermissionLevels(String agentId) {
    return getPermissionLevels(new GetZeroOpsAgentPermissionLevelsRequest().setAgentId(agentId));
  }

  /** Gets the permission levels that a user can have on an object. */
  public GetZeroOpsAgentPermissionLevelsResponse getPermissionLevels(
      GetZeroOpsAgentPermissionLevelsRequest request) {
    return impl.getPermissionLevels(request);
  }

  public ZeroOpsAgentPermissions getPermissions(String agentId) {
    return getPermissions(new GetZeroOpsAgentPermissionsRequest().setAgentId(agentId));
  }

  /**
   * Gets the permissions of a ZeroOps agent. ZeroOps agents can inherit permissions from their root
   * object.
   */
  public ZeroOpsAgentPermissions getPermissions(GetZeroOpsAgentPermissionsRequest request) {
    return impl.getPermissions(request);
  }

  public ZeroOpsAgent getZeroOpsAgent(String name) {
    return getZeroOpsAgent(new GetZeroOpsAgentRequest().setName(name));
  }

  /**
   * Retrieves details for a single ZeroOps Agent. The caller must have the `CAN_VIEW` permission
   * level or higher on the agent.
   */
  public ZeroOpsAgent getZeroOpsAgent(GetZeroOpsAgentRequest request) {
    return impl.getZeroOpsAgent(request);
  }

  public ZeroOpsAgentNotificationSubscription getZeroOpsAgentNotificationSubscription(String name) {
    return getZeroOpsAgentNotificationSubscription(
        new GetZeroOpsAgentNotificationSubscriptionRequest().setName(name));
  }

  /**
   * Retrieves the notification subscription of a ZeroOps Agent. The caller must have the `CAN_VIEW`
   * permission level or higher on the agent.
   */
  public ZeroOpsAgentNotificationSubscription getZeroOpsAgentNotificationSubscription(
      GetZeroOpsAgentNotificationSubscriptionRequest request) {
    return impl.getZeroOpsAgentNotificationSubscription(request);
  }

  /**
   * Lists ZeroOps Agents the caller can view (`CAN_VIEW` permission level or higher). Result order
   * may vary between listings. Following `next_page_token` through all pages returns every agent
   * that remains visible throughout the listing.
   */
  public Iterable<ZeroOpsAgent> listZeroOpsAgents(ListZeroOpsAgentsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listZeroOpsAgents,
        ListZeroOpsAgentsResponse::getZeroOpsAgents,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Sets permissions on an object, replacing existing permissions if they exist. Deletes all direct
   * permissions if none are specified. Objects can inherit permissions from their root object.
   */
  public ZeroOpsAgentPermissions setPermissions(ZeroOpsAgentPermissionsRequest request) {
    return impl.setPermissions(request);
  }

  /**
   * Updates the permissions on a ZeroOps agent. ZeroOps agents can inherit permissions from their
   * root object.
   */
  public ZeroOpsAgentPermissions updatePermissions(ZeroOpsAgentPermissionsRequest request) {
    return impl.updatePermissions(request);
  }

  /**
   * Updates the configuration of a ZeroOps Agent. Set `update_mask` to the fields to change, or `*`
   * to replace all mutable configuration. Changes are atomic.
   *
   * <p>The caller must have the `CAN_MANAGE` permission on the agent. A request that changes
   * `run_as` must set it to the caller or to a service principal on which the caller has the
   * `CAN_USE` permission. Requests that update other fields, including ones that resend the
   * unchanged `run_as`, don't validate `run_as`, so any user with the `CAN_MANAGE` permission on
   * the agent can make them.
   */
  public ZeroOpsAgent updateZeroOpsAgent(UpdateZeroOpsAgentRequest request) {
    return impl.updateZeroOpsAgent(request);
  }

  /**
   * Updates the notification subscription of a ZeroOps Agent. Replaces all event-to-receiver
   * mappings. An empty list disables notifications.
   *
   * <p>The caller must have the `CAN_MANAGE` permission on the agent and permission to use each
   * notification destination.
   */
  public ZeroOpsAgentNotificationSubscription updateZeroOpsAgentNotificationSubscription(
      UpdateZeroOpsAgentNotificationSubscriptionRequest request) {
    return impl.updateZeroOpsAgentNotificationSubscription(request);
  }

  public ZeroOpsService impl() {
    return impl;
  }
}

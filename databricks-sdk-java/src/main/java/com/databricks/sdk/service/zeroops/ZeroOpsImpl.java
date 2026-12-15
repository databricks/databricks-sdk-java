// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.support.Generated;
import java.io.IOException;

/** Package-local implementation of ZeroOps */
@Generated
class ZeroOpsImpl implements ZeroOpsService {
  private final ApiClient apiClient;

  public ZeroOpsImpl(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @Override
  public ZeroOpsAgent createZeroOpsAgent(CreateZeroOpsAgentRequest request) {
    String path = "/api/zero-ops/v1/agents";
    try {
      Request req = new Request("POST", path, apiClient.serialize(request.getZeroOpsAgent()));

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      req.withHeader("Content-Type", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ZeroOpsAgent.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public void deleteZeroOpsAgent(DeleteZeroOpsAgentRequest request) {
    String path = String.format("/api/zero-ops/v1/%s", request.getName());
    try {
      Request req = new Request("DELETE", path);

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      apiClient.execute(req, Void.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public GetZeroOpsAgentPermissionLevelsResponse getPermissionLevels(
      GetZeroOpsAgentPermissionLevelsRequest request) {
    String path =
        String.format(
            "/api/2.0/permissions/zero-ops-agents/%s/permissionLevels", request.getAgentId());
    try {
      Request req = new Request("GET", path);

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, GetZeroOpsAgentPermissionLevelsResponse.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public ZeroOpsAgentPermissions getPermissions(GetZeroOpsAgentPermissionsRequest request) {
    String path = String.format("/api/2.0/permissions/zero-ops-agents/%s", request.getAgentId());
    try {
      Request req = new Request("GET", path);

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ZeroOpsAgentPermissions.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public ZeroOpsAgent getZeroOpsAgent(GetZeroOpsAgentRequest request) {
    String path = String.format("/api/zero-ops/v1/%s", request.getName());
    try {
      Request req = new Request("GET", path);

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ZeroOpsAgent.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public ZeroOpsAgentNotificationSubscription getZeroOpsAgentNotificationSubscription(
      GetZeroOpsAgentNotificationSubscriptionRequest request) {
    String path = String.format("/api/zero-ops/v1/%s", request.getName());
    try {
      Request req = new Request("GET", path);

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ZeroOpsAgentNotificationSubscription.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public ListZeroOpsAgentsResponse listZeroOpsAgents(ListZeroOpsAgentsRequest request) {
    String path = "/api/zero-ops/v1/agents";
    try {
      Request req = new Request("GET", path);

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ListZeroOpsAgentsResponse.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public ZeroOpsAgentPermissions setPermissions(ZeroOpsAgentPermissionsRequest request) {
    String path = String.format("/api/2.0/permissions/zero-ops-agents/%s", request.getAgentId());
    try {
      Request req = new Request("PUT", path, apiClient.serialize(request));

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      req.withHeader("Content-Type", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ZeroOpsAgentPermissions.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public ZeroOpsAgentPermissions updatePermissions(ZeroOpsAgentPermissionsRequest request) {
    String path = String.format("/api/2.0/permissions/zero-ops-agents/%s", request.getAgentId());
    try {
      Request req = new Request("PATCH", path, apiClient.serialize(request));

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      req.withHeader("Content-Type", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ZeroOpsAgentPermissions.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public ZeroOpsAgent updateZeroOpsAgent(UpdateZeroOpsAgentRequest request) {
    String path = String.format("/api/zero-ops/v1/%s", request.getName());
    try {
      Request req = new Request("PATCH", path, apiClient.serialize(request.getZeroOpsAgent()));

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      req.withHeader("Content-Type", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ZeroOpsAgent.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }

  @Override
  public ZeroOpsAgentNotificationSubscription updateZeroOpsAgentNotificationSubscription(
      UpdateZeroOpsAgentNotificationSubscriptionRequest request) {
    String path = String.format("/api/zero-ops/v1/%s", request.getName());
    try {
      Request req =
          new Request(
              "PATCH",
              path,
              apiClient.serialize(request.getZeroOpsAgentNotificationSubscription()));

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      req.withHeader("Content-Type", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ZeroOpsAgentNotificationSubscription.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }
}

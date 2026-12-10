// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.workspacefilesv2;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.support.Generated;
import java.io.IOException;

/** Package-local implementation of WorkspaceFilesV2 */
@Generated
class WorkspaceFilesV2Impl implements WorkspaceFilesV2Service {
  private final ApiClient apiClient;

  public WorkspaceFilesV2Impl(ApiClient apiClient) {
    this.apiClient = apiClient;
  }

  @Override
  public ListObjectsResponse listObjects(ListObjectsRequest request) {
    String path = "/api/3.0/workspace/list";
    try {
      Request req = new Request("GET", path);

      ApiClient.setQuery(req, request);
      req.withHeader("Accept", "application/json");
      if (apiClient.workspaceId() != null) {
        req.withHeader("X-Databricks-Workspace-Id", apiClient.workspaceId());
      }
      return apiClient.execute(req, ListObjectsResponse.class);
    } catch (IOException e) {
      throw new DatabricksException("IO error: " + e.getMessage(), e);
    }
  }
}

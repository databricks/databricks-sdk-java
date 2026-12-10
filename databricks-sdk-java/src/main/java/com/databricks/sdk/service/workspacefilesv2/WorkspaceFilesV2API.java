// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.workspacefilesv2;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/** Lists the objects in a workspace directory, one page at a time. */
@Generated
public class WorkspaceFilesV2API {
  private static final Logger LOG = LoggerFactory.getLogger(WorkspaceFilesV2API.class);

  private final WorkspaceFilesV2Service impl;

  /** Regular-use constructor */
  public WorkspaceFilesV2API(ApiClient apiClient) {
    impl = new WorkspaceFilesV2Impl(apiClient);
  }

  /** Constructor for mocks */
  public WorkspaceFilesV2API(WorkspaceFilesV2Service mock) {
    impl = mock;
  }

  public Iterable<ObjectInfo> listObjects(String parent) {
    return listObjects(new ListObjectsRequest().setParent(parent));
  }

  /**
   * Lists the objects in a directory, one page at a time. Objects of all types are returned,
   * including dashboards, Genie spaces, and other assets stored in the workspace.
   */
  public Iterable<ObjectInfo> listObjects(ListObjectsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listObjects,
        ListObjectsResponse::getObjects,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public WorkspaceFilesV2Service impl() {
    return impl;
  }
}

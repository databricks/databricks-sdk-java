// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.workspacefilesv2;

import com.databricks.sdk.support.Generated;

/**
 * Lists the objects in a workspace directory, one page at a time.
 *
 * <p>This is the high-level interface, that contains generated methods.
 *
 * <p>Evolving: this interface is under development. Method signatures may change.
 */
@Generated
public interface WorkspaceFilesV2Service {
  /**
   * Lists the objects in a directory, one page at a time. Objects of all types are returned,
   * including dashboards, Genie spaces, and other assets stored in the workspace.
   */
  ListObjectsResponse listObjects(ListObjectsRequest listObjectsRequest);
}

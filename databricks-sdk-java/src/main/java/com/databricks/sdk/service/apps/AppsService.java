// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.apps;

import com.databricks.sdk.support.Generated;

/**
 * Apps run directly on a customer's Databricks instance, integrate with their data, use and extend
 * Databricks services, and enable users to interact through single sign-on.
 *
 * <p>This is the high-level interface, that contains generated methods.
 *
 * <p>Evolving: this interface is under development. Method signatures may change.
 */
@Generated
public interface AppsService {
  /** Creates a new app. */
  App create(CreateAppRequest createAppRequest);

  /** Creates a new app space. */
  Operation createSpace(CreateSpaceRequest createSpaceRequest);

  /**
   * Creates an app update and starts the update process. The update process is asynchronous and the
   * status of the update can be checked with the GetAppUpdate method.
   */
  AppUpdate createUpdate(AsyncUpdateAppRequest asyncUpdateAppRequest);

  /** Deletes an app and the dedicated service principal created for it. */
  App delete(DeleteAppRequest deleteAppRequest);

  /** Deletes the thumbnail for an app. Requires the CAN MANAGE permission on the app. */
  void deleteAppThumbnail(DeleteAppThumbnailRequest deleteAppThumbnailRequest);

  /**
   * Deletes the app space with the supplied name. Spaces are identified by name, not by id. The
   * workspace's default space can't be deleted.
   */
  Operation deleteSpace(DeleteSpaceRequest deleteSpaceRequest);

  /**
   * Creates an app deployment for the app with the supplied name. The call returns while the
   * deployment is still `IN_PROGRESS`; poll the deployment until it reaches a terminal state. The
   * request fails with RESOURCE_CONFLICT if another deployment of the same app is still pending and
   * has not timed out.
   */
  AppDeployment deploy(CreateAppDeploymentRequest createAppDeploymentRequest);

  /** Retrieves information for the app with the supplied name. */
  App get(GetAppRequest getAppRequest);

  /** Retrieves a single security scan finding for an app deployment. */
  AppDeploymentScanFinding getAppDeploymentScanFinding(
      GetAppDeploymentScanFindingRequest getAppDeploymentScanFindingRequest);

  /** Retrieves information for the app deployment with the supplied name and deployment id. */
  AppDeployment getDeployment(GetAppDeploymentRequest getAppDeploymentRequest);

  /** Gets the permission levels that a user can have on an object. */
  GetAppPermissionLevelsResponse getPermissionLevels(
      GetAppPermissionLevelsRequest getAppPermissionLevelsRequest);

  /** Gets the permissions of an app. Apps can inherit permissions from their root object. */
  AppPermissions getPermissions(GetAppPermissionsRequest getAppPermissionsRequest);

  /**
   * Retrieves information for the app space with the supplied name. Spaces are identified by name,
   * not by id.
   */
  Space getSpace(GetSpaceRequest getSpaceRequest);

  /** Gets the status of an app space update operation. */
  Operation getSpaceOperation(GetOperationRequest getOperationRequest);

  /** Gets the status of an app update. */
  AppUpdate getUpdate(GetAppUpdateRequest getAppUpdateRequest);

  /** Lists all apps in the workspace. */
  ListAppsResponse list(ListAppsRequest listAppsRequest);

  /** Lists the security scan findings for an app deployment. */
  ListAppDeploymentScanFindingsResponse listAppDeploymentScanFindings(
      ListAppDeploymentScanFindingsRequest listAppDeploymentScanFindingsRequest);

  /**
   * Lists all app deployments for the app with the supplied name. The history holds only the app's
   * most recent deployments.
   */
  ListAppDeploymentsResponse listDeployments(ListAppDeploymentsRequest listAppDeploymentsRequest);

  /** Lists all app spaces in the workspace. */
  ListSpacesResponse listSpaces(ListSpacesRequest listSpacesRequest);

  /**
   * Rolls back an app to a previously succeeded deployment. For scalable/container apps this
   * relaunches the image the target deployment already built, skipping the source download and
   * build phases, so a rollback is significantly faster than a fresh deployment.
   */
  AppDeployment rollback(RollbackAppDeploymentRequest rollbackAppDeploymentRequest);

  /**
   * Sets permissions on an object, replacing existing permissions if they exist. Deletes all direct
   * permissions if none are specified. Objects can inherit permissions from their root object.
   */
  AppPermissions setPermissions(AppPermissionsRequest appPermissionsRequest);

  /** Start the last active deployment of the app in the workspace. */
  App start(StartAppRequest startAppRequest);

  /** Stops the active deployment of the app in the workspace. */
  App stop(StopAppRequest stopAppRequest);

  /**
   * Updates the app with the supplied name. Omitted `description`, `resources`, `user_api_scopes`,
   * `telemetry_export_destinations`, and `git_repository` are cleared. Include their current values
   * to preserve them. Clearing `git_repository` also resets the default git source and source code
   * path, and the request is rejected when git-backed apps are enforced for the workspace. Omission
   * behavior for other fields is field-specific. For partial updates, use the Create an app update
   * API (`POST /api/2.0/apps/{app_name}/update`) with an explicit `update_mask`.
   */
  App update(UpdateAppRequest updateAppRequest);

  /** Updates the triage status (resolved / ignored / in-progress) of a single scan finding. */
  AppDeploymentScanFinding updateAppDeploymentScanFinding(
      UpdateAppDeploymentScanFindingRequest updateAppDeploymentScanFindingRequest);

  /**
   * Sets or replaces the thumbnail for an app. Requires the CAN MANAGE permission on the app. The
   * response is an empty object and does not include the stored image.
   */
  AppThumbnail updateAppThumbnail(UpdateAppThumbnailRequest updateAppThumbnailRequest);

  /** Updates the permissions on an app. Apps can inherit permissions from their root object. */
  AppPermissions updatePermissions(AppPermissionsRequest appPermissionsRequest);

  /**
   * Updates the app space with the supplied name. Spaces are identified by name, not by id. The
   * workspace's default space can't be updated. The update process is asynchronous and the status
   * of the update can be checked with the GetSpaceOperation method.
   */
  Operation updateSpace(UpdateSpaceRequest updateSpaceRequest);
}

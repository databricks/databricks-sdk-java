// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.bundledeployments;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;
import java.util.Collection;

/** Service for managing bundle deployment metadata. */
@Generated
public class BundleDeploymentsAPI {
  private static final Logger LOG = LoggerFactory.getLogger(BundleDeploymentsAPI.class);

  private final BundleDeploymentsService impl;

  /** Regular-use constructor */
  public BundleDeploymentsAPI(ApiClient apiClient) {
    impl = new BundleDeploymentsImpl(apiClient);
  }

  /** Constructor for mocks */
  public BundleDeploymentsAPI(BundleDeploymentsService mock) {
    impl = mock;
  }

  /**
   * Updates between 1 and 20 operations belonging to the same in-progress version atomically.
   *
   * <p>Each request follows the update mask and sequence_id rules of UpdateOperation. Every
   * operation must be distinct and belong to parent. If any update fails, none of the operations or
   * their resources are changed. Updated operations are returned in the same order as the requests.
   * Clients should keep the total serialized request below 1 MiB.
   */
  public BatchUpdateOperationsResponse batchUpdateOperations(BatchUpdateOperationsRequest request) {
    return impl.batchUpdateOperations(request);
  }

  public CheckEnrollmentsResponse checkEnrollments(Collection<String> features) {
    return checkEnrollments(new CheckEnrollmentsRequest().setFeatures(features));
  }

  /**
   * Reports which of the requested features the calling workspace is enrolled in. If the call fails
   * or the method is not available, treat the workspace as not enrolled in any feature.
   */
  public CheckEnrollmentsResponse checkEnrollments(CheckEnrollmentsRequest request) {
    return impl.checkEnrollments(request);
  }

  /**
   * Marks a version as complete and releases the deployment lock.
   *
   * <p>The server atomically: 1. Sets the version status to the provided terminal status. 2. Sets
   * `complete_time` to the current server timestamp. 3. Releases the lock on the parent deployment.
   * 4. Updates the parent deployment's `status` and `last_version_id`.
   */
  public Version completeVersion(CompleteVersionRequest request) {
    return impl.completeVersion(request);
  }

  /** Creates a new deployment in the workspace. */
  public Deployment createDeployment(CreateDeploymentRequest request) {
    return impl.createDeployment(request);
  }

  /**
   * Creates a new version under a deployment.
   *
   * <p>Creating a version acquires an exclusive lock on the deployment, preventing concurrent
   * deploys. The caller provides a `version_id`, a numeric string that must be numerically greater
   * than the deployment's most recent version, and sets the version's `previous_version_id` to the
   * deployment's most recent version (leaving it unset for the first version), which the server
   * validates to detect concurrent deploys.
   *
   * <p>The caller also provides the full set of `operations` planned for this version, each
   * identified by a `resource_key` and an `action_type`. The server records one operation per
   * resource in `OPERATION_STATUS_PENDING` in the same transaction as the version, so the plan is
   * captured atomically. The outcome of each operation is recorded later via UpdateOperation as the
   * resource is applied; the set of operations cannot be changed after the version is created.
   */
  public Version createVersion(CreateVersionRequest request) {
    return impl.createVersion(request);
  }

  public void deleteDeployment(String name) {
    deleteDeployment(new DeleteDeploymentRequest().setName(name));
  }

  /** Deletes a deployment. */
  public void deleteDeployment(DeleteDeploymentRequest request) {
    impl.deleteDeployment(request);
  }

  public Deployment getDeployment(String name) {
    return getDeployment(new GetDeploymentRequest().setName(name));
  }

  /** Retrieves a deployment by its resource name. */
  public Deployment getDeployment(GetDeploymentRequest request) {
    return impl.getDeployment(request);
  }

  public Operation getOperation(String name) {
    return getOperation(new GetOperationRequest().setName(name));
  }

  /** Retrieves a resource operation by its resource name. */
  public Operation getOperation(GetOperationRequest request) {
    return impl.getOperation(request);
  }

  public Resource getResource(String name) {
    return getResource(new GetResourceRequest().setName(name));
  }

  /** Retrieves a deployment resource by its resource name. */
  public Resource getResource(GetResourceRequest request) {
    return impl.getResource(request);
  }

  public Version getVersion(String name) {
    return getVersion(new GetVersionRequest().setName(name));
  }

  /** Retrieves a version by its resource name. */
  public Version getVersion(GetVersionRequest request) {
    return impl.getVersion(request);
  }

  /**
   * Sends a heartbeat to renew the lock held by a version.
   *
   * <p>The server validates that the version is the active (non-terminal) version on the parent
   * deployment and resets the lock expiry. If the lock has already expired or the version is no
   * longer active, the server returns `ABORTED`.
   */
  public HeartbeatResponse heartbeat(HeartbeatRequest request) {
    return impl.heartbeat(request);
  }

  /** Lists deployments in the workspace. */
  public Iterable<Deployment> listDeployments(ListDeploymentsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listDeployments,
        ListDeploymentsResponse::getDeployments,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<Operation> listOperations(String parent) {
    return listOperations(new ListOperationsRequest().setParent(parent));
  }

  /** Lists resource operations under a version. */
  public Iterable<Operation> listOperations(ListOperationsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listOperations,
        ListOperationsResponse::getOperations,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<Resource> listResources(String parent) {
    return listResources(new ListResourcesRequest().setParent(parent));
  }

  /** Lists resources under a deployment. */
  public Iterable<Resource> listResources(ListResourcesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listResources,
        ListResourcesResponse::getResources,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<Version> listVersions(String parent) {
    return listVersions(new ListVersionsRequest().setParent(parent));
  }

  /**
   * Lists versions under a deployment, ordered numerically by version_id descending (most recent
   * first).
   */
  public Iterable<Version> listVersions(ListVersionsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listVersions,
        ListVersionsResponse::getVersions,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /** Updates a deployment. */
  public Deployment updateDeployment(UpdateDeploymentRequest request) {
    return impl.updateDeployment(request);
  }

  /**
   * Updates a resource operation's mutable fields.
   *
   * <p>`state`, `error_message`, `resource_id`, `status`, and `dashboard_metadata` may be updated,
   * independently; `update_mask` must contain only those paths. All other fields are immutable. The
   * update is guarded by an optimistic-concurrency check: the caller sets `operation.sequence_id`
   * to the value it last observed, and the server rejects the update with `ABORTED` if the
   * operation has been modified since. On success the server increments `sequence_id`; updates to
   * `state`, `resource_id`, and `dashboard_metadata` are mirrored onto the corresponding
   * deployment-level resource. Listing `state` in `update_mask` with no value clears it, which
   * removes the tracked resource, so a delete or unbind that succeeds must clear `state`. The
   * parent version must be in progress, and after the update is applied a succeeded operation
   * cannot carry an `error_message`. See the `state` and `resource_id` fields for the rest.
   */
  public Operation updateOperation(UpdateOperationRequest request) {
    return impl.updateOperation(request);
  }

  public BundleDeploymentsService impl() {
    return impl;
  }
}

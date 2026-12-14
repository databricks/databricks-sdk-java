// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.postgres;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * Use the Postgres API to create and manage Lakebase Autoscaling Postgres infrastructure, including
 * projects, branches, compute endpoints, and roles.
 *
 * <p>This API manages database infrastructure only. To query or modify data, use the Data API or
 * direct SQL connections.
 *
 * <p>**About resource IDs and names**
 *
 * <p>Resources are identified by hierarchical resource names like
 * `projects/{project_id}/branches/{branch_id}/endpoints/{endpoint_id}`. The `name` field on each
 * resource contains this full path and is output-only. Note that `name` refers to this resource
 * path, not the user-visible `display_name`.
 */
@Generated
public class PostgresAPI {
  private static final Logger LOG = LoggerFactory.getLogger(PostgresAPI.class);

  private final PostgresService impl;

  /** Regular-use constructor */
  public PostgresAPI(ApiClient apiClient) {
    impl = new PostgresImpl(apiClient);
  }

  /** Constructor for mocks */
  public PostgresAPI(PostgresService mock) {
    impl = mock;
  }

  /** Acknowledges non-blocking warnings on a specific assessment. */
  public AcknowledgeAssessmentWarningsOperation acknowledgeAssessmentWarnings(
      AcknowledgeAssessmentWarningsRequest request) {
    Operation operation = impl.acknowledgeAssessmentWarnings(request);
    return new AcknowledgeAssessmentWarningsOperation(impl, operation);
  }

  /** Creates an immutable assessment run for the migration's current source configuration. */
  public AssessMigrationOperation assessMigration(AssessMigrationRequest request) {
    Operation operation = impl.assessMigration(request);
    return new AssessMigrationOperation(impl, operation);
  }

  /** Creates a new database branch in the project. */
  public CreateBranchOperation createBranch(CreateBranchRequest request) {
    Operation operation = impl.createBranch(request);
    return new CreateBranchOperation(impl, operation);
  }

  /**
   * Registers a Postgres database from a Lakebase project branch as a catalog in Unity Catalog, so
   * that its schemas, tables and views are governed and discoverable through Unity Catalog. The
   * catalog is read-only; the data stays managed through Postgres. Returns a long-running
   * operation. Poll it until done is true; its response holds the new catalog. For an overview, see
   * https://docs.databricks.com/aws/en/oltp/projects/register-uc.
   */
  public CreateCatalogOperation createCatalog(CreateCatalogRequest request) {
    Operation operation = impl.createCatalog(request);
    return new CreateCatalogOperation(impl, operation);
  }

  /**
   * Create a CDF configuration that materializes the change data feed for all tables in a Postgres
   * schema as open-format Delta tables in Unity Catalog. Once created, each table's change history
   * is continuously written to its corresponding Lakehouse table. The creating identity, or the
   * run-as service principal, needs USE CATALOG on the catalog and USE SCHEMA and CREATE TABLE on
   * the schema. The returned operation is already done: it means the configuration was saved, not
   * that the initial snapshot has finished. Track each table's progress with its CdfStatus.
   */
  public CreateCdfConfigOperation createCdfConfig(CreateCdfConfigRequest request) {
    Operation operation = impl.createCdfConfig(request);
    return new CreateCdfConfigOperation(impl, operation);
  }

  /** Enable Data API for a database. */
  public CreateDataApiOperation createDataApi(CreateDataApiRequest request) {
    Operation operation = impl.createDataApi(request);
    return new CreateDataApiOperation(impl, operation);
  }

  /**
   * Create a Database.
   *
   * <p>Creates a database in the specified branch. A branch can have multiple databases.
   */
  public CreateDatabaseOperation createDatabase(CreateDatabaseRequest request) {
    Operation operation = impl.createDatabase(request);
    return new CreateDatabaseOperation(impl, operation);
  }

  /**
   * Creates a compute endpoint in the branch. Each branch gets its read-write endpoint when the
   * branch is created, so use this method to add read-only endpoints (read replicas) or, with
   * `replace_existing`, to reconfigure the existing read-write endpoint.
   */
  public CreateEndpointOperation createEndpoint(CreateEndpointRequest request) {
    Operation operation = impl.createEndpoint(request);
    return new CreateEndpointOperation(impl, operation);
  }

  /** Creates a migration. */
  public CreateMigrationOperation createMigration(CreateMigrationRequest request) {
    Operation operation = impl.createMigration(request);
    return new CreateMigrationOperation(impl, operation);
  }

  /**
   * Creates a new Lakebase Autoscaling Postgres database project, which contains branches and
   * compute endpoints. The new project starts with a single branch, a read-write compute endpoint
   * on that branch, a Postgres database named `databricks_postgres`, and a Postgres role for the
   * calling identity.
   */
  public CreateProjectOperation createProject(CreateProjectRequest request) {
    Operation operation = impl.createProject(request);
    return new CreateProjectOperation(impl, operation);
  }

  /** Creates a new Postgres role in the branch. */
  public CreateRoleOperation createRole(CreateRoleRequest request) {
    Operation operation = impl.createRole(request);
    return new CreateRoleOperation(impl, operation);
  }

  /**
   * Creates a snapshot, an immutable point-in-time copy of a branch's data, within the project.
   * Returns a long-running operation. Poll it until done is true; its response holds the new
   * snapshot.
   */
  public CreateSnapshotOperation createSnapshot(CreateSnapshotRequest request) {
    Operation operation = impl.createSnapshot(request);
    return new CreateSnapshotOperation(impl, operation);
  }

  /**
   * Create a Synced Table. Creates the synced table in Unity Catalog and the Postgres table on the
   * branch, and starts the pipeline that loads the initial data from the source table.
   */
  public CreateSyncedTableOperation createSyncedTable(CreateSyncedTableRequest request) {
    Operation operation = impl.createSyncedTable(request);
    return new CreateSyncedTableOperation(impl, operation);
  }

  public DeleteBranchOperation deleteBranch(String name) {
    return deleteBranch(new DeleteBranchRequest().setName(name));
  }

  /** Deletes the specified database branch. */
  public DeleteBranchOperation deleteBranch(DeleteBranchRequest request) {
    Operation operation = impl.deleteBranch(request);
    return new DeleteBranchOperation(impl, operation);
  }

  public DeleteCatalogOperation deleteCatalog(String name) {
    return deleteCatalog(new DeleteCatalogRequest().setName(name));
  }

  /**
   * Deletes the catalog from Unity Catalog. The Postgres database and its tables remain in the
   * branch, and the database can be registered again afterwards. Returns a long-running operation.
   * Poll it until done is true.
   */
  public DeleteCatalogOperation deleteCatalog(DeleteCatalogRequest request) {
    Operation operation = impl.deleteCatalog(request);
    return new DeleteCatalogOperation(impl, operation);
  }

  public DeleteCdfConfigOperation deleteCdfConfig(String name) {
    return deleteCdfConfig(new DeleteCdfConfigRequest().setName(name));
  }

  /**
   * Delete a CDF configuration and stop materializing the change data feed. When force=true, also
   * drops the Delta tables in Unity Catalog. When force=false (default), the existing tables are
   * preserved at their last state. Returns NOT_FOUND if the configuration does not exist. The
   * returned operation is already done.
   */
  public DeleteCdfConfigOperation deleteCdfConfig(DeleteCdfConfigRequest request) {
    Operation operation = impl.deleteCdfConfig(request);
    return new DeleteCdfConfigOperation(impl, operation);
  }

  public DeleteDataApiOperation deleteDataApi(String name) {
    return deleteDataApi(new DeleteDataApiRequest().setName(name));
  }

  /** Disable Data API for a database. */
  public DeleteDataApiOperation deleteDataApi(DeleteDataApiRequest request) {
    Operation operation = impl.deleteDataApi(request);
    return new DeleteDataApiOperation(impl, operation);
  }

  public DeleteDatabaseOperation deleteDatabase(String name) {
    return deleteDatabase(new DeleteDatabaseRequest().setName(name));
  }

  /** Deletes the specified Postgres database. */
  public DeleteDatabaseOperation deleteDatabase(DeleteDatabaseRequest request) {
    Operation operation = impl.deleteDatabase(request);
    return new DeleteDatabaseOperation(impl, operation);
  }

  public DeleteEndpointOperation deleteEndpoint(String name) {
    return deleteEndpoint(new DeleteEndpointRequest().setName(name));
  }

  /**
   * Deletes the specified compute endpoint. Deletion is permanent. Only read-only endpoints can be
   * deleted this way, because a branch's read-write endpoint is deleted together with the branch.
   * To stop the compute costs of a read-write endpoint without deleting the branch, set
   * `spec.disabled` to true.
   */
  public DeleteEndpointOperation deleteEndpoint(DeleteEndpointRequest request) {
    Operation operation = impl.deleteEndpoint(request);
    return new DeleteEndpointOperation(impl, operation);
  }

  public DeleteMigrationOperation deleteMigration(String name) {
    return deleteMigration(new DeleteMigrationRequest().setName(name));
  }

  /** Soft-deletes a migration. */
  public DeleteMigrationOperation deleteMigration(DeleteMigrationRequest request) {
    Operation operation = impl.deleteMigration(request);
    return new DeleteMigrationOperation(impl, operation);
  }

  public DeleteProjectOperation deleteProject(String name) {
    return deleteProject(new DeleteProjectRequest().setName(name));
  }

  /**
   * Deletes the specified database project. By default the project is soft-deleted and can be
   * restored with Undelete during its retention period; set `purge` to delete it permanently.
   */
  public DeleteProjectOperation deleteProject(DeleteProjectRequest request) {
    Operation operation = impl.deleteProject(request);
    return new DeleteProjectOperation(impl, operation);
  }

  public DeleteRoleOperation deleteRole(String name) {
    return deleteRole(new DeleteRoleRequest().setName(name));
  }

  /** Deletes the specified Postgres role. */
  public DeleteRoleOperation deleteRole(DeleteRoleRequest request) {
    Operation operation = impl.deleteRole(request);
    return new DeleteRoleOperation(impl, operation);
  }

  public DeleteSnapshotOperation deleteSnapshot(String name) {
    return deleteSnapshot(new DeleteSnapshotRequest().setName(name));
  }

  /**
   * Deletes the specified snapshot. A deleted snapshot cannot be recovered. Returns a long-running
   * operation. Poll it until done is true.
   */
  public DeleteSnapshotOperation deleteSnapshot(DeleteSnapshotRequest request) {
    Operation operation = impl.deleteSnapshot(request);
    return new DeleteSnapshotOperation(impl, operation);
  }

  public DeleteSyncedTableOperation deleteSyncedTable(String name) {
    return deleteSyncedTable(new DeleteSyncedTableRequest().setName(name));
  }

  /**
   * Delete a Synced Table. Drops the Postgres table, removes the synced table from its pipeline,
   * and deletes it from Unity Catalog. The pipeline itself is deleted when no other synced table
   * uses it.
   */
  public DeleteSyncedTableOperation deleteSyncedTable(DeleteSyncedTableRequest request) {
    Operation operation = impl.deleteSyncedTable(request);
    return new DeleteSyncedTableOperation(impl, operation);
  }

  /**
   * Generates a short-lived OAuth token for connecting to a Postgres endpoint. Use the token as the
   * password and the caller's Databricks identity as the user name. The identity must have a
   * corresponding Postgres role. When the request sets no expiration, the token expires after one
   * hour. For connection steps, see
   * https://docs.databricks.com/aws/en/oltp/projects/authentication.
   */
  public DatabaseCredential generateDatabaseCredential(GenerateDatabaseCredentialRequest request) {
    return impl.generateDatabaseCredential(request);
  }

  public Assessment getAssessment(String name) {
    return getAssessment(new GetAssessmentRequest().setName(name));
  }

  /** Gets a migration assessment run. */
  public Assessment getAssessment(GetAssessmentRequest request) {
    return impl.getAssessment(request);
  }

  public Branch getBranch(String name) {
    return getBranch(new GetBranchRequest().setName(name));
  }

  /** Retrieves information about the specified database branch. */
  public Branch getBranch(GetBranchRequest request) {
    return impl.getBranch(request);
  }

  public Catalog getCatalog(String name) {
    return getCatalog(new GetCatalogRequest().setName(name));
  }

  /**
   * Gets the catalog with the given name. The status reports the Postgres database, project and
   * branch that the catalog registers.
   */
  public Catalog getCatalog(GetCatalogRequest request) {
    return impl.getCatalog(request);
  }

  public CdfConfig getCdfConfig(String name) {
    return getCdfConfig(new GetCdfConfigRequest().setName(name));
  }

  /**
   * Get a single Lakebase CDF configuration, including the source Postgres schema and target Unity
   * Catalog schema. Returns NOT_FOUND if the configuration does not exist.
   */
  public CdfConfig getCdfConfig(GetCdfConfigRequest request) {
    return impl.getCdfConfig(request);
  }

  public CdfStatus getCdfStatus(String name) {
    return getCdfStatus(new GetCdfStatusRequest().setName(name));
  }

  /**
   * Get the CDF status of a single table within a Lakebase CDF configuration, including its current
   * state and the last committed position in the feed. Returns RESOURCE_DOES_NOT_EXIST if the table
   * is not currently replicated under the configuration.
   */
  public CdfStatus getCdfStatus(GetCdfStatusRequest request) {
    return impl.getCdfStatus(request);
  }

  public DataApi getDataApi(String name) {
    return getDataApi(new GetDataApiRequest().setName(name));
  }

  /** Get Data API configuration for a database. */
  public DataApi getDataApi(GetDataApiRequest request) {
    return impl.getDataApi(request);
  }

  public Database getDatabase(String name) {
    return getDatabase(new GetDatabaseRequest().setName(name));
  }

  /** Retrieves information about the specified Postgres database. */
  public Database getDatabase(GetDatabaseRequest request) {
    return impl.getDatabase(request);
  }

  public Endpoint getEndpoint(String name) {
    return getEndpoint(new GetEndpointRequest().setName(name));
  }

  /**
   * Retrieves information about the specified compute endpoint, including its connection details
   * and operational state.
   */
  public Endpoint getEndpoint(GetEndpointRequest request) {
    return impl.getEndpoint(request);
  }

  public Migration getMigration(String name) {
    return getMigration(new GetMigrationRequest().setName(name));
  }

  /** Gets a migration. */
  public Migration getMigration(GetMigrationRequest request) {
    return impl.getMigration(request);
  }

  public Operation getOperation(String name) {
    return getOperation(new GetOperationRequest().setName(name));
  }

  /**
   * Retrieves the status of a long-running operation. Methods that create, update or delete
   * Postgres resources, such as projects, branches and endpoints, return an operation. Pass the
   * full operation name that such a call returned. While the operation runs, done is false. When it
   * finishes, done is true and either response holds the result of the method or error explains why
   * the operation failed or was cancelled.
   */
  public Operation getOperation(GetOperationRequest request) {
    return impl.getOperation(request);
  }

  public Project getProject(String name) {
    return getProject(new GetProjectRequest().setName(name));
  }

  /** Retrieves information about the specified database project. */
  public Project getProject(GetProjectRequest request) {
    return impl.getProject(request);
  }

  public Role getRole(String name) {
    return getRole(new GetRoleRequest().setName(name));
  }

  /**
   * Retrieves information about the specified Postgres role, including its authentication method
   * and permissions.
   */
  public Role getRole(GetRoleRequest request) {
    return impl.getRole(request);
  }

  public Snapshot getSnapshot(String name) {
    return getSnapshot(new GetSnapshotRequest().setName(name));
  }

  /** Retrieves information about the specified snapshot. */
  public Snapshot getSnapshot(GetSnapshotRequest request) {
    return impl.getSnapshot(request);
  }

  public SnapshotSchedule getSnapshotSchedule(String name) {
    return getSnapshotSchedule(new GetSnapshotScheduleRequest().setName(name));
  }

  /**
   * Retrieves the snapshot schedule for a branch. A branch with no configured schedule returns an
   * empty schedule (not NOT_FOUND). Snapshots that the schedule takes are returned by List
   * Snapshots along with the project's other snapshots.
   */
  public SnapshotSchedule getSnapshotSchedule(GetSnapshotScheduleRequest request) {
    return impl.getSnapshotSchedule(request);
  }

  public SyncedTable getSyncedTable(String name) {
    return getSyncedTable(new GetSyncedTableRequest().setName(name));
  }

  /** Get a Synced Table. */
  public SyncedTable getSyncedTable(GetSyncedTableRequest request) {
    return impl.getSyncedTable(request);
  }

  public Iterable<Assessment> listAssessments(String parent) {
    return listAssessments(new ListAssessmentsRequest().setParent(parent));
  }

  /** Lists assessment runs for a migration. */
  public Iterable<Assessment> listAssessments(ListAssessmentsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listAssessments,
        ListAssessmentsResponse::getAssessments,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<Branch> listBranches(String parent) {
    return listBranches(new ListBranchesRequest().setParent(parent));
  }

  /** Returns a paginated list of database branches in the project. */
  public Iterable<Branch> listBranches(ListBranchesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listBranches,
        ListBranchesResponse::getBranches,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<CdfConfig> listCdfConfigs(String parent) {
    return listCdfConfigs(new ListCdfConfigsRequest().setParent(parent));
  }

  /**
   * List all CDF configurations for a Lakebase database. Each configuration maps a Postgres schema
   * to a Unity Catalog schema where the change data feed is materialized.
   */
  public Iterable<CdfConfig> listCdfConfigs(ListCdfConfigsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listCdfConfigs,
        ListCdfConfigsResponse::getCdfConfigs,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<CdfStatus> listCdfStatuses(String parent) {
    return listCdfStatuses(new ListCdfStatusesRequest().setParent(parent));
  }

  /**
   * List the per-table CDF statuses within a Lakebase CDF configuration. Each status shows whether
   * a table's change data feed is snapshotting, streaming, or skipped.
   */
  public Iterable<CdfStatus> listCdfStatuses(ListCdfStatusesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listCdfStatuses,
        ListCdfStatusesResponse::getCdfStatuses,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<Database> listDatabases(String parent) {
    return listDatabases(new ListDatabasesRequest().setParent(parent));
  }

  /** Returns a list of Postgres databases in the branch. */
  public Iterable<Database> listDatabases(ListDatabasesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listDatabases,
        ListDatabasesResponse::getDatabases,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<Endpoint> listEndpoints(String parent) {
    return listEndpoints(new ListEndpointsRequest().setParent(parent));
  }

  /**
   * Lists the compute endpoints in the branch, including its read-write endpoint and any read-only
   * endpoints.
   */
  public Iterable<Endpoint> listEndpoints(ListEndpointsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listEndpoints,
        ListEndpointsResponse::getEndpoints,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /** Lists migrations in the workspace. */
  public Iterable<Migration> listMigrations(ListMigrationsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listMigrations,
        ListMigrationsResponse::getMigrations,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Returns a paginated list of database projects in the workspace that the user has permission to
   * access.
   */
  public Iterable<Project> listProjects(ListProjectsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listProjects,
        ListProjectsResponse::getProjects,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<Role> listRoles(String parent) {
    return listRoles(new ListRolesRequest().setParent(parent));
  }

  /** Returns a paginated list of Postgres roles in the branch. */
  public Iterable<Role> listRoles(ListRolesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listRoles,
        ListRolesResponse::getRoles,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  public Iterable<Snapshot> listSnapshots(String parent) {
    return listSnapshots(new ListSnapshotsRequest().setParent(parent));
  }

  /** Returns a paginated list of snapshots in the project. */
  public Iterable<Snapshot> listSnapshots(ListSnapshotsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listSnapshots,
        ListSnapshotsResponse::getSnapshots,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /** Reveals the current password for a password-authenticated Postgres role. */
  public RevealRolePasswordResponse revealRolePassword(RevealRolePasswordRequest request) {
    return impl.revealRolePassword(request);
  }

  /**
   * Starts the assessed migration named in the request, moving it from READY_TO_START into
   * execution. Its first phase, SCHEMA_LOAD, creates the target databases, roles, and schema on the
   * migration's target Lakebase branch without copying any table data, ahead of INITIAL_DATA_LOAD.
   */
  public StartMigrationOperation startMigration(StartMigrationRequest request) {
    Operation operation = impl.startMigration(request);
    return new StartMigrationOperation(impl, operation);
  }

  /** Undeletes the specified database branch. */
  public UndeleteBranchOperation undeleteBranch(UndeleteBranchRequest request) {
    Operation operation = impl.undeleteBranch(request);
    return new UndeleteBranchOperation(impl, operation);
  }

  /** Restores a soft-deleted migration before it is permanently purged. */
  public UndeleteMigrationOperation undeleteMigration(UndeleteMigrationRequest request) {
    Operation operation = impl.undeleteMigration(request);
    return new UndeleteMigrationOperation(impl, operation);
  }

  /**
   * Restores a soft-deleted project together with its branches and their data, compute endpoints,
   * Postgres databases and roles, project settings, and permissions. A project can be restored
   * until its `purge_time`; after that it is permanently deleted and cannot be recovered.
   */
  public UndeleteProjectOperation undeleteProject(UndeleteProjectRequest request) {
    Operation operation = impl.undeleteProject(request);
    return new UndeleteProjectOperation(impl, operation);
  }

  /**
   * Updates the specified database branch. You can set this branch as the project's default branch,
   * or protect/unprotect it.
   */
  public UpdateBranchOperation updateBranch(UpdateBranchRequest request) {
    Operation operation = impl.updateBranch(request);
    return new UpdateBranchOperation(impl, operation);
  }

  /** Update Data API configuration for a database. */
  public UpdateDataApiOperation updateDataApi(UpdateDataApiRequest request) {
    Operation operation = impl.updateDataApi(request);
    return new UpdateDataApiOperation(impl, operation);
  }

  /** Updates the specified Postgres database. Only the fields named in `update_mask` change. */
  public UpdateDatabaseOperation updateDatabase(UpdateDatabaseRequest request) {
    Operation operation = impl.updateDatabase(request);
    return new UpdateDatabaseOperation(impl, operation);
  }

  /**
   * Updates the configuration of the specified compute endpoint. Only the `spec` fields named in
   * `update_mask` change, and `spec.endpoint_type` cannot be changed. The endpoint keeps its
   * hostnames across updates, so existing connection strings stay valid.
   */
  public UpdateEndpointOperation updateEndpoint(UpdateEndpointRequest request) {
    Operation operation = impl.updateEndpoint(request);
    return new UpdateEndpointOperation(impl, operation);
  }

  /** Updates user-owned migration configuration. */
  public UpdateMigrationOperation updateMigration(UpdateMigrationRequest request) {
    Operation operation = impl.updateMigration(request);
    return new UpdateMigrationOperation(impl, operation);
  }

  /**
   * Updates the configuration of the specified database project. Only the fields named in
   * `update_mask` change.
   */
  public UpdateProjectOperation updateProject(UpdateProjectRequest request) {
    Operation operation = impl.updateProject(request);
    return new UpdateProjectOperation(impl, operation);
  }

  /**
   * Updates the mutable fields of a Postgres role for a branch.
   *
   * <p>The fields `spec.identity_type`, `spec.auth_method`, and `spec.postgres_role` are fixed when
   * the role is created. UpdateRole ignores values supplied for these fields in the request body
   * and retains their existing values. Explicitly naming one of these fields in `update_mask`
   * returns an INVALID_PARAMETER_VALUE error.
   */
  public UpdateRoleOperation updateRole(UpdateRoleRequest request) {
    Operation operation = impl.updateRole(request);
    return new UpdateRoleOperation(impl, operation);
  }

  /**
   * Sets the snapshot schedule for a branch. The `schedule` field is replaced wholesale; an empty
   * schedule disables automatic snapshots. The caller needs CAN_MANAGE permission on the project.
   */
  public UpdateSnapshotScheduleOperation updateSnapshotSchedule(
      UpdateSnapshotScheduleRequest request) {
    Operation operation = impl.updateSnapshotSchedule(request);
    return new UpdateSnapshotScheduleOperation(impl, operation);
  }

  /** Update a Synced Table. */
  public UpdateSyncedTableOperation updateSyncedTable(UpdateSyncedTableRequest request) {
    Operation operation = impl.updateSyncedTable(request);
    return new UpdateSyncedTableOperation(impl, operation);
  }

  public PostgresService impl() {
    return impl;
  }
}

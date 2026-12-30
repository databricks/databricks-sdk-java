# Version changelog

## Release v0.199.0 (2026-12-30)

### New Features and Improvements
* Support Databricks CLI profiles with a group ID.

### API Changes
* Add `bundleRootPath` field for `com.databricks.sdk.service.bundledeployments.GitInfo`.
* Add `rangeMode` field for `com.databricks.sdk.service.ml.BackfillFeaturesRequest`.
* Add `view` field for `com.databricks.sdk.service.ml.GetMaterializationSetRequest`.
* Add `view` field for `com.databricks.sdk.service.ml.GetMaterializedFeatureRequest`.
* Add `activeOperation` and `readiness` fields for `com.databricks.sdk.service.ml.MaterializationSet`.
* Add `readiness` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `TIME` enum value for `com.databricks.sdk.service.sql.ColumnInfoTypeName`.
* Add `TIME` enum value for `com.databricks.sdk.service.statementexecutionv2.ColumnTypeName`.

## Release v0.198.0 (2026-12-23)

### API Changes
* Add `executionMode` field for `com.databricks.sdk.service.dashboards.GenieCreateEvalRunRequest`.
* Add `conversationId`, `evaluationNote` and `llmJudgeReasoning` fields for `com.databricks.sdk.service.dashboards.GenieEvalResultDetails`.
* Add `executionMode` field for `com.databricks.sdk.service.dashboards.GenieEvalRunResponse`.
* Add `acceleratorPoolId` field for `com.databricks.sdk.service.jobs.Compute`.

## Release v0.197.0 (2026-12-22)

### API Changes
* Add `computeType` and `effectiveComputeType` fields for `com.databricks.sdk.service.apps.App`.
* Add `detectDataChangesColumn` and `incrementalRefreshDatetimeColumn` fields for `com.databricks.sdk.service.jobs.PowerBiTable`.
* Add `incrementalRefreshConfig` field for `com.databricks.sdk.service.jobs.PowerBiTask`.
* Add `disableDomainCreation` field for `com.databricks.sdk.service.settings.RestrictWorkspaceAdminsMessage`.
* Add `disableDomainCreation` field for `com.databricks.sdk.service.settingsv2.RestrictWorkspaceAdminsMessage`.
* [Breaking] Remove `FINALIZING` enum value for `com.databricks.sdk.service.aifunctions.BatchStatus`.

## Release v0.196.0 (2026-12-21)

### API Changes
* Add `com.databricks.sdk.service.knowledge` package.
* Add `workspaceClient.knowledge()` service.
* Add `targetQpsIncrease` and `targetQpsRecommendation` fields for `com.databricks.sdk.service.aisearch.EndpointGuidance`.
* Add `includeWarnings` and `includeTargetQpsRecommendation` fields for `com.databricks.sdk.service.aisearch.GetEndpointRequest`.
* Add `scanIntegrityProtected`, `scanSuppressedFindingsCount` and `scanVulnerabilityDbUpdateTime` fields for `com.databricks.sdk.service.apps.AppDeployment`.
* Add `aliases`, `category`, `cvssScore`, `cvssVector`, `fixedVersion`, `installedVersion`, `purl` and `suppressedInSource` fields for `com.databricks.sdk.service.apps.AppDeploymentScanFinding`.
* Add `servingEndpointIds` field for `com.databricks.sdk.service.dashboards.GetPublishedDashboardTokenInfoRequest`.
* Add `effectiveEventRecoveryQueue`, `effectiveHealthChecks`, `eventRecoveryQueue` and `healthChecks` fields for `com.databricks.sdk.service.lakewatch.Datasource`.
* Add `managedClientApplication` field for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicyPublicRequestOrigin`.
* Add `USE_PATH` enum value for `com.databricks.sdk.service.catalog.Privilege`.
* Add `COST_OPTIMIZED` enum value for `com.databricks.sdk.service.jobs.PerformanceTarget`.
* [Breaking] Change `state` field for `com.databricks.sdk.service.sharing.AssetGlobalDistributionStatus` to type `com.databricks.sdk.service.sharing.AssetGlobalDistributionStatusState`.
* [Breaking] Change `state` field for `com.databricks.sdk.service.sharing.ProviderShareAssetGlobalDistributionStatus` to type `com.databricks.sdk.service.sharing.AssetGlobalDistributionStatusState`.
* Change `runAs` field for `com.databricks.sdk.service.zeroops.ZeroOpsAgent` to no longer be required.
* [Breaking] Change `runAs` field for `com.databricks.sdk.service.zeroops.ZeroOpsAgent` to no longer be required.

## Release v0.195.0 (2026-12-17)

### Bug Fixes
* A failure to read the local data of a `FilesExt` upload (a stream, a `Path` or a `SeekableByteChannel`) now throws `DatabricksError` with error code `IO_ERROR`, as `FilesAPI.upload` does. It was a `DatabricksException` with an `IO error: ` prefix in its message. `DatabricksError` extends `DatabricksException`, so code that catches `DatabricksException` still catches it. Its message is now the read error's own message, without the prefix.

### API Changes
* Add `rollback()` method for `workspaceClient.apps()` service.
* Add `warnings` field for `com.databricks.sdk.service.aisearch.Endpoint`.
* Add `source` field for `com.databricks.sdk.service.bundledeployments.Version`.
* Add `overrides` field for `com.databricks.sdk.service.jobs.TriggerConfiguration`.
* Add `refreshCutoffOffset` field for `com.databricks.sdk.service.ml.SawtoothWindow`.
* Add `crossWorkspacePolicy` field for `com.databricks.sdk.service.settings.AccountNetworkPolicy`.
* [Breaking] Remove `releaseNotes` and `revision` fields for `com.databricks.sdk.service.lakewatch.ContentLibraryRule`.

## Release v0.194.0 (2026-12-16)

### API Changes
* Add `metricsEndpoint()` method for `workspaceClient.aiSearch()` service.
* Add `refreshAssetReplicationConfig()` method for `accountClient.disasterRecovery()` service.
* Add `getContentLibraryRule()` and `listContentLibraryRules()` methods for `workspaceClient.lakewatch()` service.
* Add `listProviderShareAssetGlobalDistributionStatuses()` method for `workspaceClient.providers()` service.
* Add `listAssetGlobalDistributionStatuses()`, `listShareGlobalDistributionRegions()` and `refreshGlobalDistribution()` methods for `workspaceClient.shares()` service.
* Add `guidance` field for `com.databricks.sdk.service.aisearch.Endpoint`.
* Add `cleanRoomSecureConnectEnablement` and `deltaSharingSecureConnectEnablement` fields for `com.databricks.sdk.service.catalog.GetMetastoreSummaryResponse`.
* Add `cleanRoomSecureConnectEnablement` and `deltaSharingSecureConnectEnablement` fields for `com.databricks.sdk.service.catalog.MetastoreInfo`.
* Add `cleanRoomSecureConnectEnablement` and `deltaSharingSecureConnectEnablement` fields for `com.databricks.sdk.service.catalog.UpdateAccountsMetastore`.
* Add `cleanRoomSecureConnectEnablement` and `deltaSharingSecureConnectEnablement` fields for `com.databricks.sdk.service.catalog.UpdateMetastore`.
* Add `maxRowsPerSecond` field for `com.databricks.sdk.service.ml.StreamingMode`.
* Add `repairRequests` field for `com.databricks.sdk.service.pipelines.StartUpdate`.
* Add `secureConnectEnablement` field for `com.databricks.sdk.service.sharing.CreateRecipient`.
* Add `effectiveSecureConnectEnablement` field for `com.databricks.sdk.service.sharing.ProviderInfo`.
* Add `secureConnectEnablement` field for `com.databricks.sdk.service.sharing.RecipientInfo`.
* Add `secureConnectEnablement` field for `com.databricks.sdk.service.sharing.UpdateRecipient`.
* Add `zeroOpsAgentId` field for `com.databricks.sdk.service.zeroops.CreateZeroOpsAgentRequest`.
* Add `automaticMaintenance` field for `com.databricks.sdk.service.zeroops.ZeroOpsAgent`.

## Release v0.193.0 (2026-12-15)

### API Changes
* Add `com.databricks.sdk.service.zeroops` package.
* Add `workspaceClient.zeroOps()` service.
* Add `attachment`, `customSubject` and `filters` fields for `com.databricks.sdk.service.dashboards.Schedule`.
* Add `identity` field for `com.databricks.sdk.service.sandbox.SandboxSpec`.
* Add `allowedAcceptanceTypes`, `allowedDataRecipientGlobalMetastoreIds` and `email` fields for `com.databricks.sdk.service.sharing.CreateRecipient`.
* Add `parentRecipientName` field for `com.databricks.sdk.service.sharing.ListRecipientsRequest`.
* Add `allowedAcceptanceTypes`, `allowedDataRecipientGlobalMetastoreIds` and `email` fields for `com.databricks.sdk.service.sharing.RecipientInfo`.
* Add `EMAIL` enum value for `com.databricks.sdk.service.sharing.AuthenticationType`.
* [Breaking] Remove `internetAccess` field for `com.databricks.sdk.service.sandbox.NetworkSpec`.

## Release v0.192.0 (2026-12-14)

### New Features and Improvements
* Support files of any size in `WorkspaceClient.files()`. `upload` now sends large files in parts, in parallel, and `download` resumes a broken download from where it stopped, guarded by the file's `Last-Modified`. Both retry failed requests. The SDK asks the workspace which hosts to use for file transfers, and asks again every 30 minutes. A transfer tries them in the order the workspace gives. If the workspace gives no usable list, transfers use presigned URLs and then the workspace's Files API. A transfer moves to the next one when an endpoint fails before the transfer starts. Large transfers may connect directly to the workspace's cloud storage. `upload` now leaves the caller's stream open. Before, it closed the stream. A parallel upload holds up to the parallelism times the part size in memory. `FilesExt.of(w)` adds uploads from a local `Path`, an `InputStream` or a `SeekableByteChannel` with `FilesExt.UploadOptions`, and `downloadTo` a local `Path` with `FilesExt.DownloadToOptions`, which can download a large file in parallel ranges. The `files()` type, `FilesAPI`, is unchanged.

### API Changes
* Add `getMeProxy()`, `getMeTransitiveParentGroupProxy()` and `listMeTransitiveParentGroupsProxy()` methods for `workspaceClient.workspaceIamV2()` service.
* Add `listGraphElements()` method for `workspaceClient.pipelines()` service.
* Add `updateSyncedTable()` method for `workspaceClient.postgres()` service.
* Add `cribl` field for `com.databricks.sdk.service.lakewatch.Envelope`.
* Add `ingestHistoricalData` field for `com.databricks.sdk.service.lakewatch.UnityCatalogConnection`.
* Add `adobeAnalyticsOptions` field for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Add `ADOBE_ANALYTICS` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Change `jobId` field for `com.databricks.sdk.service.jobs.JobCompletionTriggerConfigurationMonitoredJob` to no longer be required.
* [Breaking] Change `jobId` field for `com.databricks.sdk.service.jobs.JobCompletionTriggerConfigurationMonitoredJob` to no longer be required.
* Change `path` field for `com.databricks.sdk.service.lakewatch.JsonArrayEnvelope` to no longer be required.
* [Breaking] Change `path` field for `com.databricks.sdk.service.lakewatch.JsonArrayEnvelope` to no longer be required.
* [Breaking] Remove `slack` field for `com.databricks.sdk.service.lakewatch.ExportConfig`.

## Release v0.191.0 (2026-12-10)

### API Changes
* Add `com.databricks.sdk.service.workspacefilesv2` package.
* Add `workspaceClient.workspaceFilesV2()` service.
* Add `fileArrival` field for `com.databricks.sdk.service.lakewatch.Schedule`.
* Add `effectiveStepDuration`, `stepDuration` and `stepPolicy` fields for `com.databricks.sdk.service.ml.SawtoothWindow`.

## Release v0.190.0 (2026-12-09)

### API Changes
* Add `clientSecretExpireTime` and `principalId` fields for `com.databricks.sdk.service.oauth2.CreateCustomAppIntegrationOutput`.
* Add `principalId` field for `com.databricks.sdk.service.oauth2.GetCustomAppIntegrationOutput`.
* Add `CAN_EDIT` enum value for `com.databricks.sdk.service.jobs.JobPermissionLevel`.
* Add `CAN_EDIT` enum value for `com.databricks.sdk.service.pipelines.PipelinePermissionLevel`.
* [Breaking] Remove `step` field for `com.databricks.sdk.service.ml.SawtoothWindow`.

## Release v0.189.0 (2026-12-07)

### API Changes
* Add `cancelIssueDetectionRun()`, `deleteIssue()`, `detectIssues()` and `getIssueDetectionRun()` methods for `workspaceClient.experiments()` service.
* Add `secretStorage` field for `com.databricks.sdk.service.catalog.CreateSchema`.
* Add `secretStorage` field for `com.databricks.sdk.service.catalog.SchemaInfo`.
* Add `secretStorage` field for `com.databricks.sdk.service.catalog.UpdateSchema`.
* Add `skillSelection` field for `com.databricks.sdk.service.geniemigrate.ConvertProjectFilesRequest`.
* Add `appliedSkills` field for `com.databricks.sdk.service.geniemigrate.ProjectFile`.
* Add `acceleratorPoolId` field for `com.databricks.sdk.service.jobs.ComputeSpec`.
* Add `file` field for `com.databricks.sdk.service.jobs.SqlConditionConfiguration`.
* Add `datePartition` field for `com.databricks.sdk.service.ml.DeltaTableSource`.
* Add `datePartition` field for `com.databricks.sdk.service.ml.IcebergTableSource`.
* Add `onDurationWarning` field for `com.databricks.sdk.service.ml.MaterializationNotifications`.
* Add `datePartition` field for `com.databricks.sdk.service.ml.SdpSource`.
* Add `datePartition` field for `com.databricks.sdk.service.ml.StreamSource`.
* Add `materializationTime` field for `com.databricks.sdk.service.ml.TriggerMaterializationSetRequest`.
* Add `maxReplicas` and `minReplicas` fields for `com.databricks.sdk.service.serving.ServedEntityInput`.
* Add `maxReplicas` and `minReplicas` fields for `com.databricks.sdk.service.serving.ServedEntityOutput`.
* Add `eventBridge` field for `com.databricks.sdk.service.settings.Config`.
* Add `disableAutoscoping` field for `com.databricks.sdk.service.settings.CreateOboTokenRequest`.
* Add `disableAutoscoping` field for `com.databricks.sdk.service.settings.CreateTokenRequest`.
* Add `disableAutoscoping` and `effectiveScopes` fields for `com.databricks.sdk.service.settings.PublicTokenInfo`.
* Add `disableAutoscoping` and `effectiveScopes` fields for `com.databricks.sdk.service.settings.TokenInfo`.
* Add `disableAutoscoping` field for `com.databricks.sdk.service.settings.UpdateTokenManagementRequest`.
* Add `disableAutoscoping` field for `com.databricks.sdk.service.settings.UpdateTokenRequest`.
* Add `DBT_PLATFORM` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* Add `OUTLOOK` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Add `EVENT_BRIDGE` enum value for `com.databricks.sdk.service.settings.DestinationType`.
* [Breaking] Change `phases` field for `com.databricks.sdk.service.catalog.ServiceOptions` to no longer be required.
* Change `phases` field for `com.databricks.sdk.service.catalog.ServiceOptions` to no longer be required.
* [Breaking] Remove `skillPaths` field for `com.databricks.sdk.service.geniemigrate.ConvertProjectFilesRequest`.

## Release v0.188.0 (2026-12-03)

### API Changes
* Add `getMe()`, `getMeTransitiveParentGroup()` and `listMeTransitiveParentGroups()` methods for `accountClient.accountIamV2()` service.
* Add `service` field for `com.databricks.sdk.service.catalog.PolicyInfo`.
* Add `servingOptimizations` field for `com.databricks.sdk.service.ml.OnlineStoreConfig`.
* Add `step` field for `com.databricks.sdk.service.ml.SawtoothWindow`.
* Add `POLICY_TYPE_SERVICE` enum value for `com.databricks.sdk.service.catalog.PolicyType`.
* Add `GPU_1X_RTX6000` enum value for `com.databricks.sdk.service.jobs.ComputeSpecAcceleratorType`.
* [Breaking] Change `sourceDialect` field for `com.databricks.sdk.service.geniemigrate.ProjectConfig` to be required.
* Change `sourceDialect` field for `com.databricks.sdk.service.geniemigrate.ProjectConfig` to be required.
* [Breaking] Remove `sharingPolicy` field for `com.databricks.sdk.service.apps.Space`.
* [Breaking] Remove `CAN_BUILD` enum value for `com.databricks.sdk.service.apps.AppPermissionLevel`.
* [Breaking] Remove `CAN_BUILD` enum value for `com.databricks.sdk.service.iam.PermissionLevel`.

## Release v0.187.0 (2026-12-02)

### API Changes
* Add `batchUpdateOperations()` and `checkEnrollments()` methods for `workspaceClient.bundleDeployments()` service.
* Add `sharingPolicy` and `spaceType` fields for `com.databricks.sdk.service.apps.Space`.
* Add `disabled` field for `com.databricks.sdk.service.catalog.InferenceTableConfig`.
* Add `ignoreNulls` field for `com.databricks.sdk.service.ml.FirstDistinctFunction`.
* Add `ignoreNulls` field for `com.databricks.sdk.service.ml.FirstFunction`.
* Add `ignoreNulls` field for `com.databricks.sdk.service.ml.FirstNFunction`.
* Add `ignoreNulls` field for `com.databricks.sdk.service.ml.LastDistinctFunction`.
* Add `ignoreNulls` field for `com.databricks.sdk.service.ml.LastFunction`.
* Add `ignoreNulls` field for `com.databricks.sdk.service.ml.LastNFunction`.
* Add `cpu` and `memoryMib` fields for `com.databricks.sdk.service.sandbox.ComputeSpec`.
* Add `storage` field for `com.databricks.sdk.service.sandbox.SandboxSpec`.
* Add `asana` and `serviceNow` fields for `com.databricks.sdk.service.settings.Config`.
* Add `effectiveRepoAllowlistPermission` and `repoAllowlistPermission` fields for `com.databricks.sdk.service.settingsv2.Setting`.
* Add `CAN_BUILD` enum value for `com.databricks.sdk.service.apps.AppPermissionLevel`.
* Add `CAN_BUILD` enum value for `com.databricks.sdk.service.iam.PermissionLevel`.
* Add `ASANA` and `SERVICE_NOW` enum values for `com.databricks.sdk.service.settings.DestinationType`.
* [Breaking] Remove `finalAttemptOnly` field for `com.databricks.sdk.service.ml.MaterializationFailureNotification`.
* [Breaking] Remove `DESTINATION_KIND_DESIGNER_FILE` enum value for `com.databricks.sdk.service.geniemigrate.DestinationKind`.
* [Breaking] Remove `SOURCE_DIALECT_INFORMATICA`, `SOURCE_DIALECT_SSIS` and `SOURCE_DIALECT_ALTERYX` enum values for `com.databricks.sdk.service.geniemigrate.SourceDialect`.
* [Breaking] Remove `TARGET_FRAMEWORK_SPARK_DECLARATIVE_PIPELINES` and `TARGET_FRAMEWORK_DESIGNER` enum values for `com.databricks.sdk.service.geniemigrate.TargetFramework`.

## Release v0.186.0 (2026-11-25)

### API Changes
* Add `com.databricks.sdk.service.geniemigrate` package.
* Add `workspaceClient.genieMigrate()` service.
* Add `resources` field for `com.databricks.sdk.service.genieagents.GenieAgentDefinition`.
* Add `textInstruction` field for `com.databricks.sdk.service.genieagents.GenieAgentInstructions`.
* Add `ASSET_TYPE_METRIC_VIEW` and `ASSET_TYPE_AGENT_SKILL` enum values for `com.databricks.sdk.service.marketplace.AssetType`.
* [Breaking] Remove `dataSources` field for `com.databricks.sdk.service.genieagents.GenieAgentDefinition`.
* [Breaking] Remove `sqlFunctions` and `textInstructions` fields for `com.databricks.sdk.service.genieagents.GenieAgentInstructions`.
* [Breaking] Remove `notifications` field for `com.databricks.sdk.service.ml.MaterializationSet`.

## Release v0.185.0 (2026-11-23)

### API Changes
* Add `createComputePolicy()`, `deleteComputePolicy()`, `getComputePolicy()` and `updateComputePolicy()` methods for `workspaceClient.serverlessComputeService()` service.
* Add `rescanCatalog()` method for `workspaceClient.dataClassification()` service.
* Add `urlConfiguration` field for `com.databricks.sdk.service.catalog.AccessRequestDestinations`.
* Add `streaming` field for `com.databricks.sdk.service.lakewatch.Rule`.
* Add `lookup` and `secondaryKeys` fields for `com.databricks.sdk.service.ml.Function`.
* Add `computePolicyId` field for `com.databricks.sdk.service.postgres.ProjectStatus`.
* Add `network` field for `com.databricks.sdk.service.sandbox.SandboxSpec`.
* Add `FINALIZING` enum value for `com.databricks.sdk.service.aisearch.EndpointScalingInfoPhase`.
* Add `GOOGLE_ADS` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* Add `PREEMPTABLE` enum value for `com.databricks.sdk.service.jobs.AiRuntimeTaskPriorityClass`.
* Add `FINALIZING` enum value for `com.databricks.sdk.service.vectorsearch.EndpointScalingInfoScalingPhase`.
* [Breaking] Change `schedule` field for `com.databricks.sdk.service.lakewatch.Rule` to no longer be required.
* Change `schedule` field for `com.databricks.sdk.service.lakewatch.Rule` to no longer be required.

## Release v0.184.0 (2026-11-19)

### API Changes
* Add `deleteSoftwareArtifact()` and `deleteSoftwareArtifactVersion()` methods for `workspaceClient.softwareArtifacts()` service.
* Add `HIGH` enum value for `com.databricks.sdk.service.jobs.AiRuntimeTaskPriorityClass`.
* [Breaking] Remove `BEST_EFFORT` enum value for `com.databricks.sdk.service.jobs.AiRuntimeTaskPriorityClass`.

## Release v0.183.0 (2026-11-18)

### API Changes
* [Breaking] Remove `MIGRATION_TYPE_ONLINE` enum value for `com.databricks.sdk.service.postgres.MigrationType`.

## Release v0.182.0 (2026-11-17)

### API Changes
* Add `createParser()`, `createParserVersion()`, `deleteParser()`, `deleteParserVersion()`, `getBuiltinParser()`, `getBuiltinParserVersion()`, `getParser()`, `getParserVersion()`, `listBuiltinParserVersions()`, `listBuiltinParsers()`, `listParserVersions()` and `listParsers()` methods for `workspaceClient.lakewatch()` service.
* Add `detailedState` field for `com.databricks.sdk.service.aisearch.IndexStatus`.
* Add `operations` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `skillMaxResults` field for `com.databricks.sdk.service.sharing.ListProviderShareAssetsRequest`.
* Add `skills` field for `com.databricks.sdk.service.sharing.ListProviderShareAssetsResponse`.
* Add `detailedState` and `failedStatus` fields for `com.databricks.sdk.service.vectorsearch.VectorIndexStatus`.
* Add `GOOGLE_ADS` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Add `SKILL` enum value for `com.databricks.sdk.service.sharing.SharedDataObjectDataObjectType`.
* [Breaking] Change `sqlQueryId` field for `com.databricks.sdk.service.jobs.SqlConditionConfiguration` to no longer be required.
* Change `sqlQueryId` field for `com.databricks.sdk.service.jobs.SqlConditionConfiguration` to no longer be required.

## Release v0.181.0 (2026-11-16)

### API Changes
* Add `com.databricks.sdk.service.statementexecutionv2` package.
* Add `workspaceClient.statementExecutionV2()` service.
* Add `getAppDeploymentScanFinding()`, `listAppDeploymentScanFindings()` and `updateAppDeploymentScanFinding()` methods for `workspaceClient.apps()` service.
* Add `scanOmittedCountIsLowerBound`, `scanOmittedFindingsCount` and `scanStatus` fields for `com.databricks.sdk.service.apps.AppDeployment`.
* Add `imageUri` field for `com.databricks.sdk.service.compute.Environment`.
* Add `icebergTableSource` field for `com.databricks.sdk.service.ml.DataSource`.
* Add `testing` field for `com.databricks.sdk.service.pipelines.ClonePipelineRequest`.
* Add `testing` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Add `testing` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Add `testing` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
* Add `testOnly` and `testOptions` fields for `com.databricks.sdk.service.pipelines.StartUpdate`.
* Add `testOnly` field for `com.databricks.sdk.service.pipelines.UpdateInfo`.
* Add `overwrite` field for `com.databricks.sdk.service.sandbox.UploadFileRequest`.
* Add `DAY` enum value for `com.databricks.sdk.service.billing.AlertConfigurationTimePeriod`.

## Release v0.180.0 (2026-11-12)

### API Changes
* Add `workspaceClient.assumeGroup()` service.
* Add `effectiveResources` field for `com.databricks.sdk.service.apps.App`.
* Change `outputRef` field for `com.databricks.sdk.service.aifunctions.Batch` to be required.
* [Breaking] Change `outputRef` field for `com.databricks.sdk.service.aifunctions.Batch` to be required.
* [Breaking] Remove `continuous` field for `com.databricks.sdk.service.lakewatch.RuleSchedule`.
* [Breaking] Remove `EXPIRED` enum value for `com.databricks.sdk.service.aifunctions.BatchStatus`.

## Release v0.179.0 (2026-11-11)

### API Changes
* Add `ptTerm` field for `com.databricks.sdk.service.serving.PtServedModel`.
* [Breaking] Remove `customContentPackPath` and `customPresetsPath` fields for `com.databricks.sdk.service.lakewatch.CommonConfig`.

## Release v0.178.0 (2026-11-10)

### API Changes
* Add `outputTypeText` field for `com.databricks.sdk.service.ml.Feature`.
* Add `servicePrincipal` field for `com.databricks.sdk.service.postgres.CdfConfig`.
* Add `groupName` field for `com.databricks.sdk.service.postgres.GenerateDatabaseCredentialRequest`.
* [Breaking] Change `notebookContent` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetNotebook` to no longer be required.
* Change `notebookContent` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetNotebook` to no longer be required.

## Release v0.177.0 (2026-11-09)

### API Changes
* Add `com.databricks.sdk.service.softwareartifacts` package.
* Add `workspaceClient.serverlessComputeService()` service.
* Add `workspaceClient.softwareArtifacts()` service.
* Add `triggerMaterializationSet()` method for `workspaceClient.featureEngineering()` service.
* Add `acknowledgeAssessmentWarnings()`, `assessMigration()`, `createMigration()`, `deleteMigration()`, `getAssessment()`, `getMigration()`, `listAssessments()`, `listMigrations()`, `startMigration()`, `undeleteMigration()` and `updateMigration()` methods for `workspaceClient.postgres()` service.
* Add `delayedReason`, `estimatedCompletionTime`, `indexInitializationPercentage`, `phase` and `targetQpsChangeAllowedAfterTime` fields for `com.databricks.sdk.service.aisearch.EndpointScalingInfo`.
* Add `deltaTable` field for `com.databricks.sdk.service.jobs.ResolvedValuesAiFunctionTaskResolvedValues`.
* Add `paused` field for `com.databricks.sdk.service.ml.CronSchedule`.
* Add `externalTrigger` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `paused` field for `com.databricks.sdk.service.ml.TableTrigger`.
* Add `effectiveWorkspaceDashboardTheme` and `workspaceDashboardTheme` fields for `com.databricks.sdk.service.settingsv2.Setting`.
* Add `delayedReason`, `estimatedCompletionTimestamp`, `indexInitializationPercentage`, `phase` and `targetQpsChangeAllowedAfterTimestamp` fields for `com.databricks.sdk.service.vectorsearch.EndpointScalingInfo`.
* [Breaking] Change `warehouseId` field for `com.databricks.sdk.service.lakewatch.Datasource` to no longer be required.
* Change `warehouseId` field for `com.databricks.sdk.service.lakewatch.Datasource` to no longer be required.

## Release v0.176.0 (2026-11-05)

### API Changes
* Add `undropMetastoreById()` method for `workspaceClient.metastores()` service.

## Release v0.175.0 (2026-11-04)

### API Changes
* Add `com.databricks.sdk.service.lakewatch` package.
* Add `workspaceClient.lakewatch()` service.
* Add `cancelBatch()`, `createBatch()`, `getBatch()` and `listBatches()` methods for `workspaceClient.aiFunctions()` service.
* Add `createFeatureSpec()`, `deleteFeatureSpec()` and `getFeatureSpec()` methods for `workspaceClient.featureEngineering()` service.
* [Breaking] Remove `CRITICAL` enum value for `com.databricks.sdk.service.jobs.AiRuntimeTaskPriorityClass`.

## Release v0.174.0 (2026-11-03)

### API Changes
* Add `viewName` field for `com.databricks.sdk.service.ml.IngestionDestination`.
* Add `notifications` field for `com.databricks.sdk.service.ml.MaterializationSet`.

## Release v0.173.0 (2026-11-02)

### API Changes
* Add `com.databricks.sdk.service.computemigrations` and `com.databricks.sdk.service.genieagents` packages.
* Add `workspaceClient.computeMigrations()` service.
* Add `workspaceClient.genieAgents()` service.
* Add `downloadFile()` and `uploadFile()` methods for `workspaceClient.sandbox()` service.
* Add `updateNetworkConnectivityConfig()` method for `accountClient.networkConnectivity()` service.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.CreateDirectGroupMemberProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.CreateDirectGroupMemberRequest`.
* Add `parent` field for `com.databricks.sdk.service.iamv2.CreateGroupProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.CreateGroupRequest`.
* Add `parent` field for `com.databricks.sdk.service.iamv2.CreateServicePrincipalProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.CreateServicePrincipalRequest`.
* Add `parent` field for `com.databricks.sdk.service.iamv2.CreateUserProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.CreateUserRequest`.
* Add `parent` field for `com.databricks.sdk.service.iamv2.CreateWorkspaceAssignmentProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.CreateWorkspaceAssignmentRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteDirectGroupMemberProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteDirectGroupMemberRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteGroupProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteGroupRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteServicePrincipalProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteServicePrincipalRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteUserProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteUserRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteWorkspaceAssignmentProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.DeleteWorkspaceAssignmentRequest`.
* Add `name` and `parent` fields for `com.databricks.sdk.service.iamv2.DirectGroupMember`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetDirectGroupMemberProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetDirectGroupMemberRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetGroupProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetGroupRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetServicePrincipalProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetServicePrincipalRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetUserProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetUserRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetWorkspaceAccessDetailLocalRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetWorkspaceAccessDetailRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetWorkspaceAssignmentProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetWorkspaceAssignmentRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.GetWorkspaceIdentityDetailRequest`.
* Add `name` and `parent` fields for `com.databricks.sdk.service.iamv2.Group`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.ListDirectGroupMembersProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.ListDirectGroupMembersRequest`.
* Add `parent` field for `com.databricks.sdk.service.iamv2.ListGroupsProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.ListGroupsRequest`.
* Add `parent` field for `com.databricks.sdk.service.iamv2.ListServicePrincipalsProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.ListServicePrincipalsRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.ListTransitiveParentGroupsProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.ListTransitiveParentGroupsRequest`.
* Add `parent` field for `com.databricks.sdk.service.iamv2.ListUsersProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.ListUsersRequest`.
* Add `parent` field for `com.databricks.sdk.service.iamv2.ListWorkspaceAssignmentsProxyRequest`.
* [Breaking] Add `parent` field for `com.databricks.sdk.service.iamv2.ListWorkspaceAssignmentsRequest`.
* Add `name` and `parent` fields for `com.databricks.sdk.service.iamv2.ServicePrincipal`.
* Add `name` field for `com.databricks.sdk.service.iamv2.TransitiveParentGroup`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateGroupProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateGroupRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateServicePrincipalProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateServicePrincipalRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateUserProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateUserRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateWorkspaceAssignmentProxyRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateWorkspaceAssignmentRequest`.
* [Breaking] Add `name` field for `com.databricks.sdk.service.iamv2.UpdateWorkspaceIdentityDetailRequest`.
* Add `name` and `parent` fields for `com.databricks.sdk.service.iamv2.User`.
* Add `name` field for `com.databricks.sdk.service.iamv2.WorkspaceAccessDetail`.
* Add `name` and `parent` fields for `com.databricks.sdk.service.iamv2.WorkspaceAssignment`.
* Add `name` field for `com.databricks.sdk.service.iamv2.WorkspaceIdentityDetail`.
* Add `serverlessCompute` field for `com.databricks.sdk.service.jobs.JobCluster`.
* Add `jobCompletion` field for `com.databricks.sdk.service.jobs.PerTriggerState`.
* Add `jobCompletion` field for `com.databricks.sdk.service.jobs.TriggerConfiguration`.
* Add `jobCompletion` field for `com.databricks.sdk.service.jobs.TriggerInfo`.
* Add `jobCompletion` field for `com.databricks.sdk.service.jobs.TriggerSettings`.
* Add `jobCompletion` field for `com.databricks.sdk.service.jobs.TriggerStateProto`.
* Add `billingWorkspaceId` field for `com.databricks.sdk.service.settings.NetworkConnectivityConfiguration`.
* Add `CREATE_FEATURE` and `READ_FEATURE` enum values for `com.databricks.sdk.service.catalog.Privilege`.
* Add `FEATURE` enum value for `com.databricks.sdk.service.catalog.SecurableType`.
* Add `JOB_COMPLETION` enum value for `com.databricks.sdk.service.jobs.TriggerType`.
* [Breaking] Change `createDirectGroupMember()`, `createGroup()`, `createServicePrincipal()`, `createUser()`, `createWorkspaceAssignment()`, `deleteDirectGroupMember()`, `deleteGroup()`, `deleteServicePrincipal()`, `deleteUser()`, `deleteWorkspaceAssignment()`, `getDirectGroupMember()`, `getGroup()`, `getServicePrincipal()`, `getUser()`, `getWorkspaceAccessDetail()`, `getWorkspaceAssignment()`, `listDirectGroupMembers()`, `listGroups()`, `listServicePrincipals()`, `listTransitiveParentGroups()`, `listUsers()`, `listWorkspaceAssignments()`, `updateGroup()`, `updateServicePrincipal()`, `updateUser()` and `updateWorkspaceAssignment()` methods for `accountClient.accountIamV2()` service. Method path has changed.
* [Breaking] Change `createDirectGroupMember()`, `createGroup()`, `createServicePrincipal()`, `createUser()`, `createWorkspaceAssignment()`, `deleteDirectGroupMember()`, `deleteGroup()`, `deleteServicePrincipal()`, `deleteUser()`, `deleteWorkspaceAssignment()`, `getDirectGroupMember()`, `getGroup()`, `getServicePrincipal()`, `getUser()`, `getWorkspaceAccessDetail()`, `getWorkspaceAssignment()`, `listDirectGroupMembers()`, `listGroups()`, `listServicePrincipals()`, `listTransitiveParentGroups()`, `listUsers()`, `listWorkspaceAssignments()`, `updateGroup()`, `updateServicePrincipal()`, `updateUser()` and `updateWorkspaceAssignment()` methods for `accountClient.accountIamV2()` service with new required argument order.
* [Breaking] Change `createDirectGroupMemberProxy()`, `deleteDirectGroupMemberProxy()`, `deleteGroupProxy()`, `deleteServicePrincipalProxy()`, `deleteUserProxy()`, `deleteWorkspaceAssignmentProxy()`, `getDirectGroupMemberProxy()`, `getGroupProxy()`, `getServicePrincipalProxy()`, `getUserProxy()`, `getWorkspaceAccessDetailLocal()`, `getWorkspaceAssignmentProxy()`, `getWorkspaceIdentityDetail()`, `listDirectGroupMembersProxy()`, `listTransitiveParentGroupsProxy()`, `updateGroupProxy()`, `updateServicePrincipalProxy()`, `updateUserProxy()`, `updateWorkspaceAssignmentProxy()` and `updateWorkspaceIdentityDetail()` methods for `workspaceClient.workspaceIamV2()` service with new required argument order.
* [Breaking] Change `createDirectGroupMemberProxy()`, `deleteDirectGroupMemberProxy()`, `deleteGroupProxy()`, `deleteServicePrincipalProxy()`, `deleteUserProxy()`, `deleteWorkspaceAssignmentProxy()`, `getDirectGroupMemberProxy()`, `getGroupProxy()`, `getServicePrincipalProxy()`, `getUserProxy()`, `getWorkspaceAccessDetailLocal()`, `getWorkspaceAssignmentProxy()`, `getWorkspaceIdentityDetail()`, `listDirectGroupMembersProxy()`, `listTransitiveParentGroupsProxy()`, `updateGroupProxy()`, `updateServicePrincipalProxy()`, `updateUserProxy()`, `updateWorkspaceAssignmentProxy()` and `updateWorkspaceIdentityDetail()` methods for `workspaceClient.workspaceIamV2()` service. Method path has changed.
* [Breaking] Remove `groupId` field for `com.databricks.sdk.service.iamv2.CreateDirectGroupMemberProxyRequest`.
* [Breaking] Remove `accountId` and `groupId` fields for `com.databricks.sdk.service.iamv2.CreateDirectGroupMemberRequest`.
* [Breaking] Remove `accountId` field for `com.databricks.sdk.service.iamv2.CreateGroupRequest`.
* [Breaking] Remove `accountId` field for `com.databricks.sdk.service.iamv2.CreateServicePrincipalRequest`.
* [Breaking] Remove `accountId` field for `com.databricks.sdk.service.iamv2.CreateUserRequest`.
* [Breaking] Remove `accountId` and `workspaceId` fields for `com.databricks.sdk.service.iamv2.CreateWorkspaceAssignmentRequest`.
* [Breaking] Remove `groupId` and `principalId` fields for `com.databricks.sdk.service.iamv2.DeleteDirectGroupMemberProxyRequest`.
* [Breaking] Remove `accountId`, `groupId` and `principalId` fields for `com.databricks.sdk.service.iamv2.DeleteDirectGroupMemberRequest`.
* [Breaking] Remove `groupId` field for `com.databricks.sdk.service.iamv2.DeleteGroupProxyRequest`.
* [Breaking] Remove `accountId` and `groupId` fields for `com.databricks.sdk.service.iamv2.DeleteGroupRequest`.
* [Breaking] Remove `servicePrincipalId` field for `com.databricks.sdk.service.iamv2.DeleteServicePrincipalProxyRequest`.
* [Breaking] Remove `accountId` and `servicePrincipalId` fields for `com.databricks.sdk.service.iamv2.DeleteServicePrincipalRequest`.
* [Breaking] Remove `userId` field for `com.databricks.sdk.service.iamv2.DeleteUserProxyRequest`.
* [Breaking] Remove `accountId` and `userId` fields for `com.databricks.sdk.service.iamv2.DeleteUserRequest`.
* [Breaking] Remove `principalId` field for `com.databricks.sdk.service.iamv2.DeleteWorkspaceAssignmentProxyRequest`.
* [Breaking] Remove `accountId`, `workspaceId` and `principalId` fields for `com.databricks.sdk.service.iamv2.DeleteWorkspaceAssignmentRequest`.
* [Breaking] Remove `groupId` and `principalId` fields for `com.databricks.sdk.service.iamv2.GetDirectGroupMemberProxyRequest`.
* [Breaking] Remove `accountId`, `groupId` and `principalId` fields for `com.databricks.sdk.service.iamv2.GetDirectGroupMemberRequest`.
* [Breaking] Remove `groupId` field for `com.databricks.sdk.service.iamv2.GetGroupProxyRequest`.
* [Breaking] Remove `accountId` and `groupId` fields for `com.databricks.sdk.service.iamv2.GetGroupRequest`.
* [Breaking] Remove `servicePrincipalId` field for `com.databricks.sdk.service.iamv2.GetServicePrincipalProxyRequest`.
* [Breaking] Remove `accountId` and `servicePrincipalId` fields for `com.databricks.sdk.service.iamv2.GetServicePrincipalRequest`.
* [Breaking] Remove `userId` field for `com.databricks.sdk.service.iamv2.GetUserProxyRequest`.
* [Breaking] Remove `accountId` and `userId` fields for `com.databricks.sdk.service.iamv2.GetUserRequest`.
* [Breaking] Remove `principalId` field for `com.databricks.sdk.service.iamv2.GetWorkspaceAccessDetailLocalRequest`.
* [Breaking] Remove `accountId`, `workspaceId` and `principalId` fields for `com.databricks.sdk.service.iamv2.GetWorkspaceAccessDetailRequest`.
* [Breaking] Remove `principalId` field for `com.databricks.sdk.service.iamv2.GetWorkspaceAssignmentProxyRequest`.
* [Breaking] Remove `accountId`, `workspaceId` and `principalId` fields for `com.databricks.sdk.service.iamv2.GetWorkspaceAssignmentRequest`.
* [Breaking] Remove `principalId` field for `com.databricks.sdk.service.iamv2.GetWorkspaceIdentityDetailRequest`.
* [Breaking] Remove `groupId` field for `com.databricks.sdk.service.iamv2.ListDirectGroupMembersProxyRequest`.
* [Breaking] Remove `accountId` and `groupId` fields for `com.databricks.sdk.service.iamv2.ListDirectGroupMembersRequest`.
* [Breaking] Remove `accountId` field for `com.databricks.sdk.service.iamv2.ListGroupsRequest`.
* [Breaking] Remove `accountId` field for `com.databricks.sdk.service.iamv2.ListServicePrincipalsRequest`.
* [Breaking] Remove `principalId` field for `com.databricks.sdk.service.iamv2.ListTransitiveParentGroupsProxyRequest`.
* [Breaking] Remove `accountId` and `principalId` fields for `com.databricks.sdk.service.iamv2.ListTransitiveParentGroupsRequest`.
* [Breaking] Remove `accountId` field for `com.databricks.sdk.service.iamv2.ListUsersRequest`.
* [Breaking] Remove `accountId` and `workspaceId` fields for `com.databricks.sdk.service.iamv2.ListWorkspaceAssignmentsRequest`.
* [Breaking] Remove `groupId` field for `com.databricks.sdk.service.iamv2.UpdateGroupProxyRequest`.
* [Breaking] Remove `accountId` and `groupId` fields for `com.databricks.sdk.service.iamv2.UpdateGroupRequest`.
* [Breaking] Remove `servicePrincipalId` field for `com.databricks.sdk.service.iamv2.UpdateServicePrincipalProxyRequest`.
* [Breaking] Remove `accountId` and `servicePrincipalId` fields for `com.databricks.sdk.service.iamv2.UpdateServicePrincipalRequest`.
* [Breaking] Remove `userId` field for `com.databricks.sdk.service.iamv2.UpdateUserProxyRequest`.
* [Breaking] Remove `accountId` and `userId` fields for `com.databricks.sdk.service.iamv2.UpdateUserRequest`.
* [Breaking] Remove `principalId` field for `com.databricks.sdk.service.iamv2.UpdateWorkspaceAssignmentProxyRequest`.
* [Breaking] Remove `accountId`, `workspaceId` and `principalId` fields for `com.databricks.sdk.service.iamv2.UpdateWorkspaceAssignmentRequest`.
* [Breaking] Remove `principalId` field for `com.databricks.sdk.service.iamv2.UpdateWorkspaceIdentityDetailRequest`.

## Release v0.172.0 (2026-10-29)

### Bug Fixes
* Fix Databricks CLI authentication rejecting small wrappers around the CLI (e.g. launcher scripts or version manager shims) as the legacy Python CLI. Small files found in `PATH` are now only rejected if they are the entry point pip installs for the legacy Python CLI.

### API Changes
* Add `getBudgetSpendStatus()` and `listBudgetSpendStatuses()` methods for `accountClient.budgets()` service.
* Add `aiFunctionTask` field for `com.databricks.sdk.service.jobs.ResolvedValues`.
* Add `aiFunctionTaskOutput` field for `com.databricks.sdk.service.jobs.RunOutput`.
* Add `aiFunctionTask` field for `com.databricks.sdk.service.jobs.RunTask`.
* Add `aiFunctionTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Add `aiFunctionTask` field for `com.databricks.sdk.service.jobs.Task`.

## Release v0.171.0 (2026-10-26)

### API Changes
* Add `getMemoryStorePermission()`, `getSessionStorePermission()`, `grantMemoryStorePermission()`, `grantSessionStorePermission()`, `listMemoryStorePermissions()`, `listSessionStorePermissions()`, `revokeMemoryStorePermission()` and `revokeSessionStorePermission()` methods for `workspaceClient.agentKit()` service.
* Add `createMaterializationSet()`, `deleteMaterializationSet()`, `getMaterializationSet()` and `updateMaterializationSet()` methods for `workspaceClient.featureEngineering()` service.
* Add `notificationSettings` field for `com.databricks.sdk.service.dataquality.AnomalyDetectionConfig`.
* Add `destinationIds` and `destinationUserIds` fields for `com.databricks.sdk.service.dataquality.NotificationDestination`.
* Add `onUnhealthyTable` field for `com.databricks.sdk.service.dataquality.NotificationSettings`.
* Add `fileOutput` field for `com.databricks.sdk.service.jobs.SqlOutput`.
* Add `materializationSetId` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `deleteRows` field for `com.databricks.sdk.service.ml.PurgeFeatureEntitiesRequest`.
* Add `fullRefreshSelectionByPath` and `refreshSelectionByPath` fields for `com.databricks.sdk.service.pipelines.StartUpdate`.
* Add `fullRefreshSelectionByPath` and `refreshSelectionByPath` fields for `com.databricks.sdk.service.pipelines.UpdateInfo`.
* Add `metadata` field for `com.databricks.sdk.service.sandbox.Sandbox`.

## Release v0.170.0 (2026-10-22)

### API Changes
* Add `startEndpoint()` and `stopEndpoint()` methods for `workspaceClient.vectorSearchEndpoints()` service.
* Add `includeExternalSpend` field for `com.databricks.sdk.service.billing.BudgetConfiguration`.
* Add `includeExternalSpend` field for `com.databricks.sdk.service.billing.CreateBudgetConfigurationBudget`.
* Add `includeExternalSpend` field for `com.databricks.sdk.service.billing.UpdateBudgetConfigurationBudget`.
* Add `regex` field for `com.databricks.sdk.service.iamv2.IdentityVisibilityFilter`.
* Add `relativeError` field for `com.databricks.sdk.service.ml.ApproxCountDistinctFunction`.
* Add `relativeError` field for `com.databricks.sdk.service.ml.ApproxPercentileFunction`.
* Add `condition`, `minTimeBetweenTriggers` and `waitAfterLastChange` fields for `com.databricks.sdk.service.ml.TableTrigger`.
* Add `onedriveOptions` field for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Add `STOPPING`, `STOPPED` and `STARTING` enum values for `com.databricks.sdk.service.aisearch.EndpointStatusState`.
* Add `OPERATION_ACTION_TYPE_UNBIND` enum value for `com.databricks.sdk.service.bundledeployments.OperationActionType`.
* Add `ONEDRIVE` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Add `STOPPING`, `STOPPED` and `STARTING` enum values for `com.databricks.sdk.service.vectorsearch.EndpointStatusState`.

## Release v0.169.0 (2026-10-21)

### API Changes
* Add `sdpSource` field for `com.databricks.sdk.service.ml.DataSource`.
* Add `customerVersionLabel`, `maxDbu` and `reydenClusterSizeMultiplier` fields for `com.databricks.sdk.service.sql.CreateWarehouseRequest`.
* Add `customerVersionLabel`, `maxDbu` and `reydenClusterSizeMultiplier` fields for `com.databricks.sdk.service.sql.EditWarehouseRequest`.
* Add `customerVersionLabel`, `maxDbu` and `reydenClusterSizeMultiplier` fields for `com.databricks.sdk.service.sql.EndpointInfo`.
* Add `customerVersionLabel`, `maxDbu` and `reydenClusterSizeMultiplier` fields for `com.databricks.sdk.service.sql.GetWarehouseResponse`.
* [Breaking] Remove `replicationConfig` field for `com.databricks.sdk.service.sharing.CreateShare`.
* [Breaking] Remove `replicationConfig` field for `com.databricks.sdk.service.sharing.ShareInfo`.

## Release v0.168.0 (2026-10-19)

### API Changes
* Add `createDirectory()`, `deletePath()`, `getMetadata()`, `listDirectoryContents()` and `renamePath()` methods for `workspaceClient.sandbox()` service.
* Add `secrets` field for `com.databricks.sdk.service.catalog.ConnectionInfo`.
* Add `secrets` field for `com.databricks.sdk.service.catalog.CreateConnection`.
* Add `governedTags` field for `com.databricks.sdk.service.catalog.PolicyInfo`.
* Add `secrets` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
* Add `hasReplicationPointBlockingErrors` and `initialReplicationProgress` fields for `com.databricks.sdk.service.disasterrecovery.FailoverGroup`.
* Add `durationTarget` field for `com.databricks.sdk.service.jobs.BaseRun`.
* Add `durationTarget` field for `com.databricks.sdk.service.jobs.CreateJob`.
* Add `durationTarget` field for `com.databricks.sdk.service.jobs.JobSettings`.
* Add `durationTarget` field for `com.databricks.sdk.service.jobs.RepairRun`.
* Add `durationTarget` field for `com.databricks.sdk.service.jobs.Run`.
* Add `durationTarget` field for `com.databricks.sdk.service.jobs.RunNow`.
* Add `durationTarget` field for `com.databricks.sdk.service.jobs.SubmitRun`.

## Release v0.167.0 (2026-10-15)

### API Changes
* Add `createIssue()`, `getIssue()`, `searchIssues()` and `updateIssue()` methods for `workspaceClient.experiments()` service.
* Add `revealRolePassword()` method for `workspaceClient.postgres()` service.
* Add `attachment` field for `com.databricks.sdk.service.jobs.Subscription`.
* Add `replicationConfig` field for `com.databricks.sdk.service.sharing.CreateShare`.
* Add `replicationConfig` field for `com.databricks.sdk.service.sharing.ShareInfo`.
* Add `REALTIME` enum value for `com.databricks.sdk.service.sql.CreateWarehouseRequestWarehouseType`.
* Add `REALTIME` enum value for `com.databricks.sdk.service.sql.EditWarehouseRequestWarehouseType`.
* Add `REALTIME` enum value for `com.databricks.sdk.service.sql.EndpointInfoWarehouseType`.
* Add `REALTIME` enum value for `com.databricks.sdk.service.sql.GetWarehouseResponseWarehouseType`.
* Add `REALTIME` enum value for `com.databricks.sdk.service.sql.WarehouseTypePairWarehouseType`.
* [Breaking] Remove `effectiveServerlessComputeId` field for `com.databricks.sdk.service.jobs.RunTask`.

## Release v0.166.0 (2026-10-13)

### API Changes
* Add `view` field for `com.databricks.sdk.service.agentkit.GetManagedMemoryEntryRequest`.
* Add `view` field for `com.databricks.sdk.service.agentkit.ListManagedMemoryEntriesRequest`.
* Add `view` field for `com.databricks.sdk.service.agentkit.SearchManagedMemoryEntriesRequest`.
* Add `showDeleted` field for `com.databricks.sdk.service.bundledeployments.ListDeploymentsRequest`.
* Add `scopes` field for `com.databricks.sdk.service.oauth2.CreateServicePrincipalSecretRequest`.
* Add `scopes` field for `com.databricks.sdk.service.oauth2.CreateServicePrincipalSecretResponse`.
* Add `scopes` field for `com.databricks.sdk.service.oauth2.SecretInfo`.
* Add `databricksAppSlack` and `databricksAppTeams` fields for `com.databricks.sdk.service.settings.Config`.
* Add `DATABRICKS_APP_SLACK` and `DATABRICKS_APP_TEAMS` enum values for `com.databricks.sdk.service.settings.DestinationType`.
* [Breaking] Remove `readMask` field for `com.databricks.sdk.service.agentkit.GetManagedMemoryEntryRequest`.
* [Breaking] Remove `readMask` field for `com.databricks.sdk.service.agentkit.ListManagedMemoryEntriesRequest`.
* [Breaking] Remove `readMask` field for `com.databricks.sdk.service.agentkit.SearchManagedMemoryEntriesRequest`.

## Release v0.165.0 (2026-10-10)

### API Changes
* Add `MODEL_SERVICE` enum value for `com.databricks.sdk.service.apps.AppManifestAppResourceUcSecurableSpecUcSecurableType`.
* Add `MODEL_SERVICE` enum value for `com.databricks.sdk.service.apps.AppResourceUcSecurableUcSecurableType`.

## Release v0.164.0 (2026-10-09)

### API Changes
* Add `bedrockMantle` and `pricing` fields for `com.databricks.sdk.service.catalog.ModelProviderServiceConfig`.
* Add `EXTERNAL_MODEL_PROVIDER_TYPE_BEDROCK_MANTLE` enum value for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigExternalModelProviderType`.

## Release v0.163.0 (2026-10-08)

### API Changes
* Add `com.databricks.sdk.service.agentkit` package.
* Add `workspaceClient.agentKit()` service.
* Add `createIdentityVisibilityFilter()`, `deleteIdentityVisibilityFilter()`, `getIdentityVisibilityFilter()` and `listIdentityVisibilityFilters()` methods for `accountClient.accountIamV2()` service.
* Add `endpointRoute` field for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigModelTargetConfig`.
* Add `notifications` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `shufflePartitions` field for `com.databricks.sdk.service.ml.StreamingMode`.
* Add `parentPath` field for `com.databricks.sdk.service.pipelines.ClonePipelineRequest`.
* Add `parentPath` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Add `parentPath` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Add `parentPath` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
* Add `customTemplateFormat` field for `com.databricks.sdk.service.sql.AlertV2`.
* Add `statementTimeout` field for `com.databricks.sdk.service.sql.CreateWarehouseRequest`.
* Add `statementTimeout` field for `com.databricks.sdk.service.sql.EditWarehouseRequest`.
* Add `statementTimeout` field for `com.databricks.sdk.service.sql.EndpointInfo`.
* Add `statementTimeout` field for `com.databricks.sdk.service.sql.GetWarehouseResponse`.
* [Breaking] Remove `com.databricks.sdk.service.mason` package.
* [Breaking] Remove `workspaceClient.mason()` service.

## Release v0.162.0 (2026-10-07)

### Security Vulnerabilities
* Bump Jackson (`jackson.version`) from 2.18.9 to 2.18.11 to address CVE-2026-68497, CVE-2026-89407, CVE-2026-89425, CVE-2026-91776 and CVE-2026-91777.

### API Changes
* Add `healthCheck` field for `com.databricks.sdk.service.apps.AppDeployment`.

## Release v0.161.0 (2026-10-04)

### API Changes
* Add `dataframeSchema` field for `com.databricks.sdk.service.ml.RequestSource`.

## Release v0.160.0 (2026-10-03)

### API Changes
* Add `accountClient.privateNetworkGateways()` service.
* Add `projectEnvironment` field for `com.databricks.sdk.service.compute.Environment`.

## Release v0.159.0 (2026-10-02)

### API Changes
* Add `environment` field for `com.databricks.sdk.service.sandbox.SandboxSpec`.
* Add `TABLE_FOREIGN_DELTA_DELTASHARING` enum value for `com.databricks.sdk.service.catalog.SecurableKind`.
* [Breaking] Change `environmentVariablesKey` field for `com.databricks.sdk.service.jobs.JobEnvironmentVariables` to be required.
* Change `environmentVariablesKey` field for `com.databricks.sdk.service.jobs.JobEnvironmentVariables` to be required.

## Release v0.158.0 (2026-10-01)

### API Changes
* Add `aiDecide()` method for `workspaceClient.aiFunctions()` service.
* Add `listCommands()` method for `workspaceClient.sandbox()` service.
* Add `environmentVariables` field for `com.databricks.sdk.service.jobs.BaseRun`.
* Add `environmentVariables` field for `com.databricks.sdk.service.jobs.CreateJob`.
* Add `environmentVariables` field for `com.databricks.sdk.service.jobs.JobSettings`.
* Add `environmentVariables` field for `com.databricks.sdk.service.jobs.Run`.
* Add `environmentVariablesKey` field for `com.databricks.sdk.service.jobs.RunTask`.
* Add `environmentVariables` field for `com.databricks.sdk.service.jobs.SubmitRun`.
* Add `environmentVariablesKey` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Add `environmentVariablesKey` field for `com.databricks.sdk.service.jobs.Task`.
* Add `jobId` and `pipelineId` fields for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Change `commandPath` field for `com.databricks.sdk.service.jobs.DeploymentSpec` to no longer be required.
* [Breaking] Change `commandPath` field for `com.databricks.sdk.service.jobs.DeploymentSpec` to no longer be required.
* Change `apiSecretRef` field for `com.databricks.sdk.service.ml.SchemaRegistryConfig` to no longer be required.
* [Breaking] Change `apiSecretRef` field for `com.databricks.sdk.service.ml.SchemaRegistryConfig` to no longer be required.

## Release v0.157.0 (2026-09-25)

### API Changes
* Add `com.databricks.sdk.service.mason` package.
* Add `workspaceClient.mason()` service.
* Add `createSkill()`, `deleteSkill()`, `finalizeSkill()`, `getSkill()`, `listSkills()` and `updateSkill()` methods for `workspaceClient.aiGateway()` service.
* Add `telemetryExportDestinations` field for `com.databricks.sdk.service.apps.AppUpdate`.
* Add `options` field for `com.databricks.sdk.service.catalog.McpServiceConfigSourceConnection`.
* Add `headerAuth` field for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigCustomProviderDirectConfig`.
* Add `serviceCredential` field for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigGeminiEnterpriseProviderDirectConfig`.
* Add `secretReference` field for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigProviderSecret`.
* Add `onMaintenanceComplete` and `onMaintenanceStart` fields for `com.databricks.sdk.service.jobs.JobEmailNotifications`.
* Add `onMaintenanceComplete` and `onMaintenanceStart` fields for `com.databricks.sdk.service.jobs.TaskEmailNotifications`.
* Add `onMaintenanceComplete` and `onMaintenanceStart` fields for `com.databricks.sdk.service.jobs.WebhookNotifications`.
* Add `budgetPolicyId` and `tags` fields for `com.databricks.sdk.service.ml.BackfillFeaturesRequest`.
* Add `timezoneId` field for `com.databricks.sdk.service.ml.CronSchedule`.
* Add `budgetPolicyId` and `tags` fields for `com.databricks.sdk.service.ml.PurgeFeatureEntitiesRequest`.
* Add `TIKTOK_ADS` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* Add `AGENT_SERVICE` and `SKILL` enum values for `com.databricks.sdk.service.catalog.SecurableType`.
* Add `TIKTOK_ADS` and `SMARTSHEET` enum values for `com.databricks.sdk.service.pipelines.IngestionSourceType`.

## Release v0.156.0 (2026-09-17)

### API Changes
* Add `createMcpServiceUserMappedCredential()`, `deleteMcpServiceUserMappedCredential()` and `getMcpServiceUserMappedCredential()` methods for `workspaceClient.aiGateway()` service.
* Add `groupName` field for `com.databricks.sdk.service.pipelines.RunAs`.
* Add `avroOptions` and `protobufOptions` fields for `com.databricks.sdk.service.pipelines.Transformer`.
* Add `AVRO` and `PROTOBUF` enum values for `com.databricks.sdk.service.pipelines.TransformerFormat`.


## Release v0.155.0 (2026-09-14)

### API Changes
* Add `unityCatalogImagePath` field for `com.databricks.sdk.service.jobs.AiRuntimeTask`.
* Add `featureViewSource` field for `com.databricks.sdk.service.ml.DataSource`.
* Add `budgetPolicyId` and `tags` fields for `com.databricks.sdk.service.ml.PublishSpec`.
* Add `development` field for `com.databricks.sdk.service.pipelines.StartUpdate`.
* Add `priorityClass` field for `com.databricks.sdk.service.jobs.AiRuntimeTask`.
* Add `ucServiceCredentialName` field for `com.databricks.sdk.service.serving.AmazonBedrockConfig`.
* Add `excludedScopes` field for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicyWorkspaceApiDestination`.
* Add `effectiveWorkspaceLabel` and `workspaceLabel` fields for `com.databricks.sdk.service.settingsv2.Setting`.
* Add `GPU_8X_B300` enum value for `com.databricks.sdk.service.jobs.ComputeSpecAcceleratorType`.


## Release v0.154.0 (2026-09-09)

### API Changes
* Add `purgeFeatureEntities()` method for `workspaceClient.featureEngineering()` service.
* Add `deny` field for `com.databricks.sdk.service.catalog.PolicyInfo`.
* Add `budgetPolicyId` and `tags` fields for `com.databricks.sdk.service.ml.IngestionConfig`.
* Add `budgetPolicyId` and `tags` fields for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `POLICY_TYPE_DENY` enum value for `com.databricks.sdk.service.catalog.PolicyType`.


## Release v0.153.0 (2026-09-07)

### API Changes
* Add `executeCommandSync()` method for `workspaceClient.sandbox()` service.
* Add `mode` field for `com.databricks.sdk.service.ml.CronSchedule`.
* Add `DEPLOYMENT_RESOURCE_TYPE_SECRET` and `DEPLOYMENT_RESOURCE_TYPE_CLUSTER_POLICY` enum values for `com.databricks.sdk.service.bundledeployments.DeploymentResourceType`.
* Add `AWS_SECRETS_MANAGER` and `AZURE_KEY_VAULT` enum values for `com.databricks.sdk.service.catalog.ConnectionType`.
* [Breaking] Remove `firstTokenTimeout` field for `com.databricks.sdk.service.catalog.ModelServiceConfigRoutingConfig`.
* [Breaking] Remove `requestTagKey` and `requestTagValue` fields for `com.databricks.sdk.service.catalog.RateLimit`.
* [Breaking] Remove `RATE_LIMIT_KEY_REQUEST_TAG` enum value for `com.databricks.sdk.service.catalog.RateLimitRateLimitKey`.
* Add `com.databricks.sdk.service.domains` package.
* Add `workspaceClient.domains()` service.
* Add `entityColumns` and `timeseriesColumn` fields for `com.databricks.sdk.service.ml.DeltaTableSource`.
* Add `filterCondition`, `inputs` and `timeWindow` fields for `com.databricks.sdk.service.ml.Feature`.
* Add `extraParameters` and `functionType` fields for `com.databricks.sdk.service.ml.Function`.
* Add `entityColumnIdentifiers` and `timeseriesColumnIdentifier` fields for `com.databricks.sdk.service.ml.KafkaSource`.
* Add `cronSchedule` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `fullFeatureName` field for `com.databricks.sdk.service.ml.PublishSpec`.
* Add `continuous` field for `com.databricks.sdk.service.ml.TimeWindow`.


## Release v0.152.0 (2026-09-03)

### API Changes
* Add `excludedColumns` and `recordTypeFilter` fields for `com.databricks.sdk.service.ml.Stream`.
* Add `EXTERNAL_USE_LOCATION` enum value for `com.databricks.sdk.service.catalog.Privilege`.
* [Breaking] Remove `planType` field for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigAnthropicProviderRelayedConfig`.
* Add `com.databricks.sdk.service.aifunctions` package.
* Add `workspaceClient.aiFunctions()` service.
* Add `backfillFeatures()`, `cancelOperation()` and `getOperation()` methods for `workspaceClient.featureEngineering()` service.
* Add `provisionedCapacityId` field for `com.databricks.sdk.service.jobs.ComputeSpec`.
* Add `GPU_8X_B300` enum value for `com.databricks.sdk.service.compute.HardwareAcceleratorType`.
* [Breaking] Remove `disabled` field for `com.databricks.sdk.service.catalog.InferenceTableConfig`.
* [Breaking] Remove `owner` field for `com.databricks.sdk.service.catalog.McpService`.
* [Breaking] Remove `owner` field for `com.databricks.sdk.service.catalog.ModelProviderService`.
* [Breaking] Remove `owner` field for `com.databricks.sdk.service.catalog.ModelService`.
* Add `com.databricks.sdk.service.sandbox` package.
* Add `workspaceClient.sandbox()` service.
* Add `latestBackfillOperation` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* [Breaking] Remove `trafficSplitting` field for `com.databricks.sdk.service.catalog.ModelServiceConfigRoutingConfig`.


## Release v0.151.0 (2026-08-31)

### New Features and Improvements

* Added group assumption through `group_id` / `DATABRICKS_GROUP_ID` for external-browser
  OAuth, OAuth M2M, and Databricks workload identity federation authentication.

### API Changes
* Add `updateDeployment()` method for `workspaceClient.bundleDeployments()` service.
* Add `genieCancelResponse()` method for `workspaceClient.genie()` service.
* Add `getExternalGroup()`, `getExternalServicePrincipal()` and `getExternalUser()` methods for `accountClient.accountIamV2()` service.
* Add `getExternalGroupProxy()`, `getExternalServicePrincipalProxy()` and `getExternalUserProxy()` methods for `workspaceClient.workspaceIamV2()` service.
* Add `createSnapshot()`, `deleteSnapshot()`, `getSnapshot()`, `getSnapshotSchedule()`, `listSnapshots()` and `updateSnapshotSchedule()` methods for `workspaceClient.postgres()` service.
* Add `assumeGroupId` field for `com.databricks.sdk.service.apps.Space`.
* Add `operations` field for `com.databricks.sdk.service.bundledeployments.Version`.
* Add `functionArgExpression` field for `com.databricks.sdk.service.catalog.FunctionArgument`.
* Add `awsContextId` field for `com.databricks.sdk.service.compute.NodeTypeFlexibility`.
* Add `parameters` field for `com.databricks.sdk.service.jobs.AlertTask`.
* Add `maintenanceWindow` field for `com.databricks.sdk.service.jobs.Continuous`.
* Add `maintenanceWindow` field for `com.databricks.sdk.service.jobs.ContinuousTriggerConfiguration`.
* Add `lateness` field for `com.databricks.sdk.service.ml.DataSource`.
* Add `delay` and `offset` fields for `com.databricks.sdk.service.ml.SlidingWindow`.
* Add `startTime` field for `com.databricks.sdk.service.ml.TimeWindow`.
* Add `delay` and `offset` fields for `com.databricks.sdk.service.ml.TumblingWindow`.
* Add `rabbitmqOptions` field for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Add `sourceSnapshot` field for `com.databricks.sdk.service.postgres.BranchSpec`.
* Add `sourceSnapshot` field for `com.databricks.sdk.service.postgres.BranchStatus`.
* Add `DEPLOYMENT_RESOURCE_TYPE_VECTOR_SEARCH_ENDPOINT`, `DEPLOYMENT_RESOURCE_TYPE_VECTOR_SEARCH_INDEX`, `DEPLOYMENT_RESOURCE_TYPE_JOB_RUN`, `DEPLOYMENT_RESOURCE_TYPE_POSTGRES_CATALOG`, `DEPLOYMENT_RESOURCE_TYPE_POSTGRES_SYNCED_TABLE`, `DEPLOYMENT_RESOURCE_TYPE_GENIE_SPACE`, `DEPLOYMENT_RESOURCE_TYPE_INSTANCE_POOL`, `DEPLOYMENT_RESOURCE_TYPE_POSTGRES_DATABASE` and `DEPLOYMENT_RESOURCE_TYPE_POSTGRES_ROLE` enum values for `com.databricks.sdk.service.bundledeployments.DeploymentResourceType`.
* Add `OPERATION_STATUS_PENDING` enum value for `com.databricks.sdk.service.bundledeployments.OperationStatus`.
* Add `GPU_1X_H100` enum value for `com.databricks.sdk.service.compute.HardwareAcceleratorType`.
* Add `RABBITMQ` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Change `sourceSchema` field for `com.databricks.sdk.service.pipelines.SchemaSpec` to no longer be required.
* [Breaking] Change `sourceSchema` field for `com.databricks.sdk.service.pipelines.SchemaSpec` to no longer be required.
* Change `sourceTable` field for `com.databricks.sdk.service.pipelines.TableSpec` to no longer be required.
* [Breaking] Change `sourceTable` field for `com.databricks.sdk.service.pipelines.TableSpec` to no longer be required.
* [Breaking] Remove `entityColumns` and `timeseriesColumn` fields for `com.databricks.sdk.service.ml.DeltaTableSource`.
* [Breaking] Remove `filterCondition`, `inputs` and `timeWindow` fields for `com.databricks.sdk.service.ml.Feature`.
* [Breaking] Remove `extraParameters` and `functionType` fields for `com.databricks.sdk.service.ml.Function`.
* [Breaking] Remove `entityColumnIdentifiers` and `timeseriesColumnIdentifier` fields for `com.databricks.sdk.service.ml.KafkaSource`.
* [Breaking] Remove `cronSchedule` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* [Breaking] Remove `continuous` field for `com.databricks.sdk.service.ml.TimeWindow`.
* Add `MODEL`, `MODEL_SERVICE`, `MCP_SERVICE` and `MODEL_PROVIDER_SERVICE` enum values for `com.databricks.sdk.service.catalog.SecurableType`.


## Release v0.150.0 (2026-08-24)

### Internal Changes

- Make unit-test fixtures portable to non-Maven build layouts. `TestOSUtils.resource` now stages a
  resource to a writable temp directory when it cannot be chmod-ed in place (e.g. when served
  read-only from a jar), while keeping the existing in-place behavior for Maven's exploded
  `target/test-classes`. This lets the unit tests run unchanged under other build systems.


## Release v0.149.0 (2026-08-19)

### Bug Fixes

- Accept both JSON numbers and decimal strings when deserializing int64 (`Long`) response fields.

### API Changes
* Add `enabledTelemetryFeatures` field for `com.databricks.sdk.service.serving.TelemetryConfig`.


## Release v0.148.0 (2026-08-18)

### API Changes
* Add `defaultGitSource`, `gitSource` and `sourceCodePath` fields for `com.databricks.sdk.service.apps.App`.
* Add `autoDeploy` and `callerCredentialId` fields for `com.databricks.sdk.service.apps.GitRepository`.
* Add `customUdf` field for `com.databricks.sdk.service.ml.Function`.
* Add `effectiveServerlessComputeId` field for `com.databricks.sdk.service.pipelines.GetPipelineResponse`.


## Release v0.147.0 (2026-08-17)

### API Changes
* Add `agentType` field for `com.databricks.sdk.service.dashboards.GenieConversationSummary`.
* Add `groupId` field for `com.databricks.sdk.service.iamv2.DirectGroupMember`.
* Add `effectiveServerlessComputeId` field for `com.databricks.sdk.service.jobs.RunTask`.
* Add `pipelineChannel` field for `com.databricks.sdk.service.postgres.NewPipelineSpec`.
* Add `TEXT_ATTACHMENT_PURPOSE_ANSWER` enum value for `com.databricks.sdk.service.dashboards.TextAttachmentPurpose`.
* [Breaking] Add pagination for `accountClient.accountIamV2().listDirectGroupMembers()` method.
* [Breaking] Add pagination for `accountClient.accountIamV2().listWorkspaceAssignmentDetails()` method.
* [Breaking] Add pagination for `workspaceClient.workspaceIamV2().listDirectGroupMembersProxy()` method.
* [Breaking] Add pagination for `workspaceClient.workspaceIamV2().listWorkspaceAssignmentDetailsProxy()` method.
* Add `PG_SPECIFIC_TYPE_HALFVEC` and `PG_SPECIFIC_TYPE_VARCHAR` enum values for `com.databricks.sdk.service.database.SyncedTableSpecPgSpecificType`.
* Add `PG_SPECIFIC_TYPE_HALFVEC` and `PG_SPECIFIC_TYPE_VARCHAR` enum values for `com.databricks.sdk.service.postgres.SyncedTableSyncedTableSpecPgSpecificType`.
* [Breaking] Add pagination for `accountClient.accountIamV2().listWorkspaceAssignments()` method.
* [Breaking] Add pagination for `workspaceClient.workspaceIamV2().listWorkspaceAssignmentsProxy()` method.
* Add `linkedinAdsOptions` and `marketoOptions` fields for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* [Breaking] Change `actionType` and `status` fields for `com.databricks.sdk.service.bundledeployments.Operation` to no longer be required.
* Change `actionType` and `status` fields for `com.databricks.sdk.service.bundledeployments.Operation` to no longer be required.
* [Breaking] Remove `createOperation()` method for `workspaceClient.bundleDeployments()` service.


## Release v0.146.0 (2026-08-13)

### API Changes
* Add `createDirectGroupMember()`, `createGroup()`, `createServicePrincipal()`, `createUser()`, `createWorkspaceAssignment()`, `deleteDirectGroupMember()`, `deleteGroup()`, `deleteServicePrincipal()`, `deleteUser()`, `deleteWorkspaceAssignment()`, `getDirectGroupMember()`, `getGroup()`, `getServicePrincipal()`, `getUser()`, `getWorkspaceAssignment()`, `listDirectGroupMembers()`, `listGroups()`, `listServicePrincipals()`, `listTransitiveParentGroups()`, `listUsers()`, `listWorkspaceAssignments()`, `updateGroup()`, `updateServicePrincipal()`, `updateUser()` and `updateWorkspaceAssignment()` methods for `accountClient.accountIamV2()` service.
* Add `createDirectGroupMemberProxy()`, `createGroupProxy()`, `createServicePrincipalProxy()`, `createUserProxy()`, `createWorkspaceAssignmentProxy()`, `deleteDirectGroupMemberProxy()`, `deleteGroupProxy()`, `deleteServicePrincipalProxy()`, `deleteUserProxy()`, `deleteWorkspaceAssignmentProxy()`, `getDirectGroupMemberProxy()`, `getGroupProxy()`, `getServicePrincipalProxy()`, `getUserProxy()`, `getWorkspaceAssignmentProxy()`, `getWorkspaceIdentityDetail()`, `listDirectGroupMembersProxy()`, `listGroupsProxy()`, `listServicePrincipalsProxy()`, `listTransitiveParentGroupsProxy()`, `listUsersProxy()`, `listWorkspaceAssignmentsProxy()`, `updateGroupProxy()`, `updateServicePrincipalProxy()`, `updateUserProxy()`, `updateWorkspaceAssignmentProxy()` and `updateWorkspaceIdentityDetail()` methods for `workspaceClient.workspaceIamV2()` service.
* Add `createTime` and `updateTime` fields for `com.databricks.sdk.service.dashboards.GenieSpace`.
* Change `newCluster` field for `com.databricks.sdk.service.jobs.JobCluster` to no longer be required.
* [Breaking] Change `newCluster` field for `com.databricks.sdk.service.jobs.JobCluster` to no longer be required.


## Release v0.145.0 (2026-08-12)

### API Changes
* Add `mlflowArtifactLocation` field for `com.databricks.sdk.service.jobs.AiRuntimeTask`.
* Add `triggerDetails` field for `com.databricks.sdk.service.jobs.BaseJob`.
* Add `triggers` field for `com.databricks.sdk.service.jobs.CreateJob`.
* Add `triggerDetails` field for `com.databricks.sdk.service.jobs.Job`.
* Add `triggers` field for `com.databricks.sdk.service.jobs.JobSettings`.
* Add `apiSourceConnectorOptions` field for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Add `apiSourceConnectorConfig` field for `com.databricks.sdk.service.pipelines.SourceConfig`.
* Add `allVpcScServices` and `googleApiEndpoints` fields for `com.databricks.sdk.service.settings.GcpEndpoint`.


## Release v0.144.0 (2026-08-11)

### API Changes
* Add `forwardUserAccessToken` field for `com.databricks.sdk.service.apps.App`.
* Add `forwardUserAccessToken` field for `com.databricks.sdk.service.apps.AppUpdate`.
* Add `includeValue` field for `com.databricks.sdk.service.catalog.GetSecretRequest`.
* Add `dockerImageUrl` field for `com.databricks.sdk.service.jobs.AiRuntimeTask`.
* Add `GPU_XLARGE_8` enum value for `com.databricks.sdk.service.serving.ServedModelInputWorkloadType`.
* Add `GPU_XLARGE_8` enum value for `com.databricks.sdk.service.serving.ServingModelWorkloadType`.
* Add `LEGACY_MODE` enum value for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicyCrossWorkspaceAccessRestrictionMode`.
* Change `accountSpStatus` and `displayName` fields for `com.databricks.sdk.service.iamv2.ServicePrincipal` to be required.
* Change `accountUserStatus`, `fullName` and `username` fields for `com.databricks.sdk.service.iamv2.User` to be required.


## Release v0.143.0 (2026-08-06)

### API Changes
* Add `inputColumn` and `outputColumn` fields for `com.databricks.sdk.service.pipelines.Transformer`.
* Add `NETSUITE` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* [Breaking] Remove `includeBrowse` field for `com.databricks.sdk.service.catalog.GetMcpServiceRequest`.
* [Breaking] Remove `includeBrowse` field for `com.databricks.sdk.service.catalog.GetModelProviderServiceRequest`.
* [Breaking] Remove `includeBrowse` field for `com.databricks.sdk.service.catalog.GetModelServiceRequest`.
* [Breaking] Remove `includeBrowse` field for `com.databricks.sdk.service.catalog.ListMcpServicesRequest`.
* [Breaking] Remove `includeBrowse` field for `com.databricks.sdk.service.catalog.ListModelProviderServicesRequest`.
* [Breaking] Remove `includeBrowse` field for `com.databricks.sdk.service.catalog.ListModelServicesRequest`.
* [Breaking] Remove `browseOnly` field for `com.databricks.sdk.service.catalog.McpService`.
* [Breaking] Remove `browseOnly` field for `com.databricks.sdk.service.catalog.ModelProviderService`.
* [Breaking] Remove `browseOnly` field for `com.databricks.sdk.service.catalog.ModelService`.


## Release v0.142.0 (2026-08-05)

### Bug Fixes

* Fixed requests with a streaming body (e.g. `files().upload()`) silently uploading an empty body when retried. A single-use `InputStream` body is consumed by the first attempt, so retrying a retriable error (e.g. HTTP 503) re-sent an empty stream, which could write a 0-byte file or surface as a confusing error. The SDK no longer retries a streaming request once its body has been sent, and instead surfaces the original error so the caller can retry with a fresh stream.

### API Changes
* Add `principalOverrides` and `scopeType` fields for `com.databricks.sdk.service.billing.AlertConfiguration`.
* Add `resourceType` field for `com.databricks.sdk.service.billing.BudgetConfiguration`.
* Add `resourceType` field for `com.databricks.sdk.service.billing.CreateBudgetConfigurationBudget`.
* Add `principalOverrides` and `scopeType` fields for `com.databricks.sdk.service.billing.CreateBudgetConfigurationBudgetAlertConfigurations`.
* Add `resourceType` field for `com.databricks.sdk.service.billing.UpdateBudgetConfigurationBudget`.
* Add `grant` field for `com.databricks.sdk.service.catalog.PolicyInfo`.
* Add `BLOCK_USAGE` enum value for `com.databricks.sdk.service.billing.ActionConfigurationType`.
* Add `POLICY_TYPE_GRANT` enum value for `com.databricks.sdk.service.catalog.PolicyType`.


## Release v0.141.0 (2026-08-04)

### Internal Changes

* Bump Jackson and Apache Commons Configuration dependencies to address security vulnerabilities.


## Release v0.140.0 (2026-08-04)

### API Changes
* Add `kinesisStreamConfig` field for `com.databricks.sdk.service.ml.StreamSourceConfig`.
* Add `mode` field for `com.databricks.sdk.service.pipelines.UpdateInfo`.
* [Breaking] Change `state` field for `com.databricks.sdk.service.bundledeployments.Operation` to type `String` class.
* [Breaking] Change `state` field for `com.databricks.sdk.service.bundledeployments.Resource` to type `String` class.
* [Breaking] Remove `awsAccessKeyId` and `awsSecretAccessKey` fields for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigAmazonBedrockProviderDirectConfig`.
* [Breaking] Remove `clientId`, `clientSecret` and `tenantId` fields for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigAzureOpenAiProviderDirectConfig`.
* [Breaking] Remove `clientId`, `clientSecret` and `tenantId` fields for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigMicrosoftFoundryProviderDirectConfig`.


## Release v0.139.0 (2026-08-03)

### API Changes
* Add `pauseStatus` field for `com.databricks.sdk.service.jobs.TriggerStateProto`.
* Add `directoryInfo` field for `com.databricks.sdk.service.workspace.ObjectInfo`.
* Add `groupId` field for `com.databricks.sdk.service.iamv2.Group`.
* Add `servicePrincipalId` field for `com.databricks.sdk.service.iamv2.ServicePrincipal`.
* Add `userId` field for `com.databricks.sdk.service.iamv2.User`.
* [Breaking] Remove `internalId` field for `com.databricks.sdk.service.iamv2.Group`.
* [Breaking] Remove `internalId` field for `com.databricks.sdk.service.iamv2.ServicePrincipal`.
* [Breaking] Remove `internalId` field for `com.databricks.sdk.service.iamv2.User`.


## Release v0.138.0 (2026-07-30)

### API Changes
* Add `awsAccessKey` field for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigAmazonBedrockProviderDirectConfig`.
* Add `entraServicePrincipal` field for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigAzureOpenAiProviderDirectConfig`.
* Add `entraServicePrincipal` field for `com.databricks.sdk.service.catalog.ModelProviderServiceConfigMicrosoftFoundryProviderDirectConfig`.


## Release v0.137.0 (2026-07-29)

### API Changes
* Add `workspaceClient.aiGateway()` service.
* Add `updateOperation()` method for `workspaceClient.bundleDeployments()` service.
* Add `lastSuccessfulVersionId` and `updatedBy` fields for `com.databricks.sdk.service.bundledeployments.Deployment`.
* Add `dashboardMetadata`, `sequenceId` and `updateTime` fields for `com.databricks.sdk.service.bundledeployments.Operation`.
* Add `dashboardMetadata` field for `com.databricks.sdk.service.bundledeployments.Resource`.
* Add `previousVersionId` field for `com.databricks.sdk.service.bundledeployments.Version`.


## Release v0.136.0 (2026-07-28)

### API Changes
* Add `patchTelemetryConfig()` method for `workspaceClient.servingEndpoints()` service.
* Add `fanoutOptions` field for `com.databricks.sdk.service.pipelines.SchemaSpec`.
* Add `parameters` field for `com.databricks.sdk.service.sql.AlertV2`.


## Release v0.135.0 (2026-07-27)

### API Changes
* Add `SPECIAL_DESTINATION_SCHEMA_OWNER`, `SPECIAL_DESTINATION_TABLE_OWNER`, `SPECIAL_DESTINATION_VOLUME_OWNER`, `SPECIAL_DESTINATION_FUNCTION_OWNER` and `SPECIAL_DESTINATION_REGISTERED_MODEL_OWNER` enum values for `com.databricks.sdk.service.catalog.SpecialDestination`.
* [Breaking] Change `createDeployment()` method for `workspaceClient.bundleDeployments()` service with new required argument order.
* [Breaking] Remove `deploymentId` field for `com.databricks.sdk.service.bundledeployments.CreateDeploymentRequest`.


## Release v0.134.0 (2026-07-23)

### API Changes
* Add `dependencyMode` field for `com.databricks.sdk.service.compute.ClusterAttributes`.
* Add `dependencyMode` field for `com.databricks.sdk.service.compute.ClusterDetails`.
* Add `dependencyMode` field for `com.databricks.sdk.service.compute.ClusterSpec`.
* Add `dependencyMode` field for `com.databricks.sdk.service.compute.CreateCluster`.
* Add `dependencyMode` field for `com.databricks.sdk.service.compute.EditCluster`.
* Add `dependencyMode` field for `com.databricks.sdk.service.compute.EnforcePolicyComplianceForClusterResponseClusterSettings`.
* Add `dependencyMode` field for `com.databricks.sdk.service.compute.UpdateClusterResource`.
* Add `codeSourcePath` field for `com.databricks.sdk.service.jobs.AiRuntimeTask`.
* Add `schemaRegistryConfig` field for `com.databricks.sdk.service.ml.StreamSchemaConfig`.
* Add `extraColumns` field for `com.databricks.sdk.service.postgres.SyncedTableSyncedTableSpec`.
* [Breaking] Remove `lifetime` field for `com.databricks.sdk.service.ml.TimeWindow`.


## Release v0.133.0 (2026-07-22)

### API Changes
* Add `effectiveEntitlements` field for `com.databricks.sdk.service.iamv2.WorkspaceAssignmentDetail`.
* Add `serverlessComputeId` field for `com.databricks.sdk.service.jobs.JobCluster`.
* Add `tableNames` and `telemetryProfileId` fields for `com.databricks.sdk.service.serving.TelemetryConfig`.


## Release v0.132.0 (2026-07-21)

### API Changes
* Add `redditAdsOptions` field for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Change `windowDuration` field for `com.databricks.sdk.service.ml.RollingWindow` to no longer be required.
* [Breaking] Change `windowDuration` field for `com.databricks.sdk.service.ml.RollingWindow` to no longer be required.
* Change `windowDuration` field for `com.databricks.sdk.service.ml.SawtoothWindow` to no longer be required.
* [Breaking] Change `windowDuration` field for `com.databricks.sdk.service.ml.SawtoothWindow` to no longer be required.
* Change `windowDuration` field for `com.databricks.sdk.service.ml.SlidingWindow` to no longer be required.
* [Breaking] Change `windowDuration` field for `com.databricks.sdk.service.ml.SlidingWindow` to no longer be required.


## Release v0.131.0 (2026-07-20)

### API Changes
* Add `dataframeSchema` and `transformationSql` fields for `com.databricks.sdk.service.ml.StreamSource`.
* Add `effectiveTablePrefix` field for `com.databricks.sdk.service.ml.UcTraceLocation`.
* Add `performanceTarget` field for `com.databricks.sdk.service.jobs.SubmitRun`.
* Add `awsVpcEndpointInfo` and `gcpPscEndpointInfo` fields for `com.databricks.sdk.service.networking.Endpoint`.
* Add `gitCliEnabled` field for `com.databricks.sdk.service.workspace.GetRepoResponse`.
* Add `KSA_ECC_CCC_DCC` enum value for `com.databricks.sdk.service.settings.ComplianceStandard`.
* [Breaking] Change `createWorkspaceAssignmentDetail()`, `deleteWorkspaceAssignmentDetail()`, `getWorkspaceAccessDetail()`, `getWorkspaceAssignmentDetail()`, `listWorkspaceAssignmentDetails()`, `resolveGroup()`, `resolveServicePrincipal()`, `resolveUser()` and `updateWorkspaceAssignmentDetail()` methods for `accountClient.accountIamV2()` service. Method path has changed.
* [Breaking] Change `createWorkspaceAssignmentDetailProxy()`, `deleteWorkspaceAssignmentDetailProxy()`, `getWorkspaceAccessDetailLocal()`, `getWorkspaceAssignmentDetailProxy()`, `listWorkspaceAssignmentDetailsProxy()`, `resolveGroupProxy()`, `resolveServicePrincipalProxy()`, `resolveUserProxy()` and `updateWorkspaceAssignmentDetailProxy()` methods for `workspaceClient.workspaceIamV2()` service. Method path has changed.
* [Breaking] Remove `longRolling` field for `com.databricks.sdk.service.ml.TimeWindow`.
* Add `sawtooth` field for `com.databricks.sdk.service.ml.TimeWindow`.


## Release v0.130.0 (2026-07-16)

### API Changes
* Add `listCleanRoomTaskRunsHandler()` method for `workspaceClient.cleanRoomTaskRuns()` service.
* Add `initialParentPath` field for `com.databricks.sdk.service.bundledeployments.Deployment`.
* Add `jarAnalysis` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAsset`.
* Add `jarAnalysisReview` field for `com.databricks.sdk.service.cleanrooms.CreateCleanRoomAssetReviewRequest`.
* Add `jarAnalysisReviewState` and `jarAnalysisReviews` fields for `com.databricks.sdk.service.cleanrooms.CreateCleanRoomAssetReviewResponse`.
* Add `capacityReservationGroup` field for `com.databricks.sdk.service.compute.InstancePoolAzureAttributes`.
* Add `effectiveWorkspaceId` field for `com.databricks.sdk.service.disasterrecovery.StableUrl`.
* Add `lifetime` field for `com.databricks.sdk.service.ml.TimeWindow`.
* Add `sourceMetadataColumn` field for `com.databricks.sdk.service.pipelines.TableSpecificConfig`.
* Add `JDBC` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* Add `JAR_ANALYSIS` enum value for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetAssetType`.
* [Breaking] Remove `codeSourcePath` field for `com.databricks.sdk.service.jobs.AiRuntimeTask`.


## Release v0.129.0 (2026-07-14)

### API Changes
* Add `enableSharedOutput` field for `com.databricks.sdk.service.cleanrooms.CleanRoom`.
* Add `description` and `environmentVersion` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetNotebook`.
* Add `sharedOutputSchemaExpirationTime` and `sharedOutputSchemaName` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomNotebookTaskRun`.
* Add `enableSharedOutput` and `packageProviderCollaboratorAlias` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomRemoteDetail`.
* Add `customReportOptions` field for `com.databricks.sdk.service.pipelines.GoogleAdsOptions`.
* Add `customReportOptions` field for `com.databricks.sdk.service.pipelines.MetaMarketingOptions`.
* Add `customReportOptions` field for `com.databricks.sdk.service.pipelines.TikTokAdsOptions`.


## Release v0.128.0 (2026-07-13)

### API Changes
* Add `createCdfConfig()`, `deleteCdfConfig()`, `getCdfConfig()`, `getCdfStatus()`, `listCdfConfigs()` and `listCdfStatuses()` methods for `workspaceClient.postgres()` service.
* Add `parent` field for `com.databricks.sdk.service.catalog.CreateConnection`.
* Add `parent` field for `com.databricks.sdk.service.catalog.ListConnectionsRequest`.
* Add `MINUTES` enum value for `com.databricks.sdk.service.jobs.PeriodicTriggerConfigurationTimeUnit`.
* [Breaking] Change `internalId` field for `com.databricks.sdk.service.iamv2.Group` to type `String` class.
* [Breaking] Change `internalId` field for `com.databricks.sdk.service.iamv2.ServicePrincipal` to type `String` class.
* [Breaking] Change `internalId` field for `com.databricks.sdk.service.iamv2.User` to type `String` class.


## Release v0.127.0 (2026-07-09)

### API Changes
* Add `stableWorkspaceId` field for `com.databricks.sdk.service.disasterrecovery.StableUrl`.
* Add `deploymentId` and `versionId` fields for `com.databricks.sdk.service.jobs.BaseRun`.
* Add `deploymentId` and `versionId` fields for `com.databricks.sdk.service.jobs.Run`.
* Add `traceLocation` field for `com.databricks.sdk.service.ml.CreateExperiment`.
* Add `traceLocation` field for `com.databricks.sdk.service.ml.Experiment`.


## Release v0.126.0 (2026-07-08)

### API Changes
* Add `updateTime` field for `com.databricks.sdk.service.bundledeployments.Resource`.
* [Breaking] Change `role` field for `com.databricks.sdk.service.postgres.DatabaseDatabaseSpec` to be required.
* Change `role` field for `com.databricks.sdk.service.postgres.DatabaseDatabaseSpec` to be required.


## Release v0.125.0 (2026-07-07)

### API Changes
* Add `parentPath` field for `com.databricks.sdk.service.jobs.CreateJob`.
* Add `parentPath` field for `com.databricks.sdk.service.jobs.JobSettings`.
* Add `gitCredentialId` field for `com.databricks.sdk.service.workspace.CreateRepoRequest`.
* Add `gitCredentialId` field for `com.databricks.sdk.service.workspace.UpdateRepoRequest`.
* Add `CPU_LARGE` and `CPU_MEDIUM` enum values for `com.databricks.sdk.service.serving.ServedModelInputWorkloadType`.
* Add `CPU_LARGE` and `CPU_MEDIUM` enum values for `com.databricks.sdk.service.serving.ServingModelWorkloadType`.


## Release v0.124.0 (2026-07-06)

### API Changes
* Add `firstDistinct` and `lastDistinct` fields for `com.databricks.sdk.service.ml.AggregationFunction`.
* Add `avroSchema` and `protoSchema` fields for `com.databricks.sdk.service.ml.SchemaConfig`.
* Add `freshnessTarget` field for `com.databricks.sdk.service.ml.StreamingMode`.
* Add `longRolling` field for `com.databricks.sdk.service.ml.TimeWindow`.
* [Breaking] Remove `firstDistinctN` and `lastDistinctN` fields for `com.databricks.sdk.service.ml.AggregationFunction`.
* Add `list()` and `listEffective()` methods for `workspaceClient.grants()` service.
* [Breaking] Remove `includeBrowse` field for `com.databricks.sdk.service.catalog.GetSecretRequest`.
* [Breaking] Remove `includeBrowse` field for `com.databricks.sdk.service.catalog.ListSecretsRequest`.
* [Breaking] Remove `browseOnly` and `externalSecretId` fields for `com.databricks.sdk.service.catalog.Secret`.
* [Breaking] Remove `groupName` field for `com.databricks.sdk.service.postgres.GenerateDatabaseCredentialRequest`.


## Release v0.123.0 (2026-07-02)

### Internal Changes

- Added a JDK 17 fallback to `scripts/mvn-spotless-apply.sh` so `spotless:apply` still
  formats when the default JDK is older than 17 (mirroring the `make fmt` behaviour).

### API Changes
* Add `cancelPendingClusterEnforcement()` method for `workspaceClient.policyComplianceForClusters()` service.
* Add `downloadMessageAttachmentVisualization()` method for `workspaceClient.genie()` service.
* Add `bundleRootPath` field for `com.databricks.sdk.service.bundledeployments.WorkspaceInfo`.
* Add `omitPermissionsInResponse` field for `com.databricks.sdk.service.catalog.UpdatePermissions`.
* Add `pendingEnforcement` field for `com.databricks.sdk.service.compute.ClusterCompliance`.
* Add `enforceMode` field for `com.databricks.sdk.service.compute.EnforceClusterComplianceRequest`.
* Add `enforceResult` field for `com.databricks.sdk.service.compute.EnforceClusterComplianceResponse`.
* Add `pendingEnforcement` field for `com.databricks.sdk.service.compute.GetClusterComplianceResponse`.
* Add `viz` field for `com.databricks.sdk.service.dashboards.GenieAttachment`.
* Add `enableVisualization` field for `com.databricks.sdk.service.dashboards.GenieCreateConversationMessageRequest`.
* Add `enableVisualization` field for `com.databricks.sdk.service.dashboards.GenieStartConversationMessageRequest`.
* Add `excludedSchemas` field for `com.databricks.sdk.service.dataclassification.CatalogConfig`.
* Add `etag` field for `com.databricks.sdk.service.disasterrecovery.UpdateFailoverGroupRequest`.
* Add `spec` field for `com.databricks.sdk.service.environments.WorkspaceBaseEnvironment`.
* Add `fullName` field for `com.databricks.sdk.service.iamv2.User`.
* Add `sqlCondition` field for `com.databricks.sdk.service.jobs.CronSchedule`.
* Add `aiRuntimeTask` field for `com.databricks.sdk.service.jobs.ResolvedValues`.
* Add `aiRuntimeTaskOutput` field for `com.databricks.sdk.service.jobs.RunOutput`.
* Add `aiRuntimeTask` field for `com.databricks.sdk.service.jobs.RunTask`.
* Add `aiRuntimeTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Add `aiRuntimeTask` field for `com.databricks.sdk.service.jobs.Task`.
* Add `sqlCondition` field for `com.databricks.sdk.service.jobs.TriggerInfo`.
* Add `sqlCondition` field for `com.databricks.sdk.service.jobs.TriggerSettings`.
* Add `sqlCondition` field for `com.databricks.sdk.service.jobs.TriggerStateProto`.
* Add `firstDistinctN`, `firstN`, `lastDistinctN` and `lastN` fields for `com.databricks.sdk.service.ml.AggregationFunction`.
* Add `replaceExisting` field for `com.databricks.sdk.service.postgres.CreateDatabaseRequest`.
* Add `replaceExisting` field for `com.databricks.sdk.service.postgres.CreateRoleRequest`.
* Add `readOnlyPooledHost` and `readWritePooledHost` fields for `com.databricks.sdk.service.postgres.EndpointHosts`.
* Add `lastActiveTime` field for `com.databricks.sdk.service.postgres.EndpointStatus`.
* Add `expireTime`, `groupName` and `ttl` fields for `com.databricks.sdk.service.postgres.GenerateDatabaseCredentialRequest`.
* Add `autoscalingLimitMaxCu`, `autoscalingLimitMinCu`, `noSuspension` and `suspendTimeoutDuration` fields for `com.databricks.sdk.service.postgres.InitialEndpointSpec`.
* Add `initialBranchSpec` field for `com.databricks.sdk.service.postgres.Project`.
* Add `computeLastActiveTime` field for `com.databricks.sdk.service.postgres.ProjectStatus`.
* Add `telemetryConfig` field for `com.databricks.sdk.service.serving.CreateServingEndpoint`.
* Add `telemetryConfig` field for `com.databricks.sdk.service.serving.ServingEndpoint`.
* Add `telemetryConfig` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
* Add `READ_METADATA` enum value for `com.databricks.sdk.service.catalog.Privilege`.
* Add `DEFERRED_POLICY_ENFORCEMENT_SCHEDULED` and `DEFERRED_POLICY_ENFORCEMENT_FAILED` enum values for `com.databricks.sdk.service.compute.EventType`.
* Change `replicateWorkspaceAssets` field for `com.databricks.sdk.service.disasterrecovery.WorkspaceSet` to no longer be required.
* [Breaking] Change `replicateWorkspaceAssets` field for `com.databricks.sdk.service.disasterrecovery.WorkspaceSet` to no longer be required.
* [Breaking] Remove `name` field for `com.databricks.sdk.service.iamv2.User`.


## Release v0.122.0 (2026-06-22)

### New Features and Improvements

- Added a `meta-harness` user-agent dimension that reports the omnigent meta-harness (detected via the `OMNIGENT` environment variable) independently of agent detection.

### API Changes
* Add `XLARGE` enum value for `com.databricks.sdk.service.apps.ComputeSize`.


## Release v0.121.0 (2026-06-17)

### API Changes
* Add `serverlessComputeId` field for `com.databricks.sdk.service.pipelines.ClonePipelineRequest`.
* Add `serverlessComputeId` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Add `serverlessComputeId` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Add `serverlessComputeId` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.


## Release v0.120.0 (2026-06-16)

### API Changes
* Add `createDataApi()`, `deleteDataApi()`, `getDataApi()` and `updateDataApi()` methods for `workspaceClient.postgres()` service.
* Add `capacityReservationGroup` field for `com.databricks.sdk.service.compute.AzureAttributes`.
* Add `acceleratedSync` and `typeOverrides` fields for `com.databricks.sdk.service.database.SyncedTableSpec`.
* Add `acceleratedSync` and `typeOverrides` fields for `com.databricks.sdk.service.postgres.SyncedTableSyncedTableSpec`.
* Add `endpointId` field for `com.databricks.sdk.service.vectorsearch.MiniVectorIndex`.
* Add `endpointId` field for `com.databricks.sdk.service.vectorsearch.VectorIndex`.
* Add `DYNAMICS365` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* [Breaking] Change `resourceId` field for `com.databricks.sdk.service.bundledeployments.Operation` to no longer be required.
* Change `resourceId` field for `com.databricks.sdk.service.bundledeployments.Operation` to no longer be required.


## Release v0.119.0 (2026-06-10)

### API Changes
* Add `com.databricks.sdk.service.aisearch` and `com.databricks.sdk.service.bundledeployments` packages.
* Add `workspaceClient.aiSearch()` service.
* Add `workspaceClient.bundleDeployments()` service.
* Add `runningInstances` field for `com.databricks.sdk.service.apps.ApplicationStatus`.
* Add `customMaxRetentionHours` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
* Add `environmentSettings` field for `com.databricks.sdk.service.catalog.ConnectionInfo`.
* Add `customMaxRetentionHours` field for `com.databricks.sdk.service.catalog.CreateCatalog`.
* Add `environmentSettings` field for `com.databricks.sdk.service.catalog.CreateConnection`.
* Add `customMaxRetentionHours` field for `com.databricks.sdk.service.catalog.CreateSchema`.
* Add `customMaxRetentionHours` field for `com.databricks.sdk.service.catalog.SchemaInfo`.
* Add `customMaxRetentionHours` field for `com.databricks.sdk.service.catalog.UpdateCatalog`.
* Add `environmentSettings` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
* Add `customMaxRetentionHours` field for `com.databricks.sdk.service.catalog.UpdateSchema`.
* Add `streamSource` field for `com.databricks.sdk.service.ml.DataSource`.
* Add `ingestionConfig` field for `com.databricks.sdk.service.ml.KafkaConfig`.
* Add `clusteringColumns`, `enableAutoClustering` and `tableProperties` fields for `com.databricks.sdk.service.pipelines.TableSpecificConfig`.
* Add `branchId` field for `com.databricks.sdk.service.postgres.Branch`.
* Add `catalogId` field for `com.databricks.sdk.service.postgres.Catalog`.
* Add `databaseId` field for `com.databricks.sdk.service.postgres.Database`.
* Add `endpointId` field for `com.databricks.sdk.service.postgres.Endpoint`.
* Add `projectId` field for `com.databricks.sdk.service.postgres.Project`.
* Add `roleId` field for `com.databricks.sdk.service.postgres.Role`.
* Add `syncedTableId` field for `com.databricks.sdk.service.postgres.SyncedTable`.
* Add `allowedDatabricksDestinations` field for `com.databricks.sdk.service.settings.EgressNetworkPolicyNetworkAccessPolicy`.
* Add `facets`, `queryColumns` and `sortColumns` fields for `com.databricks.sdk.service.vectorsearch.QueryVectorIndexRequest`.
* Add `facetResult` field for `com.databricks.sdk.service.vectorsearch.QueryVectorIndexResponse`.
* Add `facetColumnCount` and `facetColumns` fields for `com.databricks.sdk.service.vectorsearch.ResultManifest`.
* Add `dangerouslyForceDiscardAll` field for `com.databricks.sdk.service.workspace.UpdateRepoRequest`.
* [Breaking] Remove `com.databricks.sdk.service.bundle` package.
* [Breaking] Remove `workspaceClient.bundle()` service.


## Release v0.118.0 (2026-06-09)

### Bug Fixes
* Canonicalize Bearer tokenType in Authorization headers

### API Changes
* Add `getCanonicalTokenType()` method for `com.databricks.sdk.core.oauth.Token`


## Release v0.117.0 (2026-06-08)

### New Features and Improvements
* Detect the `AI_AGENT` environment variable (Vercel `@vercel/detect-agent` convention) as a secondary fallback for the AI agent reported in the user agent, consulted only when the agents.md `AGENT` variable is unset or empty. An unrecognized `AGENT` or `AI_AGENT` value is now passed through as-is (sanitized to the user agent allowlist and capped at 64 characters) instead of being reported as `unknown`. Mirrors [databricks/databricks-sdk-go#1683](https://github.com/databricks/databricks-sdk-go/pull/1683).

* Added `Paginator.newTokenPagination(...)` and `Paginator.newOffsetPagination(...)` factory methods in `com.databricks.sdk.support`, which make the pagination strategy explicit. The `Paginator` constructor is now deprecated in favor of these; it keeps its previous (offset/limit) behavior.

### Bug Fixes

* Fixed `Paginator` silently dropping results when a token-paginated response returned an empty page with a non-empty `next_page_token`. List methods (e.g. `tables().list()`) now keep paging until the page token is absent instead of stopping at the first empty page.


## Release v0.116.0 (2026-06-04)

### Bug Fixes

- Make the client ID optional in `DatabricksOAuthTokenSource`. Previously `getToken()` threw a
  `NullPointerException` ("ClientID cannot be null") when no client ID was set, which prevented
  token exchange for users authenticated through a web browser OAuth flow whose IdP JWT does not
  contain a client ID. When the client ID is null or empty, the `client_id` parameter is now
  omitted from the token exchange request to perform account-wide token federation.


## Release v0.115.0 (2026-06-02)

### API Changes
* Add `deploymentMode` field for `com.databricks.sdk.service.bundle.Deployment`.
* Add `deploymentMode` field for `com.databricks.sdk.service.bundle.Version`.
* Add `collaborationPlatformConnectivity` and `effectiveCollaborationPlatformConnectivity` fields for `com.databricks.sdk.service.settingsv2.Setting`.


## Release v0.114.0 (2026-06-01)

### Internal Changes
* Switch workspace addressing header on workspace-scoped API calls from `X-Databricks-Org-Id` to `X-Databricks-Workspace-Id`. The value continues to come from the `DATABRICKS_WORKSPACE_ID` environment variable / `DatabricksConfig.setWorkspaceId()` setter, and now accepts either a classic numeric workspace ID or another workspace identifier format (server disambiguates). Mirrors [databricks/databricks-sdk-go#1688](https://github.com/databricks/databricks-sdk-go/pull/1688).

### API Changes
* Add `updateTokenManagement()` method for `workspaceClient.tokenManagement()` service.
* Add `deploymentId` and `versionId` fields for `com.databricks.sdk.service.jobs.JobDeployment`.
* Add `deploymentId` and `versionId` fields for `com.databricks.sdk.service.pipelines.PipelineDeployment`.
* Add `autoscopeEnabled` field for `com.databricks.sdk.service.settings.CreateOboTokenRequest`.
* Add `autoscopeEnabled` field for `com.databricks.sdk.service.settings.CreateTokenRequest`.
* Add `autoscopeState`, `backfillScopes`, `inferredScopes` and `scopes` fields for `com.databricks.sdk.service.settings.PublicTokenInfo`.
* Add `autoscopeState`, `backfillScopes`, `inferredScopes` and `scopes` fields for `com.databricks.sdk.service.settings.TokenInfo`.
* Add `resourceType` field for `com.databricks.sdk.service.bundle.Operation`.


## Release v0.113.0 (2026-05-28)

### API Changes
* Add `createStream()`, `deleteStream()`, `getStream()`, `listStreams()` and `updateStream()` methods for `workspaceClient.featureEngineering()` service.
* Add `parameters` field for `com.databricks.sdk.service.jobs.PipelineTask`.
* Add `pipelineTask` field for `com.databricks.sdk.service.jobs.ResolvedValues`.
* Add `parameters` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Add `parameters` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Add `parameters` field for `com.databricks.sdk.service.pipelines.GetPipelineResponse`.
* [Breaking] Remove `catalogId` field for `com.databricks.sdk.service.postgres.CatalogCatalogStatus`.
* [Breaking] Remove `syncedTableId` field for `com.databricks.sdk.service.postgres.SyncedTableSyncedTableStatus`.


## Release v0.112.0 (2026-05-25)

### API Changes
* Add `revert()` method for `workspaceClient.lakeview()` service.
* Add `undeleteBranch()` method for `workspaceClient.postgres()` service.
* Add `parentPath` field for `com.databricks.sdk.service.dashboards.GenieUpdateSpaceRequest`.
* Add `attributes` and `excludedAttributes` fields for `com.databricks.sdk.service.iam.MeRequest`.
* Add `includeTriggerState` field for `com.databricks.sdk.service.jobs.GetJobRequest`.
* Add `deleteTime` and `purgeTime` fields for `com.databricks.sdk.service.postgres.BranchStatus`.
* Add `purge` field for `com.databricks.sdk.service.postgres.DeleteBranchRequest`.
* Add `showDeleted` field for `com.databricks.sdk.service.postgres.ListBranchesRequest`.
* Add `DELETED` enum value for `com.databricks.sdk.service.postgres.BranchStatusState`.
* Change `actionType` and `resourceId` fields for `com.databricks.sdk.service.bundle.Operation` to be required.
* [Breaking] Change `actionType` and `resourceId` fields for `com.databricks.sdk.service.bundle.Operation` to be required.
* Change `cliVersion` field for `com.databricks.sdk.service.bundle.Version` to be required.
* [Breaking] Change `cliVersion` field for `com.databricks.sdk.service.bundle.Version` to be required.
* [Breaking] Change `tags` field for `com.databricks.sdk.service.marketplace.ListListingsRequest` to type `com.databricks.sdk.service.marketplace.ListingTag` class.
* [Breaking] Change pagination for `workspaceClient.clusters().events()` method.
* Add `cronScheduleTrigger`, `streamingMode` and `tableTrigger` fields for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `syncedTableId` field for `com.databricks.sdk.service.postgres.SyncedTableSyncedTableStatus`.
* Add `computeMaxInstances` and `computeMinInstances` fields for `com.databricks.sdk.service.apps.App`.
* Add `computeMaxInstances` and `computeMinInstances` fields for `com.databricks.sdk.service.apps.AppUpdate`.


## Release v0.111.0 (2026-05-20)

### API Changes
* Add `com.databricks.sdk.service.bundle` package.
* Add `workspaceClient.bundle()` service.
* Add `mtlsConfig` field for `com.databricks.sdk.service.ml.AuthConfig`.


## Release v0.110.0 (2026-05-19)

### API Changes
* Add `fullRefreshSelection`, `refreshFlowSelection`, `refreshSelection` and `resetCheckpointSelection` fields for `com.databricks.sdk.service.jobs.PipelineParams`.
* Add `fullRefreshSelection`, `refreshFlowSelection`, `refreshSelection` and `resetCheckpointSelection` fields for `com.databricks.sdk.service.jobs.PipelineTask`.
* Add `effectiveOperationalEmailCustomRecipient` and `operationalEmailCustomRecipient` fields for `com.databricks.sdk.service.settingsv2.Setting`.


## Release v0.109.0 (2026-05-18)

### API Changes
* Add `createWorkspaceAssignmentDetail()`, `deleteWorkspaceAssignmentDetail()`, `getWorkspaceAssignmentDetail()`, `listWorkspaceAssignmentDetails()` and `updateWorkspaceAssignmentDetail()` methods for `accountClient.accountIamV2()` service.
* Add `createWorkspaceAssignmentDetailProxy()`, `deleteWorkspaceAssignmentDetailProxy()`, `getWorkspaceAssignmentDetailProxy()`, `listWorkspaceAssignmentDetailsProxy()` and `updateWorkspaceAssignmentDetailProxy()` methods for `workspaceClient.workspaceIamV2()` service.
* Add `failoverGroupName` field for `com.databricks.sdk.service.disasterrecovery.StableUrl`.
* Add `pythonOperatorTask` field for `com.databricks.sdk.service.jobs.RunTask`.
* Add `pythonOperatorTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Add `pythonOperatorTask` field for `com.databricks.sdk.service.jobs.Task`.
* Add `rolling` field for `com.databricks.sdk.service.ml.TimeWindow`.
* Add `crossWorkspaceAccess` field for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicy`.
* Add `allowedAppsUserApiScopes` and `effectiveAllowedAppsUserApiScopes` fields for `com.databricks.sdk.service.settingsv2.Setting`.


## Release v0.108.0 (2026-05-13)

### API Changes
* Add `catalogName`, `createdAt`, `createdBy`, `name` and `schemaName` fields for `com.databricks.sdk.service.ml.Feature`.
* [Breaking] Add `catalogName` and `schemaName` fields for `com.databricks.sdk.service.ml.ListFeaturesRequest`.
* Add `GPU_XLARGE` enum value for `com.databricks.sdk.service.serving.ServedModelInputWorkloadType`.
* Add `GPU_XLARGE` enum value for `com.databricks.sdk.service.serving.ServingModelWorkloadType`.
* [Breaking] Change `listFeatures()` method for `workspaceClient.featureEngineering()` service with new required argument order.
* [Breaking] Remove `unspecifiedResourceName` field for `com.databricks.sdk.service.postgres.RequestedResource`.


## Release v0.107.0 (2026-05-11)

### Bug Fixes
* Fixed Databricks CLI `--profile` fallback by detecting the CLI version at init time. The previous error-based detection was broken because `--profile` is a global Cobra flag silently accepted by old CLIs.

### Internal Changes
* Detect Databricks CLI version at init time via `databricks version --output json`, enabling version-gated flag support. Successful detections are cached per CLI path; subprocess failures fall back to the most conservative command and are retried on the next call.
* Pass `--force-refresh` to Databricks CLI `auth token` command (when the installed CLI is >= v0.296.0) so the SDK always receives a freshly minted token instead of a potentially stale one from the CLI's internal cache.

### API Changes
* Add `createExample()`, `deleteExample()`, `getExample()`, `getPermissionLevels()`, `getPermissions()`, `listExamples()`, `setPermissions()`, `updateExample()` and `updatePermissions()` methods for `workspaceClient.supervisorAgents()` service.
* Add `metaAdsOptions` field for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Add `META_MARKETING` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* Add `META_MARKETING` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Change `guidelines` field for `com.databricks.sdk.service.knowledgeassistants.Example` to no longer be required.
* [Breaking] Change `guidelines` field for `com.databricks.sdk.service.knowledgeassistants.Example` to no longer be required.
* Change `description` field for `com.databricks.sdk.service.supervisoragents.Tool` to no longer be required.
* [Breaking] Change `description` field for `com.databricks.sdk.service.supervisoragents.Tool` to no longer be required.
* Add `ZENDESK` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* Add `r2TempCredentials` field for `com.databricks.sdk.service.catalog.TemporaryCredentials`.
* Add `zendeskSupportOptions` field for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Add `azureKeyInfo` field for `com.databricks.sdk.service.provisioning.CreateCustomerManagedKeyRequest`.
* Add `targetQps` field for `com.databricks.sdk.service.vectorsearch.CreateEndpoint`.
* Add `columnsToIndex` field for `com.databricks.sdk.service.vectorsearch.DeltaSyncVectorIndexSpecRequest`.
* Add `columnsToIndex` field for `com.databricks.sdk.service.vectorsearch.DeltaSyncVectorIndexSpecResponse`.
* Add `requestedTargetQps` field for `com.databricks.sdk.service.vectorsearch.EndpointScalingInfo`.
* Add `targetQps` field for `com.databricks.sdk.service.vectorsearch.PatchEndpointRequest`.
* Add `JIRA` and `ZENDESK` enum values for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* [Breaking] Remove `minQps` field for `com.databricks.sdk.service.vectorsearch.CreateEndpoint`.
* [Breaking] Remove `requestedMinQps` field for `com.databricks.sdk.service.vectorsearch.EndpointScalingInfo`.
* [Breaking] Remove `minQps` field for `com.databricks.sdk.service.vectorsearch.PatchEndpointRequest`.
* Add `getPermissionLevels()`, `getPermissions()`, `setPermissions()` and `updatePermissions()` methods for `workspaceClient.vectorSearchEndpoints()` service.
* Add `privateAccess` field for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicy`.
* Add `accountApi`, `accountDatabricksOne` and `accountUi` fields for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicyRequestDestination`.
* Add `scopeQualifier` field for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicyWorkspaceApiDestination`.
* Add `displayName` and `previewPhase` fields for `com.databricks.sdk.service.settingsv2.SettingsMetadata`.
* Add `kafkaOptions` field for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Add `disabled` field for `com.databricks.sdk.service.jobs.RunTask`.
* Add `disabled` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Add `HUBSPOT`, `GITHUB`, `OUTLOOK` and `SMARTSHEET` enum values for `com.databricks.sdk.service.catalog.ConnectionType`.


## Release v0.106.0 (2026-04-30)

### API Changes
* Add `com.databricks.sdk.service.disasterrecovery` package.
* Add `workspaceClient.temporaryVolumeCredentials()` service.
* Add `accountClient.disasterRecovery()` service.
* Add `createExample()`, `deleteExample()`, `getExample()`, `getPermissionLevels()`, `getPermissions()`, `listExamples()`, `setPermissions()`, `updateExample()` and `updatePermissions()` methods for `workspaceClient.knowledgeAssistants()` service.
* Add `undeleteProject()` method for `workspaceClient.postgres()` service.
* Add `thumbnailUrl` field for `com.databricks.sdk.service.apps.App`.
* Add `confidentialComputeType` field for `com.databricks.sdk.service.compute.GcpAttributes`.
* Add `deltaTableName` field for `com.databricks.sdk.service.ml.BackfillSource`.
* Add `confluenceOptions`, `jiraOptions`, `outlookOptions` and `smartsheetOptions` fields for `com.databricks.sdk.service.pipelines.ConnectorOptions`.
* Add `googleAdsConfig` field for `com.databricks.sdk.service.pipelines.SourceConfig`.
* Add `replaceExisting` field for `com.databricks.sdk.service.postgres.CreateBranchRequest`.
* Add `replaceExisting` field for `com.databricks.sdk.service.postgres.CreateEndpointRequest`.
* Add `purge` field for `com.databricks.sdk.service.postgres.DeleteProjectRequest`.
* Add `showDeleted` field for `com.databricks.sdk.service.postgres.ListProjectsRequest`.
* Add `deleteTime` and `purgeTime` fields for `com.databricks.sdk.service.postgres.Project`.
* Add `ucConnection` field for `com.databricks.sdk.service.supervisoragents.Tool`.
* Add `CONFLUENCE` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* Add `CONFLUENCE` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* [Breaking] Change `description` field for `com.databricks.sdk.service.supervisoragents.SupervisorAgent` to no longer be required.
* Change `description` field for `com.databricks.sdk.service.supervisoragents.SupervisorAgent` to no longer be required.
* [Breaking] Remove `connection` field for `com.databricks.sdk.service.supervisoragents.Tool`.


## Release v0.105.0 (2026-04-23)

### New Features and Improvements
* Added automatic detection of AI coding agents (Amp, Antigravity, Augment, Claude Code, Cline, Codex, Copilot CLI, Copilot VS Code, Cursor, Gemini CLI, Goose, Kiro, OpenClaw, OpenCode, Windsurf) in the user-agent string. The SDK now appends `agent/<name>` to HTTP request headers when running inside a known AI agent environment. Also honors the `AGENT=<name>` standard: when `AGENT` is set to a known product name the SDK reports that product, and when set to an unrecognized non-empty value the SDK reports `agent/unknown`. Environment variables set to the empty string (e.g. `CLAUDECODE=""`) now count as "set" for presence-only matchers, matching `databricks-sdk-go` semantics; previously they were treated as unset. Explicit agent env vars (e.g. `CLAUDECODE`, `GOOSE_TERMINAL`) always take precedence over the generic `AGENT=<name>` signal. When multiple agent env vars are present (e.g. a Cursor CLI subagent invoked from Claude Code), the user-agent reports `agent/multiple`.

### Breaking Changes
* Remove the `experimentalIsUnifiedHost` field (and the `DATABRICKS_EXPERIMENTAL_IS_UNIFIED_HOST` environment variable) from `DatabricksConfig`. The flag was unused — `getHostType()` never read it — so unified host detection is now determined purely by URL pattern and the automatic `/.well-known/databricks-config` metadata resolution. Callers that set the flag should remove those calls. Mirrors [databricks/databricks-sdk-go#1641](https://github.com/databricks/databricks-sdk-go/pull/1641) and [databricks/databricks-sdk-py#1358](https://github.com/databricks/databricks-sdk-py/pull/1358).

### Bug Fixes
* Add `X-Databricks-Org-Id` header to `SharesExtImpl.list()` for SPOG host compatibility. Without this header, calls to the hand-written extension were rejected by the SPOG proxy with `Unable to load OAuth Config (400 UNKNOWN)`. Mirrors [databricks/databricks-sdk-go#1635](https://github.com/databricks/databricks-sdk-go/pull/1635).

### Internal Changes
* Added parametrized unit tests covering PAT, Basic, OAuth M2M, GitHub OIDC, Env OIDC, File OIDC, Azure Client Secret, and Azure GitHub OIDC against six host profiles (LW, NW, LA, NA, SPOGW, SPOGA) across AWS, Azure, and GCP (138 subtests total). Mirrors databricks-sdk-go PR #1627 and databricks-sdk-py PR #1357.
* Migrated internal SDK classes to the logging abstraction. The SDK now supports SLF4J, `java.util.logging`, or a custom backend via `LoggerFactory.setDefault()`.

### API Changes
* Add `com.databricks.sdk.service.supervisoragents` package.
* Add `workspaceClient.secretsUc()` service.
* Add `workspaceClient.supervisorAgents()` service.
* Add `update()` method for `workspaceClient.tokens()` service.
* Add `etag` field for `com.databricks.sdk.service.dashboards.GenieSpace`.
* Add `etag` field for `com.databricks.sdk.service.dashboards.GenieUpdateSpaceRequest`.
* Add `branchId` field for `com.databricks.sdk.service.postgres.BranchStatus`.
* Add `catalogId` field for `com.databricks.sdk.service.postgres.CatalogCatalogStatus`.
* Add `databaseId` field for `com.databricks.sdk.service.postgres.DatabaseDatabaseStatus`.
* Add `endpointId` field for `com.databricks.sdk.service.postgres.EndpointStatus`.
* Add `projectId` field for `com.databricks.sdk.service.postgres.ProjectStatus`.
* Add `roleId` field for `com.databricks.sdk.service.postgres.RoleRoleStatus`.
* Add `project` field for `com.databricks.sdk.service.postgres.SyncedTableSyncedTableStatus`.
* Add `manual` field for `com.databricks.sdk.service.provisioning.CreateGcpKeyInfo`.
* Add `manual` field for `com.databricks.sdk.service.provisioning.GcpKeyInfo`.
* Add `appsRuntime` and `lakebaseRuntime` fields for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicyRequestDestination`.
* Add `blockedInternetDestinations` field for `com.databricks.sdk.service.settings.EgressNetworkPolicyNetworkAccessPolicy`.
* Add `columnsToSync` field for `com.databricks.sdk.service.vectorsearch.DeltaSyncVectorIndexSpecResponse`.
* Add `BREAKING_CHANGE` enum value for `com.databricks.sdk.service.jobs.TerminationCodeCode`.
* [Breaking] Change `updateCatalogConfig()` method for `workspaceClient.dataClassification()` service. Method path has changed.
* [Breaking] Change `updateDefaultWorkspaceBaseEnvironment()` method for `workspaceClient.environments()` service. Method path has changed.
* [Breaking] Change `updateKnowledgeAssistant()` method for `workspaceClient.knowledgeAssistants()` service. Method path has changed.
* [Breaking] Change `updateBranch()`, `updateDatabase()`, `updateEndpoint()`, `updateProject()` and `updateRole()` methods for `workspaceClient.postgres()` service. Method path has changed.
* [Breaking] Change `updateDefaultWarehouseOverride()` method for `workspaceClient.warehouses()` service. Method path has changed.


## Release v0.104.0 (2026-04-20)

### New Features and Improvements
* Add support for authentication through Azure Managed Service Identity (MSI) via the new `azure-msi` credential provider.
* Support `default_profile` in `[__settings__]` section of `.databrickscfg` for consistent default profile resolution across CLI and SDKs.
* Added automatic detection of AI coding agents (Antigravity, Claude Code, Cline, Codex, Copilot CLI, Cursor, Gemini CLI, OpenCode) in the user-agent string. The SDK now appends `agent/<name>` to HTTP request headers when running inside a known AI agent environment.

### Bug Fixes
* Fixed non-JSON error responses (e.g. plain-text "Invalid Token" with HTTP 403) producing `Unknown` instead of the correct typed exception (`PermissionDenied`, `Unauthenticated`, etc.). The error message no longer contains Jackson deserialization internals.
* Added `X-Databricks-Org-Id` header to deprecated workspace SCIM APIs (Groups, ServicePrincipals, Users) for SPOG host compatibility.
* Fixed Databricks CLI authentication to detect when the cached token's scopes don't match the SDK's configured scopes. Previously, a scope mismatch was silently ignored, causing requests to use wrong permissions. The SDK now raises an error with instructions to re-authenticate.

### Internal Changes
* Introduced a logging abstraction (`com.databricks.sdk.core.logging`) to decouple the SDK from a specific logging backend.
* Added `token_federation_default_oidc_audiences` resolution from host metadata. The SDK now sets `tokenAudience` from the first element of this field during config initialization, with fallback to `accountId` for account hosts.

### API Changes
* Add `createCatalog()`, `createSyncedTable()`, `deleteCatalog()`, `deleteSyncedTable()`, `getCatalog()` and `getSyncedTable()` methods for `workspaceClient.postgres()` service.
* Add `effectiveFileEventQueue` field for `com.databricks.sdk.service.catalog.CreateExternalLocation`.
* Add `effectiveFileEventQueue` field for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
* Add `effectiveFileEventQueue` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.
* Add `columnSelection` field for `com.databricks.sdk.service.ml.Function`.
* Add `cascade` field for `com.databricks.sdk.service.pipelines.DeletePipelineRequest`.
* Add `defaultBranch` field for `com.databricks.sdk.service.postgres.ProjectSpec`.
* Add `defaultBranch` field for `com.databricks.sdk.service.postgres.ProjectStatus`.
* Add `ingress` and `ingressDryRun` fields for `com.databricks.sdk.service.settings.AccountNetworkPolicy`.
* Add `deleteAppThumbnail()` and `updateAppThumbnail()` methods for `workspaceClient.apps()` service.
* Add `createMessageComment()`, `listConversationComments()` and `listMessageComments()` methods for `workspaceClient.genie()` service.
* Add `applyEnvironment()` method for `workspaceClient.pipelines()` service.
* Add `name` and `permission` fields for `com.databricks.sdk.service.apps.AppResourceApp`.
* Add `managedEncryptionSettings` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
* Add `managedEncryptionSettings` field for `com.databricks.sdk.service.catalog.CreateCatalog`.
* Add `managedEncryptionSettings` field for `com.databricks.sdk.service.catalog.UpdateCatalog`.
* Add `comment` field for `com.databricks.sdk.service.dashboards.GenieFeedback`.
* Add `thoughts` field for `com.databricks.sdk.service.dashboards.GenieQueryAttachment`.
* Add `comment` field for `com.databricks.sdk.service.dashboards.GenieSendMessageFeedbackRequest`.
* Add `requestSource` field for `com.databricks.sdk.service.ml.DataSource`.
* Add `isOnline` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `connectorOptions` field for `com.databricks.sdk.service.pipelines.SchemaSpec`.
* Add `connectorOptions` field for `com.databricks.sdk.service.pipelines.TableSpec`.
* Add `scopes` field for `com.databricks.sdk.service.settings.CreateOboTokenRequest`.
* Add `gcpEndpoint` field for `com.databricks.sdk.service.settings.CreatePrivateEndpointRule`.
* Add `scopes` field for `com.databricks.sdk.service.settings.CreateTokenRequest`.
* Add `gcpEndpoint` field for `com.databricks.sdk.service.settings.NccPrivateEndpointRule`.
* Add `gcpEndpoint` field for `com.databricks.sdk.service.settings.UpdatePrivateEndpointRule`.
* Add `sqlState` field for `com.databricks.sdk.service.sql.StatementStatus`.
* Add `usagePolicyId` field for `com.databricks.sdk.service.vectorsearch.CreateEndpoint`.
* Add `indexSubtype` field for `com.databricks.sdk.service.vectorsearch.CreateVectorIndexRequest`.
* Add `budgetPolicyId` field for `com.databricks.sdk.service.vectorsearch.EndpointInfo`.
* Add `indexSubtype` field for `com.databricks.sdk.service.vectorsearch.MiniVectorIndex`.
* Add `budgetPolicyId` field for `com.databricks.sdk.service.vectorsearch.PatchEndpointBudgetPolicyResponse`.
* Add `indexSubtype` field for `com.databricks.sdk.service.vectorsearch.VectorIndex`.
* Add `TABLE_DELTA_UNIFORM_ICEBERG_EXTERNAL_DELTASHARING` enum value for `com.databricks.sdk.service.catalog.SecurableKind`.
* Add `GOOGLE_DRIVE` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Add `STORAGE_OPTIMIZED` enum value for `com.databricks.sdk.service.vectorsearch.EndpointType`.
* [Breaking] Remove `project` field for `com.databricks.sdk.service.postgres.SyncedTableSyncedTableSpec`.
* [Breaking] Remove `apps` and `lakebase` fields for `com.databricks.sdk.service.settings.CustomerFacingIngressNetworkPolicyRequestDestination`.


## Release v0.103.0 (2026-03-19)

### API Changes
* Add `disableGovTagCreation` field for `com.databricks.sdk.service.settings.RestrictWorkspaceAdminsMessage`.
* Add `disableGovTagCreation` field for `com.databricks.sdk.service.settingsv2.RestrictWorkspaceAdminsMessage`.


## Release v0.102.0 (2026-03-18)

### API Changes
* Add `parentPath` field for `com.databricks.sdk.service.dashboards.GenieSpace`.


## Release v0.101.0 (2026-03-16)

### API Changes
* Add `alertOutput` field for `com.databricks.sdk.service.jobs.RunOutput`.
* Add `alertTask` field for `com.databricks.sdk.service.jobs.RunTask`.
* Add `alertTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Add `alertTask` field for `com.databricks.sdk.service.jobs.Task`.
* Add `com.databricks.sdk.service.environments` package.
* Add `workspaceClient.environments()` service.
* Add `CAN_CREATE_APP` enum value for `com.databricks.sdk.service.iam.PermissionLevel`.


## Release v0.100.0 (2026-03-12)

### Internal Changes
* Add retry with backoff to `CachedTokenSource` async refresh so that a failed background refresh no longer disables async until a blocking call succeeds.

### API Changes
* Add `connectorType` and `dataStagingOptions` fields for `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition`.
* Add `ingestionSourceCatalogName`, `ingestionSourceConnectionName`, `ingestionSourceSchemaName`, `ingestionSourceTableName` and `ingestionSourceTableVersion` fields for `com.databricks.sdk.service.pipelines.Origin`.
* Add `subDomain` field for `com.databricks.sdk.service.serving.ExternalFunctionRequest`.


## Release v0.99.0 (2026-03-11)

### API Changes
* Add `updateRole()` method for `workspaceClient.postgres()` service.
* Add `entities` and `timeseriesColumn` fields for `com.databricks.sdk.service.ml.Feature`.
* Add `aggregationFunction` field for `com.databricks.sdk.service.ml.Function`.
* Add `filterCondition` field for `com.databricks.sdk.service.ml.KafkaSource`.
* Add `attributes` field for `com.databricks.sdk.service.postgres.RoleRoleStatus`.
* Change `entityColumns` and `timeseriesColumn` fields for `com.databricks.sdk.service.ml.DeltaTableSource` to no longer be required.
* [Breaking] Change `entityColumns` and `timeseriesColumn` fields for `com.databricks.sdk.service.ml.DeltaTableSource` to no longer be required.
* Change `inputs` field for `com.databricks.sdk.service.ml.Feature` to no longer be required.
* [Breaking] Change `inputs` field for `com.databricks.sdk.service.ml.Feature` to no longer be required.
* [Breaking] Change `functionType` field for `com.databricks.sdk.service.ml.Function` to no longer be required.
* Change `functionType` field for `com.databricks.sdk.service.ml.Function` to no longer be required.
* Change `entityColumnIdentifiers` and `timeseriesColumnIdentifier` fields for `com.databricks.sdk.service.ml.KafkaSource` to no longer be required.
* [Breaking] Change `entityColumnIdentifiers` and `timeseriesColumnIdentifier` fields for `com.databricks.sdk.service.ml.KafkaSource` to no longer be required.


## Release v0.98.0 (2026-03-10)

### API Changes
* Add `com.databricks.sdk.service.dataclassification` and `com.databricks.sdk.service.knowledgeassistants` packages.
* Add `workspaceClient.dataClassification()` service.
* Add `workspaceClient.knowledgeAssistants()` service.
* Add `genieCreateEvalRun()`, `genieGetEvalResultDetails()`, `genieGetEvalRun()`, `genieListEvalResults()` and `genieListEvalRuns()` methods for `workspaceClient.genie()` service.
* Add `telemetryExportDestinations` field for `com.databricks.sdk.service.apps.App`.


## Release v0.97.0 (2026-03-09)

### New Features and Improvements
 * Add `withRequestConfig(RequestConfig)` to `CommonsHttpClient.Builder` for fine-grained timeout control ([#691](https://github.com/databricks/databricks-sdk-java/pull/691)).


## Release v0.96.0 (2026-03-03)

### Internal Changes
* Implement dynamic auth token stale period based on initial token lifetime. Increased up to 20 mins for standard OAuth with proportionally shorter periods for short-lived tokens. Manually setting the stale period using the CachedTokeSource builder reverts the behaviour to the legacy fixed stale duration.


## Release v0.95.0 (2026-03-02)

### Bug Fixes
* Pass `--profile` to CLI token source when profile is set, and add `--host` fallback for older CLIs that don't support `--profile` ([#682](https://github.com/databricks/databricks-sdk-java/pull/682)).

### API Changes
* Add `dataframeSchema`, `filterCondition` and `transformationSql` fields for `com.databricks.sdk.service.ml.DeltaTableSource`.
* Add `environmentVersion` field for `com.databricks.sdk.service.pipelines.PipelinesEnvironment`.
* Add `resetCheckpointSelection` field for `com.databricks.sdk.service.pipelines.StartUpdate`.
* [Breaking] Remove `oauth2AppClientId` and `oauth2AppIntegrationId` fields for `com.databricks.sdk.service.apps.Space`.
* Add `createDatabase()`, `deleteDatabase()`, `getDatabase()`, `listDatabases()` and `updateDatabase()` methods for `workspaceClient.postgres()` service.
* Add `postgres` field for `com.databricks.sdk.service.apps.AppResource`.
* Add `enablePgNativeLogin` field for `com.databricks.sdk.service.postgres.ProjectSpec`.
* Add `enablePgNativeLogin` field for `com.databricks.sdk.service.postgres.ProjectStatus`.
* [Breaking] Remove `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.EditInstancePool`.


## Release v0.94.0 (2026-02-26)

### API Changes
* Add `effectivePublishingMode` field for `com.databricks.sdk.service.pipelines.GetPipelineResponse`.
* Add `DBR_AUTOSCALE` enum value for `com.databricks.sdk.service.compute.EventDetailsCause`.
* Change `outputCatalog` field for `com.databricks.sdk.service.cleanrooms.CreateCleanRoomOutputCatalogResponse` to be required.
* [Breaking] Remove `internalAttributes` field for `com.databricks.sdk.service.sharing.Table`.
* [Breaking] Remove `internalAttributes` field for `com.databricks.sdk.service.sharing.Volume`.


## Release v0.93.0 (2026-02-25)

### API Changes
* Add `parameters` field for `com.databricks.sdk.service.pipelines.StartUpdate`.
* Add `parameters` field for `com.databricks.sdk.service.pipelines.UpdateInfo`.
* [Breaking] Change `getDownloadFullQueryResult()` method for `workspaceClient.genie()` service with new required argument order.
* [Breaking] Change `name` field for `com.databricks.sdk.service.apps.Space` to be required.
* Change `name` field for `com.databricks.sdk.service.apps.Space` to be required.
* [Breaking] Change `id` and `userId` fields for `com.databricks.sdk.service.dashboards.GenieConversation` to no longer be required.
* [Breaking] Change `createdTimestamp` and `title` fields for `com.databricks.sdk.service.dashboards.GenieConversationSummary` to no longer be required.
* [Breaking] Change `downloadIdSignature` field for `com.databricks.sdk.service.dashboards.GenieGetDownloadFullQueryResultRequest` to be required.
* [Breaking] Change `id` field for `com.databricks.sdk.service.dashboards.GenieMessage` to no longer be required.


## Release v0.92.0 (2026-02-24)

### Bug Fixes

* Fixed inconsistent Azure environment resolution between `getAzureEnvironment()` and `getDatabricksEnvironment()` methods ([#XXX](https://github.com/databricks/databricks-sdk-java/pull/XXX))

### Documentation

* Added "Retries" section to README.

### API Changes
* Add `readOnlyHost` field for `com.databricks.sdk.service.postgres.EndpointHosts`.
* Add `group` field for `com.databricks.sdk.service.postgres.EndpointSpec`.
* Add `group` field for `com.databricks.sdk.service.postgres.EndpointStatus`.
* Add `initialEndpointSpec` field for `com.databricks.sdk.service.postgres.Project`.
* Add `DEGRADED` enum value for `com.databricks.sdk.service.postgres.EndpointStatusState`.
* Add `patchEndpoint()` method for `workspaceClient.vectorSearchEndpoints()` service.
* Add `app` field for `com.databricks.sdk.service.apps.AppResource`.
* Add `securableKind` field for `com.databricks.sdk.service.apps.AppResourceUcSecurable`.
* Add `minQps` field for `com.databricks.sdk.service.vectorsearch.CreateEndpoint`.
* Add `scalingInfo` field for `com.databricks.sdk.service.vectorsearch.EndpointInfo`.
* Add `MODIFY` enum value for `com.databricks.sdk.service.apps.AppResourceUcSecurableUcSecurablePermission`.
* Add `COULD_NOT_GET_DASHBOARD_SCHEMA_EXCEPTION` enum value for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* Add `replaceWhereOverrides` field for `com.databricks.sdk.service.pipelines.StartUpdate`.
* Add `HIVEMETASTORE_CONNECTIVITY_FAILURE` enum value for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Add `HIVEMETASTORE_CONNECTIVITY_FAILURE` enum value for `com.databricks.sdk.service.sql.TerminationReasonCode`.


## Release v0.91.0 (2026-02-19)

### API Changes
* Add `attributes` and `membershipRoles` fields for `com.databricks.sdk.service.postgres.RoleRoleSpec`.
* Add `membershipRoles` field for `com.databricks.sdk.service.postgres.RoleRoleStatus`.
* Add `GENERAL_ACCESS` enum value for `com.databricks.sdk.service.provisioning.EndpointUseCase`.


## Release v0.90.0 (2026-02-18)

### API Changes
* Add `usingArguments` field for `com.databricks.sdk.service.catalog.ColumnMask`.
* Add `effectiveEnableFileEvents` field for `com.databricks.sdk.service.catalog.CreateExternalLocation`.
* Add `effectiveEnableFileEvents` field for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
* Add `inputArguments` field for `com.databricks.sdk.service.catalog.TableRowFilter`.
* Add `effectiveEnableFileEvents` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.


## Release v0.89.0 (2026-02-17)

### API Changes
* Add `com.databricks.sdk.service.networking` package.
* Add `accountClient.endpoints()` service.
* Add `filterCondition` and `transformations` fields for `com.databricks.sdk.service.ml.DeltaTableSource`.
* Add `budgetPolicyId` and `customTags` fields for `com.databricks.sdk.service.postgres.ProjectSpec`.
* Add `budgetPolicyId` and `customTags` fields for `com.databricks.sdk.service.postgres.ProjectStatus`.
* Add `createSpace()`, `deleteSpace()`, `getSpace()`, `getSpaceOperation()`, `listSpaces()` and `updateSpace()` methods for `workspaceClient.apps()` service.
* Add `space` field for `com.databricks.sdk.service.apps.App`.
* Add `space` field for `com.databricks.sdk.service.apps.ListAppsRequest`.
* [Breaking] Remove `filterCondition` and `transformations` fields for `com.databricks.sdk.service.ml.DeltaTableSource`.


## Release v0.88.0 (2026-02-12)

### API Changes
* Add `sourceType`, `updateTime` and `updatedBy` fields for `com.databricks.sdk.service.catalog.EntityTagAssignment`.
* Add `skipNotify` field for `com.databricks.sdk.service.dashboards.Subscription`.
* Add `sparseCheckout` field for `com.databricks.sdk.service.jobs.GitSource`.
* Add `disableAutoOptimization`, `maxRetries`, `minRetryIntervalMillis` and `retryOnTimeout` fields for `com.databricks.sdk.service.jobs.RunTask`.
* Add `disableAutoOptimization`, `maxRetries`, `minRetryIntervalMillis` and `retryOnTimeout` fields for `com.databricks.sdk.service.jobs.SubmitTask`.
* Add `EDGEGRID_AKAMAI` enum value for `com.databricks.sdk.service.catalog.CredentialType`.


## Release v0.87.0 (2026-02-11)

### Bug Fixes
* Fixed Databricks M2M OAuth to correctly use Databricks OIDC endpoints instead of incorrectly using Azure endpoints when `ARM_CLIENT_ID` is set. Added new `getDatabricksOidcEndpoints` method that returns only Databricks OIDC endpoints, and updated all Databricks OAuth flows to use it. The old `getOidcEndpoints` property is deprecated but maintained for backward compatibility.


## Release v0.86.0 (2026-02-10)

### API Changes
* Add `id` field for `com.databricks.sdk.service.sharing.CreateRecipient`.
* Add `id` field for `com.databricks.sdk.service.sharing.RecipientInfo`.
* Add `id` field for `com.databricks.sdk.service.sharing.UpdateRecipient`.
* Add `queryTags` field for `com.databricks.sdk.service.sql.ExecuteStatementRequest`.
* Add `queryTags` field for `com.databricks.sdk.service.sql.QueryInfo`.
* Add `UC_VOLUME_MISCONFIGURED` enum value for `com.databricks.sdk.service.compute.EventType`.
* Add `filters` field for `com.databricks.sdk.service.jobs.DashboardTask`.
* Add `SSWS_TOKEN` enum value for `com.databricks.sdk.service.catalog.CredentialType`.


## Release v0.85.0 (2026-02-05)

### API Changes
* [Breaking] Change `username` field for `com.databricks.sdk.service.iamv2.User` to no longer be required.


## Release v0.84.0 (2026-02-04)

### API Changes
* Add `baseEnvironment` field for `com.databricks.sdk.service.compute.Environment`.
* Add `compute` field for `com.databricks.sdk.service.jobs.RunTask`.
* Add `compute` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Add `compute` field for `com.databricks.sdk.service.jobs.Task`.
* Add `MTLS_PORT_CONNECTIVITY_FAILURE` enum value for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Add `MTLS_PORT_CONNECTIVITY_FAILURE` enum value for `com.databricks.sdk.service.sql.TerminationReasonCode`.


## Release v0.83.0 (2026-02-03)

### API Changes
* Add `generateDownloadFullQueryResult()` and `getDownloadFullQueryResult()` methods for `workspaceClient.genie()` service.
* Add `activeInstances` field for `com.databricks.sdk.service.apps.ComputeStatus`.
* [Breaking] Change `createRole()` method for `workspaceClient.postgres()` service. HTTP method/verb has changed.


## Release v0.82.0 (2026-01-29)

### API Changes
* Add `backfillSource` field for `com.databricks.sdk.service.ml.KafkaConfig`.
* Add `burstScalingEnabled` field for `com.databricks.sdk.service.serving.ServedEntityInput`.
* Add `burstScalingEnabled` field for `com.databricks.sdk.service.serving.ServedEntityOutput`.
* Add `burstScalingEnabled` field for `com.databricks.sdk.service.serving.ServedModelInput`.
* Add `burstScalingEnabled` field for `com.databricks.sdk.service.serving.ServedModelOutput`.


## Release v0.81.0 (2026-01-28)

### API Changes
* Add `cloneMode` field for `com.databricks.sdk.service.pipelines.ClonePipelineRequest`.
* [Breaking] Change `createRole()` method for `workspaceClient.postgres()` service with new required argument order.
* Change `roleId` field for `com.databricks.sdk.service.postgres.CreateRoleRequest` to no longer be required.


## Release v0.80.0 (2026-01-27)

### API Changes
* Add `postgresRole` field for `com.databricks.sdk.service.postgres.RoleRoleSpec`.
* Add `postgresRole` field for `com.databricks.sdk.service.postgres.RoleRoleStatus`.
* Add `purge` field for `com.databricks.sdk.service.sql.TrashAlertV2Request`.


## Release v0.79.0 (2026-01-22)

### API Changes
* Add `force` field for `com.databricks.sdk.service.pipelines.DeletePipelineRequest`.


## Release v0.78.0 (2026-01-22)

### New Features and Improvements

* Add support for unified hosts with experimental flag.

### API Changes
* Add `outputs` field for `com.databricks.sdk.service.serving.QueryEndpointResponse`.
* Add `sessionId` field for `com.databricks.sdk.service.sql.QueryInfo`.
* Add `noSuspension` field for `com.databricks.sdk.service.postgres.EndpointSpec`.
* Add `noSuspension` field for `com.databricks.sdk.service.postgres.ProjectDefaultEndpointSettings`.


## Release v0.77.0 (2026-01-21)

### API Changes
* Add `principalId` field for `com.databricks.sdk.service.workspace.CreateCredentialsRequest`.
* Add `principalId` field for `com.databricks.sdk.service.workspace.DeleteCredentialsRequest`.
* Add `principalId` field for `com.databricks.sdk.service.workspace.GetCredentialsRequest`.
* Add `principalId` field for `com.databricks.sdk.service.workspace.ListCredentialsRequest`.
* Add `principalId` field for `com.databricks.sdk.service.workspace.UpdateCredentialsRequest`.


## Release v0.76.0 (2026-01-20)

### API Changes
* Add `fullRefreshWindow` field for `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition`.
* Add `autoFullRefreshPolicy` field for `com.databricks.sdk.service.pipelines.TableSpecificConfig`.
* Add `hosts` field for `com.databricks.sdk.service.postgres.EndpointStatus`.
* Add `ENDPOINT_TYPE_READ_WRITE` and `ENDPOINT_TYPE_READ_ONLY` enum values for `com.databricks.sdk.service.postgres.EndpointType`.
* Add `DELETED` enum value for `com.databricks.sdk.service.vectorsearch.EndpointStatusState`.
* [Breaking] Change `createBranch()`, `createEndpoint()` and `createProject()` methods for `workspaceClient.postgres()` service with new required argument order.
* Change `branchId` field for `com.databricks.sdk.service.postgres.CreateBranchRequest` to no longer be required.
* Change `endpointId` field for `com.databricks.sdk.service.postgres.CreateEndpointRequest` to no longer be required.
* Change `projectId` field for `com.databricks.sdk.service.postgres.CreateProjectRequest` to no longer be required.
* [Breaking] Remove `host`, `lastActiveTime`, `startTime` and `suspendTime` fields for `com.databricks.sdk.service.postgres.EndpointStatus`.
* [Breaking] Remove `computeLastActiveTime` field for `com.databricks.sdk.service.postgres.ProjectStatus`.
* [Breaking] Remove `READ_WRITE` and `READ_ONLY` enum values for `com.databricks.sdk.service.postgres.EndpointType`.
* Add `createDefaultWarehouseOverride()`, `deleteDefaultWarehouseOverride()`, `getDefaultWarehouseOverride()`, `listDefaultWarehouseOverrides()` and `updateDefaultWarehouseOverride()` methods for `workspaceClient.warehouses()` service.
* Add `driverNodeTypeFlexibility` and `workerNodeTypeFlexibility` fields for `com.databricks.sdk.service.compute.ClusterAttributes`.
* Add `driverNodeTypeFlexibility` and `workerNodeTypeFlexibility` fields for `com.databricks.sdk.service.compute.ClusterDetails`.
* Add `driverNodeTypeFlexibility` and `workerNodeTypeFlexibility` fields for `com.databricks.sdk.service.compute.ClusterSpec`.
* Add `driverNodeTypeFlexibility` and `workerNodeTypeFlexibility` fields for `com.databricks.sdk.service.compute.CreateCluster`.
* Add `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.CreateInstancePool`.
* Add `driverNodeTypeFlexibility` and `workerNodeTypeFlexibility` fields for `com.databricks.sdk.service.compute.EditCluster`.
* Add `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.EditInstancePool`.
* Add `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.GetInstancePool`.
* Add `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.InstancePoolAndStats`.
* Add `driverNodeTypeFlexibility` and `workerNodeTypeFlexibility` fields for `com.databricks.sdk.service.compute.UpdateClusterResource`.
* Add `expireTime` and `ttl` fields for `com.databricks.sdk.service.postgres.BranchSpec`.
* Add `expireTime` field for `com.databricks.sdk.service.postgres.BranchStatus`.
* [Breaking] Change `createBranch()`, `createEndpoint()` and `createProject()` methods for `workspaceClient.postgres()` service with new required argument order.
* [Breaking] Change `branchId` field for `com.databricks.sdk.service.postgres.CreateBranchRequest` to be required.
* [Breaking] Change `endpointId` field for `com.databricks.sdk.service.postgres.CreateEndpointRequest` to be required.
* [Breaking] Change `projectId` field for `com.databricks.sdk.service.postgres.CreateProjectRequest` to be required.
* [Breaking] Remove `default` field for `com.databricks.sdk.service.postgres.BranchSpec`.
* [Breaking] Remove `settings` field for `com.databricks.sdk.service.postgres.ProjectSpec`.
* [Breaking] Remove `settings` field for `com.databricks.sdk.service.postgres.ProjectStatus`.
* Add `noExpiry` field for `com.databricks.sdk.service.postgres.BranchSpec`.
* Add `stderr` field for `com.databricks.sdk.service.compute.InitScriptInfoAndExecutionDetails`.
* Add `generateDatabaseCredential()` method for `workspaceClient.postgres()` service.
* Add `getPublicAccountUserPreference()`, `listAccountUserPreferencesMetadata()` and `patchPublicAccountUserPreference()` methods for `accountClient.accountSettingsV2()` service.


## Release v0.75.0 (2026-01-15)

### New Features and Improvements

* Increase async cache stale period from 3 to 5 minutes to cover the maximum monthly downtime of a 99.99% uptime SLA.

### API Changes
* Add `TABLE_DELTASHARING_OPEN_DIR_BASED` enum value for `com.databricks.sdk.service.catalog.SecurableKind`.
* Add `CREATING` and `CREATE_FAILED` enum values for `com.databricks.sdk.service.settings.NccPrivateEndpointRulePrivateLinkConnectionState`.
* [Breaking] Remove `accessModes` and `storageLocation` fields for `com.databricks.sdk.service.sharing.Table`.
* Add `errorMessage` field for `com.databricks.sdk.service.settings.CreatePrivateEndpointRule`.
* Add `errorMessage` field for `com.databricks.sdk.service.settings.NccPrivateEndpointRule`.
* Add `errorMessage` field for `com.databricks.sdk.service.settings.UpdatePrivateEndpointRule`.
* Add `RATE_LIMITED` enum value for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Add `RATE_LIMITED` enum value for `com.databricks.sdk.service.sql.TerminationReasonCode`.
* [Breaking] Add long-running operation configuration for `workspaceClient.postgres().deleteBranch()` method.
* [Breaking] Add long-running operation configuration for `workspaceClient.postgres().deleteEndpoint()` method.
* [Breaking] Add long-running operation configuration for `workspaceClient.postgres().deleteProject()` method.
* [Breaking] Change `deleteBranch()`, `deleteEndpoint()` and `deleteProject()` methods for `workspaceClient.postgres()` service to return `com.databricks.sdk.service.postgres.Operation` class.
* [Breaking] Remove `pgbouncerSettings` field for `com.databricks.sdk.service.postgres.EndpointSettings`.
* [Breaking] Remove `poolerMode` field for `com.databricks.sdk.service.postgres.EndpointSpec`.
* [Breaking] Remove `poolerMode` field for `com.databricks.sdk.service.postgres.EndpointStatus`.
* [Breaking] Remove `pgbouncerSettings` field for `com.databricks.sdk.service.postgres.ProjectDefaultEndpointSettings`.
* Add `owner` field for `com.databricks.sdk.service.postgres.ProjectStatus`.
* Add `validityCheckConfigurations` field for `com.databricks.sdk.service.qualitymonitorv2.QualityMonitor`.
* Add `burstScalingEnabled` field for `com.databricks.sdk.service.serving.PtServedModel`.
* Add `SYSTEM_MANAGED` enum value for `com.databricks.sdk.service.jobs.JobDeploymentKind`.
* [Breaking] Change `createBranch()`, `createEndpoint()` and `createProject()` methods for `workspaceClient.postgres()` service with new required argument order.
* [Breaking] Change `branchId` field for `com.databricks.sdk.service.postgres.CreateBranchRequest` to be required.
* [Breaking] Change `endpointId` field for `com.databricks.sdk.service.postgres.CreateEndpointRequest` to be required.
* [Breaking] Change `projectId` field for `com.databricks.sdk.service.postgres.CreateProjectRequest` to be required.


## Release v0.74.0 (2026-01-06)

### API Changes
* Add `gitRepository` field for `com.databricks.sdk.service.apps.App`.
* Add `gitSource` field for `com.databricks.sdk.service.apps.AppDeployment`.
* Add `experimentSpec` field for `com.databricks.sdk.service.apps.AppManifestAppResourceSpec`.
* Add `experiment` field for `com.databricks.sdk.service.apps.AppResource`.
* Add `gitRepository` field for `com.databricks.sdk.service.apps.AppUpdate`.
* Add `excludedTableFullNames` field for `com.databricks.sdk.service.dataquality.AnomalyDetectionConfig`.
* Add `groupName` field for `com.databricks.sdk.service.jobs.JobRunAs`.
* Add `rowFilter` field for `com.databricks.sdk.service.pipelines.TableSpecificConfig`.
* Add `spec` and `status` fields for `com.databricks.sdk.service.postgres.Branch`.
* Add `spec` and `status` fields for `com.databricks.sdk.service.postgres.Endpoint`.
* Add `spec` and `status` fields for `com.databricks.sdk.service.postgres.Project`.
* Add `excludedTableFullNames` field for `com.databricks.sdk.service.qualitymonitorv2.AnomalyDetectionConfig`.
* Add `EXECUTE` and `USE_CONNECTION` enum values for `com.databricks.sdk.service.apps.AppManifestAppResourceUcSecurableSpecUcSecurablePermission`.
* Add `FUNCTION` and `CONNECTION` enum values for `com.databricks.sdk.service.apps.AppManifestAppResourceUcSecurableSpecUcSecurableType`.
* Add `SELECT`, `EXECUTE` and `USE_CONNECTION` enum values for `com.databricks.sdk.service.apps.AppResourceUcSecurableUcSecurablePermission`.
* Add `TABLE`, `FUNCTION` and `CONNECTION` enum values for `com.databricks.sdk.service.apps.AppResourceUcSecurableUcSecurableType`.
* [Breaking] Remove `currentState`, `default`, `effectiveDefault`, `effectiveIsProtected`, `effectiveSourceBranch`, `effectiveSourceBranchLsn`, `effectiveSourceBranchTime`, `isProtected`, `logicalSizeBytes`, `pendingState`, `sourceBranch`, `sourceBranchLsn`, `sourceBranchTime` and `stateChangeTime` fields for `com.databricks.sdk.service.postgres.Branch`.
* [Breaking] Remove `autoscalingLimitMaxCu`, `autoscalingLimitMinCu`, `currentState`, `disabled`, `effectiveAutoscalingLimitMaxCu`, `effectiveAutoscalingLimitMinCu`, `effectiveDisabled`, `effectivePoolerMode`, `effectiveSettings`, `effectiveSuspendTimeoutDuration`, `endpointType`, `host`, `lastActiveTime`, `pendingState`, `poolerMode`, `settings`, `startTime`, `suspendTime` and `suspendTimeoutDuration` fields for `com.databricks.sdk.service.postgres.Endpoint`.
* [Breaking] Remove `branchLogicalSizeLimitBytes`, `computeLastActiveTime`, `defaultEndpointSettings`, `displayName`, `effectiveDefaultEndpointSettings`, `effectiveDisplayName`, `effectiveHistoryRetentionDuration`, `effectivePgVersion`, `effectiveSettings`, `historyRetentionDuration`, `pgVersion`, `settings` and `syntheticStorageSizeBytes` fields for `com.databricks.sdk.service.postgres.Project`.
* Add `createRole()`, `deleteRole()`, `getRole()` and `listRoles()` methods for `workspaceClient.postgres()` service.
* Add `destinationSourceSecurable` field for `com.databricks.sdk.service.catalog.AccessRequestDestinations`.
* Add `accessModes` and `storageLocation` fields for `com.databricks.sdk.service.sharing.Table`.
* Add `command` and `envVars` fields for `com.databricks.sdk.service.apps.AppDeployment`.
* Add `fullName` and `securableType` fields for `com.databricks.sdk.service.catalog.AccessRequestDestinations`.
* [Breaking] Change `deleteKafkaConfig()` method for `workspaceClient.featureEngineering()` service . Method path has changed.
* [Breaking] Change long-running operation configuration for `workspaceClient.postgres().deleteRole()` method . Long running operation response type changed to `Void class`.


## Release v0.73.0 (2025-12-17)

### Documentation

* Add `@InternalApi` annotation to clarify the public API surface. Classes 
  marked with `@InternalApi` are intended for internal use only and may change
  without notice. Only unmarked classes (e.g., `DatabricksConfig`, exceptions, 
  error types, extension interfaces) are part of the stable public API.

### API Changes
* Add `com.databricks.sdk.service.postgres` package.
* Add `workspaceClient.postgres()` service.
* Add `effectiveUsagePolicyId` and `usagePolicyId` fields for `com.databricks.sdk.service.apps.App`.
* Add `externalAccessEnabled` field for `com.databricks.sdk.service.catalog.CreateAccountsMetastore`.
* Add `externalAccessEnabled` field for `com.databricks.sdk.service.catalog.CreateMetastore`.
* Add `externalAccessEnabled` field for `com.databricks.sdk.service.catalog.UpdateAccountsMetastore`.
* Add `externalAccessEnabled` field for `com.databricks.sdk.service.catalog.UpdateMetastore`.
* Add `usagePolicyId` field for `com.databricks.sdk.service.ml.OnlineStore`.
* Add `errorMessage` field for `com.databricks.sdk.service.settings.CustomerFacingNetworkConnectivityConfigAwsPrivateEndpointRule`.
* Add `errorMessage` field for `com.databricks.sdk.service.settings.NccAzurePrivateEndpointRule`.
* Add `CONTROL_PLANE_CONNECTION_FAILURE` and `CONTROL_PLANE_CONNECTION_FAILURE_DUE_TO_MISCONFIG` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Add `CONTROL_PLANE_CONNECTION_FAILURE` and `CONTROL_PLANE_CONNECTION_FAILURE_DUE_TO_MISCONFIG` enum values for `com.databricks.sdk.service.sql.TerminationReasonCode`.


## Release v0.72.0 (2025-12-10)

### API Changes
* Add `workspaceClient.workspaceEntityTagAssignments()` service.
* Add `clone()` method for `workspaceClient.pipelines()` service.
* Add `datasetCatalog` and `datasetSchema` fields for `com.databricks.sdk.service.dashboards.CreateDashboardRequest`.
* Add `datasetCatalog` and `datasetSchema` fields for `com.databricks.sdk.service.dashboards.UpdateDashboardRequest`.
* Add `purgeData` field for `com.databricks.sdk.service.database.DeleteSyncedDatabaseTableRequest`.
* Add `cronSchedule` field for `com.databricks.sdk.service.ml.MaterializedFeature`.
* Add `truncation` field for `com.databricks.sdk.service.pipelines.PipelineEvent`.
* Add `gcpServiceAccount` field for `com.databricks.sdk.service.provisioning.CreateGcpKeyInfo`.
* Add `gcpServiceAccount` field for `com.databricks.sdk.service.provisioning.GcpKeyInfo`.
* Add `hasDeltaUniformIceberg` field for `com.databricks.sdk.service.sharing.TableInternalAttributes`.
* Add `FOREIGN_TABLE` and `VOLUME` enum values for `com.databricks.sdk.service.sharing.SharedDataObjectDataObjectType`.
* Change `timeWindow` field for `com.databricks.sdk.service.ml.Feature` to no longer be required.
* [Breaking] Change `timeWindow` field for `com.databricks.sdk.service.ml.Feature` to no longer be required.


## Release v0.71.0 (2025-11-20)

### API Changes
* Add `createSpace()` and `updateSpace()` methods for `workspaceClient.genie()` service.
* Add `batchCreateMaterializedFeatures()`, `createKafkaConfig()`, `deleteKafkaConfig()`, `getKafkaConfig()`, `listKafkaConfigs()` and `updateKafkaConfig()` methods for `workspaceClient.featureEngineering()` service.
* Add `deleteOnlineTable()` method for `workspaceClient.featureStore()` service.
* Add `retrieveUserVisibleMetrics()` method for `workspaceClient.vectorSearchEndpoints()` service.
* Add `majorVersion` field for `com.databricks.sdk.service.billing.CreateBillingUsageDashboardRequest`.
* Add `includeSerializedSpace` field for `com.databricks.sdk.service.dashboards.GenieGetSpaceRequest`.
* Add `serializedSpace` field for `com.databricks.sdk.service.dashboards.GenieSpace`.
* Add `purpose` field for `com.databricks.sdk.service.dashboards.TextAttachment`.
* Add `budgetPolicyId` field for `com.databricks.sdk.service.database.NewPipelineSpec`.
* Add `model` field for `com.databricks.sdk.service.jobs.TriggerSettings`.
* Add `kafkaSource` field for `com.databricks.sdk.service.ml.DataSource`.
* Add `lineageContext` field for `com.databricks.sdk.service.ml.Feature`.
* Add `connectionParameters` field for `com.databricks.sdk.service.pipelines.IngestionGatewayPipelineDefinition`.
* Add `ingestFromUcForeignCatalog` field for `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition`.
* Add `rewindSpec` field for `com.databricks.sdk.service.pipelines.StartUpdate`.
* Add `typeText` field for `com.databricks.sdk.service.vectorsearch.ColumnInfo`.
* Add `AUTOSCALE_V2` enum value for `com.databricks.sdk.service.compute.EventDetailsCause`.
* Add `UNSUPPORTED_CONVERSATION_TYPE_EXCEPTION` enum value for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* Add `FOREIGN_CATALOG` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Add `CREATING` and `CREATE_FAILED` enum values for `com.databricks.sdk.service.settings.CustomerFacingNetworkConnectivityConfigAwsPrivateEndpointRulePrivateLinkConnectionState`.
* Add `CREATING` and `CREATE_FAILED` enum values for `com.databricks.sdk.service.settings.NccAzurePrivateEndpointRuleConnectionState`.
* Add `RED_STATE` and `YELLOW_STATE` enum values for `com.databricks.sdk.service.vectorsearch.EndpointStatusState`.
* Change `destinations` field for `com.databricks.sdk.service.catalog.AccessRequestDestinations` to no longer be required.
* [Breaking] Change `destinations` field for `com.databricks.sdk.service.catalog.AccessRequestDestinations` to no longer be required.
* Change `tableNames` field for `com.databricks.sdk.service.jobs.TableUpdateTriggerConfiguration` to be required.
* [Breaking] Change `tableNames` field for `com.databricks.sdk.service.jobs.TableUpdateTriggerConfiguration` to be required.
* [Breaking] Change `onlineStoreConfig` field for `com.databricks.sdk.service.ml.MaterializedFeature` to type `com.databricks.sdk.service.ml.OnlineStoreConfig` class.


## Release v0.70.0 (2025-11-13)

### New Features and Improvements
* Increase maximum number of concurrent HTTP connections per Workspace from 2 to 20.

### Bug Fixes

* Fix HTTP 429 (Too Many Requests) responses to correctly return `TooManyRequests` exception instead of generic `DatabricksError`.


## Release v0.69.0 (2025-11-05)

### Bug Fixes

* Fix proxy SPNego authentication to respect krb5.conf canonicalization settings instead of forcing hostname canonicalization. The SDK now defers to the Kerberos library configuration for hostname resolution. **Migration note**: If you experience new Kerberos authentication failures with proxy servers after upgrading, verify that your `krb5.conf` canonicalization settings (`rdns` and `dns_canonicalize_hostname`) are correctly configured for your environment.

### API Changes
* Add `GOOGLE_ADS`, `TIKTOK_ADS`, `SALESFORCE_MARKETING_CLOUD`, `HUBSPOT`, `WORKDAY_HCM`, `GUIDEWIRE` and `ZENDESK` enum values for `com.databricks.sdk.service.pipelines.IngestionSourceType`.


## Release v0.68.0 (2025-10-30)

### Documentation

* Clarify behavior and expectation for method `CredentialsProvider.configure()` to return a new `HeaderFactory` instance on each invocation.

### API Changes
* Add `instanceProfileArn` field for `com.databricks.sdk.service.compute.InstancePoolAwsAttributes`.
* Add `continuous`, `sliding` and `tumbling` fields for `com.databricks.sdk.service.ml.TimeWindow`.
* Add `usagePolicyId` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Add `usagePolicyId` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Add `usagePolicyId` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
* Add `readFilesBytes` field for `com.databricks.sdk.service.sql.QueryMetrics`.
* Add `SELECT` enum value for `com.databricks.sdk.service.apps.AppManifestAppResourceUcSecurableSpecUcSecurablePermission`.
* Add `TABLE` enum value for `com.databricks.sdk.service.apps.AppManifestAppResourceUcSecurableSpecUcSecurableType`.
* Add `DECOMMISSION_STARTED` and `DECOMMISSION_ENDED` enum values for `com.databricks.sdk.service.compute.EventType`.
* Add `DBR_IMAGE_RESOLUTION_FAILURE` enum value for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Add `DBR_IMAGE_RESOLUTION_FAILURE` enum value for `com.databricks.sdk.service.sql.TerminationReasonCode`.
* [Breaking] Change `offlineStoreConfig` and `onlineStoreConfig` fields for `com.databricks.sdk.service.ml.MaterializedFeature` to no longer be required.
* Change `offlineStoreConfig` and `onlineStoreConfig` fields for `com.databricks.sdk.service.ml.MaterializedFeature` to no longer be required.
* [Breaking] Change `lifecycleState` field for `com.databricks.sdk.service.sql.AlertV2` to type `com.databricks.sdk.service.sql.AlertLifecycleState`.
* [Breaking] Remove `table` field for `com.databricks.sdk.service.jobs.TriggerSettings`.
* [Breaking] Remove `duration` and `offset` fields for `com.databricks.sdk.service.ml.TimeWindow`.


## Release v0.67.3 (2025-10-24)

### Security Vulnerabilities

* Bump com.google.protobuf:protobuf-java-util from 3.24.2 to 3.25.5.


## Release v0.67.2 (2025-10-23)

### Security Vulnerabilities

* Bump org.apache.maven.plugins:maven-archetype-plugin from 3.2.1 to 3.3.0.
* Bump com.google.protobuf:protobuf-java from 3.24.2 to 3.25.5. 

### API Changes
* Add `createMaterializedFeature()`, `deleteMaterializedFeature()`, `getMaterializedFeature()`, `listMaterializedFeatures()` and `updateMaterializedFeature()` methods for `workspaceClient.featureEngineering()` service.
* Add `filterCondition` field for `com.databricks.sdk.service.ml.Feature`.
* Change `displayName`, `evaluation`, `queryText`, `schedule` and `warehouseId` fields for `com.databricks.sdk.service.sql.AlertV2` to be required.
* [Breaking] Change `displayName`, `evaluation`, `queryText`, `schedule` and `warehouseId` fields for `com.databricks.sdk.service.sql.AlertV2` to be required.
* [Breaking] Change `comparisonOperator` and `source` fields for `com.databricks.sdk.service.sql.AlertV2Evaluation` to be required.
* Change `comparisonOperator` and `source` fields for `com.databricks.sdk.service.sql.AlertV2Evaluation` to be required.
* Change `name` field for `com.databricks.sdk.service.sql.AlertV2OperandColumn` to be required.
* [Breaking] Change `name` field for `com.databricks.sdk.service.sql.AlertV2OperandColumn` to be required.
* Change `quartzCronSchedule` and `timezoneId` fields for `com.databricks.sdk.service.sql.CronSchedule` to be required.
* [Breaking] Change `quartzCronSchedule` and `timezoneId` fields for `com.databricks.sdk.service.sql.CronSchedule` to be required.
* [Breaking] Remove `results` field for `com.databricks.sdk.service.sql.ListAlertsV2Response`.


## Release v0.67.1 (2025-10-22)

### New Features and Improvements

* Add a new config attribute `DATABRICKS_DISABLE_OAUTH_REFRESH_TOKEN` to disable requesting
  refresh tokens by default (by adding the `offline_access` scope) in OAuth exchanges. This 
  option does not remove the scope from the user provided scopes if present.


## Release v0.67.0 (2025-10-16)

### New Features and Improvements

* Add a new config attribute `DATABRICKS_DISABLE_RETRIES` to disable the 
  default retry mechanism.

### API Changes
* Add `absoluteSessionLifetimeInMinutes` and `enableSingleUseRefreshTokens` fields for `com.databricks.sdk.service.oauth2.TokenAccessPolicy`.
* Add `networkConnectivityConfigId` field for `com.databricks.sdk.service.provisioning.CreateWorkspaceRequest`.
* Add `OAUTH_MTLS` enum value for `com.databricks.sdk.service.catalog.CredentialType`.
* Add `NETWORK_CHECK_NIC_FAILURE_DUE_TO_MISCONFIG`, `NETWORK_CHECK_DNS_SERVER_FAILURE_DUE_TO_MISCONFIG`, `NETWORK_CHECK_STORAGE_FAILURE_DUE_TO_MISCONFIG`, `NETWORK_CHECK_METADATA_ENDPOINT_FAILURE_DUE_TO_MISCONFIG`, `NETWORK_CHECK_CONTROL_PLANE_FAILURE_DUE_TO_MISCONFIG` and `NETWORK_CHECK_MULTIPLE_COMPONENTS_FAILURE_DUE_TO_MISCONFIG` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Add `CREATING` and `CREATE_FAILED` enum values for `com.databricks.sdk.service.settings.NccPrivateEndpointRulePrivateLinkConnectionState`.
* Add `NETWORK_CHECK_NIC_FAILURE_DUE_TO_MISCONFIG`, `NETWORK_CHECK_DNS_SERVER_FAILURE_DUE_TO_MISCONFIG`, `NETWORK_CHECK_STORAGE_FAILURE_DUE_TO_MISCONFIG`, `NETWORK_CHECK_METADATA_ENDPOINT_FAILURE_DUE_TO_MISCONFIG`, `NETWORK_CHECK_CONTROL_PLANE_FAILURE_DUE_TO_MISCONFIG` and `NETWORK_CHECK_MULTIPLE_COMPONENTS_FAILURE_DUE_TO_MISCONFIG` enum values for `com.databricks.sdk.service.sql.TerminationReasonCode`.
* [Breaking] Remove `update()` method for `workspaceClient.recipientFederationPolicies()` service.


## Release v0.66.0 (2025-10-13)

### New Features and Improvements

* Add native support for Azure DevOps OIDC authentication.

### API Changes
* Add `com.databricks.sdk.service.dataquality` package.
* Add `workspaceClient.dataQuality()` service.
* Add `createUpdate()` and `getUpdate()` methods for `workspaceClient.apps()` service.
* Add `updateNotifications()` method for `workspaceClient.servingEndpoints()` service.
* Add `computeSize` field for `com.databricks.sdk.service.apps.App`.
* Add `genieSpace` field for `com.databricks.sdk.service.apps.AppResource`.
* Add `skipValidation` field for `com.databricks.sdk.service.catalog.AccountsCreateStorageCredential`.
* Add `skipValidation` field for `com.databricks.sdk.service.catalog.AccountsUpdateStorageCredential`.
* Add `aliases`, `browseOnly`, `createdAt`, `createdBy`, `fullName`, `metastoreId`, `owner`, `updatedAt` and `updatedBy` fields for `com.databricks.sdk.service.catalog.CreateRegisteredModelRequest`.
* Add `includeUnbound` field for `com.databricks.sdk.service.catalog.ListCatalogsRequest`.
* Add `includeUnbound` field for `com.databricks.sdk.service.catalog.ListCredentialsRequest`.
* Add `includeUnbound` field for `com.databricks.sdk.service.catalog.ListExternalLocationsRequest`.
* Add `includeUnbound` field for `com.databricks.sdk.service.catalog.ListStorageCredentialsRequest`.
* Add `catalogName`, `id`, `modelName` and `schemaName` fields for `com.databricks.sdk.service.catalog.RegisteredModelAlias`.
* Add `aliases`, `catalogName`, `createdAt`, `createdBy`, `id`, `metastoreId`, `modelName`, `modelVersionDependencies`, `runId`, `runWorkspaceId`, `schemaName`, `source`, `status`, `storageLocation`, `updatedAt` and `updatedBy` fields for `com.databricks.sdk.service.catalog.UpdateModelVersionRequest`.
* Add `aliases`, `browseOnly`, `catalogName`, `createdAt`, `createdBy`, `metastoreId`, `name`, `schemaName`, `storageLocation`, `updatedAt` and `updatedBy` fields for `com.databricks.sdk.service.catalog.UpdateRegisteredModelRequest`.
* Add `parameters` field for `com.databricks.sdk.service.dashboards.GenieQueryAttachment`.
* Add `databaseInstanceName` field for `com.databricks.sdk.service.database.CreateDatabaseInstanceRoleRequest`.
* Add `customTags`, `effectiveCustomTags`, `effectiveUsagePolicyId` and `usagePolicyId` fields for `com.databricks.sdk.service.database.DatabaseInstance`.
* Add `effectiveAttributes` and `instanceName` fields for `com.databricks.sdk.service.database.DatabaseInstanceRole`.
* Add `keyRegion` field for `com.databricks.sdk.service.provisioning.CreateAwsKeyInfo`.
* Add `roleArn` field for `com.databricks.sdk.service.provisioning.CreateStorageConfigurationRequest`.
* Add `computeMode` field for `com.databricks.sdk.service.provisioning.CreateWorkspaceRequest`.
* Add `azureKeyInfo` field for `com.databricks.sdk.service.provisioning.CustomerManagedKey`.
* [Breaking] Add `customerFacingPrivateAccessSettings` field for `com.databricks.sdk.service.provisioning.ReplacePrivateAccessSettingsRequest`.
* Add `roleArn` field for `com.databricks.sdk.service.provisioning.StorageConfiguration`.
* [Breaking] Add `customerFacingWorkspace` field for `com.databricks.sdk.service.provisioning.UpdateWorkspaceRequest`.
* Add `updateMask` field for `com.databricks.sdk.service.provisioning.UpdateWorkspaceRequest`.
* Add `computeMode`, `expectedWorkspaceStatus`, `network`, `networkConnectivityConfigId` and `storageMode` fields for `com.databricks.sdk.service.provisioning.Workspace`.
* Add `dependencyStorageLocations` field for `com.databricks.sdk.service.sharing.TableInternalAttributes`.
* Add `enableServerlessCompute` field for `com.databricks.sdk.service.sql.GetWorkspaceWarehouseConfigResponse`.
* Add `pageSize` and `pageToken` fields for `com.databricks.sdk.service.sql.ListWarehousesRequest`.
* Add `nextPageToken` field for `com.databricks.sdk.service.sql.ListWarehousesResponse`.
* Add `enableServerlessCompute` field for `com.databricks.sdk.service.sql.SetWorkspaceWarehouseConfigRequest`.
* Add `gitEmail` field for `com.databricks.sdk.service.workspace.CreateCredentialsRequest`.
* Add `gitEmail` field for `com.databricks.sdk.service.workspace.CreateCredentialsResponse`.
* Add `gitEmail` field for `com.databricks.sdk.service.workspace.CredentialInfo`.
* Add `gitEmail` field for `com.databricks.sdk.service.workspace.GetCredentialsResponse`.
* Add `gitEmail` field for `com.databricks.sdk.service.workspace.UpdateCredentialsRequest`.
* Add `MODEL_VERSION_STATUS_UNKNOWN` enum value for `com.databricks.sdk.service.catalog.ModelVersionInfoStatus`.
* Add `EXTERNAL_USE_SCHEMA` enum value for `com.databricks.sdk.service.catalog.Privilege`.
* Add `STREAM_NATIVE` enum value for `com.databricks.sdk.service.catalog.SystemType`.
* Add `K8S_ACTIVE_POD_QUOTA_EXCEEDED` and `CLOUD_ACCOUNT_POD_QUOTA_EXCEEDED` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Add `EXCEEDED_MAX_TOKEN_LENGTH_EXCEPTION`, `INTERNAL_CATALOG_ASSET_CREATION_ONGOING_EXCEPTION`, `INTERNAL_CATALOG_ASSET_CREATION_FAILED_EXCEPTION` and `INTERNAL_CATALOG_ASSET_CREATION_UNSUPPORTED_EXCEPTION` enum values for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* Add `ASSET_TYPE_MCP` enum value for `com.databricks.sdk.service.marketplace.AssetType`.
* Add `GERMANY_TISAX` enum value for `com.databricks.sdk.service.settings.ComplianceStandard`.
* Add `SSH_BOOTSTRAP_FAILURE`, `AWS_INACCESSIBLE_KMS_KEY_FAILURE`, `INIT_CONTAINER_NOT_FINISHED`, `SPARK_IMAGE_DOWNLOAD_THROTTLED`, `SPARK_IMAGE_NOT_FOUND`, `CLUSTER_OPERATION_THROTTLED`, `CLUSTER_OPERATION_TIMEOUT`, `SERVERLESS_LONG_RUNNING_TERMINATED`, `AZURE_PACKED_DEPLOYMENT_PARTIAL_FAILURE`, `INVALID_WORKER_IMAGE_FAILURE`, `WORKSPACE_UPDATE`, `INVALID_AWS_PARAMETER`, `DRIVER_OUT_OF_DISK`, `DRIVER_OUT_OF_MEMORY`, `DRIVER_LAUNCH_TIMEOUT`, `DRIVER_UNEXPECTED_FAILURE`, `UNEXPECTED_POD_RECREATION`, `GCP_INACCESSIBLE_KMS_KEY_FAILURE`, `GCP_KMS_KEY_PERMISSION_DENIED`, `DRIVER_EVICTION`, `USER_INITIATED_VM_TERMINATION`, `GCP_IAM_TIMEOUT`, `AWS_RESOURCE_QUOTA_EXCEEDED`, `CLOUD_ACCOUNT_SETUP_FAILURE`, `AWS_INVALID_KEY_PAIR`, `DRIVER_POD_CREATION_FAILURE`, `MAINTENANCE_MODE`, `INTERNAL_CAPACITY_FAILURE`, `EXECUTOR_POD_UNSCHEDULED`, `STORAGE_DOWNLOAD_FAILURE_SLOW`, `STORAGE_DOWNLOAD_FAILURE_THROTTLED`, `DYNAMIC_SPARK_CONF_SIZE_EXCEEDED`, `AWS_INSTANCE_PROFILE_UPDATE_FAILURE`, `INSTANCE_POOL_NOT_FOUND`, `INSTANCE_POOL_MAX_CAPACITY_REACHED`, `AWS_INVALID_KMS_KEY_STATE`, `GCP_INSUFFICIENT_CAPACITY`, `GCP_API_RATE_QUOTA_EXCEEDED`, `GCP_RESOURCE_QUOTA_EXCEEDED`, `GCP_IP_SPACE_EXHAUSTED`, `GCP_SERVICE_ACCOUNT_ACCESS_DENIED`, `GCP_SERVICE_ACCOUNT_NOT_FOUND`, `GCP_FORBIDDEN`, `GCP_NOT_FOUND`, `RESOURCE_USAGE_BLOCKED`, `DATA_ACCESS_CONFIG_CHANGED`, `ACCESS_TOKEN_FAILURE`, `INVALID_INSTANCE_PLACEMENT_PROTOCOL`, `BUDGET_POLICY_RESOLUTION_FAILURE`, `IN_PENALTY_BOX`, `DISASTER_RECOVERY_REPLICATION`, `BOOTSTRAP_TIMEOUT_DUE_TO_MISCONFIG`, `INSTANCE_UNREACHABLE_DUE_TO_MISCONFIG`, `STORAGE_DOWNLOAD_FAILURE_DUE_TO_MISCONFIG`, `CONTROL_PLANE_REQUEST_FAILURE_DUE_TO_MISCONFIG`, `CLOUD_PROVIDER_LAUNCH_FAILURE_DUE_TO_MISCONFIG`, `GCP_SUBNET_NOT_READY`, `CLOUD_OPERATION_CANCELLED`, `CLOUD_PROVIDER_INSTANCE_NOT_LAUNCHED`, `GCP_TRUSTED_IMAGE_PROJECTS_VIOLATED`, `BUDGET_POLICY_LIMIT_ENFORCEMENT_ACTIVATED`, `EOS_SPARK_IMAGE`, `NO_MATCHED_K8S`, `LAZY_ALLOCATION_TIMEOUT`, `DRIVER_NODE_UNREACHABLE`, `SECRET_CREATION_FAILURE`, `POD_SCHEDULING_FAILURE`, `POD_ASSIGNMENT_FAILURE`, `ALLOCATION_TIMEOUT`, `ALLOCATION_TIMEOUT_NO_UNALLOCATED_CLUSTERS`, `ALLOCATION_TIMEOUT_NO_MATCHED_CLUSTERS`, `ALLOCATION_TIMEOUT_NO_READY_CLUSTERS`, `ALLOCATION_TIMEOUT_NO_WARMED_UP_CLUSTERS`, `ALLOCATION_TIMEOUT_NODE_DAEMON_NOT_READY`, `ALLOCATION_TIMEOUT_NO_HEALTHY_CLUSTERS`, `NETVISOR_SETUP_TIMEOUT`, `NO_MATCHED_K8S_TESTING_TAG`, `CLOUD_PROVIDER_RESOURCE_STOCKOUT_DUE_TO_MISCONFIG`, `GKE_BASED_CLUSTER_TERMINATION`, `ALLOCATION_TIMEOUT_NO_HEALTHY_AND_WARMED_UP_CLUSTERS`, `DOCKER_INVALID_OS_EXCEPTION`, `DOCKER_CONTAINER_CREATION_EXCEPTION`, `DOCKER_IMAGE_TOO_LARGE_FOR_INSTANCE_EXCEPTION`, `DNS_RESOLUTION_ERROR`, `GCP_DENIED_BY_ORG_POLICY`, `SECRET_PERMISSION_DENIED`, `NETWORK_CHECK_NIC_FAILURE`, `NETWORK_CHECK_DNS_SERVER_FAILURE`, `NETWORK_CHECK_STORAGE_FAILURE`, `NETWORK_CHECK_METADATA_ENDPOINT_FAILURE`, `NETWORK_CHECK_CONTROL_PLANE_FAILURE`, `NETWORK_CHECK_MULTIPLE_COMPONENTS_FAILURE`, `DRIVER_UNHEALTHY`, `SECURITY_AGENTS_FAILED_INITIAL_VERIFICATION`, `DRIVER_DNS_RESOLUTION_FAILURE`, `NO_ACTIVATED_K8S`, `USAGE_POLICY_ENTITLEMENT_DENIED`, `NO_ACTIVATED_K8S_TESTING_TAG`, `K8S_ACTIVE_POD_QUOTA_EXCEEDED` and `CLOUD_ACCOUNT_POD_QUOTA_EXCEEDED` enum values for `com.databricks.sdk.service.sql.TerminationReasonCode`.
* [Breaking] Change `create()` method for `accountClient.accountMetastoreAssignments()` service to start returning `com.databricks.sdk.service.catalog.AccountsCreateMetastoreAssignmentResponse` class.
* [Breaking] Change `delete()` method for `accountClient.accountMetastoreAssignments()` service to start returning `com.databricks.sdk.service.catalog.AccountsDeleteMetastoreAssignmentResponse` class.
* [Breaking] Change `update()` method for `accountClient.accountMetastoreAssignments()` service to start returning `com.databricks.sdk.service.catalog.AccountsUpdateMetastoreAssignmentResponse` class.
* [Breaking] Change `create()` method for `accountClient.accountMetastores()` service to return `com.databricks.sdk.service.catalog.AccountsCreateMetastoreResponse` class.
* [Breaking] Change `delete()` method for `accountClient.accountMetastores()` service to start returning `com.databricks.sdk.service.catalog.AccountsDeleteMetastoreResponse` class.
* [Breaking] Change `get()` method for `accountClient.accountMetastores()` service to return `com.databricks.sdk.service.catalog.AccountsGetMetastoreResponse` class.
* [Breaking] Change `list()` method for `accountClient.accountMetastores()` service to return `com.databricks.sdk.service.catalog.AccountsListMetastoresResponse` class.
* [Breaking] Change `update()` method for `accountClient.accountMetastores()` service to return `com.databricks.sdk.service.catalog.AccountsUpdateMetastoreResponse` class.
* [Breaking] Change `create()` method for `accountClient.accountStorageCredentials()` service to return `com.databricks.sdk.service.catalog.AccountsCreateStorageCredentialInfo` class.
* [Breaking] Change `delete()` method for `accountClient.accountStorageCredentials()` service to start returning `com.databricks.sdk.service.catalog.AccountsDeleteStorageCredentialResponse` class.
* [Breaking] Change `update()` method for `accountClient.accountStorageCredentials()` service to return `com.databricks.sdk.service.catalog.AccountsUpdateStorageCredentialResponse` class.
* [Breaking] Change `create()` method for `workspaceClient.registeredModels()` service with new required argument order.
* [Breaking] Change `delete()` method for `accountClient.credentials()` service to start returning `com.databricks.sdk.service.provisioning.Credential` class.
* [Breaking] Change `delete()` method for `accountClient.encryptionKeys()` service to start returning `com.databricks.sdk.service.provisioning.CustomerManagedKey` class.
* [Breaking] Change `create()` method for `accountClient.networks()` service with new required argument order.
* [Breaking] Change `delete()` method for `accountClient.networks()` service to start returning `com.databricks.sdk.service.provisioning.Network` class.
* [Breaking] Change `create()` and `replace()` methods for `accountClient.privateAccess()` service with new required argument order.
* [Breaking] Change `delete()` and `replace()` methods for `accountClient.privateAccess()` service to start returning `com.databricks.sdk.service.provisioning.PrivateAccessSettings` class.
* [Breaking] Change `delete()` method for `accountClient.storage()` service to start returning `com.databricks.sdk.service.provisioning.StorageConfiguration` class.
* [Breaking] Change `create()` method for `accountClient.vpcEndpoints()` service with new required argument order.
* [Breaking] Change `delete()` method for `accountClient.vpcEndpoints()` service to start returning `com.databricks.sdk.service.provisioning.VpcEndpoint` class.
* [Breaking] Change `create()` and `update()` methods for `accountClient.workspaces()` service with new required argument order.
* [Breaking] Change `delete()` and `update()` methods for `accountClient.workspaces()` service to start returning `com.databricks.sdk.service.provisioning.Workspace` class.
* [Breaking] Change `executeStatement()` method for `workspaceClient.statementExecution()` service . Method path has changed.
* [Breaking] Change `metastoreInfo` field for `com.databricks.sdk.service.catalog.AccountsCreateMetastore` to type `com.databricks.sdk.service.catalog.CreateAccountsMetastore` class.
* [Breaking] Change `credentialInfo` field for `com.databricks.sdk.service.catalog.AccountsCreateStorageCredential` to type `com.databricks.sdk.service.catalog.CreateAccountsStorageCredential` class.
* [Breaking] Change `metastoreInfo` field for `com.databricks.sdk.service.catalog.AccountsUpdateMetastore` to type `com.databricks.sdk.service.catalog.UpdateAccountsMetastore` class.
* [Breaking] Change `credentialInfo` field for `com.databricks.sdk.service.catalog.AccountsUpdateStorageCredential` to type `com.databricks.sdk.service.catalog.UpdateAccountsStorageCredential` class.
* Change `catalogName`, `name` and `schemaName` fields for `com.databricks.sdk.service.catalog.CreateRegisteredModelRequest` to no longer be required.
* Change `name` field for `com.databricks.sdk.service.database.DatabaseInstanceRole` to be required.
* [Breaking] Change `name` field for `com.databricks.sdk.service.database.DatabaseInstanceRole` to be required.
* Change `networkName` field for `com.databricks.sdk.service.provisioning.CreateNetworkRequest` to no longer be required.
* Change `privateAccessSettingsName` and `region` fields for `com.databricks.sdk.service.provisioning.CreatePrivateAccessSettingsRequest` to no longer be required.
* Change `vpcEndpointName` field for `com.databricks.sdk.service.provisioning.CreateVpcEndpointRequest` to no longer be required.
* Change `workspaceName` field for `com.databricks.sdk.service.provisioning.CreateWorkspaceRequest` to no longer be required.
* [Breaking] Change `dataplaneRelay` and `restApi` fields for `com.databricks.sdk.service.provisioning.NetworkVpcEndpoints` to no longer be required.
* Change `dataplaneRelay` and `restApi` fields for `com.databricks.sdk.service.provisioning.NetworkVpcEndpoints` to no longer be required.
* [Breaking] Change waiter for `accountClient.workspaces().update()` method.
* [Breaking] Remove `browseOnly` field for `com.databricks.sdk.service.catalog.ModelVersionInfo`.
* [Breaking] Remove `jarDependencies` field for `com.databricks.sdk.service.compute.Environment`.
* [Breaking] Remove `isNoPublicIpEnabled` field for `com.databricks.sdk.service.provisioning.CreateWorkspaceRequest`.
* [Breaking] Remove `allowedVpcEndpointIds`, `privateAccessLevel`, `privateAccessSettingsName`, `publicAccessEnabled` and `region` fields for `com.databricks.sdk.service.provisioning.ReplacePrivateAccessSettingsRequest`.
* [Breaking] Remove `externalId` field for `com.databricks.sdk.service.provisioning.StsRole`.
* [Breaking] Remove `awsRegion`, `credentialsId`, `customTags`, `managedServicesCustomerManagedKeyId`, `networkConnectivityConfigId`, `networkId`, `privateAccessSettingsId`, `storageConfigurationId` and `storageCustomerManagedKeyId` fields for `com.databricks.sdk.service.provisioning.UpdateWorkspaceRequest`.
* [Breaking] Remove `externalCustomerInfo` and `isNoPublicIpEnabled` fields for `com.databricks.sdk.service.provisioning.Workspace`.
* [Breaking] Remove `STATUS_UNSPECIFIED` enum value for `com.databricks.sdk.service.sql.Status`.


## Release v0.65.0 (2025-09-25)

### Bug Fixes

* Fix OAuthClient to properly encode complex query parameters.

### API Changes
* Added `com.databricks.sdk.service.iamv2` package.
* Added `accountClient.accountGroupsV2()` service, `accountClient.accountServicePrincipalsV2()` service, `accountClient.accountUsersV2()` service, `workspaceClient.groupsV2()` service, `workspaceClient.servicePrincipalsV2()` service and `workspaceClient.usersV2()` service.
* Added `accountClient.accountIamV2()` service and `workspaceClient.workspaceIamV2()` service.
* Added `workspaceClient.featureEngineering()` service.
* Added `javaDependencies` field for `com.databricks.sdk.service.compute.Environment`.
* Added `followupQuestions` field for `com.databricks.sdk.service.dashboards.GenieAttachment`.
* Added `feedback` field for `com.databricks.sdk.service.dashboards.GenieMessage`.
* Added `comment` field for `com.databricks.sdk.service.dashboards.GenieSendMessageFeedbackRequest`.
* [Breaking] Added `rating` field for `com.databricks.sdk.service.dashboards.GenieSendMessageFeedbackRequest`.
* Added `effectiveCapacity`, `effectiveEnablePgNativeLogin` and `enablePgNativeLogin` fields for `com.databricks.sdk.service.database.DatabaseInstance`.
* Added `taskRetryMode` field for `com.databricks.sdk.service.jobs.Continuous`.
* Added `disabled` field for `com.databricks.sdk.service.jobs.Task`.
* Added `netsuiteJarPath` and `sourceConfigurations` fields for `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition`.
* Added `workdayReportParameters` field for `com.databricks.sdk.service.pipelines.TableSpecificConfig`.
* Added `appId`, `appIdSet`, `authSecret`, `authSecretSet`, `channelUrl`, `channelUrlSet`, `tenantId` and `tenantIdSet` fields for `com.databricks.sdk.service.settings.MicrosoftTeamsConfig`.
* Added `auxiliaryManagedLocation` field for `com.databricks.sdk.service.sharing.TableInternalAttributes`.
* Added `alerts` field for `com.databricks.sdk.service.sql.ListAlertsV2Response`.
* Added `createTime` and `updateTime` fields for `com.databricks.sdk.service.tags.TagPolicy`.
* Added `ensureRerankerCompatible` field for `com.databricks.sdk.service.vectorsearch.GetIndexRequest`.
* Added `reranker` field for `com.databricks.sdk.service.vectorsearch.QueryVectorIndexRequest`.
* Added `TABLE_DELTA_UNIFORM_ICEBERG_FOREIGN_DELTASHARING` enum value for `com.databricks.sdk.service.catalog.SecurableKind`.
* Added `NO_ACTIVATED_K8S` and `USAGE_POLICY_ENTITLEMENT_DENIED` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Added `INTERNAL_CATALOG_PATH_OVERLAP_EXCEPTION` and `INTERNAL_CATALOG_MISSING_UC_PATH_EXCEPTION` enum values for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* Added `FOREIGN_CATALOG` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Added `FOREIGN_ICEBERG_TABLE` enum value for `com.databricks.sdk.service.sharing.TableInternalAttributesSharedTableType`.
* [Breaking] Changed `createCleanRoomAssetReview()` method for `workspaceClient.cleanRoomAssets()` service with new required argument order.
* [Breaking] Changed `sendMessageFeedback()` method for `workspaceClient.genie()` service with new required argument order.
* [Breaking] Removed `feedbackRating` and `feedbackText` fields for `com.databricks.sdk.service.dashboards.GenieSendMessageFeedbackRequest`.
* [Breaking] Removed `disabled` field for `com.databricks.sdk.service.jobs.RunTask`.
* [Breaking] Removed `defaultDataSecurityMode` and `effectiveDefaultDataSecurityMode` fields for `com.databricks.sdk.service.settingsv2.Setting`.
* Added `listShares()` method for `workspaceClient.shares()` service.
* Added `suggestedQuestions` field for `com.databricks.sdk.service.dashboards.GenieAttachment`.
* Added `warehouseId` field for `com.databricks.sdk.service.dashboards.GenieSpace`.
* Added `PALANTIR` enum value for `com.databricks.sdk.service.catalog.ConnectionType`.
* Added `TABLE_METRIC_VIEW_DELTASHARING` and `TABLE_FOREIGN_PALANTIR` enum values for `com.databricks.sdk.service.catalog.SecurableKind`.
* Added `NO_ACTIVATED_K8S_TESTING_TAG` enum value for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Added `METRIC_VIEW` enum value for `com.databricks.sdk.service.sharing.TableInternalAttributesSharedTableType`.
* [Breaking] Removed `followupQuestions` field for `com.databricks.sdk.service.dashboards.GenieAttachment`.
* [Breaking] Removed `comment` field for `com.databricks.sdk.service.dashboards.GenieFeedback`.
* [Breaking] Removed `comment` field for `com.databricks.sdk.service.dashboards.GenieSendMessageFeedbackRequest`.


## Release v0.64.0 (2025-09-17)

### New Features and Improvements

* Add support for discovery URL for browser based authentication flow.


## Release v0.63.0 (2025-09-15)

### API Changes
* Added `workspaceClient.featureEngineering()` service.
* Added `javaDependencies` field for `com.databricks.sdk.service.compute.Environment`.
* Added `followupQuestions` field for `com.databricks.sdk.service.dashboards.GenieAttachment`.
* Added `effectiveCapacity` field for `com.databricks.sdk.service.database.DatabaseInstance`.
* Added `createTime` and `updateTime` fields for `com.databricks.sdk.service.tags.TagPolicy`.
* Added `TABLE_DELTA_UNIFORM_ICEBERG_FOREIGN_DELTASHARING` enum value for `com.databricks.sdk.service.catalog.SecurableKind`.
* Added `INTERNAL_CATALOG_PATH_OVERLAP_EXCEPTION` enum value for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* [Breaking] Changed `creationTime` field for `com.databricks.sdk.service.agentbricks.CustomLlm` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.agentbricks.UpdateCustomLlmRequest` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.apps.App` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.apps.AppDeployment` to type `String` class.
* [Breaking] Changed `timestamp` field for `com.databricks.sdk.service.catalog.ContinuousUpdateStatus` to type `String` class.
* [Breaking] Changed `eventTime` field for `com.databricks.sdk.service.catalog.ExternalLineageExternalMetadataInfo` to type `String` class.
* [Breaking] Changed `eventTime` field for `com.databricks.sdk.service.catalog.ExternalLineageFileInfo` to type `String` class.
* [Breaking] Changed `eventTime` field for `com.databricks.sdk.service.catalog.ExternalLineageModelVersionInfo` to type `String` class.
* [Breaking] Changed `eventTime` field for `com.databricks.sdk.service.catalog.ExternalLineageTableInfo` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.catalog.ExternalMetadata` to type `String` class.
* [Breaking] Changed `timestamp` field for `com.databricks.sdk.service.catalog.FailedStatus` to type `String` class.
* [Breaking] Changed `timestamp` field for `com.databricks.sdk.service.catalog.TriggeredUpdateStatus` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.catalog.UpdateAccessRequestDestinationsRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.catalog.UpdateEntityTagAssignmentRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.catalog.UpdateExternalLineageRelationshipRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.catalog.UpdateExternalMetadataRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.catalog.UpdatePolicyRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.compute.UpdateCluster` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.dashboards.Dashboard` to type `String` class.
* [Breaking] Changed `revisionCreateTime` field for `com.databricks.sdk.service.dashboards.PublishedDashboard` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.dashboards.Schedule` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.dashboards.Subscription` to type `String` class.
* [Breaking] Changed `expirationTime` field for `com.databricks.sdk.service.database.DatabaseCredential` to type `String` class.
* [Breaking] Changed `creationTime` field for `com.databricks.sdk.service.database.DatabaseInstance` to type `String` class.
* [Breaking] Changed `branchTime` field for `com.databricks.sdk.service.database.DatabaseInstanceRef` to type `String` class.
* [Breaking] Changed `deltaCommitTimestamp` field for `com.databricks.sdk.service.database.DeltaTableSyncInfo` to type `String` class.
* [Breaking] Changed `timestamp` field for `com.databricks.sdk.service.database.SyncedTableContinuousUpdateStatus` to type `String` class.
* [Breaking] Changed `timestamp` field for `com.databricks.sdk.service.database.SyncedTableFailedStatus` to type `String` class.
* [Breaking] Changed `syncEndTimestamp` and `syncStartTimestamp` fields for `com.databricks.sdk.service.database.SyncedTablePosition` to type `String` class.
* [Breaking] Changed `timestamp` field for `com.databricks.sdk.service.database.SyncedTableTriggeredUpdateStatus` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.database.UpdateDatabaseCatalogRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.database.UpdateDatabaseInstanceRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.database.UpdateSyncedDatabaseTableRequest` to type `String` class.
* [Breaking] Changed `creationTime` field for `com.databricks.sdk.service.ml.OnlineStore` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.ml.UpdateFeatureTagRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.ml.UpdateOnlineStoreRequest` to type `String` class.
* [Breaking] Changed `lifetime` field for `com.databricks.sdk.service.oauth2.CreateServicePrincipalSecretRequest` to type `String` class.
* [Breaking] Changed `expireTime` field for `com.databricks.sdk.service.oauth2.CreateServicePrincipalSecretResponse` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.oauth2.FederationPolicy` to type `String` class.
* [Breaking] Changed `expireTime` field for `com.databricks.sdk.service.oauth2.SecretInfo` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.oauth2.UpdateAccountFederationPolicyRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.oauth2.UpdateServicePrincipalFederationPolicyRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateAccountIpAccessEnableRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateAibiDashboardEmbeddingAccessPolicySettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateAibiDashboardEmbeddingApprovedDomainsSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateAutomaticClusterUpdateSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateComplianceSecurityProfileSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateCspEnablementAccountSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateDashboardEmailSubscriptionsRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateDefaultNamespaceSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateDefaultWarehouseIdRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateDisableLegacyAccessRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateDisableLegacyDbfsRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateDisableLegacyFeaturesRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateEnableExportNotebookRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateEnableNotebookTableClipboardRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateEnableResultsDownloadingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateEnhancedSecurityMonitoringSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateEsmEnablementAccountSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateLlmProxyPartnerPoweredAccountRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateLlmProxyPartnerPoweredEnforceRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateLlmProxyPartnerPoweredWorkspaceRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.settings.UpdateNccPrivateEndpointRuleRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdatePersonalComputeSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateRestrictWorkspaceAdminsSettingRequest` to type `String` class.
* [Breaking] Changed `fieldMask` field for `com.databricks.sdk.service.settings.UpdateSqlResultsDownloadRequest` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.sharing.FederationPolicy` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.sharing.UpdateFederationPolicyRequest` to type `String` class.
* [Breaking] Changed `createTime`, `triggerTime` and `updateTime` fields for `com.databricks.sdk.service.sql.Alert` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.sql.AlertV2` to type `String` class.
* [Breaking] Changed `lastEvaluatedAt` field for `com.databricks.sdk.service.sql.AlertV2Evaluation` to type `String` class.
* [Breaking] Changed `createTime`, `triggerTime` and `updateTime` fields for `com.databricks.sdk.service.sql.ListAlertsResponseAlert` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.sql.ListQueryObjectsResponseQuery` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.sql.Query` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.sql.UpdateAlertRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.sql.UpdateAlertV2Request` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.sql.UpdateQueryRequest` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.sql.UpdateVisualizationRequest` to type `String` class.
* [Breaking] Changed `createTime` and `updateTime` fields for `com.databricks.sdk.service.sql.Visualization` to type `String` class.
* [Breaking] Changed `updateMask` field for `com.databricks.sdk.service.tags.UpdateTagPolicyRequest` to type `String` class.
* [Breaking] Removed `defaultDataSecurityMode` and `effectiveDefaultDataSecurityMode` fields for `com.databricks.sdk.service.settingsv2.Setting`.


## Release v0.62.0 (2025-09-08)

### API Changes
* Added `com.databricks.sdk.service.iamv2` package.
* Added `accountClient.accountIamV2()` service and `workspaceClient.workspaceIamV2()` service.
* Added `feedback` field for `com.databricks.sdk.service.dashboards.GenieMessage`.
* Added `disabled` field for `com.databricks.sdk.service.jobs.Task`.
* Added `auxiliaryManagedLocation` field for `com.databricks.sdk.service.sharing.TableInternalAttributes`.
* Added `alerts` field for `com.databricks.sdk.service.sql.ListAlertsV2Response`.
* Added `NO_ACTIVATED_K8S` and `USAGE_POLICY_ENTITLEMENT_DENIED` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Added `FOREIGN_CATALOG` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Added `FOREIGN_ICEBERG_TABLE` enum value for `com.databricks.sdk.service.sharing.TableInternalAttributesSharedTableType`.
* [Breaking] Removed `disabled` field for `com.databricks.sdk.service.jobs.RunTask`.


## Release v0.61.0 (2025-09-01)

### Bug Fixes

* Fixed `selectSparkVersion()` method to use contains() instead of equals() for spark version matching.

### API Changes
* Added `comment` field for `com.databricks.sdk.service.dashboards.GenieSendMessageFeedbackRequest`.
* [Breaking] Added `rating` field for `com.databricks.sdk.service.dashboards.GenieSendMessageFeedbackRequest`.
* Added `effectiveEnablePgNativeLogin` and `enablePgNativeLogin` fields for `com.databricks.sdk.service.database.DatabaseInstance`.
* Added `taskRetryMode` field for `com.databricks.sdk.service.jobs.Continuous`.
* Added `sourceConfigurations` field for `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition`.
* Added `appId`, `appIdSet`, `authSecret`, `authSecretSet`, `channelUrl`, `channelUrlSet`, `tenantId` and `tenantIdSet` fields for `com.databricks.sdk.service.settings.MicrosoftTeamsConfig`.
* Added `ensureRerankerCompatible` field for `com.databricks.sdk.service.vectorsearch.GetIndexRequest`.
* Added `reranker` field for `com.databricks.sdk.service.vectorsearch.QueryVectorIndexRequest`.
* [Breaking] Changed `createCleanRoomAssetReview()` method for `workspaceClient.cleanRoomAssets()` service with new required argument order.
* [Breaking] Changed `sendMessageFeedback()` method for `workspaceClient.genie()` service with new required argument order.
* Changed `notebookReview` field for `com.databricks.sdk.service.cleanrooms.CreateCleanRoomAssetReviewRequest` to no longer be required.
* [Breaking] Changed `features` field for `com.databricks.sdk.service.ml.FeatureList` to type List<`com.databricks.sdk.service.ml.LinkedFeature`>.
* [Breaking] Removed `feedbackRating` and `feedbackText` fields for `com.databricks.sdk.service.dashboards.GenieSendMessageFeedbackRequest`.


## Release v0.60.0 (2025-08-20)

### New Features and Improvements
- Azure Service Principal credential provider can now automatically discover tenant ID when not explicitly provided

### Bug Fixes

- [Breaking] `DatabricksError` now correctly exposes all Databricks error details types. This change is a breaking change for users depending on the `ErrorDetail` class. The same information can be accessed from `ErrorDetails.errorInfo`.

### API Changes
* Added `com.databricks.sdk.service.settingsv2` and `com.databricks.sdk.service.tags` packages.
* Added `workspaceClient.appsSettings()` service.
* Added `workspaceClient.entityTagAssignments()` service and `workspaceClient.rfa()` service.
* Added `accountClient.accountSettingsV2()` service and `workspaceClient.workspaceSettingsV2()` service.
* Added `workspaceClient.tagPolicies()` service.
* Added `deleteConversationMessage()`, `listConversationMessages()` and `sendMessageFeedback()` methods for `workspaceClient.genie()` service.
* Added `includeAll` field for `com.databricks.sdk.service.dashboards.GenieListConversationsRequest`.
* Added `effectiveUsagePolicyId` field for `com.databricks.sdk.service.jobs.BaseJob`.
* Added `effectiveUsagePolicyId` field for `com.databricks.sdk.service.jobs.BaseRun`.
* Added `effectiveUsagePolicyId` field for `com.databricks.sdk.service.jobs.Job`.
* Added `effectiveUsagePolicyId` field for `com.databricks.sdk.service.jobs.Run`.
* Added `tokens` field for `com.databricks.sdk.service.serving.AiGatewayRateLimit`.
* Added `usagePolicyId` field for `com.databricks.sdk.service.serving.ServingEndpoint`.
* Added `effectiveRunAs` and `runAs` fields for `com.databricks.sdk.service.sql.AlertV2`.
* Added `cacheQueryId` field for `com.databricks.sdk.service.sql.QueryInfo`.
* Added `modelEndpointNameForQuery` field for `com.databricks.sdk.service.vectorsearch.EmbeddingSourceColumn`.
* [Breaking] Removed `environmentSettings` field for `com.databricks.sdk.service.catalog.ConnectionInfo`.
* [Breaking] Removed `environmentSettings` field for `com.databricks.sdk.service.catalog.CreateConnection`.
* [Breaking] Removed `environmentSettings` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
* [Breaking] Removed `comment`, `displayName` and `tags` fields for `com.databricks.sdk.service.sharing.Share`.


## Release v0.59.0 (2025-08-13)

### New Features and Improvements

* Add option to add a timeout for browser confirmation in the U2M authentication flow.

### Bug Fixes

* User provided scopes are now properly propagated in OAuth flows.
* [Warning] Correctly defaults to scope `all-apis` (instead of `clusters sql`) in U2M if no scopes are provided by the users. This change aligns the Java SDK logic with the Python and Go SDK logic.

### API Changes
* Added `workspaceClient.policies()` service and `workspaceClient.temporaryPathCredentials()` service.
* Added `create()` method for `workspaceClient.tables()` service.
* Added `listDatabaseCatalogs()`, `listSyncedDatabaseTables()`, `updateDatabaseCatalog()` and `updateSyncedDatabaseTable()` methods for `workspaceClient.database()` service.
* Added `firstOnDemand` field for `com.databricks.sdk.service.compute.GcpAttributes`.
* Added `usagePolicyId` field for `com.databricks.sdk.service.jobs.CreateJob`.
* Added `usagePolicyId` field for `com.databricks.sdk.service.jobs.JobSettings`.
* Added `usagePolicyId` field for `com.databricks.sdk.service.jobs.SubmitRun`.
* Added `clientRequestId` and `usageContext` fields for `com.databricks.sdk.service.serving.QueryEndpointInput`.
* Added `channelId`, `channelIdSet`, `oauthToken` and `oauthTokenSet` fields for `com.databricks.sdk.service.settings.SlackConfig`.
* Added `SNAPSHOT` enum value for `com.databricks.sdk.service.ml.PublishSpecPublishMode`.
* [Breaking] Changed `publishMode` field for `com.databricks.sdk.service.ml.PublishSpec` to be required.


## Release v0.58.0 (2025-08-06)

### API Changes
* Added `statementIdSignature` field for `com.databricks.sdk.service.dashboards.Result`.
* Added `effectiveDatabaseInstanceName` and `effectiveLogicalDatabaseName` fields for `com.databricks.sdk.service.database.SyncedDatabaseTable`.
* Added `table` field for `com.databricks.sdk.service.jobs.TriggerStateProto`.
* Added `emailNotifications` field for `com.databricks.sdk.service.serving.CreatePtEndpointRequest`.
* Added `emailNotifications` field for `com.databricks.sdk.service.serving.CreateServingEndpoint`.
* Added `emailNotifications` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
* [Breaking] Changed `list()` method for `workspaceClient.consumerProviders()` service . New request type is `com.databricks.sdk.service.marketplace.ListConsumerProvidersRequest` class.
* [Breaking] Changed `create()` method for `accountClient.privateAccess()` service . New request type is `com.databricks.sdk.service.provisioning.CreatePrivateAccessSettingsRequest` class.
* [Breaking] Changed `create()` method for `accountClient.privateAccess()` service with new required argument order.
* [Breaking] Changed `replace()` method for `accountClient.privateAccess()` service . New request type is `com.databricks.sdk.service.provisioning.ReplacePrivateAccessSettingsRequest` class.
* [Breaking] Removed `isFeatured` field for `com.databricks.sdk.service.marketplace.ListProvidersRequest`.


## Release v0.57.0 (2025-07-31)

### API Changes
* Added `share` field for `com.databricks.sdk.service.sharing.ListProviderShareAssetsResponse`.
* Added `projectedRemainingWallclockTimeMs` field for `com.databricks.sdk.service.sql.QueryMetrics`.
* Added `MESSAGE_ATTACHMENT_TOO_LONG_ERROR` enum value for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* Added `MASK` enum value for `com.databricks.sdk.service.serving.AiGatewayGuardrailPiiBehaviorBehavior`.
* [Breaking] Added waiter for `workspaceClient.cleanRooms().create()` method.
* [Breaking] Added waiter for `workspaceClient.database().createDatabaseInstance()` method.


## Release v0.56.0 (2025-07-24)

### Bug Fixes
- [BREAKING] Removed shortcut methods for POST/PUT/PATCH operations.
These methods did not accept request bodies, making it impossible to 
specify which fields to update or create. If you depend on these methods, 
use the corresponding methods that accept full request objects instead. 

### API Changes
* Added `com.databricks.sdk.service.agentbricks` package.
* Added `workspaceClient.cleanRoomAssetRevisions()` service and `workspaceClient.cleanRoomAutoApprovalRules()` service.
* Added `createCleanRoomAssetReview()` method for `workspaceClient.cleanRoomAssets()` service.
* Added `latestMonitorFailureMsg` field for `com.databricks.sdk.service.catalog.CreateMonitor`.
* Added `latestMonitorFailureMsg` field for `com.databricks.sdk.service.catalog.UpdateMonitor`.
* Added `provisioningPhase` field for `com.databricks.sdk.service.database.SyncedTablePipelineProgress`.
* Added `UNSPECIFIED` enum value for `com.databricks.sdk.service.catalog.MonitorCronSchedulePauseStatus`.
* Added `UNKNOWN` enum value for `com.databricks.sdk.service.catalog.MonitorRefreshInfoState`.
* Added `UNKNOWN_TRIGGER` enum value for `com.databricks.sdk.service.catalog.MonitorRefreshInfoTrigger`.
* Added `REDSHIFT` and `SQLDW` enum values for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Added `GERMANY_C5` enum value for `com.databricks.sdk.service.settings.ComplianceStandard`.
* [Breaking] Changed `cancelRefresh()` method for `workspaceClient.qualityMonitors()` service to start returning `com.databricks.sdk.service.catalog.CancelRefreshResponse`.
* [Breaking] Changed `create()` method for `workspaceClient.qualityMonitors()` service with new required argument order.
* [Breaking] Changed `delete()` method for `workspaceClient.qualityMonitors()` service to start returning `com.databricks.sdk.service.catalog.DeleteMonitorResponse`.
* [Breaking] Changed `refreshId` field for `com.databricks.sdk.service.catalog.CancelRefreshRequest` to type `Integer` class.
* [Breaking] Changed `refreshId` field for `com.databricks.sdk.service.catalog.GetRefreshRequest` to type `Integer` class.
* [Breaking] Changed `monitorVersion` field for `com.databricks.sdk.service.catalog.MonitorInfo` to type `Integer` class.
* Changed `outputSchemaName` field for `com.databricks.sdk.service.catalog.MonitorInfo` to be required.
* [Breaking] Changed `assetType` and `name` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomAsset` to be required.
* Changed `assetType` and `name` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomAsset` to be required.
* Changed `localName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetForeignTableLocalDetails` to be required.
* [Breaking] Changed `localName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetForeignTableLocalDetails` to be required.
* [Breaking] Changed `notebookContent` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetNotebook` to be required.
* Changed `notebookContent` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetNotebook` to be required.
* Changed `localName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetTableLocalDetails` to be required.
* [Breaking] Changed `localName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetTableLocalDetails` to be required.
* Changed `localName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetViewLocalDetails` to be required.
* [Breaking] Changed `localName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetViewLocalDetails` to be required.
* Changed `localName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetVolumeLocalDetails` to be required.
* [Breaking] Changed `localName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetVolumeLocalDetails` to be required.
* [Breaking] Removed `com.databricks.sdk.service.aibuilder` package.


## Release v0.55.0 (2025-07-17)

### New Features and Improvements
* Enabled asynchronous token refreshes by default. A new `disable_async_token_refresh` configuration option has been added to allow disabling this feature if necessary.
  To disable asynchronous token refresh, set the environment variable `DATABRICKS_DISABLE_ASYNC_TOKEN_REFRESH=true` or configure it within your configuration object.
  The previous `DATABRICKS_ENABLE_EXPERIMENTAL_ASYNC_TOKEN_REFRESH` option has been removed as asynchronous refresh is now the default behavior.

### Internal Changes

* The route-optimized query method now returns a descriptive error instead of a NullPointerException when called on a non-optimized endpoint.

### API Changes

* Added `workspaceClient.aiBuilder()` service.
* Added `workspaceClient.featureStore()` service and `workspaceClient.materializedFeatures()` service.
* Added `deleteConversation()`, `listConversations()` and `trashSpace()` methods for `workspaceClient.genie()` service.
* Added `createDatabaseInstanceRole()`, `deleteDatabaseInstanceRole()`, `getDatabaseInstanceRole()` and `listDatabaseInstanceRoles()` methods for `workspaceClient.database()` service.
* Added `connection` and `credential` fields for `com.databricks.sdk.service.catalog.Dependency`.
* Added `rely` field for `com.databricks.sdk.service.catalog.ForeignKeyConstraint`.
* Added `rely` field for `com.databricks.sdk.service.catalog.PrimaryKeyConstraint`.
* Added `securableKindManifest` field for `com.databricks.sdk.service.catalog.TableInfo`.
* Added `securableKindManifest` field for `com.databricks.sdk.service.catalog.TableSummary`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.ClusterAttributes`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.ClusterDetails`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.ClusterSpec`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.CreateCluster`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.CreateInstancePool`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.EditCluster`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.EditInstancePool`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.GetInstancePool`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.InstancePoolAndStats`.
* Added `remoteDiskThroughput` and `totalInitialRemoteDiskSize` fields for `com.databricks.sdk.service.compute.UpdateClusterResource`.
* Added `expirationTime` field for `com.databricks.sdk.service.database.DatabaseCredential`.
* Added `childInstanceRefs`, `effectiveEnableReadableSecondaries`, `effectiveNodeCount`, `effectiveRetentionWindowInDays`, `effectiveStopped`, `enableReadableSecondaries`, `nodeCount`, `parentInstanceRef`, `readOnlyDns` and `retentionWindowInDays` fields for `com.databricks.sdk.service.database.DatabaseInstance`.
* Added `existingPipelineId` field for `com.databricks.sdk.service.database.SyncedTableSpec`.
* Added `lastSync` and `pipelineId` fields for `com.databricks.sdk.service.database.SyncedTableStatus`.
* Added `dbtPlatformOutput` field for `com.databricks.sdk.service.jobs.RunOutput`.
* Added `dbtPlatformTask` field for `com.databricks.sdk.service.jobs.RunTask`.
* Added `dbtPlatformTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Added `dbtPlatformTask` field for `com.databricks.sdk.service.jobs.Task`.
* Added `environment` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Added `environment` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Added `environment` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
* Added `description` field for `com.databricks.sdk.service.serving.CreateServingEndpoint`.
* Added `servedEntityName` field for `com.databricks.sdk.service.serving.Route`.
* Added `description` field for `com.databricks.sdk.service.serving.ServingEndpoint`.
* Added `description` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
* Added `DATABRICKS_ROW_STORE_FORMAT`, `DELTA_UNIFORM_HUDI`, `DELTA_UNIFORM_ICEBERG`, `HIVE`, `ICEBERG`, `MONGODB_FORMAT`, `ORACLE_FORMAT`, `SALESFORCE_DATA_CLOUD_FORMAT` and `TERADATA_FORMAT` enum values for `com.databricks.sdk.service.catalog.DataSourceFormat`.
* Added `METRIC_VIEW` enum value for `com.databricks.sdk.service.catalog.TableType`.
* Added `R` enum value for `com.databricks.sdk.service.compute.Language`.
* Added `CANCELLED`, `ERROR`, `QUEUED`, `RUNNING`, `STARTING` and `SUCCESS` enum values for `com.databricks.sdk.service.jobs.DbtPlatformRunStatus`.
* Added `CONTINUOUS` and `CONTINUOUS_RESTART` enum values for `com.databricks.sdk.service.jobs.TriggerType`.
* Added `APPEND_ONLY` enum value for `com.databricks.sdk.service.pipelines.TableSpecificConfigScdType`.
* [Breaking] Changed `update()` method for `workspaceClient.dashboardWidgets()` service . New request type is `com.databricks.sdk.service.sql.UpdateWidgetRequest` class.
* [Breaking] Changed `create()` method for `workspaceClient.queryVisualizationsLegacy()` service with new required argument order.
* [Breaking] Changed `status` field for `com.databricks.sdk.service.jobs.DbtCloudJobRunStep` to type `com.databricks.sdk.service.jobs.DbtPlatformRunStatus` class.
* Changed `servedModelName` field for `com.databricks.sdk.service.serving.Route` to no longer be required.
* [Breaking] Changed `servedModelName` field for `com.databricks.sdk.service.serving.Route` to no longer be required.
* [Breaking] Removed `workspaceClient.customLlms()` service.
* [Breaking] Removed `generateDownloadFullQueryResult()` and `getDownloadFullQueryResult()` methods for `workspaceClient.genie()` service.
* [Breaking] Removed `includeDeltaMetadata` field for `com.databricks.sdk.service.catalog.ListTablesRequest`.
* [Breaking] Removed `tableServingUrl` field for `com.databricks.sdk.service.database.DatabaseTable`.
* [Breaking] Removed `tableServingUrl` field for `com.databricks.sdk.service.database.SyncedDatabaseTable`.
* [Breaking] Removed `pipelineId` field for `com.databricks.sdk.service.database.SyncedTableSpec`.
* [Breaking] Removed `UNKNOWN_CATALOG_TYPE` enum value for `com.databricks.sdk.service.catalog.CatalogType`.
* [Breaking] Removed `HIVE_CUSTOM` and `HIVE_SERDE` enum values for `com.databricks.sdk.service.catalog.DataSourceFormat`.
* [Breaking] Removed `UNKNOWN_SECURABLE_TYPE` enum value for `com.databricks.sdk.service.catalog.SecurableType`.
* [Breaking] Removed `CANCELLED`, `ERROR`, `QUEUED`, `RUNNING`, `STARTING` and `SUCCESS` enum values for `com.databricks.sdk.service.jobs.DbtCloudRunStatus`.
* Added `workspaceClient.externalLineage()` service and `workspaceClient.externalMetadata()` service.
* Added `workspaceClient.defaultWarehouseId()` service.
* Added `claims` field for `com.databricks.sdk.service.database.GenerateDatabaseCredentialRequest`.
* Added `activity` field for `com.databricks.sdk.service.ml.DeleteTransitionRequestResponse`.
* Added `maxResults` field for `com.databricks.sdk.service.ml.ListWebhooksRequest`.
* Added `body` and `statusCode` fields for `com.databricks.sdk.service.ml.TestRegistryWebhookResponse`.
* Added `modelVersionDatabricks` field for `com.databricks.sdk.service.ml.TransitionStageResponse`.
* Added `registeredModel` field for `com.databricks.sdk.service.ml.UpdateModelResponse`.
* Added `modelVersion` field for `com.databricks.sdk.service.ml.UpdateModelVersionResponse`.
* Added `webhook` field for `com.databricks.sdk.service.ml.UpdateWebhookResponse`.
* Added `runAs` field for `com.databricks.sdk.service.pipelines.GetPipelineResponse`.
* Added `principal` field for `com.databricks.sdk.service.serving.AiGatewayRateLimit`.
* Added `ANY_STATIC_CREDENTIAL` enum value for `com.databricks.sdk.service.catalog.CredentialType`.
* Added `TABLE_DELTA_ICEBERG_DELTASHARING` enum value for `com.databricks.sdk.service.catalog.SecurableKind`.
* Added `SECURITY_AGENTS_FAILED_INITIAL_VERIFICATION` enum value for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Added `CAN_CREATE_REGISTERED_MODEL` enum value for `com.databricks.sdk.service.ml.PermissionLevel`.
* Added `BIGQUERY` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Added `SERVICE_PRINCIPAL` and `USER_GROUP` enum values for `com.databricks.sdk.service.serving.AiGatewayRateLimitKey`.
* Added `DELTA_ICEBERG_TABLE` enum value for `com.databricks.sdk.service.sharing.TableInternalAttributesSharedTableType`.
* [Breaking] Changed `deleteTransitionRequest()`, `updateModel()`, `updateModelVersion()` and `updateWebhook()` methods for `workspaceClient.modelRegistry()` service return type to become non-empty.
* [Breaking] Changed `deleteWebhook()` method for `workspaceClient.modelRegistry()` service with new required argument order.
* [Breaking] Changed `fromStage` and `toStage` fields for `com.databricks.sdk.service.ml.Activity` to type `String` class.
* [Breaking] Changed `stage` field for `com.databricks.sdk.service.ml.ApproveTransitionRequest` to type `String` class.
* [Breaking] Changed `stage` field for `com.databricks.sdk.service.ml.CreateTransitionRequest` to type `String` class.
* [Breaking] Changed `stage` field for `com.databricks.sdk.service.ml.DeleteTransitionRequestRequest` to type `String` class.
* [Breaking] Changed `id` field for `com.databricks.sdk.service.ml.DeleteWebhookRequest` to be required.
* [Breaking] Changed `key` field for `com.databricks.sdk.service.ml.FeatureTag` to be required.
* Changed `key` field for `com.databricks.sdk.service.ml.FeatureTag` to be required.
* [Breaking] Changed `capacity` field for `com.databricks.sdk.service.ml.OnlineStore` to be required.
* Changed `capacity` field for `com.databricks.sdk.service.ml.OnlineStore` to be required.
* [Breaking] Changed `onlineTableName` field for `com.databricks.sdk.service.ml.PublishSpec` to be required.
* [Breaking] Changed `stage` field for `com.databricks.sdk.service.ml.RejectTransitionRequest` to type `String` class.
* [Breaking] Changed `stage` field for `com.databricks.sdk.service.ml.TransitionModelVersionStageDatabricks` to type `String` class.
* [Breaking] Changed `toStage` field for `com.databricks.sdk.service.ml.TransitionRequest` to type `String` class.
* [Breaking] Removed `allowedOptions` and `requiredOptions` fields for `com.databricks.sdk.service.catalog.SecurableKindManifest`.
* [Breaking] Removed `webhook` field for `com.databricks.sdk.service.ml.TestRegistryWebhookResponse`.
* [Breaking] Removed `modelVersion` field for `com.databricks.sdk.service.ml.TransitionStageResponse`.
* [Breaking] Removed `ARCHIVED`, `NONE`, `PRODUCTION` and `STAGING` enum values for `com.databricks.sdk.service.ml.DeleteTransitionRequestStage`.
* [Breaking] Removed `ARCHIVED`, `NONE`, `PRODUCTION` and `STAGING` enum values for `com.databricks.sdk.service.ml.Stage`.
* Added `workspaceClient.servicePrincipalSecretsProxy()` service.
* Added `database` field for `com.databricks.sdk.service.apps.AppResource`.
* Added `environmentSettings` field for `com.databricks.sdk.service.catalog.ConnectionInfo`.
* Added `environmentSettings` field for `com.databricks.sdk.service.catalog.CreateConnection`.
* Added `environmentSettings` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
* Added `readReplicaCount` field for `com.databricks.sdk.service.ml.OnlineStore`.
* Added `pageSize` field for `com.databricks.sdk.service.oauth2.ListServicePrincipalSecretsRequest`.
* Added `queryBasedConnectorConfig` field for `com.databricks.sdk.service.pipelines.TableSpecificConfig`.
* Added `projectedRemainingTaskTotalTimeMs`, `remainingTaskCount`, `runnableTasks` and `workToBeDone` fields for `com.databricks.sdk.service.sql.QueryMetrics`.
* Added `isDefaultForProvider` and `name` fields for `com.databricks.sdk.service.workspace.CreateCredentialsRequest`.
* Added `isDefaultForProvider` and `name` fields for `com.databricks.sdk.service.workspace.CreateCredentialsResponse`.
* Added `isDefaultForProvider` and `name` fields for `com.databricks.sdk.service.workspace.CredentialInfo`.
* Added `isDefaultForProvider` and `name` fields for `com.databricks.sdk.service.workspace.GetCredentialsResponse`.
* Added `isDefaultForProvider` and `name` fields for `com.databricks.sdk.service.workspace.UpdateCredentialsRequest`.
* Added `DATABRICKS` enum value for `com.databricks.sdk.service.catalog.SystemType`.
* Added `DRIVER_DNS_RESOLUTION_FAILURE` enum value for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Added `CONFLUENCE` and `META_MARKETING` enum values for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* [Breaking] Changed `delete()` method for `workspaceClient.tableConstraints()` service to start returning `com.databricks.sdk.service.catalog.DeleteTableConstraintResponse`.
* [Breaking] Changed `servicePrincipalId` field for `com.databricks.sdk.service.oauth2.CreateServicePrincipalSecretRequest` to type `String` class.
* [Breaking] Changed `servicePrincipalId` field for `com.databricks.sdk.service.oauth2.DeleteServicePrincipalSecretRequest` to type `String` class.
* [Breaking] Changed `servicePrincipalId` field for `com.databricks.sdk.service.oauth2.ListServicePrincipalSecretsRequest` to type `String` class.
* Changed `calls` field for `com.databricks.sdk.service.serving.AiGatewayRateLimit` to no longer be required.
* [Breaking] Changed `calls` field for `com.databricks.sdk.service.serving.AiGatewayRateLimit` to no longer be required.
* [Breaking] Removed `create()` method for `workspaceClient.dashboards()` service.
* [Breaking] Removed `range` and `ifUnmodifiedSince` fields for `com.databricks.sdk.service.files.DownloadRequest`.
* [Breaking] Removed `range` and `ifUnmodifiedSince` fields for `com.databricks.sdk.service.files.GetMetadataRequest`.


## Release v0.54.0 (2025-06-18)

### New Features and Improvements
* [Experimental] Add support for asynchronous token refresh ([#464](https://github.com/databricks/databricks-sdk-java/pull/465)).
  Enable this feature by setting the environment variable:
  ```bash
  export DATABRICKS_ENABLE_EXPERIMENTAL_ASYNC_TOKEN_REFRESH=true
  ```
  Note: This feature and its configuration are experimental and may be removed in future releases.


## Release v0.53.0 (2025-06-05)

### API Changes
* Added `com.databricks.sdk.service.aibuilder`, `com.databricks.sdk.service.database` and `com.databricks.sdk.service.qualitymonitorv2` packages.
* Added `workspaceClient.customLlms()` service.
* Added `workspaceClient.database()` service.
* Added `workspaceClient.qualityMonitorV2()` service.
* Added `updatePrivateEndpointRule()` method for `accountClient.networkConnectivity()` service.
* Added `listSpaces()` method for `workspaceClient.genie()` service.
* Added `pageToken` field for `com.databricks.sdk.service.billing.ListLogDeliveryRequest`.
* Added `nextPageToken` field for `com.databricks.sdk.service.billing.WrappedLogDeliveryConfigurations`.
* Added `nextPageToken` field for `com.databricks.sdk.service.catalog.EffectivePermissionsList`.
* Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.catalog.GetEffectiveRequest`.
* Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.catalog.GetGrantRequest`.
* Added `nextPageToken` field for `com.databricks.sdk.service.catalog.ListMetastoresResponse`.
* Added `cleanRoomName` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAsset`.
* [Breaking] Added `name` field for `com.databricks.sdk.service.cleanrooms.DeleteCleanRoomAssetRequest`.
* [Breaking] Added `name` field for `com.databricks.sdk.service.cleanrooms.GetCleanRoomAssetRequest`.
* Added `triggerState` field for `com.databricks.sdk.service.jobs.BaseJob`.
* Added `triggerState` field for `com.databricks.sdk.service.jobs.Job`.
* Added `dbtCloudOutput` field for `com.databricks.sdk.service.jobs.RunOutput`.
* Added `dbtCloudTask` field for `com.databricks.sdk.service.jobs.RunTask`.
* Added `dbtCloudTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Added `dbtCloudTask` field for `com.databricks.sdk.service.jobs.Task`.
* Added `endpointService` and `resourceNames` fields for `com.databricks.sdk.service.settings.CreatePrivateEndpointRule`.
* Added `awsPrivateEndpointRules` field for `com.databricks.sdk.service.settings.NccEgressTargetRules`.
* Added `taskTimeOverTimeRange` field for `com.databricks.sdk.service.sql.QueryMetrics`.
* Added `INTERNAL` and `INTERNAL_AND_EXTERNAL` enum values for `com.databricks.sdk.service.catalog.DeltaSharingScopeEnum`.
* Added `CLUSTER_MIGRATED` enum value for `com.databricks.sdk.service.compute.EventType`.
* Added `DRIVER_UNHEALTHY` enum value for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* [Breaking] Changed `create()` method for `accountClient.logDelivery()` service with new required argument order.
* [Breaking] Changed `get()` method for `accountClient.logDelivery()` service to return `com.databricks.sdk.service.billing.GetLogDeliveryConfigurationResponse` class.
* [Breaking] Changed `createPrivateEndpointRule()`, `deletePrivateEndpointRule()` and `getPrivateEndpointRule()` methods for `accountClient.networkConnectivity()` service to return `com.databricks.sdk.service.settings.NccPrivateEndpointRule` class.
* [Breaking] Changed `listPrivateEndpointRules()` method for `accountClient.networkConnectivity()` service to return `com.databricks.sdk.service.settings.ListPrivateEndpointRulesResponse` class.
* [Breaking] Changed `delete()` and `get()` methods for `workspaceClient.cleanRoomAssets()` service with new required argument order.
* [Breaking] Changed `delete()` and `get()` methods for `workspaceClient.cleanRoomAssets()` service . Method path has changed.
* [Breaking] Changed `get()` method for `workspaceClient.grants()` service to return `com.databricks.sdk.service.catalog.GetPermissionsResponse` class.
* [Breaking] Changed `update()` method for `workspaceClient.grants()` service to return `com.databricks.sdk.service.catalog.UpdatePermissionsResponse` class.
* [Breaking] Changed `list()` method for `workspaceClient.metastores()` service to require request of `com.databricks.sdk.service.catalog.ListMetastoresRequest` class.
* Changed `accountId`, `credentialsId`, `logType`, `outputFormat` and `storageConfigurationId` fields for `com.databricks.sdk.service.billing.LogDeliveryConfiguration` to be required.
* Changed `message` and `status` fields for `com.databricks.sdk.service.billing.LogDeliveryStatus` to be required.
* [Breaking] Changed `logDeliveryConfiguration` field for `com.databricks.sdk.service.billing.WrappedCreateLogDeliveryConfiguration` to be required.
* [Breaking] Changed `securableType` field for `com.databricks.sdk.service.catalog.GetEffectiveRequest` to type `String` class.
* [Breaking] Changed `securableType` field for `com.databricks.sdk.service.catalog.GetGrantRequest` to type `String` class.
* [Breaking] Changed `deltaSharingScope` field for `com.databricks.sdk.service.catalog.GetMetastoreSummaryResponse` to type `com.databricks.sdk.service.catalog.DeltaSharingScopeEnum` class.
* [Breaking] Changed `deltaSharingScope` field for `com.databricks.sdk.service.catalog.MetastoreInfo` to type `com.databricks.sdk.service.catalog.DeltaSharingScopeEnum` class.
* [Breaking] Changed `deltaSharingScope` field for `com.databricks.sdk.service.catalog.UpdateMetastore` to type `com.databricks.sdk.service.catalog.DeltaSharingScopeEnum` class.
* [Breaking] Changed `securableType` field for `com.databricks.sdk.service.catalog.UpdatePermissions` to type `String` class.
* Changed `resourceId` field for `com.databricks.sdk.service.settings.CreatePrivateEndpointRule` to no longer be required.
* [Breaking] Changed pagination for `accountClient.networkConnectivity().listPrivateEndpointRules()` method.
* [Breaking] Removed `workspaceClient.databaseInstances()` service.
* [Breaking] Removed `workspaceClient.queryExecution()` service.
* [Breaking] Removed `updateNccAzurePrivateEndpointRulePublic()` method for `accountClient.networkConnectivity()` service.
* [Breaking] Removed `getCredentialsForTraceDataDownload()`, `getCredentialsForTraceDataUpload()` and `listLoggedModelArtifacts()` methods for `workspaceClient.experiments()` service.
* [Breaking] Removed `getPublishedDashboardEmbedded()` method for `workspaceClient.lakeviewEmbedded()` service.
* [Breaking] Removed `assetFullName` field for `com.databricks.sdk.service.cleanrooms.DeleteCleanRoomAssetRequest`.
* [Breaking] Removed `assetFullName` field for `com.databricks.sdk.service.cleanrooms.GetCleanRoomAssetRequest`.
* [Breaking] Removed `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.ClusterAttributes`.
* [Breaking] Removed `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.ClusterDetails`.
* [Breaking] Removed `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.ClusterSpec`.
* [Breaking] Removed `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.CreateCluster`.
* [Breaking] Removed `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.EditCluster`.
* [Breaking] Removed `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.UpdateClusterResource`.
* [Breaking] Removed `INTERNAL` and `INTERNAL_AND_EXTERNAL` enum values for `com.databricks.sdk.service.catalog.GetMetastoreSummaryResponseDeltaSharingScope`.
* [Breaking] Removed `INTERNAL` and `INTERNAL_AND_EXTERNAL` enum values for `com.databricks.sdk.service.catalog.MetastoreInfoDeltaSharingScope`.
* [Breaking] Removed `CATALOG`, `CLEAN_ROOM`, `CONNECTION`, `CREDENTIAL`, `EXTERNAL_LOCATION`, `EXTERNAL_METADATA`, `FUNCTION`, `METASTORE`, `PIPELINE`, `PROVIDER`, `RECIPIENT`, `SCHEMA`, `SHARE`, `STAGING_TABLE`, `STORAGE_CREDENTIAL`, `TABLE`, `UNKNOWN_SECURABLE_TYPE` and `VOLUME` enum values for `com.databricks.sdk.service.catalog.SecurableType`.
* [Breaking] Removed `INTERNAL` and `INTERNAL_AND_EXTERNAL` enum values for `com.databricks.sdk.service.catalog.UpdateMetastoreDeltaSharingScope`.


## Release v0.52.0 (2025-05-27)

### New Features and Improvements
* Added Direct-to-Dataplane API support, allowing users to query route optimized model serving endpoints ([#453](https://github.com/databricks/databricks-sdk-java/pull/453)).

### API Changes
* Added `workspaceClient.dashboardEmailSubscriptions()` service and `workspaceClient.sqlResultsDownload()` service.
* Added `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.ClusterAttributes`.
* Added `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.ClusterDetails`.
* Added `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.ClusterSpec`.
* Added `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.CreateCluster`.
* Added `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.EditCluster`.
* Added `remoteShuffleDiskIops`, `remoteShuffleDiskThroughput` and `totalInitialRemoteShuffleDiskSize` fields for `com.databricks.sdk.service.compute.UpdateClusterResource`.
* Added `tags` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Added `tags` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Added `tags` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
* Added `maxProvisionedConcurrency` and `minProvisionedConcurrency` fields for `com.databricks.sdk.service.serving.ServedEntityInput`.
* Added `maxProvisionedConcurrency` and `minProvisionedConcurrency` fields for `com.databricks.sdk.service.serving.ServedEntityOutput`.
* Added `maxProvisionedConcurrency` and `minProvisionedConcurrency` fields for `com.databricks.sdk.service.serving.ServedModelInput`.
* Added `maxProvisionedConcurrency` and `minProvisionedConcurrency` fields for `com.databricks.sdk.service.serving.ServedModelOutput`.
* Added `DELTASHARING_CATALOG`, `FOREIGN_CATALOG`, `INTERNAL_CATALOG`, `MANAGED_CATALOG`, `MANAGED_ONLINE_CATALOG`, `SYSTEM_CATALOG` and `UNKNOWN_CATALOG_TYPE` enum values for `com.databricks.sdk.service.catalog.CatalogType`.
* Added `GA4_RAW_DATA`, `POWER_BI`, `SALESFORCE`, `SALESFORCE_DATA_CLOUD`, `SERVICENOW`, `UNKNOWN_CONNECTION_TYPE` and `WORKDAY_RAAS` enum values for `com.databricks.sdk.service.catalog.ConnectionType`.
* Added `OAUTH_ACCESS_TOKEN`, `OAUTH_M2M`, `OAUTH_REFRESH_TOKEN`, `OAUTH_RESOURCE_OWNER_PASSWORD`, `OAUTH_U2M`, `OAUTH_U2M_MAPPING`, `OIDC_TOKEN`, `PEM_PRIVATE_KEY`, `SERVICE_CREDENTIAL` and `UNKNOWN_CREDENTIAL_TYPE` enum values for `com.databricks.sdk.service.catalog.CredentialType`.
* Added `CATALOG`, `CLEAN_ROOM`, `CONNECTION`, `CREDENTIAL`, `EXTERNAL_LOCATION`, `EXTERNAL_METADATA`, `FUNCTION`, `METASTORE`, `PIPELINE`, `PROVIDER`, `RECIPIENT`, `SCHEMA`, `SHARE`, `STAGING_TABLE`, `STORAGE_CREDENTIAL`, `TABLE`, `UNKNOWN_SECURABLE_TYPE` and `VOLUME` enum values for `com.databricks.sdk.service.catalog.SecurableType`.
* Added `TERADATA` enum value for `com.databricks.sdk.service.pipelines.IngestionSourceType`.
* Added `OIDC_FEDERATION` enum value for `com.databricks.sdk.service.sharing.AuthenticationType`.
* [Breaking] Changed `securableType` field for `com.databricks.sdk.service.catalog.ConnectionInfo` to type `com.databricks.sdk.service.catalog.SecurableType` class.
* [Breaking] Changed `catalogType` field for `com.databricks.sdk.service.catalog.SchemaInfo` to type `com.databricks.sdk.service.catalog.CatalogType` class.


## Release v0.51.0 (2025-05-21)

### Internal Changes
* Added support for .cloud.databricks.mil domains ([#435](https://github.com/databricks/databricks-sdk-java/pull/435)).

### API Changes
* Added `accountClient.networkPolicies()` service and `accountClient.workspaceNetworkConfiguration()` service.
* Added `workspaceClient.recipientFederationPolicies()` service.
* Added `createLoggedModel()`, `deleteLoggedModel()`, `deleteLoggedModelTag()`, `finalizeLoggedModel()`, `getLoggedModel()`, `listLoggedModelArtifacts()`, `logLoggedModelParams()`, `logOutputs()`, `searchLoggedModels()` and `setLoggedModelTags()` methods for `workspaceClient.experiments()` service.
* Added `ucSecurable` field for `com.databricks.sdk.service.apps.AppResource`.
* Added `timeseriesColumns` field for `com.databricks.sdk.service.catalog.PrimaryKeyConstraint`.
* Added `reviewState`, `reviews` and `runnerCollaboratorAliases` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetNotebook`.
* Added `notebookEtag` and `notebookUpdatedAt` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomNotebookTaskRun`.
* Added `rootPath` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Added `rootPath` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Added `rootPath` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
* Added `materializationNamespace` field for `com.databricks.sdk.service.sharing.Table`.
* Added `omitPermissionsList` field for `com.databricks.sdk.service.sharing.UpdateSharePermissions`.
* Added `autoResolveDisplayName` field for `com.databricks.sdk.service.sql.UpdateAlertRequest`.
* Added `autoResolveDisplayName` field for `com.databricks.sdk.service.sql.UpdateQueryRequest`.
* Added `INTERNAL_CATALOG`, `MANAGED_ONLINE_CATALOG` and `UNKNOWN_CATALOG_TYPE` enum values for `com.databricks.sdk.service.catalog.CatalogType`.
* Added `CATALOG`, `CLEAN_ROOM`, `CONNECTION`, `CREDENTIAL`, `EXTERNAL_LOCATION`, `EXTERNAL_METADATA`, `FUNCTION`, `METASTORE`, `PIPELINE`, `PROVIDER`, `RECIPIENT`, `SCHEMA`, `SHARE`, `STAGING_TABLE`, `STORAGE_CREDENTIAL`, `TABLE`, `UNKNOWN_SECURABLE_TYPE` and `VOLUME` enum values for `com.databricks.sdk.service.catalog.SecurableType`.
* [Breaking] Changed `securableType` field for `com.databricks.sdk.service.catalog.CatalogInfo` to type `com.databricks.sdk.service.catalog.SecurableType` class.
* Changed `etag` and `name` fields for `com.databricks.sdk.service.iam.RuleSetResponse` to be required.
* Added `enableFileEvents` and `fileEventQueue` fields for `com.databricks.sdk.service.catalog.CreateExternalLocation`.
* Added `enableFileEvents` and `fileEventQueue` fields for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
* Added `enableFileEvents` and `fileEventQueue` fields for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.
* Added `policyId` and `servicePrincipalId` fields for `com.databricks.sdk.service.oauth2.FederationPolicy`.
* [Breaking] Removed `accessPoint` field for `com.databricks.sdk.service.catalog.CreateExternalLocation`.
* [Breaking] Removed `accessPoint` field for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
* [Breaking] Removed `accessPoint` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.


## Release v0.50.0 (2025-05-19)

### Internal Changes
* Capture DatabricksError when retrying API calls ([#427](https://github.com/databricks/databricks-sdk-java/pull/427)).

### API Changes
* Added `accountClient.llmProxyPartnerPoweredAccount()` service, `accountClient.llmProxyPartnerPoweredEnforce()` service and `workspaceClient.llmProxyPartnerPoweredWorkspace()` service.
* Added `workspaceClient.databaseInstances()` service.
* Added `createProvisionedThroughputEndpoint()` and `updateProvisionedThroughputEndpointConfig()` methods for `workspaceClient.servingEndpoints()` service.
* Added `catalogName` field for `com.databricks.sdk.service.catalog.EnableRequest`.
* Added `sourceType` field for `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition`.
* Added `glob` field for `com.databricks.sdk.service.pipelines.PipelineLibrary`.
* Added `provisionedModelUnits` field for `com.databricks.sdk.service.serving.ServedEntityInput`.
* Added `provisionedModelUnits` field for `com.databricks.sdk.service.serving.ServedEntityOutput`.
* Added `provisionedModelUnits` field for `com.databricks.sdk.service.serving.ServedModelInput`.
* Added `provisionedModelUnits` field for `com.databricks.sdk.service.serving.ServedModelOutput`.
* Added `DESCRIBE_QUERY_INVALID_SQL_ERROR`, `DESCRIBE_QUERY_TIMEOUT`, `DESCRIBE_QUERY_UNEXPECTED_FAILURE`, `INVALID_CHAT_COMPLETION_ARGUMENTS_JSON_EXCEPTION`, `INVALID_SQL_MULTIPLE_DATASET_REFERENCES_EXCEPTION`, `INVALID_SQL_MULTIPLE_STATEMENTS_EXCEPTION` and `INVALID_SQL_UNKNOWN_TABLE_EXCEPTION` enum values for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* Added `CAN_CREATE` and `CAN_MONITOR_ONLY` enum values for `com.databricks.sdk.service.iam.PermissionLevel`.
* Added `SUCCESS_WITH_FAILURES` enum value for `com.databricks.sdk.service.jobs.TerminationCodeCode`.
* Added `INFRASTRUCTURE_MAINTENANCE` enum value for `com.databricks.sdk.service.pipelines.StartUpdateCause`.
* Added `INFRASTRUCTURE_MAINTENANCE` enum value for `com.databricks.sdk.service.pipelines.UpdateInfoCause`.
* [Breaking] Changed `createAlert()` and `updateAlert()` methods for `workspaceClient.alertsV2()` service with new required argument order.
* [Breaking] Changed `set()` method for `workspaceClient.permissions()` service . New request type is `com.databricks.sdk.service.iam.SetObjectPermissions` class.
* [Breaking] Changed `update()` method for `workspaceClient.permissions()` service . New request type is `com.databricks.sdk.service.iam.UpdateObjectPermissions` class.
* [Breaking] Changed `get()` method for `workspaceClient.workspaceBindings()` service to return `com.databricks.sdk.service.catalog.GetCatalogWorkspaceBindingsResponse` class.
* [Breaking] Changed `getBindings()` method for `workspaceClient.workspaceBindings()` service to return `com.databricks.sdk.service.catalog.GetWorkspaceBindingsResponse` class.
* [Breaking] Changed `update()` method for `workspaceClient.workspaceBindings()` service to return `com.databricks.sdk.service.catalog.UpdateCatalogWorkspaceBindingsResponse` class.
* [Breaking] Changed `updateBindings()` method for `workspaceClient.workspaceBindings()` service to return `com.databricks.sdk.service.catalog.UpdateWorkspaceBindingsResponse` class.
* [Breaking] Changed `securableType` field for `com.databricks.sdk.service.catalog.GetBindingsRequest` to type `String` class.
* Changed `schema` and `state` fields for `com.databricks.sdk.service.catalog.SystemSchemaInfo` to be required.
* [Breaking] Changed `state` field for `com.databricks.sdk.service.catalog.SystemSchemaInfo` to type `String` class.
* [Breaking] Changed `securableType` field for `com.databricks.sdk.service.catalog.UpdateWorkspaceBindingsParameters` to type `String` class.
* [Breaking] Changed `workspaceId` field for `com.databricks.sdk.service.catalog.WorkspaceBinding` to be required.
* [Breaking] Changed `gpuNodePoolId` field for `com.databricks.sdk.service.jobs.ComputeConfig` to no longer be required.
* Changed `gpuNodePoolId` field for `com.databricks.sdk.service.jobs.ComputeConfig` to no longer be required.
* [Breaking] Changed `alert` field for `com.databricks.sdk.service.sql.CreateAlertV2Request` to be required.
* [Breaking] Changed `alert` field for `com.databricks.sdk.service.sql.UpdateAlertV2Request` to be required.
* [Breaking] Removed `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.EditInstancePool`.
* [Breaking] Removed `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.GetInstancePool`.
* [Breaking] Removed `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.InstancePoolAndStats`.
* [Breaking] Removed `CATALOG`, `CREDENTIAL`, `EXTERNAL_LOCATION` and `STORAGE_CREDENTIAL` enum values for `com.databricks.sdk.service.catalog.GetBindingsSecurableType`.
* [Breaking] Removed `AVAILABLE`, `DISABLE_INITIALIZED`, `ENABLE_COMPLETED`, `ENABLE_INITIALIZED` and `UNAVAILABLE` enum values for `com.databricks.sdk.service.catalog.SystemSchemaInfoState`.
* [Breaking] Removed `CATALOG`, `CREDENTIAL`, `EXTERNAL_LOCATION` and `STORAGE_CREDENTIAL` enum values for `com.databricks.sdk.service.catalog.UpdateBindingsSecurableType`.


## Release v0.49.0 (2025-05-02)

### Bug Fixes
* Fixed the deserialization of responses in VectorSearchAPI's `queryIndex()` method ([#440](https://github.com/databricks/databricks-sdk-java/pull/440)).

### API Changes
* Added `futureFeatureDataPath` field for `com.databricks.sdk.service.ml.CreateForecastingExperimentRequest`.
* Added `excludeColumns` and `includeColumns` fields for `com.databricks.sdk.service.pipelines.TableSpecificConfig`.
* Added `NETWORK_CHECK_CONTROL_PLANE_FAILURE`, `NETWORK_CHECK_DNS_SERVER_FAILURE`, `NETWORK_CHECK_METADATA_ENDPOINT_FAILURE`, `NETWORK_CHECK_MULTIPLE_COMPONENTS_FAILURE`, `NETWORK_CHECK_NIC_FAILURE`, `NETWORK_CHECK_STORAGE_FAILURE` and `SECRET_PERMISSION_DENIED` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* [Breaking] Changed `pipelineId` field for `com.databricks.sdk.service.pipelines.EditPipeline` to be required.
* [Breaking] Changed `connectionName`, `gatewayStorageCatalog` and `gatewayStorageSchema` fields for `com.databricks.sdk.service.pipelines.IngestionGatewayPipelineDefinition` to be required.
* Changed `connectionName`, `gatewayStorageCatalog` and `gatewayStorageSchema` fields for `com.databricks.sdk.service.pipelines.IngestionGatewayPipelineDefinition` to be required.
* [Breaking] Changed `kind` field for `com.databricks.sdk.service.pipelines.PipelineDeployment` to be required.
* Changed `kind` field for `com.databricks.sdk.service.pipelines.PipelineDeployment` to be required.
* Changed `destinationCatalog`, `destinationSchema` and `sourceUrl` fields for `com.databricks.sdk.service.pipelines.ReportSpec` to be required.
* [Breaking] Changed `destinationCatalog`, `destinationSchema` and `sourceUrl` fields for `com.databricks.sdk.service.pipelines.ReportSpec` to be required.
* Changed `destinationCatalog`, `destinationSchema` and `sourceSchema` fields for `com.databricks.sdk.service.pipelines.SchemaSpec` to be required.
* [Breaking] Changed `destinationCatalog`, `destinationSchema` and `sourceSchema` fields for `com.databricks.sdk.service.pipelines.SchemaSpec` to be required.
* [Breaking] Changed `destinationCatalog`, `destinationSchema` and `sourceTable` fields for `com.databricks.sdk.service.pipelines.TableSpec` to be required.
* Changed `destinationCatalog`, `destinationSchema` and `sourceTable` fields for `com.databricks.sdk.service.pipelines.TableSpec` to be required.
* [Breaking] Changed `results` field for `com.databricks.sdk.service.sql.ListAlertsV2Response` to type `com.databricks.sdk.service.sql.AlertV2List` class.
* [Breaking] Changed pagination for `workspaceClient.alertsV2().listAlerts()` method.
* [Breaking] Changed waiter for `workspaceClient.genie().createMessage()` method.


## Release v0.48.0 (2025-04-30)

### New Features and Improvements
 * Introduce support for Databricks Workload Identity Federation in GitHub workflows ([423](https://github.com/databricks/databricks-sdk-java/pull/423)).
   See README.md for instructions.
 * [Breaking] Users running their workflows in GitHub Actions, which use Cloud native authentication and also have a `DATABRICKS_CLIENT_ID` and `DATABRICKS_HOST`
   environment variables set may see their authentication start failing due to the order in which the SDK tries different authentication methods.

### API Changes
* Added `workspaceClient.alertsV2()` service.
* Added `updateNccAzurePrivateEndpointRulePublic()` method for `accountClient.networkConnectivity()` service.
* Added `createdAt`, `createdBy` and `metastoreId` fields for `com.databricks.sdk.service.catalog.SetArtifactAllowlist`.
* [Breaking] Added `networkConnectivityConfig` field for `com.databricks.sdk.service.settings.CreateNetworkConnectivityConfigRequest`.
* [Breaking] Added `privateEndpointRule` field for `com.databricks.sdk.service.settings.CreatePrivateEndpointRuleRequest`.
* Added `domainNames` field for `com.databricks.sdk.service.settings.NccAzurePrivateEndpointRule`.
* Added `autoResolveDisplayName` field for `com.databricks.sdk.service.sql.CreateAlertRequest`.
* Added `autoResolveDisplayName` field for `com.databricks.sdk.service.sql.CreateQueryRequest`.
* Added `CREATE_CLEAN_ROOM`, `EXECUTE_CLEAN_ROOM_TASK` and `MODIFY_CLEAN_ROOM` enum values for `com.databricks.sdk.service.catalog.Privilege`.
* Added `DNS_RESOLUTION_ERROR` and `GCP_DENIED_BY_ORG_POLICY` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Added `EXPIRED` enum value for `com.databricks.sdk.service.settings.NccAzurePrivateEndpointRuleConnectionState`.
* [Breaking] Changed `createNetworkConnectivityConfiguration()` and `createPrivateEndpointRule()` methods for `accountClient.networkConnectivity()` service with new required argument order.
* [Breaking] Changed `workloadSize` field for `com.databricks.sdk.service.serving.ServedModelInput` to type `String` class.
* [Breaking] Changed `groupId` field for `com.databricks.sdk.service.settings.NccAzurePrivateEndpointRule` to type `String` class.
* [Breaking] Changed `targetServices` field for `com.databricks.sdk.service.settings.NccAzureServiceEndpointRule` to type `com.databricks.sdk.service.settings.EgressResourceTypeList` class.
* [Breaking] Removed `name` and `region` fields for `com.databricks.sdk.service.settings.CreateNetworkConnectivityConfigRequest`.
* [Breaking] Removed `groupId` and `resourceId` fields for `com.databricks.sdk.service.settings.CreatePrivateEndpointRuleRequest`.
* [Breaking] Removed `LARGE`, `MEDIUM` and `SMALL` enum values for `com.databricks.sdk.service.serving.ServedModelInputWorkloadSize`.
* [Breaking] Removed `BLOB`, `DFS`, `MYSQL_SERVER` and `SQL_SERVER` enum values for `com.databricks.sdk.service.settings.NccAzurePrivateEndpointRuleGroupId`.


## Release v0.47.0 (2025-04-24)

### API Changes
* Added `updateEndpointBudgetPolicy()` and `updateEndpointCustomTags()` methods for `workspaceClient.vectorSearchEndpoints()` service.
* Added `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.EditInstancePool`.
* Added `pageSize` and `pageToken` fields for `com.databricks.sdk.service.compute.GetEvents`.
* Added `nextPageToken` and `prevPageToken` fields for `com.databricks.sdk.service.compute.GetEventsResponse`.
* Added `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.GetInstancePool`.
* Added `nodeTypeFlexibility` field for `com.databricks.sdk.service.compute.InstancePoolAndStats`.
* Added `effectivePerformanceTarget` field for `com.databricks.sdk.service.jobs.RepairHistoryItem`.
* Added `performanceTarget` field for `com.databricks.sdk.service.jobs.RepairRun`.
* Added `budgetPolicyId` field for `com.databricks.sdk.service.vectorsearch.CreateEndpoint`.
* Added `customTags` and `effectiveBudgetPolicyId` fields for `com.databricks.sdk.service.vectorsearch.EndpointInfo`.
* Added `DISABLED` enum value for `com.databricks.sdk.service.jobs.TerminationCodeCode`.
* [Breaking] Changed `createIndex()` method for `workspaceClient.vectorSearchIndexes()` service to return `com.databricks.sdk.service.vectorsearch.VectorIndex` class.
* [Breaking] Changed `deleteDataVectorIndex()` method for `workspaceClient.vectorSearchIndexes()` service . HTTP method/verb has changed.
* [Breaking] Changed `deleteDataVectorIndex()` method for `workspaceClient.vectorSearchIndexes()` service with new required argument order.
* [Breaking] Changed `dataArray` field for `com.databricks.sdk.service.vectorsearch.ResultData` to type `com.databricks.sdk.service.vectorsearch.ListValueList` class.
* [Breaking] Changed waiter for `workspaceClient.vectorSearchEndpoints().createEndpoint()` method.
* [Breaking] Removed `nullValue` field for `com.databricks.sdk.service.vectorsearch.Value`.


## Release v0.46.0 (2025-04-22)

### New Features and Improvements
 * Added `TokenCache` to `ExternalBrowserCredentialsProvider` to reduce number of authentications needed for U2M OAuth.


## Release v0.45.0 (2025-04-14)

### API Changes
* Added `workspaceClient.enableExportNotebook()` service, `workspaceClient.enableNotebookTableClipboard()` service and `workspaceClient.enableResultsDownloading()` service.
* Added `getCredentialsForTraceDataDownload()` and `getCredentialsForTraceDataUpload()` methods for `workspaceClient.experiments()` service.
* Added `getDownloadFullQueryResult()` method for `workspaceClient.genie()` service.
* Added `getPublishedDashboardTokenInfo()` method for `workspaceClient.lakeviewEmbedded()` service.
* Added `bindingWorkspaceIds` field for `com.databricks.sdk.service.billing.BudgetPolicy`.
* Added `downloadId` field for `com.databricks.sdk.service.dashboards.GenieGenerateDownloadFullQueryResultResponse`.
* Added `dashboardOutput` field for `com.databricks.sdk.service.jobs.RunOutput`.
* Added `dashboardTask` and `powerBiTask` fields for `com.databricks.sdk.service.jobs.RunTask`.
* Added `dashboardTask` and `powerBiTask` fields for `com.databricks.sdk.service.jobs.SubmitTask`.
* Added `dashboardTask` and `powerBiTask` fields for `com.databricks.sdk.service.jobs.Task`.
* Added `includeFeatures` field for `com.databricks.sdk.service.ml.CreateForecastingExperimentRequest`.
* Added `models` field for `com.databricks.sdk.service.ml.LogInputs`.
* Added `datasetDigest`, `datasetName` and `modelId` fields for `com.databricks.sdk.service.ml.LogMetric`.
* Added `datasetDigest`, `datasetName`, `modelId` and `runId` fields for `com.databricks.sdk.service.ml.Metric`.
* Added `modelInputs` field for `com.databricks.sdk.service.ml.RunInputs`.
* Added `clientApplication` field for `com.databricks.sdk.service.sql.QueryInfo`.
* Added `GEOGRAPHY` and `GEOMETRY` enum values for `com.databricks.sdk.service.catalog.ColumnTypeName`.
* Added `ALLOCATION_TIMEOUT_NO_HEALTHY_AND_WARMED_UP_CLUSTERS`, `DOCKER_CONTAINER_CREATION_EXCEPTION`, `DOCKER_IMAGE_TOO_LARGE_FOR_INSTANCE_EXCEPTION` and `DOCKER_INVALID_OS_EXCEPTION` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Added `STANDARD` enum value for `com.databricks.sdk.service.jobs.PerformanceTarget`.
* Added `CAN_VIEW` enum value for `com.databricks.sdk.service.sql.WarehousePermissionLevel`.
* [Breaking] Changed `generateDownloadFullQueryResult()` method for `workspaceClient.genie()` service . Method path has changed.
* [Breaking] Changed waiter for `workspaceClient.commandExecution().create()` method.
* [Breaking] Changed waiter for `workspaceClient.commandExecution().execute()` method.
* [Breaking] Removed `error`, `status` and `transientStatementId` fields for `com.databricks.sdk.service.dashboards.GenieGenerateDownloadFullQueryResultResponse`.
* [Breaking] Removed `BALANCED` and `COST_OPTIMIZED` enum values for `com.databricks.sdk.service.jobs.PerformanceTarget`.
* [Breaking] Removed `workspaceClient.pipelines().waitGetPipelineRunning()` method.


## Release v0.44.0 (2025-04-10)

### Bug Fixes
* Fix issue deserializing HTTP responses with an empty body ([#426](https://github.com/databricks/databricks-sdk-java/pull/426)).


## Release v0.43.0 (2025-03-26)

### API Changes
* Added `generateDownloadFullQueryResult()` method for `workspaceClient.genie()` service.
* Added `effectiveUserApiScopes`, `oauth2AppClientId`, `oauth2AppIntegrationId` and `userApiScopes` fields for `com.databricks.sdk.service.apps.App`.
* Added `abfss`, `dbfs`, `errorMessage`, `executionDurationSeconds`, `file`, `gcs`, `s3`, `status`, `volumes` and `workspace` fields for `com.databricks.sdk.service.compute.InitScriptInfoAndExecutionDetails`.
* [Breaking] Added `forecastGranularity` field for `com.databricks.sdk.service.ml.CreateForecastingExperimentRequest`.
* Added `jwksUri` field for `com.databricks.sdk.service.oauth2.OidcFederationPolicy`.
* Added `eventLog` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
* Added `eventLog` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
* Added `eventLog` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
* Added `fallbackConfig` field for `com.databricks.sdk.service.serving.AiGatewayConfig`.
* Added `customProviderConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
* Added `fallbackConfig` field for `com.databricks.sdk.service.serving.PutAiGatewayRequest`.
* Added `fallbackConfig` field for `com.databricks.sdk.service.serving.PutAiGatewayResponse`.
* Added `aliases`, `comment`, `dataType`, `dependencyList`, `fullDataType`, `id`, `inputParams`, `name`, `properties`, `routineDefinition`, `schema`, `securableKind`, `share`, `shareId`, `storageLocation` and `tags` fields for `com.databricks.sdk.service.sharing.DeltaSharingFunction`.
* Added `querySource` field for `com.databricks.sdk.service.sql.QueryInfo`.
* Added `FOREIGN_CATALOG` enum value for `com.databricks.sdk.service.catalog.CatalogType`.
* Added `BROWSE` enum value for `com.databricks.sdk.service.catalog.Privilege`.
* Added `ACCESS_TOKEN_FAILURE`, `ALLOCATION_TIMEOUT`, `ALLOCATION_TIMEOUT_NODE_DAEMON_NOT_READY`, `ALLOCATION_TIMEOUT_NO_HEALTHY_CLUSTERS`, `ALLOCATION_TIMEOUT_NO_MATCHED_CLUSTERS`, `ALLOCATION_TIMEOUT_NO_READY_CLUSTERS`, `ALLOCATION_TIMEOUT_NO_UNALLOCATED_CLUSTERS`, `ALLOCATION_TIMEOUT_NO_WARMED_UP_CLUSTERS`, `AWS_INACCESSIBLE_KMS_KEY_FAILURE`, `AWS_INSTANCE_PROFILE_UPDATE_FAILURE`, `AWS_INVALID_KEY_PAIR`, `AWS_INVALID_KMS_KEY_STATE`, `AWS_RESOURCE_QUOTA_EXCEEDED`, `AZURE_PACKED_DEPLOYMENT_PARTIAL_FAILURE`, `BOOTSTRAP_TIMEOUT_DUE_TO_MISCONFIG`, `BUDGET_POLICY_LIMIT_ENFORCEMENT_ACTIVATED`, `BUDGET_POLICY_RESOLUTION_FAILURE`, `CLOUD_ACCOUNT_SETUP_FAILURE`, `CLOUD_OPERATION_CANCELLED`, `CLOUD_PROVIDER_INSTANCE_NOT_LAUNCHED`, `CLOUD_PROVIDER_LAUNCH_FAILURE_DUE_TO_MISCONFIG`, `CLOUD_PROVIDER_RESOURCE_STOCKOUT_DUE_TO_MISCONFIG`, `CLUSTER_OPERATION_THROTTLED`, `CLUSTER_OPERATION_TIMEOUT`, `CONTROL_PLANE_REQUEST_FAILURE_DUE_TO_MISCONFIG`, `DATA_ACCESS_CONFIG_CHANGED`, `DISASTER_RECOVERY_REPLICATION`, `DRIVER_EVICTION`, `DRIVER_LAUNCH_TIMEOUT`, `DRIVER_NODE_UNREACHABLE`, `DRIVER_OUT_OF_DISK`, `DRIVER_OUT_OF_MEMORY`, `DRIVER_POD_CREATION_FAILURE`, `DRIVER_UNEXPECTED_FAILURE`, `DYNAMIC_SPARK_CONF_SIZE_EXCEEDED`, `EOS_SPARK_IMAGE`, `EXECUTOR_POD_UNSCHEDULED`, `GCP_API_RATE_QUOTA_EXCEEDED`, `GCP_FORBIDDEN`, `GCP_IAM_TIMEOUT`, `GCP_INACCESSIBLE_KMS_KEY_FAILURE`, `GCP_INSUFFICIENT_CAPACITY`, `GCP_IP_SPACE_EXHAUSTED`, `GCP_KMS_KEY_PERMISSION_DENIED`, `GCP_NOT_FOUND`, `GCP_RESOURCE_QUOTA_EXCEEDED`, `GCP_SERVICE_ACCOUNT_ACCESS_DENIED`, `GCP_SERVICE_ACCOUNT_NOT_FOUND`, `GCP_SUBNET_NOT_READY`, `GCP_TRUSTED_IMAGE_PROJECTS_VIOLATED`, `GKE_BASED_CLUSTER_TERMINATION`, `INIT_CONTAINER_NOT_FINISHED`, `INSTANCE_POOL_MAX_CAPACITY_REACHED`, `INSTANCE_POOL_NOT_FOUND`, `INSTANCE_UNREACHABLE_DUE_TO_MISCONFIG`, `INTERNAL_CAPACITY_FAILURE`, `INVALID_AWS_PARAMETER`, `INVALID_INSTANCE_PLACEMENT_PROTOCOL`, `INVALID_WORKER_IMAGE_FAILURE`, `IN_PENALTY_BOX`, `LAZY_ALLOCATION_TIMEOUT`, `MAINTENANCE_MODE`, `NETVISOR_SETUP_TIMEOUT`, `NO_MATCHED_K8S`, `NO_MATCHED_K8S_TESTING_TAG`, `POD_ASSIGNMENT_FAILURE`, `POD_SCHEDULING_FAILURE`, `RESOURCE_USAGE_BLOCKED`, `SECRET_CREATION_FAILURE`, `SERVERLESS_LONG_RUNNING_TERMINATED`, `SPARK_IMAGE_DOWNLOAD_THROTTLED`, `SPARK_IMAGE_NOT_FOUND`, `SSH_BOOTSTRAP_FAILURE`, `STORAGE_DOWNLOAD_FAILURE_DUE_TO_MISCONFIG`, `STORAGE_DOWNLOAD_FAILURE_SLOW`, `STORAGE_DOWNLOAD_FAILURE_THROTTLED`, `UNEXPECTED_POD_RECREATION`, `USER_INITIATED_VM_TERMINATION` and `WORKSPACE_UPDATE` enum values for `com.databricks.sdk.service.compute.TerminationReasonCode`.
* Added `GENERATED_SQL_QUERY_TOO_LONG_EXCEPTION` and `MISSING_SQL_QUERY_EXCEPTION` enum values for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* Added `BALANCED` enum value for `com.databricks.sdk.service.jobs.PerformanceTarget`.
* Added `LISTING_RESOURCE` enum value for `com.databricks.sdk.service.marketplace.FileParentType`.
* Added `APP` enum value for `com.databricks.sdk.service.marketplace.MarketplaceFileType`.
* Added `CUSTOM` enum value for `com.databricks.sdk.service.serving.ExternalModelProvider`.
* Added `ARCLIGHT_MULTI_TENANT_AZURE_EXCHANGE_TOKEN` and `ARCLIGHT_MULTI_TENANT_AZURE_EXCHANGE_TOKEN_WITH_USER_DELEGATION_KEY` enum values for `com.databricks.sdk.service.settings.TokenType`.
* [Breaking] Changed `createExperiment()` method for `workspaceClient.forecasting()` service with new required argument order.
* Changed `instanceTypeId` field for `com.databricks.sdk.service.compute.NodeInstanceType` to be required.
* Changed `category` field for `com.databricks.sdk.service.compute.NodeType` to be required.
* [Breaking] Changed `functions` field for `com.databricks.sdk.service.sharing.ListProviderShareAssetsResponse` to type `com.databricks.sdk.service.sharing.DeltaSharingFunctionList` class.
* [Breaking] Removed `executionDetails` and `script` fields for `com.databricks.sdk.service.compute.InitScriptInfoAndExecutionDetails`.
* [Breaking] Removed `supportsElasticDisk` field for `com.databricks.sdk.service.compute.NodeType`.
* [Breaking] Removed `dataGranularityQuantity` and `dataGranularityUnit` fields for `com.databricks.sdk.service.ml.CreateForecastingExperimentRequest`.
* [Breaking] Removed `aliases`, `comment`, `dataType`, `dependencyList`, `fullDataType`, `id`, `inputParams`, `name`, `properties`, `routineDefinition`, `schema`, `securableKind`, `share`, `shareId`, `storageLocation` and `tags` fields for `com.databricks.sdk.service.sharing.Function`.


## Release v0.42.0 (2025-03-11)

### Internal Changes
* Update Jobs ListRuns API to support paginated responses ([#411](https://github.com/databricks/databricks-sdk-java/pull/411))
* Update Jobs ListJobs API to support paginated responses ([#410](https://github.com/databricks/databricks-sdk-java/pull/410))
* Introduce automated tagging ([#409](https://github.com/databricks/databricks-sdk-java/pull/409)).
* Update Jobs GetJob API to support paginated responses  ([#403](https://github.com/databricks/databricks-sdk-java/pull/403)).
* Update Jobs GetRun API to support paginated responses  ([#402](https://github.com/databricks/databricks-sdk-java/pull/402)).
* Update github cache action version from v2 to v4 ([#415](Update github cache action version from v2 to v4))
  

### API Changes
* Added `workspaceClient.forecasting()` service.
* Added `executeMessageAttachmentQuery()`, `getMessageAttachmentQueryResult()` and `getSpace()` methods for `workspaceClient.genie()` service.
* Added `listProviderShareAssets()` method for `workspaceClient.providers()` service.
* Added `budgetPolicyId` and `effectiveBudgetPolicyId` fields for `com.databricks.sdk.service.apps.App`.
* Added `policy` field for `com.databricks.sdk.service.billing.CreateBudgetPolicyRequest`.
* Added `databricksGcpServiceAccount` field for `com.databricks.sdk.service.catalog.ValidateCredentialRequest`.
* Added `attachmentId` field for `com.databricks.sdk.service.dashboards.GenieAttachment`.
* Added `conversationId` field for `com.databricks.sdk.service.dashboards.GenieConversation`.
* Added `messageId` field for `com.databricks.sdk.service.dashboards.GenieMessage`.
* Added `description`, `id`, `lastUpdatedTimestamp`, `query`, `queryResultMetadata`, `statementId` and `title` fields for `com.databricks.sdk.service.dashboards.GenieQueryAttachment`.
* Added `genAiComputeTask` field for `com.databricks.sdk.service.jobs.RunTask`.
* Added `genAiComputeTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Added `genAiComputeTask` field for `com.databricks.sdk.service.jobs.Task`.
* Added `runName` field for `com.databricks.sdk.service.ml.CreateRun`.
* Added `runName` field for `com.databricks.sdk.service.ml.RunInfo`.
* Added `runName` field for `com.databricks.sdk.service.ml.UpdateRun`.
* Added `lifetime` field for `com.databricks.sdk.service.oauth2.CreateServicePrincipalSecretRequest`.
* Added `expireTime` field for `com.databricks.sdk.service.oauth2.CreateServicePrincipalSecretResponse`.
* Added `expireTime` field for `com.databricks.sdk.service.oauth2.SecretInfo`.
* Added `instanceProfileArn` field for `com.databricks.sdk.service.serving.AmazonBedrockConfig`.
* Added `budgetPolicyId` field for `com.databricks.sdk.service.serving.CreateServingEndpoint`.
* Added `budgetPolicyId` field for `com.databricks.sdk.service.serving.ServingEndpoint`.
* Added `budgetPolicyId` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
* Added `add`, `principal` and `remove` fields for `com.databricks.sdk.service.sharing.PermissionsChange`.
* Added `columnsToRerank` field for `com.databricks.sdk.service.vectorsearch.QueryVectorIndexRequest`.
* Added `ORACLE` and `TERADATA` enum values for `com.databricks.sdk.service.catalog.ConnectionType`.
* Added `COULD_NOT_GET_MODEL_DEPLOYMENTS_EXCEPTION`, `FUNCTION_ARGUMENTS_INVALID_TYPE_EXCEPTION` and `MESSAGE_CANCELLED_WHILE_EXECUTING_EXCEPTION` enum values for `com.databricks.sdk.service.dashboards.MessageErrorType`.
* Added `WAITING` enum value for `com.databricks.sdk.service.jobs.RunLifecycleStateV2State`.
* Added `ACTIVE_ONLY`, `ALL` and `DELETED_ONLY` enum values for `com.databricks.sdk.service.ml.ViewType`.
* Added `OAUTH_CLIENT_CREDENTIALS` enum value for `com.databricks.sdk.service.sharing.AuthenticationType`.
* Added `RAW` enum value for `com.databricks.sdk.service.workspace.ExportFormat`.
* [Breaking] Changed `getByName()` method for `workspaceClient.experiments()` service to return `com.databricks.sdk.service.ml.GetExperimentByNameResponse` class.
* [Breaking] Changed `logInputs()` method for `workspaceClient.experiments()` service with new required argument order.
* [Breaking] Changed `sharePermissions()` method for `workspaceClient.shares()` service to return `com.databricks.sdk.service.sharing.GetSharePermissionsResponse` class.
* [Breaking] Changed `sharePermissions()` and `updatePermissions()` methods for `workspaceClient.shares()` service return type to become non-empty.
* [Breaking] Changed `updatePermissions()` method for `workspaceClient.shares()` service to return `com.databricks.sdk.service.sharing.UpdateSharePermissionsResponse` class.
* Changed `policyId` field for `com.databricks.sdk.service.billing.BudgetPolicy` to no longer be required.
* [Breaking] Changed `policyId` field for `com.databricks.sdk.service.billing.BudgetPolicy` to no longer be required.
* [Breaking] Changed `partitions` field for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetTableLocalDetails` to type `com.databricks.sdk.service.cleanrooms.PartitionList` class.
* [Breaking] Changed `query` field for `com.databricks.sdk.service.dashboards.GenieAttachment` to type `com.databricks.sdk.service.dashboards.GenieQueryAttachment` class.
* [Breaking] Changed `digest`, `name`, `source` and `sourceType` fields for `com.databricks.sdk.service.ml.Dataset` to be required.
* Changed `digest`, `name`, `source` and `sourceType` fields for `com.databricks.sdk.service.ml.Dataset` to be required.
* Changed `dataset` field for `com.databricks.sdk.service.ml.DatasetInput` to be required.
* [Breaking] Changed `dataset` field for `com.databricks.sdk.service.ml.DatasetInput` to be required.
* [Breaking] Changed `key` and `value` fields for `com.databricks.sdk.service.ml.InputTag` to be required.
* Changed `key` and `value` fields for `com.databricks.sdk.service.ml.InputTag` to be required.
* [Breaking] Changed `viewType` field for `com.databricks.sdk.service.ml.ListExperimentsRequest` to type `com.databricks.sdk.service.ml.ViewType` class.
* [Breaking] Changed `runId` field for `com.databricks.sdk.service.ml.LogInputs` to be required.
* [Breaking] Changed `viewType` field for `com.databricks.sdk.service.ml.SearchExperiments` to type `com.databricks.sdk.service.ml.ViewType` class.
* [Breaking] Changed `runViewType` field for `com.databricks.sdk.service.ml.SearchRuns` to type `com.databricks.sdk.service.ml.ViewType` class.
* [Breaking] Removed `customTags` and `policyName` fields for `com.databricks.sdk.service.billing.CreateBudgetPolicyRequest`.
* [Breaking] Removed `cachedQuerySchema`, `description`, `id`, `instructionId`, `instructionTitle`, `lastUpdatedTimestamp`, `query`, `statementId` and `title` fields for `com.databricks.sdk.service.dashboards.QueryAttachment`.
* [Breaking] Removed `maxResults` and `pageToken` fields for `com.databricks.sdk.service.sharing.UpdateSharePermissions`.
* [Breaking] Removed `ACTIVE_ONLY`, `ALL` and `DELETED_ONLY` enum values for `com.databricks.sdk.service.ml.SearchExperimentsViewType`.
* [Breaking] Removed `ACTIVE_ONLY`, `ALL` and `DELETED_ONLY` enum values for `com.databricks.sdk.service.ml.SearchRunsRunViewType`.


## Release v0.41.0 (2025-02-11)

### API Changes:

 * Added `getMessageQueryResultByAttachment()` method for `workspaceClient.genie()` service.
 * Added `id` field for `com.databricks.sdk.service.apps.App`.
 * Added `limitConfig` field for `com.databricks.sdk.service.billing.UpdateBudgetPolicyRequest`.
 * Added `volumes` field for `com.databricks.sdk.service.compute.ClusterLogConf`.
 * Removed `reviewState`, `reviews` and `runnerCollaborators` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetNotebook`.

OpenAPI SHA: 99f644e72261ef5ecf8d74db20f4b7a1e09723cc, Date: 2025-02-11


## Release v0.40.0 (2025-02-03)

### Bug Fixes

 * Correctly include query parameters for APIs whose request objects contain the body as a field ([#401](https://github.com/databricks/databricks-sdk-java/pull/401)).


### Internal Changes

 * Add CICD environment to User Agent ([#404](https://github.com/databricks/databricks-sdk-java/pull/404)).


### API Changes:

 * Added `accountClient.budgetPolicy()` service.
 * Added `accountClient.enableIpAccessLists()` service.
 * Added `workspaceClient.accessControl()` service.
 * Added `workspaceClient.lakeviewEmbedded()` service and `workspaceClient.queryExecution()` service.
 * Added `workspaceClient.redashConfig()` service.
 * Added `httpRequest()` method for `workspaceClient.servingEndpoints()` service.
 * Added `gcpOauthToken` field for `com.databricks.sdk.service.catalog.TemporaryCredentials`.
 * Added `options` field for `com.databricks.sdk.service.catalog.UpdateCatalog`.
 * Added `reviewState`, `reviews` and `runnerCollaborators` fields for `com.databricks.sdk.service.cleanrooms.CleanRoomAssetNotebook`.
 * Added `statementId` field for `com.databricks.sdk.service.dashboards.QueryAttachment`.
 * Added `effectivePerformanceTarget` field for `com.databricks.sdk.service.jobs.BaseRun`.
 * Added `performanceTarget` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `performanceTarget` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `effectivePerformanceTarget` field for `com.databricks.sdk.service.jobs.Run`.
 * Added `performanceTarget` field for `com.databricks.sdk.service.jobs.RunNow`.
 * Added `cleanRoomsNotebookOutput` field for `com.databricks.sdk.service.jobs.RunOutput`.
 * Added `disabled` and `effectivePerformanceTarget` fields for `com.databricks.sdk.service.jobs.RunTask`.
 * Added `runAsRepl` field for `com.databricks.sdk.service.jobs.SparkJarTask`.
 * Added `userAuthorizedScopes` field for `com.databricks.sdk.service.oauth2.CreateCustomAppIntegration`.
 * Added `userAuthorizedScopes` field for `com.databricks.sdk.service.oauth2.GetCustomAppIntegrationOutput`.
 * Added `scopes` and `userAuthorizedScopes` fields for `com.databricks.sdk.service.oauth2.UpdateCustomAppIntegration`.
 * Added `contents` field for `com.databricks.sdk.service.serving.GetOpenApiResponse`.
 * Added `activated`, `activationUrl`, `authenticationType`, `cloud`, `comment`, `createdAt`, `createdBy`, `dataRecipientGlobalMetastoreId`, `ipAccessList`, `metastoreId`, `name`, `owner`, `propertiesKvpairs`, `region`, `sharingCode`, `tokens`, `updatedAt` and `updatedBy` fields for `com.databricks.sdk.service.sharing.RecipientInfo`.
 * Added `expirationTime` field for `com.databricks.sdk.service.sharing.RecipientInfo`.
 * Changed `update()` method for `workspaceClient.recipients()` service to return `com.databricks.sdk.service.sharing.RecipientInfo` class.
 * Changed `update()` method for `workspaceClient.recipients()` service to type `update()` method for `workspaceClient.recipients()` service.
 * Changed `update()` method for `workspaceClient.recipients()` service return type to become non-empty.
 * Changed `create()` method for `workspaceClient.servingEndpoints()` service with new required argument order.
 * Changed `getOpenApi()` method for `workspaceClient.servingEndpoints()` service return type to become non-empty.
 * Changed `patch()` method for `workspaceClient.servingEndpoints()` service to return `com.databricks.sdk.service.serving.EndpointTags` class.
 * Changed `patch()` method for `workspaceClient.servingEndpoints()` service to type `patch()` method for `workspaceClient.servingEndpoints()` service.
 * Changed `com.databricks.sdk.service.serving.EndpointTagList` class to.
 * Changed `collaboratorAlias` field for `com.databricks.sdk.service.cleanrooms.CleanRoomCollaborator` to be required.
 * Changed `collaboratorAlias` field for `com.databricks.sdk.service.cleanrooms.CleanRoomCollaborator` to be required.
 * Changed `behavior` field for `com.databricks.sdk.service.serving.AiGatewayGuardrailPiiBehavior` to no longer be required.
 * Changed `behavior` field for `com.databricks.sdk.service.serving.AiGatewayGuardrailPiiBehavior` to no longer be required.
 * Changed `config` field for `com.databricks.sdk.service.serving.CreateServingEndpoint` to no longer be required.
 * Changed `projectId` and `region` fields for `com.databricks.sdk.service.serving.GoogleCloudVertexAiConfig` to be required.
 * Changed `projectId` and `region` fields for `com.databricks.sdk.service.serving.GoogleCloudVertexAiConfig` to be required.
 * Changed `workloadType` field for `com.databricks.sdk.service.serving.ServedEntityInput` to type `com.databricks.sdk.service.serving.ServingModelWorkloadType` class.
 * Changed `workloadType` field for `com.databricks.sdk.service.serving.ServedEntityOutput` to type `com.databricks.sdk.service.serving.ServingModelWorkloadType` class.
 * Changed `workloadType` field for `com.databricks.sdk.service.serving.ServedModelOutput` to type `com.databricks.sdk.service.serving.ServingModelWorkloadType` class.
 * Removed `securableKind` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Removed `securableKind` field for `com.databricks.sdk.service.catalog.ConnectionInfo`.

OpenAPI SHA: c72c58f97b950fcb924a90ef164bcb10cfcd5ece, Date: 2025-02-03


## Release v0.39.0 (2025-01-20)

### Internal Changes

 * Migrate workflows that need write access to use hosted runners ([#397](https://github.com/databricks/databricks-sdk-java/pull/397)).


### API Changes:

 * Added `noCompute` field for `com.databricks.sdk.service.apps.CreateAppRequest`.
 * Added `hasMore` field for `com.databricks.sdk.service.jobs.BaseJob`.
 * Added `hasMore` field for `com.databricks.sdk.service.jobs.BaseRun`.
 * Added `pageToken` field for `com.databricks.sdk.service.jobs.GetJobRequest`.
 * Added `hasMore` and `nextPageToken` fields for `com.databricks.sdk.service.jobs.Job`.
 * Added `hasMore` field for `com.databricks.sdk.service.jobs.Run`.
 * Added `runAs` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
 * Added `runAs` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
 * Added `authorizationDetails` and `endpointUrl` fields for `com.databricks.sdk.service.serving.DataPlaneInfo`.
 * Added .
 * Changed `update()` method for `accountClient.federationPolicy()` service with new required argument order.
 * Changed `update()` method for `accountClient.servicePrincipalFederationPolicy()` service with new required argument order.
 * Changed `updateMask` field for `com.databricks.sdk.service.oauth2.UpdateAccountFederationPolicyRequest` to no longer be required.
 * Changed `updateMask` field for `com.databricks.sdk.service.oauth2.UpdateServicePrincipalFederationPolicyRequest` to no longer be required.
 * Changed `daysOfWeek` field for `com.databricks.sdk.service.pipelines.RestartWindow` to type `com.databricks.sdk.service.pipelines.DayOfWeekList` class.

OpenAPI SHA: 779817ed8d63031f5ea761fbd25ee84f38feec0d, Date: 2025-01-08


## Release v0.38.0 (2024-12-17)

### API Changes:

 * Added `accountClient.federationPolicy()` service and `accountClient.servicePrincipalFederationPolicy()` service.
 * Added `isSingleNode`, `kind` and `useMlRuntime` fields for `com.databricks.sdk.service.compute.ClusterAttributes`.
 * Added `isSingleNode`, `kind` and `useMlRuntime` fields for `com.databricks.sdk.service.compute.ClusterDetails`.
 * Added `isSingleNode`, `kind` and `useMlRuntime` fields for `com.databricks.sdk.service.compute.ClusterSpec`.
 * Added `isSingleNode`, `kind` and `useMlRuntime` fields for `com.databricks.sdk.service.compute.CreateCluster`.
 * Added `isSingleNode`, `kind` and `useMlRuntime` fields for `com.databricks.sdk.service.compute.EditCluster`.
 * Added `isSingleNode`, `kind` and `useMlRuntime` fields for `com.databricks.sdk.service.compute.UpdateClusterResource`.
 * Added `updateParameterSyntax` field for `com.databricks.sdk.service.dashboards.MigrateDashboardRequest`.
 * Added `cleanRoomsNotebookTask` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Added `cleanRoomsNotebookTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
 * Added `cleanRoomsNotebookTask` field for `com.databricks.sdk.service.jobs.Task`.
 * Changed `daysOfWeek` field for `com.databricks.sdk.service.pipelines.RestartWindow` to type `com.databricks.sdk.service.pipelines.RestartWindowDaysOfWeekList` class.

OpenAPI SHA: a6a317df8327c9b1e5cb59a03a42ffa2aabeef6d, Date: 2024-12-16


## Release v0.37.0 (2024-12-10)

### Internal Changes

 * Update SDK to OpenAPI spec ([#389](https://github.com/databricks/databricks-sdk-java/pull/389)).


### API Changes:

 * Added `com.databricks.sdk.service.cleanrooms` package.
 * Added `delete()` method for `workspaceClient.aibiDashboardEmbeddingAccessPolicy()` service.
 * Added `delete()` method for `workspaceClient.aibiDashboardEmbeddingApprovedDomains()` service.
 * Added `databricksGcpServiceAccount` field for `com.databricks.sdk.service.catalog.CreateCredentialRequest`.
 * Added `databricksGcpServiceAccount` field for `com.databricks.sdk.service.catalog.CredentialInfo`.
 * Added `gcpOptions` field for `com.databricks.sdk.service.catalog.GenerateTemporaryServiceCredentialRequest`.
 * Added `databricksGcpServiceAccount` field for `com.databricks.sdk.service.catalog.UpdateCredentialRequest`.
 * Added `cachedQuerySchema` field for `com.databricks.sdk.service.dashboards.QueryAttachment`.
 * Added .
 * Removed `gcpServiceAccountKey` field for `com.databricks.sdk.service.catalog.CreateCredentialRequest`.

OpenAPI SHA: 7016dcbf2e011459416cf408ce21143bcc4b3a25, Date: 2024-12-05


## Release v0.36.0 (2024-11-20)

### Internal Changes

 * Update Jobs GetRun API to support paginated responses for jobs and ForEach tasks ([#386](https://github.com/databricks/databricks-sdk-java/pull/386)).

### API Changes:

 * Added `servicePrincipalClientId` field for `com.databricks.sdk.service.apps.App`.
 * Added `azureServicePrincipal`, `gcpServiceAccountKey` and `readOnly` fields for `com.databricks.sdk.service.catalog.CreateCredentialRequest`.
 * Added `azureServicePrincipal`, `readOnly` and `usedForManagedStorage` fields for `com.databricks.sdk.service.catalog.CredentialInfo`.
 * Added `azureServicePrincipal` and `readOnly` fields for `com.databricks.sdk.service.catalog.UpdateCredentialRequest`.
 * Added `externalLocationName`, `readOnly` and `url` fields for `com.databricks.sdk.service.catalog.ValidateCredentialRequest`.
 * Added `isDir` field for `com.databricks.sdk.service.catalog.ValidateCredentialResponse`.
 * Changed `createCredential()` and `generateTemporaryServiceCredential()` methods for `workspaceClient.credentials()` service with new required argument order.
 * Changed `accessConnectorId` field for `com.databricks.sdk.service.catalog.AzureManagedIdentity` to be required.
 * Changed `accessConnectorId` field for `com.databricks.sdk.service.catalog.AzureManagedIdentity` to be required.
 * Changed `name` field for `com.databricks.sdk.service.catalog.CreateCredentialRequest` to be required.
 * Changed `credentialName` field for `com.databricks.sdk.service.catalog.GenerateTemporaryServiceCredentialRequest` to be required.

OpenAPI SHA: f2385add116e3716c8a90a0b68e204deb40f996c, Date: 2024-11-15

## Release v0.35.0 (2024-11-07)

### New Features and Improvements

 * DatabricksConfig: Add clone() support ([#376](https://github.com/databricks/databricks-sdk-java/pull/376)).


### Bug Fixes

 * Fix vulnerabilities in the present SDK version ([#383](https://github.com/databricks/databricks-sdk-java/pull/383)).


### Internal Changes

 * Add test instructions for external contributors ([#370](https://github.com/databricks/databricks-sdk-java/pull/370)).
 * Always write message for manual test integration ([#374](https://github.com/databricks/databricks-sdk-java/pull/374)).
 * Automatically trigger integration tests on PR ([#369](https://github.com/databricks/databricks-sdk-java/pull/369)).
 * Move templates in the code generator ([#373](https://github.com/databricks/databricks-sdk-java/pull/373)).
 * Refresh PR template ([#381](https://github.com/databricks/databricks-sdk-java/pull/381)).


### API Changes:

 * Added `workspaceClient.aibiDashboardEmbeddingAccessPolicy()` service and `workspaceClient.aibiDashboardEmbeddingApprovedDomains()` service.
 * Added `workspaceClient.credentials()` service.
 * Added `appDeployment` field for `com.databricks.sdk.service.apps.CreateAppDeploymentRequest`.
 * Added `app` field for `com.databricks.sdk.service.apps.CreateAppRequest`.
 * Added `app` field for `com.databricks.sdk.service.apps.UpdateAppRequest`.
 * Added `table` field for `com.databricks.sdk.service.catalog.CreateOnlineTableRequest`.
 * Added `azureAad` field for `com.databricks.sdk.service.catalog.GenerateTemporaryTableCredentialResponse`.
 * Added `omitUsername` field for `com.databricks.sdk.service.catalog.ListTablesRequest`.
 * Added `fullName` field for `com.databricks.sdk.service.catalog.StorageCredentialInfo`.
 * Added `dashboard` field for `com.databricks.sdk.service.dashboards.CreateDashboardRequest`.
 * Added `schedule` field for `com.databricks.sdk.service.dashboards.CreateScheduleRequest`.
 * Added `subscription` field for `com.databricks.sdk.service.dashboards.CreateSubscriptionRequest`.
 * Added `warehouseId` field for `com.databricks.sdk.service.dashboards.Schedule`.
 * Added `dashboard` field for `com.databricks.sdk.service.dashboards.UpdateDashboardRequest`.
 * Added `schedule` field for `com.databricks.sdk.service.dashboards.UpdateScheduleRequest`.
 * Added `only` field for `com.databricks.sdk.service.jobs.RunNow`.
 * Added `pageToken` field for `com.databricks.sdk.service.oauth2.ListServicePrincipalSecretsRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.oauth2.ListServicePrincipalSecretsResponse`.
 * Added `restartWindow` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
 * Added `restartWindow` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
 * Added `connectionName` field for `com.databricks.sdk.service.pipelines.IngestionGatewayPipelineDefinition`.
 * Added `restartWindow` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
 * Added `isNoPublicIpEnabled` field for `com.databricks.sdk.service.provisioning.CreateWorkspaceRequest`.
 * Added `privateAccessSettingsId` field for `com.databricks.sdk.service.provisioning.UpdateWorkspaceRequest`.
 * Added `externalCustomerInfo` and `isNoPublicIpEnabled` fields for `com.databricks.sdk.service.provisioning.Workspace`.
 * Added `lastUsedDay` field for `com.databricks.sdk.service.settings.TokenInfo`.
 * Changed `create()` method for `workspaceClient.apps()` service with new required argument order.
 * Changed `executeMessageQuery()` method for `workspaceClient.genie()` service . New request type is `com.databricks.sdk.service.dashboards.GenieExecuteMessageQueryRequest` class.
 * Changed `executeMessageQuery()` method for `workspaceClient.genie()` service to type `executeMessageQuery()` method for `workspaceClient.genie()` service.
 * Changed `create()`, `createSchedule()`, `createSubscription()` and `updateSchedule()` methods for `workspaceClient.lakeview()` service with new required argument order.
 * Removed `workspaceClient.cleanRooms()` service.
 * Removed `deploymentId`, `mode` and `sourceCodePath` fields for `com.databricks.sdk.service.apps.CreateAppDeploymentRequest`.
 * Removed `description`, `name` and `resources` fields for `com.databricks.sdk.service.apps.CreateAppRequest`.
 * Removed `description` and `resources` fields for `com.databricks.sdk.service.apps.UpdateAppRequest`.
 * Removed `name` and `spec` fields for `com.databricks.sdk.service.catalog.CreateOnlineTableRequest`.
 * Removed `displayName`, `parentPath`, `serializedDashboard` and `warehouseId` fields for `com.databricks.sdk.service.dashboards.CreateDashboardRequest`.
 * Removed `cronSchedule`, `displayName` and `pauseStatus` fields for `com.databricks.sdk.service.dashboards.CreateScheduleRequest`.
 * Removed `subscriber` field for `com.databricks.sdk.service.dashboards.CreateSubscriptionRequest`.
 * Removed `displayName`, `etag`, `serializedDashboard` and `warehouseId` fields for `com.databricks.sdk.service.dashboards.UpdateDashboardRequest`.
 * Removed `cronSchedule`, `displayName`, `etag` and `pauseStatus` fields for `com.databricks.sdk.service.dashboards.UpdateScheduleRequest`.
 * Removed `prevPageToken` field for `com.databricks.sdk.service.jobs.Run`.

OpenAPI SHA: d25296d2f4aa7bd6195c816fdf82e0f960f775da, Date: 2024-11-07


## Release v0.34.0 (2024-10-22)

### New Features and Improvements

 * Experimental: Make retry strategy configurable ([#363](https://github.com/databricks/databricks-sdk-java/pull/363)).


### Bug Fixes

 * CommonHttpsClient Builder - set timeout correctly ([#362](https://github.com/databricks/databricks-sdk-java/pull/362)).




## Release v0.33.0 (2024-10-18)

### Bug Fixes

 * Fix Ubuntu unit tests on Github Actions ([#366](https://github.com/databricks/databricks-sdk-java/pull/366)).


### API Changes:

 * Added `workspaceClient.disableLegacyDbfs()` service.
 * Added `com.databricks.sdk.service.apps.AppResource`, `com.databricks.sdk.service.apps.AppResourceJob`, `com.databricks.sdk.service.apps.AppResourceJobJobPermission`, `com.databricks.sdk.service.apps.AppResourceSecret`, `com.databricks.sdk.service.apps.AppResourceSecretSecretPermission`, `com.databricks.sdk.service.apps.AppResourceServingEndpoint`, `com.databricks.sdk.service.apps.AppResourceServingEndpointServingEndpointPermission`, `com.databricks.sdk.service.apps.AppResourceSqlWarehouse` and `com.databricks.sdk.service.apps.AppResourceSqlWarehouseSqlWarehousePermission` classes.
 * Added `com.databricks.sdk.service.pipelines.ReportSpec` class.
 * Added `com.databricks.sdk.service.settings.DeleteDisableLegacyDbfsRequest`, `com.databricks.sdk.service.settings.DeleteDisableLegacyDbfsResponse`, `com.databricks.sdk.service.settings.DisableLegacyDbfs`, `com.databricks.sdk.service.settings.GetDisableLegacyDbfsRequest` and `com.databricks.sdk.service.settings.UpdateDisableLegacyDbfsRequest` classes.
 * Added `com.databricks.sdk.service.workspace.CreateCredentialsRequest`, `com.databricks.sdk.service.workspace.CreateRepoRequest`, `com.databricks.sdk.service.workspace.CreateRepoResponse`, `com.databricks.sdk.service.workspace.DeleteCredentialsRequest`, `Object`, `Object`, `com.databricks.sdk.service.workspace.GetCredentialsRequest`, `com.databricks.sdk.service.workspace.GetRepoResponse`, `com.databricks.sdk.service.workspace.ListCredentialsResponse`, `com.databricks.sdk.service.workspace.UpdateCredentialsRequest`, `Object`, `com.databricks.sdk.service.workspace.UpdateRepoRequest` and `Object` classes.
 * Added `defaultSourceCodePath` and `resources` fields for `com.databricks.sdk.service.apps.App`.
 * Added `resources` field for `com.databricks.sdk.service.apps.CreateAppRequest`.
 * Added `resources` field for `com.databricks.sdk.service.apps.UpdateAppRequest`.
 * Added `unityCatalogProvisioningState` field for `com.databricks.sdk.service.catalog.OnlineTable`.
 * Added `isTruncated` field for `com.databricks.sdk.service.dashboards.Result`.
 * Added `effectiveBudgetPolicyId` field for `com.databricks.sdk.service.jobs.BaseJob`.
 * Added `budgetPolicyId` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `effectiveBudgetPolicyId` field for `com.databricks.sdk.service.jobs.Job`.
 * Added `budgetPolicyId` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `budgetPolicyId` field for `com.databricks.sdk.service.jobs.SubmitRun`.
 * Added `schema` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
 * Added `schema` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
 * Added `report` field for `com.databricks.sdk.service.pipelines.IngestionConfig`.
 * Added `schema` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
 * Added `sequenceBy` field for `com.databricks.sdk.service.pipelines.TableSpecificConfig`.
 * Added `notifyOnOk` field for `com.databricks.sdk.service.sql.Alert`.
 * Added `notifyOnOk` field for `com.databricks.sdk.service.sql.CreateAlertRequestAlert`.
 * Added `notifyOnOk` field for `com.databricks.sdk.service.sql.ListAlertsResponseAlert`.
 * Added `notifyOnOk` field for `com.databricks.sdk.service.sql.UpdateAlertRequestAlert`.
 * Added `credentialId`, `gitProvider` and `gitUsername` fields for `com.databricks.sdk.service.workspace.GetCredentialsResponse`.
 * Changed `create()` method for `workspaceClient.gitCredentials()` service . New request type is `com.databricks.sdk.service.workspace.CreateCredentialsRequest` class.
 * Changed `delete()` method for `workspaceClient.gitCredentials()` service to return `Object` class.
 * Changed `delete()` method for `workspaceClient.gitCredentials()` service . New request type is `com.databricks.sdk.service.workspace.DeleteCredentialsRequest` class.
 * Changed `get()` method for `workspaceClient.gitCredentials()` service to return `com.databricks.sdk.service.workspace.GetCredentialsResponse` class.
 * Changed `get()` method for `workspaceClient.gitCredentials()` service . New request type is `com.databricks.sdk.service.workspace.GetCredentialsRequest` class.
 * Changed `list()` method for `workspaceClient.gitCredentials()` service to return `com.databricks.sdk.service.workspace.ListCredentialsResponse` class.
 * Changed `update()` method for `workspaceClient.gitCredentials()` service to return `Object` class.
 * Changed `update()` method for `workspaceClient.gitCredentials()` service . New request type is `com.databricks.sdk.service.workspace.UpdateCredentialsRequest` class.
 * Changed `create()` method for `workspaceClient.repos()` service . New request type is `com.databricks.sdk.service.workspace.CreateRepoRequest` class.
 * Changed `create()` method for `workspaceClient.repos()` service to return `com.databricks.sdk.service.workspace.CreateRepoResponse` class.
 * Changed `delete()` method for `workspaceClient.repos()` service to return `Object` class.
 * Changed `get()` method for `workspaceClient.repos()` service to return `com.databricks.sdk.service.workspace.GetRepoResponse` class.
 * Changed `update()` method for `workspaceClient.repos()` service to return `Object` class.
 * Changed `update()` method for `workspaceClient.repos()` service . New request type is `com.databricks.sdk.service.workspace.UpdateRepoRequest` class.
 * Changed `credentialId` and `gitProvider` fields for `com.databricks.sdk.service.workspace.CreateCredentialsResponse` to be required.
 * Changed `credentialId` field for `com.databricks.sdk.service.workspace.CredentialInfo` to be required.
 * Changed `patterns` field for `com.databricks.sdk.service.workspace.SparseCheckout` to `com.databricks.sdk.service.workspace.List` class.
 * Changed `patterns` field for `com.databricks.sdk.service.workspace.SparseCheckoutUpdate` to `com.databricks.sdk.service.workspace.List` class.
 * Removed `com.databricks.sdk.service.workspace.CreateCredentials`, `com.databricks.sdk.service.workspace.CreateRepo`, `com.databricks.sdk.service.workspace.DeleteGitCredentialRequest`, `com.databricks.sdk.service.workspace.GetGitCredentialRequest`, `com.databricks.sdk.service.workspace.SparseCheckoutPattern`, `com.databricks.sdk.service.workspace.UpdateCredentials`, `com.databricks.sdk.service.workspace.UpdateRepo` and `Object` classes.
 * Removed `credentials` field for `com.databricks.sdk.service.workspace.GetCredentialsResponse`.

OpenAPI SHA: cf9c61453990df0f9453670f2fe68e1b128647a2, Date: 2024-10-14


## Release v0.32.2 (2024-10-08)

### Bug Fixes

 * Make `UserAgent`'s `otherInfo` thread-safe ([#357](https://github.com/databricks/databricks-sdk-java/pull/357)).




## Release v0.32.1 (2024-10-03)

### Bug Fixes

 * Retry on too many auth requests ([#355](https://github.com/databricks/databricks-sdk-java/pull/355)).




## Release v0.32.0 (2024-09-26)

### Bug Fixes

 * Fix listAccountMetastoreAssignments Integration test ([#350](https://github.com/databricks/databricks-sdk-java/pull/350))
 * Fix parsing issue in ErrorDetail ([#328](https://github.com/databricks/databricks-sdk-java/pull/328))

### Internal Changes

 * Update SDK to OpenAPI spec ([#346](https://github.com/databricks/databricks-sdk-java/pull/346)).
 * Add DCO guidelines ([#351](https://github.com/databricks/databricks-sdk-java/pull/351))


### API Changes:

 * Added `workspaceClient.disableLegacyAccess()` service and `accountClient.disableLegacyFeatures()` service.
 * Added `workspaceClient.temporaryTableCredentials()` service.
 * Added `putAiGateway()` method for `workspaceClient.servingEndpoints()` service.
 * Added `com.databricks.sdk.service.apps.ApplicationState`, `com.databricks.sdk.service.apps.ApplicationStatus`, `com.databricks.sdk.service.apps.ComputeState` and `com.databricks.sdk.service.apps.ComputeStatus` classes.
 * Added `com.databricks.sdk.service.catalog.AwsCredentials`, `com.databricks.sdk.service.catalog.AzureUserDelegationSas`, `com.databricks.sdk.service.catalog.GcpOauthToken`, `com.databricks.sdk.service.catalog.GenerateTemporaryTableCredentialRequest`, `com.databricks.sdk.service.catalog.GenerateTemporaryTableCredentialResponse`, `com.databricks.sdk.service.catalog.R2Credentials` and `com.databricks.sdk.service.catalog.TableOperation` classes.
 * Added `com.databricks.sdk.service.serving.AiGatewayConfig`, `com.databricks.sdk.service.serving.AiGatewayGuardrailParameters`, `com.databricks.sdk.service.serving.AiGatewayGuardrailPiiBehavior`, `com.databricks.sdk.service.serving.AiGatewayGuardrailPiiBehaviorBehavior`, `com.databricks.sdk.service.serving.AiGatewayGuardrails`, `com.databricks.sdk.service.serving.AiGatewayInferenceTableConfig`, `com.databricks.sdk.service.serving.AiGatewayRateLimit`, `com.databricks.sdk.service.serving.AiGatewayRateLimitKey`, `com.databricks.sdk.service.serving.AiGatewayRateLimitRenewalPeriod`, `com.databricks.sdk.service.serving.AiGatewayUsageTrackingConfig`, `com.databricks.sdk.service.serving.PutAiGatewayRequest` and `com.databricks.sdk.service.serving.PutAiGatewayResponse` classes.
 * Added `com.databricks.sdk.service.settings.BooleanMessage`, `com.databricks.sdk.service.settings.DeleteDisableLegacyAccessRequest`, `com.databricks.sdk.service.settings.DeleteDisableLegacyAccessResponse`, `com.databricks.sdk.service.settings.DeleteDisableLegacyFeaturesRequest`, `com.databricks.sdk.service.settings.DeleteDisableLegacyFeaturesResponse`, `com.databricks.sdk.service.settings.DisableLegacyAccess`, `com.databricks.sdk.service.settings.DisableLegacyFeatures`, `com.databricks.sdk.service.settings.GetDisableLegacyAccessRequest`, `com.databricks.sdk.service.settings.GetDisableLegacyFeaturesRequest`, `com.databricks.sdk.service.settings.UpdateDisableLegacyAccessRequest` and `com.databricks.sdk.service.settings.UpdateDisableLegacyFeaturesRequest` classes.
 * Added `appStatus` and `computeStatus` fields for `com.databricks.sdk.service.apps.App`.
 * Added `deploymentId` field for `com.databricks.sdk.service.apps.CreateAppDeploymentRequest`.
 * Added `externalAccessEnabled` field for `com.databricks.sdk.service.catalog.GetMetastoreSummaryResponse`.
 * Added `includeManifestCapabilities` field for `com.databricks.sdk.service.catalog.GetTableRequest`.
 * Added `includeManifestCapabilities` field for `com.databricks.sdk.service.catalog.ListSummariesRequest`.
 * Added `includeManifestCapabilities` field for `com.databricks.sdk.service.catalog.ListTablesRequest`.
 * Added `externalAccessEnabled` field for `com.databricks.sdk.service.catalog.MetastoreInfo`.
 * Added `budgetPolicyId` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
 * Added `budgetPolicyId` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
 * Added `effectiveBudgetPolicyId` field for `com.databricks.sdk.service.pipelines.GetPipelineResponse`.
 * Added `budgetPolicyId` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
 * Added `aiGateway` field for `com.databricks.sdk.service.serving.CreateServingEndpoint`.
 * Added `aiGateway` field for `com.databricks.sdk.service.serving.ServingEndpoint`.
 * Added `aiGateway` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
 * Added `workspaceId` field for `com.databricks.sdk.service.settings.TokenInfo`.
 * Changed `delete()`, `start()` and `stop()` methods for `workspaceClient.apps()` service to return `com.databricks.sdk.service.apps.App` class.
 * Changed `deploy()` method for `workspaceClient.apps()` service with new required argument order.
 * Changed `sourceCodePath` field for `com.databricks.sdk.service.apps.AppDeployment` to no longer be required.
 * Changed `sourceCodePath` field for `com.databricks.sdk.service.apps.CreateAppDeploymentRequest` to no longer be required.
 * Changed `returnParams` and `routineDependencies` fields for `com.databricks.sdk.service.catalog.CreateFunction` to no longer be required.
 * Removed `com.databricks.sdk.service.apps.AppState`, `com.databricks.sdk.service.apps.AppStatus`, `Object` and `Object` classes.
 * Removed `com.databricks.sdk.service.sql.ClientCallContext`, `com.databricks.sdk.service.sql.EncodedText`, `com.databricks.sdk.service.sql.EncodedTextEncoding`, `com.databricks.sdk.service.sql.QuerySource`, `com.databricks.sdk.service.sql.QuerySourceDriverInfo`, `com.databricks.sdk.service.sql.QuerySourceEntryPoint`, `com.databricks.sdk.service.sql.QuerySourceJobManager`, `com.databricks.sdk.service.sql.QuerySourceTrigger` and `com.databricks.sdk.service.sql.ServerlessChannelInfo` classes.
 * Removed `status` field for `com.databricks.sdk.service.apps.App`.
 * Removed `querySource` field for `com.databricks.sdk.service.sql.QueryInfo`.

OpenAPI SHA: 6f6b1371e640f2dfeba72d365ac566368656f6b6, Date: 2024-09-19


## Release v0.31.1 (2024-09-16)

### New Features and Improvements

 * Remove proxy settings from databricks config and use commons http client builder for connection manager ([#337](https://github.com/databricks/databricks-sdk-java/pull/337)).


### Bug Fixes

 * Remove Path Parameters from JSON body ([#344](https://github.com/databricks/databricks-sdk-java/pull/344)).
 * Stop pagination on empty next page token ([#343](https://github.com/databricks/databricks-sdk-java/pull/343)).




## Release v0.31.0 (2024-09-04)

### New Features and Improvements

 * Add a way to provide non proxy hosts ([#331](https://github.com/databricks/databricks-sdk-java/pull/331)).
 * Add support for discovery URL ([#336](https://github.com/databricks/databricks-sdk-java/pull/336)).
 * Provide SSLSocketFactory in HttpClient ([#333](https://github.com/databricks/databricks-sdk-java/pull/333)).


### Bug Fixes

 * DatabricksConfig: newWithWorkspaceHost should retain authType ([#338](https://github.com/databricks/databricks-sdk-java/pull/338)).
 * Handle login.html incorrect validation for private link ([#340](https://github.com/databricks/databricks-sdk-java/pull/340)).


### Internal Changes

 * Fix nightly test failure ([#339](https://github.com/databricks/databricks-sdk-java/pull/339)).


### API Changes:

 * Added `regenerateDashboard()` method for `workspaceClient.qualityMonitors()` service.
 * Added `com.databricks.sdk.service.catalog.RegenerateDashboardRequest` and `com.databricks.sdk.service.catalog.RegenerateDashboardResponse` classes.
 * Added `com.databricks.sdk.service.jobs.QueueDetails`, `com.databricks.sdk.service.jobs.QueueDetailsCodeCode`, `com.databricks.sdk.service.jobs.RunLifecycleStateV2State`, `com.databricks.sdk.service.jobs.RunStatus`, `com.databricks.sdk.service.jobs.TerminationCodeCode`, `com.databricks.sdk.service.jobs.TerminationDetails` and `com.databricks.sdk.service.jobs.TerminationTypeType` classes.
 * Added `status` field for `com.databricks.sdk.service.jobs.BaseRun`.
 * Added `status` field for `com.databricks.sdk.service.jobs.RepairHistoryItem`.
 * Added `status` field for `com.databricks.sdk.service.jobs.Run`.
 * Added `status` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Added `maxProvisionedThroughput` and `minProvisionedThroughput` fields for `com.databricks.sdk.service.serving.ServedModelInput`.
 * Added `columnsToSync` field for `com.databricks.sdk.service.vectorsearch.DeltaSyncVectorIndexSpecRequest`.
 * Changed `workloadSize` field for `com.databricks.sdk.service.serving.ServedModelInput` to no longer be required.

OpenAPI SHA: d05898328669a3f8ab0c2ecee37db2673d3ea3f7, Date: 2024-09-04


## Release v0.30.0 (2024-08-21)

### API Changes:

 * Added `workspaceClient.policyComplianceForClusters()` service.
 * Added `workspaceClient.policyComplianceForJobs()` service.
 * Added `workspaceClient.resourceQuotas()` service.
 * Added `com.databricks.sdk.service.catalog.GetQuotaRequest`, `com.databricks.sdk.service.catalog.GetQuotaResponse`, `com.databricks.sdk.service.catalog.ListQuotasRequest`, `com.databricks.sdk.service.catalog.ListQuotasResponse` and `com.databricks.sdk.service.catalog.QuotaInfo` classes.
 * Added `com.databricks.sdk.service.compute.ClusterCompliance`, `com.databricks.sdk.service.compute.ClusterSettingsChange`, `com.databricks.sdk.service.compute.EnforceClusterComplianceRequest`, `com.databricks.sdk.service.compute.EnforceClusterComplianceResponse`, `com.databricks.sdk.service.compute.GetClusterComplianceRequest`, `com.databricks.sdk.service.compute.GetClusterComplianceResponse`, `com.databricks.sdk.service.compute.ListClusterCompliancesRequest` and `com.databricks.sdk.service.compute.ListClusterCompliancesResponse` classes.
 * Added `com.databricks.sdk.service.jobs.EnforcePolicyComplianceForJobResponseJobClusterSettingsChange`, `com.databricks.sdk.service.jobs.EnforcePolicyComplianceRequest`, `com.databricks.sdk.service.jobs.EnforcePolicyComplianceResponse`, `com.databricks.sdk.service.jobs.GetPolicyComplianceRequest`, `com.databricks.sdk.service.jobs.GetPolicyComplianceResponse`, `com.databricks.sdk.service.jobs.JobCompliance`, `com.databricks.sdk.service.jobs.ListJobComplianceForPolicyResponse` and `com.databricks.sdk.service.jobs.ListJobComplianceRequest` classes.
 * Added `fallback` field for `com.databricks.sdk.service.catalog.CreateExternalLocation`.
 * Added `fallback` field for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
 * Added `fallback` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.
 * Added `jobRunId` field for `com.databricks.sdk.service.jobs.BaseRun`.
 * Added `jobRunId` field for `com.databricks.sdk.service.jobs.Run`.
 * Added `includeMetrics` field for `com.databricks.sdk.service.sql.ListQueryHistoryRequest`.
 * Added `statementIds` field for `com.databricks.sdk.service.sql.QueryFilter`.
 * Removed `com.databricks.sdk.service.sql.ContextFilter` class.
 * Removed `contextFilter` field for `com.databricks.sdk.service.sql.QueryFilter`.
 * Removed `pipelineId` and `pipelineUpdateId` fields for `com.databricks.sdk.service.sql.QuerySource`.

OpenAPI SHA: 3eae49b444cac5a0118a3503e5b7ecef7f96527a, Date: 2024-08-21


## Release v0.29.0 (2024-08-13)

### Internal Changes

 * Test that Jobs API endpoints are pinned to 2.1 ([#319](https://github.com/databricks/databricks-sdk-java/pull/319)).


### API Changes:

 * Added `update()` method for `workspaceClient.clusters()` service.
 * Added `com.databricks.sdk.service.compute.UpdateCluster`, `com.databricks.sdk.service.compute.UpdateClusterResource` and `Object` classes.
 * Added `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition` class.
 * Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.catalog.GetBindingsRequest`.
 * Added `includeAliases` field for `com.databricks.sdk.service.catalog.GetByAliasRequest`.
 * Added `includeAliases` field for `com.databricks.sdk.service.catalog.GetModelVersionRequest`.
 * Added `includeAliases` field for `com.databricks.sdk.service.catalog.GetRegisteredModelRequest`.
 * Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.catalog.ListSystemSchemasRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.catalog.ListSystemSchemasResponse`.
 * Added `aliases` field for `com.databricks.sdk.service.catalog.ModelVersionInfo`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.catalog.WorkspaceBindingsResponse`.
 * Added `version` field for `com.databricks.sdk.service.compute.GetPolicyFamilyRequest`.
 * Added `id` field for `com.databricks.sdk.service.dashboards.QueryAttachment`.
 * Added `id` field for `com.databricks.sdk.service.dashboards.TextAttachment`.
 * Added `expirationTime` field for `com.databricks.sdk.service.sharing.CreateRecipient`.
 * Added `expirationTime` field for `com.databricks.sdk.service.sharing.UpdateRecipient`.
 * Changed `create()` and `edit()` methods for `workspaceClient.clusterPolicies()` service with new required argument order.
 * Changed `get()` method for `workspaceClient.modelVersions()` service to return `com.databricks.sdk.service.catalog.ModelVersionInfo` class.
 * Changed `name` field for `com.databricks.sdk.service.compute.CreatePolicy` to no longer be required.
 * Changed `name` field for `com.databricks.sdk.service.compute.EditPolicy` to no longer be required.
 * Changed `policyFamilyId` field for `com.databricks.sdk.service.compute.GetPolicyFamilyRequest` to `String` class.
 * Changed `policyFamilies` field for `com.databricks.sdk.service.compute.ListPolicyFamiliesResponse` to no longer be required.
 * Changed `definition`, `description`, `name` and `policyFamilyId` fields for `com.databricks.sdk.service.compute.PolicyFamily` to no longer be required.
 * Changed `accessControlList` field for `com.databricks.sdk.service.jobs.CreateJob` to `com.databricks.sdk.service.jobs.JobAccessControlRequestList` class.
 * Changed `accessControlList` field for `com.databricks.sdk.service.jobs.SubmitRun` to `com.databricks.sdk.service.jobs.JobAccessControlRequestList` class.
 * Changed `ingestionDefinition` field for `com.databricks.sdk.service.pipelines.CreatePipeline` to `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition` class.
 * Changed `ingestionDefinition` field for `com.databricks.sdk.service.pipelines.EditPipeline` to `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition` class.
 * Changed `ingestionDefinition` field for `com.databricks.sdk.service.pipelines.PipelineSpec` to `com.databricks.sdk.service.pipelines.IngestionPipelineDefinition` class.
 * Removed `com.databricks.sdk.service.pipelines.ManagedIngestionPipelineDefinition` class.
 * Removed `com.databricks.sdk.service.compute.PolicyFamilyId` class.

OpenAPI SHA: f98c07f9c71f579de65d2587bb0292f83d10e55d, Date: 2024-08-12


## Release v0.28.0 (2024-08-01)

### Bug Fixes

 * Add missing token URL and client ID in Github OIDC Credentials Provider ([#322](https://github.com/databricks/databricks-sdk-java/pull/322)).


### Internal Changes

 * Add example for workspace unified authentication ([#320](https://github.com/databricks/databricks-sdk-java/pull/320)).
 * Fix processing of `quoted` titles ([#314](https://github.com/databricks/databricks-sdk-java/pull/314)).
 * Fixed SqlIT integration tests ([#326](https://github.com/databricks/databricks-sdk-java/pull/326)).
 * Move PR message validation to a separate workflow ([#312](https://github.com/databricks/databricks-sdk-java/pull/312)).
 * Trigger the validate workflow in the merge queue ([#313](https://github.com/databricks/databricks-sdk-java/pull/313)).
 * Update OpenAPI spec ([#316](https://github.com/databricks/databricks-sdk-java/pull/316)).


### API Changes:

 * Added `com.databricks.sdk.service.apps` package.
 * Added `accountClient.usageDashboards()` service.
 * Added `workspaceClient.alertsLegacy()` service, `workspaceClient.queriesLegacy()` service and `workspaceClient.queryVisualizationsLegacy()` service.
 * Added `workspaceClient.genie()` service.
 * Added `workspaceClient.notificationDestinations()` service.
 * Added `listVisualizations()` method for `workspaceClient.queries()` service.
 * Added `com.databricks.sdk.service.catalog.GetBindingsSecurableType` and `com.databricks.sdk.service.catalog.UpdateBindingsSecurableType` classes.
 * Added `com.databricks.sdk.service.pipelines.PipelineStateInfoHealth` class.
 * Added `com.databricks.sdk.service.billing.ActionConfiguration`, `com.databricks.sdk.service.billing.ActionConfigurationType`, `com.databricks.sdk.service.billing.AlertConfiguration`, `com.databricks.sdk.service.billing.AlertConfigurationQuantityType`, `com.databricks.sdk.service.billing.AlertConfigurationTimePeriod`, `com.databricks.sdk.service.billing.AlertConfigurationTriggerType`, `com.databricks.sdk.service.billing.BudgetConfiguration`, `com.databricks.sdk.service.billing.BudgetConfigurationFilter`, `com.databricks.sdk.service.billing.BudgetConfigurationFilterClause`, `com.databricks.sdk.service.billing.BudgetConfigurationFilterOperator`, `com.databricks.sdk.service.billing.BudgetConfigurationFilterTagClause`, `com.databricks.sdk.service.billing.BudgetConfigurationFilterWorkspaceIdClause`, `com.databricks.sdk.service.billing.CreateBillingUsageDashboardRequest`, `com.databricks.sdk.service.billing.CreateBillingUsageDashboardResponse`, `com.databricks.sdk.service.billing.CreateBudgetConfigurationBudget`, `com.databricks.sdk.service.billing.CreateBudgetConfigurationBudgetActionConfigurations`, `com.databricks.sdk.service.billing.CreateBudgetConfigurationBudgetAlertConfigurations`, `com.databricks.sdk.service.billing.CreateBudgetConfigurationRequest`, `com.databricks.sdk.service.billing.CreateBudgetConfigurationResponse`, `com.databricks.sdk.service.billing.DeleteBudgetConfigurationRequest`, `Object`, `com.databricks.sdk.service.billing.GetBillingUsageDashboardRequest`, `com.databricks.sdk.service.billing.GetBillingUsageDashboardResponse`, `com.databricks.sdk.service.billing.GetBudgetConfigurationRequest`, `com.databricks.sdk.service.billing.GetBudgetConfigurationResponse`, `com.databricks.sdk.service.billing.ListBudgetConfigurationsRequest`, `com.databricks.sdk.service.billing.ListBudgetConfigurationsResponse`, `com.databricks.sdk.service.billing.UpdateBudgetConfigurationBudget`, `com.databricks.sdk.service.billing.UpdateBudgetConfigurationRequest`, `com.databricks.sdk.service.billing.UpdateBudgetConfigurationResponse` and `com.databricks.sdk.service.billing.UsageDashboardType` classes.
 * Added `com.databricks.sdk.service.compute.ListClustersFilterBy`, `com.databricks.sdk.service.compute.ListClustersSortBy`, `com.databricks.sdk.service.compute.ListClustersSortByDirection` and `com.databricks.sdk.service.compute.ListClustersSortByField` classes.
 * Added `com.databricks.sdk.service.dashboards.ExecuteMessageQueryRequest`, `com.databricks.sdk.service.dashboards.GenieAttachment`, `com.databricks.sdk.service.dashboards.GenieConversation`, `com.databricks.sdk.service.dashboards.GenieCreateConversationMessageRequest`, `com.databricks.sdk.service.dashboards.GenieGetConversationMessageRequest`, `com.databricks.sdk.service.dashboards.GenieGetMessageQueryResultRequest`, `com.databricks.sdk.service.dashboards.GenieGetMessageQueryResultResponse`, `com.databricks.sdk.service.dashboards.GenieMessage`, `com.databricks.sdk.service.dashboards.GenieStartConversationMessageRequest`, `com.databricks.sdk.service.dashboards.GenieStartConversationResponse`, `com.databricks.sdk.service.dashboards.MessageError`, `com.databricks.sdk.service.dashboards.MessageErrorType`, `com.databricks.sdk.service.dashboards.MessageStatus`, `com.databricks.sdk.service.dashboards.QueryAttachment`, `com.databricks.sdk.service.dashboards.Result` and `com.databricks.sdk.service.dashboards.TextAttachment` classes.
 * Added `Object`, `com.databricks.sdk.service.iam.MigratePermissionsRequest` and `com.databricks.sdk.service.iam.MigratePermissionsResponse` classes.
 * Added `com.databricks.sdk.service.oauth2.ListCustomAppIntegrationsRequest` and `com.databricks.sdk.service.oauth2.ListPublishedAppIntegrationsRequest` classes.
 * Added `com.databricks.sdk.service.serving.GoogleCloudVertexAiConfig` class.
 * Added `com.databricks.sdk.service.settings.Config`, `com.databricks.sdk.service.settings.CreateNotificationDestinationRequest`, `com.databricks.sdk.service.settings.DeleteNotificationDestinationRequest`, `com.databricks.sdk.service.settings.DestinationType`, `com.databricks.sdk.service.settings.EmailConfig`, `Object`, `com.databricks.sdk.service.settings.GenericWebhookConfig`, `com.databricks.sdk.service.settings.GetNotificationDestinationRequest`, `com.databricks.sdk.service.settings.ListNotificationDestinationsRequest`, `com.databricks.sdk.service.settings.ListNotificationDestinationsResponse`, `com.databricks.sdk.service.settings.ListNotificationDestinationsResult`, `com.databricks.sdk.service.settings.MicrosoftTeamsConfig`, `com.databricks.sdk.service.settings.NotificationDestination`, `com.databricks.sdk.service.settings.PagerdutyConfig`, `com.databricks.sdk.service.settings.SlackConfig` and `com.databricks.sdk.service.settings.UpdateNotificationDestinationRequest` classes.
 * Added `com.databricks.sdk.service.sql.AlertCondition`, `com.databricks.sdk.service.sql.AlertConditionOperand`, `com.databricks.sdk.service.sql.AlertConditionThreshold`, `com.databricks.sdk.service.sql.AlertOperandColumn`, `com.databricks.sdk.service.sql.AlertOperandValue`, `com.databricks.sdk.service.sql.AlertOperator`, `com.databricks.sdk.service.sql.ClientCallContext`, `com.databricks.sdk.service.sql.ContextFilter`, `com.databricks.sdk.service.sql.CreateAlertRequest`, `com.databricks.sdk.service.sql.CreateAlertRequestAlert`, `com.databricks.sdk.service.sql.CreateQueryRequest`, `com.databricks.sdk.service.sql.CreateQueryRequestQuery`, `com.databricks.sdk.service.sql.CreateQueryVisualizationsLegacyRequest`, `com.databricks.sdk.service.sql.CreateVisualizationRequest`, `com.databricks.sdk.service.sql.CreateVisualizationRequestVisualization`, `com.databricks.sdk.service.sql.DatePrecision`, `com.databricks.sdk.service.sql.DateRange`, `com.databricks.sdk.service.sql.DateRangeValue`, `com.databricks.sdk.service.sql.DateRangeValueDynamicDateRange`, `com.databricks.sdk.service.sql.DateValue`, `com.databricks.sdk.service.sql.DateValueDynamicDate`, `com.databricks.sdk.service.sql.DeleteAlertsLegacyRequest`, `com.databricks.sdk.service.sql.DeleteQueriesLegacyRequest`, `com.databricks.sdk.service.sql.DeleteQueryVisualizationsLegacyRequest`, `com.databricks.sdk.service.sql.DeleteVisualizationRequest`, `Object`, `com.databricks.sdk.service.sql.EncodedText`, `com.databricks.sdk.service.sql.EncodedTextEncoding`, `com.databricks.sdk.service.sql.EnumValue`, `com.databricks.sdk.service.sql.GetAlertsLegacyRequest`, `com.databricks.sdk.service.sql.GetQueriesLegacyRequest`, `com.databricks.sdk.service.sql.LegacyAlert`, `com.databricks.sdk.service.sql.LegacyAlertState`, `com.databricks.sdk.service.sql.LegacyQuery`, `com.databricks.sdk.service.sql.LegacyVisualization`, `com.databricks.sdk.service.sql.LifecycleState`, `com.databricks.sdk.service.sql.ListAlertsRequest`, `com.databricks.sdk.service.sql.ListAlertsResponse`, `com.databricks.sdk.service.sql.ListAlertsResponseAlert`, `com.databricks.sdk.service.sql.ListQueriesLegacyRequest`, `com.databricks.sdk.service.sql.ListQueryObjectsResponse`, `com.databricks.sdk.service.sql.ListQueryObjectsResponseQuery`, `com.databricks.sdk.service.sql.ListVisualizationsForQueryRequest`, `com.databricks.sdk.service.sql.ListVisualizationsForQueryResponse`, `com.databricks.sdk.service.sql.NumericValue`, `com.databricks.sdk.service.sql.QueryBackedValue`, `com.databricks.sdk.service.sql.QueryParameter`, `com.databricks.sdk.service.sql.QuerySource`, `com.databricks.sdk.service.sql.QuerySourceDriverInfo`, `com.databricks.sdk.service.sql.QuerySourceEntryPoint`, `com.databricks.sdk.service.sql.QuerySourceJobManager`, `com.databricks.sdk.service.sql.QuerySourceTrigger`, `com.databricks.sdk.service.sql.RestoreQueriesLegacyRequest`, `com.databricks.sdk.service.sql.RunAsMode`, `com.databricks.sdk.service.sql.ServerlessChannelInfo`, `com.databricks.sdk.service.sql.StatementResponse`, `com.databricks.sdk.service.sql.TextValue`, `com.databricks.sdk.service.sql.TrashAlertRequest`, `com.databricks.sdk.service.sql.TrashQueryRequest`, `com.databricks.sdk.service.sql.UpdateAlertRequest`, `com.databricks.sdk.service.sql.UpdateAlertRequestAlert`, `com.databricks.sdk.service.sql.UpdateQueryRequest`, `com.databricks.sdk.service.sql.UpdateQueryRequestQuery`, `com.databricks.sdk.service.sql.UpdateVisualizationRequest` and `com.databricks.sdk.service.sql.UpdateVisualizationRequestVisualization` classes.
 * Added `force` field for `com.databricks.sdk.service.catalog.DeleteSchemaRequest`.
 * Added `filterBy`, `pageSize`, `pageToken` and `sortBy` fields for `com.databricks.sdk.service.compute.ListClustersRequest`.
 * Added `nextPageToken` and `prevPageToken` fields for `com.databricks.sdk.service.compute.ListClustersResponse`.
 * Added `pageToken` field for `com.databricks.sdk.service.jobs.GetRunRequest`.
 * Added `iterations`, `nextPageToken` and `prevPageToken` fields for `com.databricks.sdk.service.jobs.Run`.
 * Added `createTime`, `createdBy`, `creatorUsername` and `scopes` fields for `com.databricks.sdk.service.oauth2.GetCustomAppIntegrationOutput`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.oauth2.GetCustomAppIntegrationsOutput`.
 * Added `createTime` and `createdBy` fields for `com.databricks.sdk.service.oauth2.GetPublishedAppIntegrationOutput`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.oauth2.GetPublishedAppIntegrationsOutput`.
 * Added `enableLocalDiskEncryption` field for `com.databricks.sdk.service.pipelines.PipelineCluster`.
 * Added `whl` field for `com.databricks.sdk.service.pipelines.PipelineLibrary`.
 * Added `health` field for `com.databricks.sdk.service.pipelines.PipelineStateInfo`.
 * Added `ai21labsApiKeyPlaintext` field for `com.databricks.sdk.service.serving.Ai21LabsConfig`.
 * Added `awsAccessKeyIdPlaintext` and `awsSecretAccessKeyPlaintext` fields for `com.databricks.sdk.service.serving.AmazonBedrockConfig`.
 * Added `anthropicApiKeyPlaintext` field for `com.databricks.sdk.service.serving.AnthropicConfig`.
 * Added `cohereApiBase` and `cohereApiKeyPlaintext` fields for `com.databricks.sdk.service.serving.CohereConfig`.
 * Added `databricksApiTokenPlaintext` field for `com.databricks.sdk.service.serving.DatabricksModelServingConfig`.
 * Added `googleCloudVertexAiConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Added `microsoftEntraClientSecretPlaintext` and `openaiApiKeyPlaintext` fields for `com.databricks.sdk.service.serving.OpenAiConfig`.
 * Added `palmApiKeyPlaintext` field for `com.databricks.sdk.service.serving.PaLmConfig`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.sharing.GetRecipientSharePermissionsResponse`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.sharing.ListProviderSharesResponse`.
 * Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.sharing.ListProvidersRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.sharing.ListProvidersResponse`.
 * Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.sharing.ListRecipientsRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.sharing.ListRecipientsResponse`.
 * Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.sharing.ListSharesRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.sharing.ListSharesResponse`.
 * Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.sharing.SharePermissionsRequest`.
 * Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.sharing.UpdateSharePermissions`.
 * Added `condition`, `createTime`, `customBody`, `customSubject`, `displayName`, `lifecycleState`, `ownerUserName`, `parentPath`, `queryId`, `secondsToRetrigger`, `triggerTime` and `updateTime` fields for `com.databricks.sdk.service.sql.Alert`.
 * Added `id` field for `com.databricks.sdk.service.sql.GetAlertRequest`.
 * Added `id` field for `com.databricks.sdk.service.sql.GetQueryRequest`.
 * Added `pageToken` field for `com.databricks.sdk.service.sql.ListQueriesRequest`.
 * Added `applyAutoLimit`, `catalog`, `createTime`, `displayName`, `lastModifierUserName`, `lifecycleState`, `ownerUserName`, `parameters`, `parentPath`, `queryText`, `runAsMode`, `schema`, `updateTime` and `warehouseId` fields for `com.databricks.sdk.service.sql.Query`.
 * Added `contextFilter` field for `com.databricks.sdk.service.sql.QueryFilter`.
 * Added `querySource` field for `com.databricks.sdk.service.sql.QueryInfo`.
 * Added `createTime`, `displayName`, `queryId`, `serializedOptions`, `serializedQueryPlan` and `updateTime` fields for `com.databricks.sdk.service.sql.Visualization`.
 * Changed `create()` method for `accountClient.budgets()` service . New request type is `com.databricks.sdk.service.billing.CreateBudgetConfigurationRequest` class.
 * Changed `create()` method for `accountClient.budgets()` service to return `com.databricks.sdk.service.billing.CreateBudgetConfigurationResponse` class.
 * Changed `delete()` method for `accountClient.budgets()` service . New request type is `com.databricks.sdk.service.billing.DeleteBudgetConfigurationRequest` class.
 * Changed `delete()` method for `accountClient.budgets()` service to return `Object` class.
 * Changed `get()` method for `accountClient.budgets()` service . New request type is `com.databricks.sdk.service.billing.GetBudgetConfigurationRequest` class.
 * Changed `get()` method for `accountClient.budgets()` service to return `com.databricks.sdk.service.billing.GetBudgetConfigurationResponse` class.
 * Changed `list()` method for `accountClient.budgets()` service to require request of `com.databricks.sdk.service.billing.ListBudgetConfigurationsRequest` class.
 * Changed `list()` method for `accountClient.budgets()` service to return `com.databricks.sdk.service.billing.ListBudgetConfigurationsResponse` class.
 * Changed `update()` method for `accountClient.budgets()` service to return `com.databricks.sdk.service.billing.UpdateBudgetConfigurationResponse` class.
 * Changed `update()` method for `accountClient.budgets()` service . New request type is `com.databricks.sdk.service.billing.UpdateBudgetConfigurationRequest` class.
 * Changed `create()` method for `accountClient.customAppIntegration()` service with new required argument order.
 * Changed `list()` method for `accountClient.customAppIntegration()` service to require request of `com.databricks.sdk.service.oauth2.ListCustomAppIntegrationsRequest` class.
 * Changed `list()` method for `accountClient.publishedAppIntegration()` service to require request of `com.databricks.sdk.service.oauth2.ListPublishedAppIntegrationsRequest` class.
 * Changed `delete()` method for `accountClient.workspaceAssignment()` service to return `Object` class.
 * Changed `update()` method for `accountClient.workspaceAssignment()` service with new required argument order.
 * Changed `create()` method for `workspaceClient.alerts()` service . New request type is `com.databricks.sdk.service.sql.CreateAlertRequest` class.
 * Changed `delete()` method for `workspaceClient.alerts()` service to return `Object` class.
 * Changed `delete()` method for `workspaceClient.alerts()` service . New request type is `com.databricks.sdk.service.sql.TrashAlertRequest` class.
 * Changed `get()` method for `workspaceClient.alerts()` service with new required argument order.
 * Changed `list()` method for `workspaceClient.alerts()` service to require request of `com.databricks.sdk.service.sql.ListAlertsRequest` class.
 * Changed `list()` method for `workspaceClient.alerts()` service to return `com.databricks.sdk.service.sql.ListAlertsResponse` class.
 * Changed `update()` method for `workspaceClient.alerts()` service . New request type is `com.databricks.sdk.service.sql.UpdateAlertRequest` class.
 * Changed `update()` method for `workspaceClient.alerts()` service to return `com.databricks.sdk.service.sql.Alert` class.
 * Changed `migratePermissions()` method for `workspaceClient.permissionMigration()` service to return `com.databricks.sdk.service.iam.MigratePermissionsResponse` class.
 * Changed `migratePermissions()` method for `workspaceClient.permissionMigration()` service . New request type is `com.databricks.sdk.service.iam.MigratePermissionsRequest` class.
 * Changed `create()` method for `workspaceClient.queries()` service . New request type is `com.databricks.sdk.service.sql.CreateQueryRequest` class.
 * Changed `delete()` method for `workspaceClient.queries()` service to return `Object` class.
 * Changed `delete()` method for `workspaceClient.queries()` service . New request type is `com.databricks.sdk.service.sql.TrashQueryRequest` class.
 * Changed `get()` method for `workspaceClient.queries()` service with new required argument order.
 * Changed `list()` method for `workspaceClient.queries()` service to return `com.databricks.sdk.service.sql.ListQueryObjectsResponse` class.
 * Changed `update()` method for `workspaceClient.queries()` service . New request type is `com.databricks.sdk.service.sql.UpdateQueryRequest` class.
 * Changed `create()` method for `workspaceClient.queryVisualizations()` service . New request type is `com.databricks.sdk.service.sql.CreateVisualizationRequest` class.
 * Changed `delete()` method for `workspaceClient.queryVisualizations()` service . New request type is `com.databricks.sdk.service.sql.DeleteVisualizationRequest` class.
 * Changed `delete()` method for `workspaceClient.queryVisualizations()` service to return `Object` class.
 * Changed `update()` method for `workspaceClient.queryVisualizations()` service . New request type is `com.databricks.sdk.service.sql.UpdateVisualizationRequest` class.
 * Changed `list()` method for `workspaceClient.shares()` service to require request of `com.databricks.sdk.service.sharing.ListSharesRequest` class.
 * Changed `executeStatement()` and `getStatement()` methods for `workspaceClient.statementExecution()` service to return `com.databricks.sdk.service.sql.StatementResponse` class.
 * Changed `securableType` field for `com.databricks.sdk.service.catalog.GetBindingsRequest` to `com.databricks.sdk.service.catalog.GetBindingsSecurableType` class.
 * Changed `securableType` field for `com.databricks.sdk.service.catalog.UpdateWorkspaceBindingsParameters` to `com.databricks.sdk.service.catalog.UpdateBindingsSecurableType` class.
 * Changed `permissions` field for `com.databricks.sdk.service.iam.UpdateWorkspaceAssignments` to no longer be required.
 * Changed `name` and `redirectUrls` fields for `com.databricks.sdk.service.oauth2.CreateCustomAppIntegration` to no longer be required.
 * Changed `ai21labsApiKey` field for `com.databricks.sdk.service.serving.Ai21LabsConfig` to no longer be required.
 * Changed `awsAccessKeyId` and `awsSecretAccessKey` fields for `com.databricks.sdk.service.serving.AmazonBedrockConfig` to no longer be required.
 * Changed `anthropicApiKey` field for `com.databricks.sdk.service.serving.AnthropicConfig` to no longer be required.
 * Changed `cohereApiKey` field for `com.databricks.sdk.service.serving.CohereConfig` to no longer be required.
 * Changed `databricksApiToken` field for `com.databricks.sdk.service.serving.DatabricksModelServingConfig` to no longer be required.
 * Changed `palmApiKey` field for `com.databricks.sdk.service.serving.PaLmConfig` to no longer be required.
 * Changed `tags` field for `com.databricks.sdk.service.sql.Query` to `com.databricks.sdk.service.sql.List` class.
 * Changed `userIds` and `warehouseIds` fields for `com.databricks.sdk.service.sql.QueryFilter` to `com.databricks.sdk.service.sql.List` class.
 * Changed `results` field for `com.databricks.sdk.service.sql.QueryList` to `com.databricks.sdk.service.sql.LegacyQueryList` class.
 * Changed `visualization` field for `com.databricks.sdk.service.sql.Widget` to `com.databricks.sdk.service.sql.LegacyVisualization` class.
 * Removed `workspaceClient.apps()` service.
 * Removed `restore()` method for `workspaceClient.queries()` service.
 * Removed `com.databricks.sdk.service.marketplace.FilterType`, `com.databricks.sdk.service.marketplace.ProviderIconFile`, `com.databricks.sdk.service.marketplace.ProviderIconType`, `com.databricks.sdk.service.marketplace.ProviderListingSummaryInfo`, `com.databricks.sdk.service.marketplace.SortBy` and `com.databricks.sdk.service.marketplace.VisibilityFilter` classes.
 * Removed `com.databricks.sdk.service.billing.Budget`, `com.databricks.sdk.service.billing.BudgetAlert`, `com.databricks.sdk.service.billing.BudgetList`, `com.databricks.sdk.service.billing.BudgetWithStatus`, `com.databricks.sdk.service.billing.BudgetWithStatusStatusDailyItem`, `com.databricks.sdk.service.billing.DeleteBudgetRequest`, `Object`, `com.databricks.sdk.service.billing.GetBudgetRequest`, `Object`, `com.databricks.sdk.service.billing.WrappedBudget` and `com.databricks.sdk.service.billing.WrappedBudgetWithStatus` classes.
 * Removed `Object`, `com.databricks.sdk.service.iam.PermissionMigrationRequest` and `com.databricks.sdk.service.iam.PermissionMigrationResponse` classes.
 * Removed `com.databricks.sdk.service.serving.App`, `com.databricks.sdk.service.serving.AppDeployment`, `com.databricks.sdk.service.serving.AppDeploymentArtifacts`, `com.databricks.sdk.service.serving.AppDeploymentMode`, `com.databricks.sdk.service.serving.AppDeploymentState`, `com.databricks.sdk.service.serving.AppDeploymentStatus`, `com.databricks.sdk.service.serving.AppEnvironment`, `com.databricks.sdk.service.serving.AppState`, `com.databricks.sdk.service.serving.AppStatus`, `com.databricks.sdk.service.serving.CreateAppDeploymentRequest`, `com.databricks.sdk.service.serving.CreateAppRequest`, `com.databricks.sdk.service.serving.DeleteAppRequest`, `com.databricks.sdk.service.serving.EnvVariable`, `com.databricks.sdk.service.serving.GetAppDeploymentRequest`, `com.databricks.sdk.service.serving.GetAppEnvironmentRequest`, `com.databricks.sdk.service.serving.GetAppRequest`, `com.databricks.sdk.service.serving.ListAppDeploymentsRequest`, `com.databricks.sdk.service.serving.ListAppDeploymentsResponse`, `com.databricks.sdk.service.serving.ListAppsRequest`, `com.databricks.sdk.service.serving.ListAppsResponse`, `com.databricks.sdk.service.serving.StartAppRequest`, `com.databricks.sdk.service.serving.StopAppRequest`, `Object` and `com.databricks.sdk.service.serving.UpdateAppRequest` classes.
 * Removed `com.databricks.sdk.service.sql.CreateQueryVisualizationRequest`, `com.databricks.sdk.service.sql.DeleteAlertRequest`, `com.databricks.sdk.service.sql.DeleteQueryRequest`, `com.databricks.sdk.service.sql.DeleteQueryVisualizationRequest`, `com.databricks.sdk.service.sql.ExecuteStatementResponse`, `com.databricks.sdk.service.sql.GetStatementResponse`, `com.databricks.sdk.service.sql.RestoreQueryRequest`, `com.databricks.sdk.service.sql.StatementId`, `com.databricks.sdk.service.sql.UserId` and `com.databricks.sdk.service.sql.WarehouseId` classes.
 * Removed `canUseClient` field for `com.databricks.sdk.service.compute.ListClustersRequest`.
 * Removed `isAscending` and `sortBy` fields for `com.databricks.sdk.service.marketplace.ListListingsRequest`.
 * Removed `providerSummary` field for `com.databricks.sdk.service.marketplace.Listing`.
 * Removed `filters` field for `com.databricks.sdk.service.marketplace.ListingSetting`.
 * Removed `metastoreId` field for `com.databricks.sdk.service.marketplace.ListingSummary`.
 * Removed `isAscending` and `sortBy` fields for `com.databricks.sdk.service.marketplace.SearchListingsRequest`.
 * Removed `createdAt`, `lastTriggeredAt`, `name`, `options`, `parent`, `query`, `rearm`, `updatedAt` and `user` fields for `com.databricks.sdk.service.sql.Alert`.
 * Removed `alertId` field for `com.databricks.sdk.service.sql.GetAlertRequest`.
 * Removed `queryId` field for `com.databricks.sdk.service.sql.GetQueryRequest`.
 * Removed `order`, `page` and `q` fields for `com.databricks.sdk.service.sql.ListQueriesRequest`.
 * Removed `includeMetrics` field for `com.databricks.sdk.service.sql.ListQueryHistoryRequest`.
 * Removed `canEdit`, `createdAt`, `dataSourceId`, `isArchived`, `isDraft`, `isFavorite`, `isSafe`, `lastModifiedBy`, `lastModifiedById`, `latestQueryDataId`, `name`, `options`, `parent`, `permissionTier`, `query`, `queryHash`, `runAsRole`, `updatedAt`, `user`, `userId` and `visualizations` fields for `com.databricks.sdk.service.sql.Query`.
 * Removed `statementIds` field for `com.databricks.sdk.service.sql.QueryFilter`.
 * Removed `canSubscribeToLiveQuery` field for `com.databricks.sdk.service.sql.QueryInfo`.
 * Removed `metadataTimeMs`, `planningTimeMs` and `queryExecutionTimeMs` fields for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Removed `createdAt`, `description`, `name`, `options`, `query` and `updatedAt` fields for `com.databricks.sdk.service.sql.Visualization`.

OpenAPI SHA: cde487f4948666f7eff0f7566cd0d2704bb2e2fa, Date: 2024-08-01


## Release v0.27.1 (2024-07-12)

### New Features and Improvements
 * Specify proxy auth explicitly when using system proxy ([#300](https://github.com/databricks/databricks-sdk-java/pull/300)).
 * Accept any `HttpRequest` instead of `HttpUriRequest` in `CommonHttpClient` ([#305](https://github.com/databricks/databricks-sdk-java/pull/305)).
 * Add credential provider for Azure Github OIDC ([#307](https://github.com/databricks/databricks-sdk-java/pull/307)).

### Internal Changes
 * Add Release tag and Workflow Fix ([#309](https://github.com/databricks/databricks-sdk-java/pull/309)).
 * Improve Changelog by grouping changes ([#308](https://github.com/databricks/databricks-sdk-java/pull/308)).
 * Test parsing of error messages with `int` error codes ([#303](https://github.com/databricks/databricks-sdk-java/pull/303)).
 * Run AccountClientIT test only for aws-prod-ucacct ([#311](https://github.com/databricks/databricks-sdk-java/pull/311)).


## Release v0.27.0 (2024-06-25)

### Improvements
 
 * Support partners in headers for SDK ([#291](https://github.com/databricks/databricks-sdk-java/pull/291)).
 * Add `serverless_compute_id` field to the config ([#299](https://github.com/databricks/databricks-sdk-java/pull/299)).


### Internal Changes
 
 * Ignore DataPlane Services during generation ([#296](https://github.com/databricks/databricks-sdk-java/pull/296)).
 * Update OpenAPI spec ([#297](https://github.com/databricks/databricks-sdk-java/pull/297)).
 * Retry failed integration tests ([#298](https://github.com/databricks/databricks-sdk-java/pull/298)).


### API Changes:

 * Changed `list()` method for `accountClient.storageCredentials()` service to return `com.databricks.sdk.service.catalog.ListAccountStorageCredentialsResponse` class.
 * Changed `isolationMode` field for `com.databricks.sdk.service.catalog.CatalogInfo` to `com.databricks.sdk.service.catalog.CatalogIsolationMode` class.
 * Added `isolationMode` field for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
 * Added `maxResults` and `pageToken` fields for `com.databricks.sdk.service.catalog.ListCatalogsRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.catalog.ListCatalogsResponse`.
 * Added `tableServingUrl` field for `com.databricks.sdk.service.catalog.OnlineTable`.
 * Added `isolationMode` field for `com.databricks.sdk.service.catalog.StorageCredentialInfo`.
 * Changed `isolationMode` field for `com.databricks.sdk.service.catalog.UpdateCatalog` to `com.databricks.sdk.service.catalog.CatalogIsolationMode` class.
 * Added `isolationMode` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.
 * Added `isolationMode` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential`.
 * Added `com.databricks.sdk.service.catalog.CatalogIsolationMode` and `com.databricks.sdk.service.catalog.ListAccountStorageCredentialsResponse` class.es
 * Added `createSchedule()`, `createSubscription()`, `deleteSchedule()`, `deleteSubscription()`, `getSchedule()`, `getSubscription()`, `list()`, `listSchedules()`, `listSubscriptions()` and `updateSchedule()` methods for `workspaceClient.lakeview()` service.
 * Added `com.databricks.sdk.service.dashboards.CreateScheduleRequest`, `com.databricks.sdk.service.dashboards.CreateSubscriptionRequest`, `com.databricks.sdk.service.dashboards.CronSchedule`, `com.databricks.sdk.service.dashboards.DashboardView`, `com.databricks.sdk.service.dashboards.DeleteScheduleRequest`, `com.databricks.sdk.service.dashboards.DeleteSubscriptionRequest`, `com.databricks.sdk.service.dashboards.GetScheduleRequest`, `com.databricks.sdk.service.dashboards.GetSubscriptionRequest`, `com.databricks.sdk.service.dashboards.ListDashboardsRequest`, `com.databricks.sdk.service.dashboards.ListDashboardsResponse`,`com.databricks.sdk.service.dashboards.ListSchedulesRequest`, `com.databricks.sdk.service.dashboards.ListSchedulesResponse`, `com.databricks.sdk.service.dashboards.ListSubscriptionsRequest`, `com.databricks.sdk.service.dashboards.ListSubscriptionsResponse`, `com.databricks.sdk.service.dashboards.Schedule`, `com.databricks.sdk.service.dashboards.SchedulePauseStatus`, `com.databricks.sdk.service.dashboards.Subscriber`, `com.databricks.sdk.service.dashboards.Subscription`, `com.databricks.sdk.service.dashboards.SubscriptionSubscriberDestination`, `com.databricks.sdk.service.dashboards.SubscriptionSubscriberUser`and `com.databricks.sdk.service.dashboards.UpdateScheduleRequest` classes.
 * Added `terminationCategory` field for `com.databricks.sdk.service.jobs.ForEachTaskErrorMessageStats`.
 * Added `onStreamingBacklogExceeded` field for `com.databricks.sdk.service.jobs.JobEmailNotifications`.
 * Added `environmentKey` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Removed `conditionTask`, `dbtTask`, `notebookTask`, `pipelineTask`, `pythonWheelTask`, `runJobTask`, `sparkJarTask`, `sparkPythonTask`, `sparkSubmitTask` and `sqlTask` fields for `com.databricks.sdk.service.jobs.SubmitRun`.
 * Added `environments` field for `com.databricks.sdk.service.jobs.SubmitRun`.
 * Added `dbtTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
 * Added `environmentKey` field for `com.databricks.sdk.service.jobs.SubmitTask`.
 * Added `onStreamingBacklogExceeded` field for `com.databricks.sdk.service.jobs.TaskEmailNotifications`.
 * Added `periodic` field for `com.databricks.sdk.service.jobs.TriggerSettings`.
 * Added `onStreamingBacklogExceeded` field for `com.databricks.sdk.service.jobs.WebhookNotifications`.
 * Added `com.databricks.sdk.service.jobs.PeriodicTriggerConfiguration` and `com.databricks.sdk.service.jobs.PeriodicTriggerConfigurationTimeUnit` classes.
 * Added `batchGet()` method for `workspaceClient.consumerListings()` service.
 * Added `batchGet()` method for `workspaceClient.consumerProviders()` service.
 * Added `providerSummary` field for `com.databricks.sdk.service.marketplace.Listing`.
 * Added `com.databricks.sdk.service.marketplace.BatchGetListingsRequest`, `com.databricks.sdk.service.marketplace.BatchGetListingsResponse`, `com.databricks.sdk.service.marketplace.BatchGetProvidersRequest`, `com.databricks.sdk.service.marketplace.BatchGetProvidersResponse`, `com.databricks.sdk.service.marketplace.ProviderIconFile`, `com.databricks.sdk.service.marketplace.ProviderIconType`, `com.databricks.sdk.service.marketplace.ProviderListingSummaryInfo` and `com.databricks.sdk.service.oauth2.DataPlaneInfo` classes.
 * Removed `createDeployment()` method for `workspaceClient.apps()` service.
 * Added `deploy()` and `start()` methods for `workspaceClient.apps()` service.
 * Added `workspaceClient.servingEndpointsDataPlane()` service.
 * Added `servicePrincipalId` field for `com.databricks.sdk.service.serving.App`.
 * Added `servicePrincipalName` field for `com.databricks.sdk.service.serving.App`.
 * Added `mode` field for `com.databricks.sdk.service.serving.AppDeployment`.
 * Added `mode` field for `com.databricks.sdk.service.serving.CreateAppDeploymentRequest`.
 * Added `dataPlaneInfo` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
 * Added `com.databricks.sdk.service.serving.AppDeploymentMode` class.
 * Added `com.databricks.sdk.service.serving.ModelDataPlaneInfo` class.
 * Added `com.databricks.sdk.service.serving.StartAppRequest` class.
 * Added `queryNextPage()` method for `workspaceClient.vectorSearchIndexes()` service.
 * Added `queryType` field for `com.databricks.sdk.service.vectorsearch.QueryVectorIndexRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.vectorsearch.QueryVectorIndexResponse`.
 * Added `com.databricks.sdk.service.vectorsearch.QueryVectorIndexNextPageRequest` class.

OpenAPI SHA: 7437dabb9dadee402c1fc060df4c1ce8cc5369f0, Date: 2024-06-24

## Release v0.26.0 (2024-05-23)

### Improvements

 * Better error message when private link enabled workspaces reject requests ([#290](https://github.com/databricks/databricks-sdk-java/pull/290)).

### API Changes:

 * Changed `list()` method for `workspaceClient.connections()` service to require request of `com.databricks.sdk.service.catalog.ListConnectionsRequest` class.
 * Renamed `workspaceClient.lakehouseMonitors()` service to `workspaceClient.qualityMonitors()`.
 * Renamed `com.databricks.sdk.service.catalog.DeleteLakehouseMonitorRequest` class to `com.databricks.sdk.service.catalog.DeleteQualityMonitorRequest`.
 * Changed `schemaName` field for `com.databricks.sdk.service.catalog.DisableRequest` to `String` class.
 * Removed `com.databricks.sdk.service.catalog.DisableSchemaName` class.
 * Changed `schemaName` field for `com.databricks.sdk.service.catalog.EnableRequest` to `String` class.
 * Removed `com.databricks.sdk.service.catalog.EnableSchemaName` class.
 * Renamed `com.databricks.sdk.service.catalog.GetLakehouseMonitorRequest` class to `com.databricks.sdk.service.catalog.GetQualityMonitorRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.catalog.ListConnectionsResponse`.
 * Added `dashboardId` field for `com.databricks.sdk.service.catalog.UpdateMonitor`.
 * Added `com.databricks.sdk.service.catalog.ListConnectionsRequest` class.
 * Added `com.databricks.sdk.service.catalog.MonitorRefreshListResponse` class.
 * Changed `clusterStatus()` method for `workspaceClient.libraries()` service to return `com.databricks.sdk.service.compute.ClusterLibraryStatuses` class.
 * Removed `clusterSource` field for `com.databricks.sdk.service.compute.ClusterAttributes`.
 * Changed `spec` field for `com.databricks.sdk.service.compute.ClusterDetails` to `com.databricks.sdk.service.compute.ClusterSpec` class.
 * Removed `cloneFrom` and `clusterSource` fields for `com.databricks.sdk.service.compute.ClusterSpec`.
 * Removed `com.databricks.sdk.service.compute.ClusterStatusResponse` class.
 * Removed `clusterSource` field for `com.databricks.sdk.service.compute.CreateCluster`.
 * Removed `cloneFrom` and `clusterSource` fields for `com.databricks.sdk.service.compute.EditCluster`.
 * Removed `sortBySpec` field for `com.databricks.sdk.service.marketplace.ListListingsRequest`.
 * Added `isAscending` field for `com.databricks.sdk.service.marketplace.ListListingsRequest`.
 * Added `sortBy` field for `com.databricks.sdk.service.marketplace.ListListingsRequest`.
 * Added `isAscending` field for `com.databricks.sdk.service.marketplace.SearchListingsRequest`.
 * Removed `com.databricks.sdk.service.marketplace.SortBySpec` and  `com.databricks.sdk.service.marketplace.SortOrder` classes.
 * Added `gatewayDefinition` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
 * Added `gatewayDefinition` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
 * Added `tableConfiguration` field for `com.databricks.sdk.service.pipelines.ManagedIngestionPipelineDefinition`.
 * Added `gatewayDefinition` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
 * Added `tableConfiguration` field for `com.databricks.sdk.service.pipelines.SchemaSpec`.
 * Added `tableConfiguration` field for `com.databricks.sdk.service.pipelines.TableSpec`.
 * Added `com.databricks.sdk.service.pipelines.IngestionGatewayPipelineDefinition` class.
 * Added `com.databricks.sdk.service.pipelines.TableSpecificConfig` class.
 * Added `com.databricks.sdk.service.pipelines.TableSpecificConfigScdType` class.
 * Added `deploymentArtifacts` field for `com.databricks.sdk.service.serving.AppDeployment`.
 * Added `contents` field for `com.databricks.sdk.service.serving.ExportMetricsResponse`.
 * Changed `openaiApiKey` field for `com.databricks.sdk.service.serving.OpenAiConfig` to no longer be required.
 * Added `microsoftEntraClientId`, `microsoftEntraClientSecret` and `microsoftEntraTenantId` fields for `com.databricks.sdk.service.serving.OpenAiConfig`.
 * Added `com.databricks.sdk.service.serving.AppDeploymentArtifacts` class.
 * Added `storageRoot` field for `com.databricks.sdk.service.sharing.CreateShare`.
 * Added `storageLocation` and `storageRoot` fields for `com.databricks.sdk.service.sharing.ShareInfo`.
 * Added `storageRoot` field for `com.databricks.sdk.service.sharing.UpdateShare`.
 * Added `scanIndex()` method for `workspaceClient.vectorSearchIndexes()` service.
 * Added `embeddingWritebackTable` field for `com.databricks.sdk.service.vectorsearch.DeltaSyncVectorIndexSpecRequest`.
 * Added `embeddingWritebackTable` field for `com.databricks.sdk.service.vectorsearch.DeltaSyncVectorIndexSpecResponse`.
 * Added `com.databricks.sdk.service.vectorsearch.ListValue`, `com.databricks.sdk.service.vectorsearch.MapStringValueEntry`, `com.databricks.sdk.service.vectorsearch.ScanVectorIndexRequest`, `com.databricks.sdk.service.vectorsearch.ScanVectorIndexResponse`, `com.databricks.sdk.service.vectorsearch.Struct`and `com.databricks.sdk.service.vectorsearch.Value` classes.

OpenAPI SHA: 7eb5ad9a2ed3e3f1055968a2d1014ac92c06fe92, Date: 2024-05-21

## Release v0.25.0 (2024-05-15)

### New Features and Improvements
* Fix OIDC Endpoint Fetching in DatabricksConfig for Workspace Clients ([#277](https://github.com/databricks/databricks-sdk-java/pull/277)).
* Fix NullPointerException when reading error response body ([#276](https://github.com/databricks/databricks-sdk-java/pull/276)).
* Incorporate host in request after `authenticate()` call ([#282](https://github.com/databricks/databricks-sdk-java/pull/282)).
* Fix NPE in string function on DatabricksConfig ([#285](https://github.com/databricks/databricks-sdk-java/pull/285)).

### Documentation Changes
* Add instructions for building a shaded JAR ([#284](https://github.com/databricks/databricks-sdk-java/pull/284)).

### API Changes:
 * Added `ingestionDefinition` field for `com.databricks.sdk.service.pipelines.CreatePipeline`, `com.databricks.sdk.service.pipelines.EditPipeline` and `com.databricks.sdk.service.pipelines.PipelineSpec`
 * Changed `create()` method for `workspaceClient.apps()` service . New request type is `com.databricks.sdk.service.serving.CreateAppRequest` class.
 * Changed `create()` method for `workspaceClient.apps()` service to return `com.databricks.sdk.service.serving.App` class.
 * Removed `deleteApp()`, `getApp()`, `getApps()` and `getEvents()` method for `workspaceClient.apps()` service.
* Added `createDeployment()`, `delete()`, `get()`, `getDeployment()`, `getEnvironment()`, `list()`, `listDeployments()`, `stop()`, and `update()` methods for `workspaceClient.apps()` service.
 * Added `getOpenApi()` method for `workspaceClient.servingEndpoints()` service.
 * Changed `apps` field for `com.databricks.sdk.service.serving.ListAppsResponse` to `com.databricks.sdk.service.serving.AppList` class.
 * Added `routeOptimized` field for `com.databricks.sdk.service.serving.CreateServingEndpoint`.
 * Added `endpointUrl` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
 * Added `routeOptimized` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
 * Added `tags` field for `com.databricks.sdk.service.sql.DashboardEditContent`. `com.databricks.sdk.service.sql.QueryEditContent` and `com.databricks.sdk.service.sql.QueryPostContent`.
 * Added `catalog` field for `com.databricks.sdk.service.sql.QueryOptions`.
 * Added `schema` field for `com.databricks.sdk.service.sql.QueryOptions`.
 * Added `query` field for `com.databricks.sdk.service.sql.Visualization`.
 * Added `com.databricks.sdk.service.pipelines.IngestionConfig` class.
 * Added `com.databricks.sdk.service.pipelines.ManagedIngestionPipelineDefinition` class.
 * Added `com.databricks.sdk.service.pipelines.SchemaSpec` class.
 * Added `com.databricks.sdk.service.pipelines.TableSpec` class.
 * Added `com.databricks.sdk.service.serving.App` class.
 * Added `com.databricks.sdk.service.serving.AppDeployment` class.
 * Added `com.databricks.sdk.service.serving.AppDeploymentState` class.
 * Added `com.databricks.sdk.service.serving.AppDeploymentStatus` class.
 * Added `com.databricks.sdk.service.serving.AppEnvironment` class.
 * Added `com.databricks.sdk.service.serving.AppState` class.
 * Added `com.databricks.sdk.service.serving.AppStatus` class.
 * Added `com.databricks.sdk.service.serving.CreateAppDeploymentRequest` class.
 * Added `com.databricks.sdk.service.serving.CreateAppRequest` class.
 * Added `com.databricks.sdk.service.serving.EnvVariable` class.
 * Added `com.databricks.sdk.service.serving.GetAppDeploymentRequest` class.
 * Added `com.databricks.sdk.service.serving.GetAppEnvironmentRequest` class.
 * Added `com.databricks.sdk.service.serving.GetOpenApiRequest` class.
 * Added `Object` class.
 * Added `com.databricks.sdk.service.serving.ListAppDeploymentsRequest` class.
 * Added `com.databricks.sdk.service.serving.ListAppDeploymentsResponse` class.
 * Added `com.databricks.sdk.service.serving.ListAppsRequest` class.
 * Added `com.databricks.sdk.service.serving.StopAppRequest` class.
 * Added `Object` class.
 * Added `com.databricks.sdk.service.serving.UpdateAppRequest` class.
 * Added `com.databricks.sdk.service.settings.ComplianceSecurityProfile` class.
 * Added `com.databricks.sdk.service.settings.ComplianceSecurityProfileSetting` class.
 * Added `com.databricks.sdk.service.settings.EnhancedSecurityMonitoring` class.
 * Added `com.databricks.sdk.service.settings.EnhancedSecurityMonitoringSetting` class.
 * Added `com.databricks.sdk.service.settings.GetComplianceSecurityProfileSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetEnhancedSecurityMonitoringSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.UpdateComplianceSecurityProfileSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.UpdateEnhancedSecurityMonitoringSettingRequest` class.
 * Added `workspaceClient.complianceSecurityProfile()` service.
 * Added `workspaceClient.enhancedSecurityMonitoring()` service.
 * Removed `workspaceClient.cspEnablement()` service.
 * Removed `workspaceClient.esmEnablement()` service.
 * Removed `com.databricks.sdk.service.serving.AppEvents` class.
 * Removed `com.databricks.sdk.service.serving.AppManifest` class.
 * Removed `com.databricks.sdk.service.serving.AppServiceStatus` class.
 * Removed `com.databricks.sdk.service.serving.DeleteAppResponse` class.
 * Removed `com.databricks.sdk.service.serving.DeployAppRequest` class.
 * Removed `com.databricks.sdk.service.serving.DeploymentStatus` class.
 * Removed `com.databricks.sdk.service.serving.DeploymentStatusState` class.
 * Removed `com.databricks.sdk.service.serving.GetAppDeploymentStatusRequest` class.
 * Removed `com.databricks.sdk.service.serving.GetAppResponse` class.
 * Removed `com.databricks.sdk.service.serving.GetEventsRequest` class.
 * Removed `com.databricks.sdk.service.serving.ListAppEventsResponse` class.
 * Removed `com.databricks.sdk.service.settings.CspEnablement` class.
 * Removed `com.databricks.sdk.service.settings.CspEnablementSetting` class.
 * Removed `com.databricks.sdk.service.settings.EsmEnablement` class.
 * Removed `com.databricks.sdk.service.settings.EsmEnablementSetting` class.
 * Removed `com.databricks.sdk.service.settings.GetCspEnablementSettingRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetEsmEnablementSettingRequest` class.
 * Removed `com.databricks.sdk.service.settings.UpdateCspEnablementSettingRequest` class.
 * Removed `com.databricks.sdk.service.settings.UpdateEsmEnablementSettingRequest` class.

OpenAPI SHA: 84f9315bc9cdcf3917f764cf608255a74271ab2c, Date: 2024-05-06

### Internal Changes
* Update SDK to OpenAPI spec ([#280](https://github.com/databricks/databricks-sdk-java/pull/280)).
* Remove unused script from repository root ([#281](https://github.com/databricks/databricks-sdk-java/pull/281)).
* Add missing return ([#283](https://github.com/databricks/databricks-sdk-java/pull/283)).
* Fix test that was picking up configuration from the environment ([#287](https://github.com/databricks/databricks-sdk-java/pull/287)).


## Release v0.24.1 (2024-04-24)

* Fixed interrupt handling ([#272](https://github.com/databricks/databricks-sdk-java/pull/272)).
* Added README for proxy and minor fix ([#273](https://github.com/databricks/databricks-sdk-java/pull/273)).



## Release v0.24.0 (2024-04-24)

* Added retry strategy based on idempotency of requests ([#264](https://github.com/databricks/databricks-sdk-java/pull/264)).
* Fixde remaining Java integration tests ([#265](https://github.com/databricks/databricks-sdk-java/pull/265)).
* Fixed one-shot list APIs to not return null ([#266](https://github.com/databricks/databricks-sdk-java/pull/266)).
* Removed unnecessary secret from example ([#267](https://github.com/databricks/databricks-sdk-java/pull/267)).
* Fixed one shot pagination ([#268](https://github.com/databricks/databricks-sdk-java/pull/268)).
* Updated SDK to OpenAPI spec ([#269](https://github.com/databricks/databricks-sdk-java/pull/269)).
* Added a way to provide proxy details to SDK ([#271](https://github.com/databricks/databricks-sdk-java/pull/271)).

Note: This release contains breaking changes, please see the API changes below for more details. 

API Changes:

 * Added `deployment` field for `com.databricks.sdk.service.pipelines.CreatePipeline`, `com.databricks.sdk.service.pipelines.EditPipeline`, `com.databricks.sdk.service.pipelines.PipelineSpec`.
 * Added `schemaId` field for `com.databricks.sdk.service.catalog.SchemaInfo`.
 * Added `operation` field for `com.databricks.sdk.service.catalog.ValidationResult`.
 * Added `requirements` field for `com.databricks.sdk.service.compute.Library`.
 * Added `warehouseId` field for `com.databricks.sdk.service.jobs.NotebookTask`.
 * Added `runAs` field for `com.databricks.sdk.service.jobs.SubmitRun`.
 * Added `com.databricks.sdk.service.catalog.ValidationResultOperation` class.
 * Added `com.databricks.sdk.service.compute.ClusterStatus` class.
 * Added `com.databricks.sdk.service.compute.ClusterStatusResponse` class.
 * Added `com.databricks.sdk.service.compute.LibraryInstallStatus` class.
 * Added `com.databricks.sdk.service.pipelines.DeploymentKind` class.
 * Added `com.databricks.sdk.service.pipelines.PipelineDeployment` class.
 * Removed `awsOperation` field for `com.databricks.sdk.service.catalog.ValidationResult`.
 * Removed `azureOperation` field for `com.databricks.sdk.service.catalog.ValidationResult`.
 * Removed `gcpOperation` field for `com.databricks.sdk.service.catalog.ValidationResult`.
 * Removed `com.databricks.sdk.service.catalog.ValidationResultAwsOperation` class.
 * Removed `com.databricks.sdk.service.catalog.ValidationResultAzureOperation` class.
 * Removed `com.databricks.sdk.service.catalog.ValidationResultGcpOperation` class.
 * Removed `com.databricks.sdk.service.compute.ClusterStatusRequest` class.
 * Removed `com.databricks.sdk.service.compute.LibraryFullStatusStatus` class.
 * Changed `clusterStatus()` method for `workspaceClient.libraries()` service . New request type is `com.databricks.sdk.service.compute.ClusterStatus` class.
 * Changed `clusterStatus()` method for `workspaceClient.libraries()` service to return `com.databricks.sdk.service.compute.ClusterStatusResponse` class.
 * Changed `status` field for `com.databricks.sdk.service.compute.LibraryFullStatus` to `com.databricks.sdk.service.compute.LibraryInstallStatus` class.

OpenAPI SHA: 06d330f43d92c1be864d4638c672cd0723e20a51, Date: 2024-04-22


## Release v0.23.0 (2024-04-12)

### Improvements and Bug Fixes
* Introduce more specific exceptions, like `NotFound`, `AlreadyExists`, `BadRequest`, `PermissionDenied`, `InternalError`, and others ([#185](https://github.com/databricks/databricks-sdk-java/pull/185), [#257](https://github.com/databricks/databricks-sdk-java/pull/257)).
* Lock around field accessibility changes ([#247](https://github.com/databricks/databricks-sdk-java/pull/247)).
* Fix Changelog ([#258](https://github.com/databricks/databricks-sdk-java/pull/258)).
* Support post with no body for APIs ([#262](https://github.com/databricks/databricks-sdk-java/pull/262)).

API Changes:

 * Changed `cancelRefresh()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Changed `create()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Changed `delete()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Changed `get()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Changed `getRefresh()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Changed `listRefreshes()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Changed `runRefresh()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Changed `update()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Removed `com.databricks.sdk.service.catalog.AzureManagedIdentity` class.
 * Removed `fullName` field for `com.databricks.sdk.service.catalog.CancelRefreshRequest`.
 * Added `tableName` field for `com.databricks.sdk.service.catalog.CancelRefreshRequest`.
 * Changed `customMetrics` field for `com.databricks.sdk.service.catalog.CreateMonitor` to `com.databricks.sdk.service.catalog.MonitorMetricList` class.
 * Removed `fullName` field for `com.databricks.sdk.service.catalog.CreateMonitor`.
 * Changed `inferenceLog` field for `com.databricks.sdk.service.catalog.CreateMonitor` to `com.databricks.sdk.service.catalog.MonitorInferenceLog` class.
 * Changed `notifications` field for `com.databricks.sdk.service.catalog.CreateMonitor` to `com.databricks.sdk.service.catalog.MonitorNotifications` class.
 * Changed `snapshot` field for `com.databricks.sdk.service.catalog.CreateMonitor` to `Object` class.
 * Changed `timeSeries` field for `com.databricks.sdk.service.catalog.CreateMonitor` to `com.databricks.sdk.service.catalog.MonitorTimeSeries` class.
 * Added `tableName` field for `com.databricks.sdk.service.catalog.CreateMonitor`.
 * Changed `azureManagedIdentity` field for `com.databricks.sdk.service.catalog.CreateStorageCredential` to `com.databricks.sdk.service.catalog.AzureManagedIdentityRequest` class.
 * Removed `fullName` field for `com.databricks.sdk.service.catalog.DeleteLakehouseMonitorRequest`.
 * Added `tableName` field for `com.databricks.sdk.service.catalog.DeleteLakehouseMonitorRequest`.
 * Removed `fullName` field for `com.databricks.sdk.service.catalog.GetLakehouseMonitorRequest`.
 * Added `tableName` field for `com.databricks.sdk.service.catalog.GetLakehouseMonitorRequest`.
 * Removed `fullName` field for `com.databricks.sdk.service.catalog.GetRefreshRequest`.
 * Added `tableName` field for `com.databricks.sdk.service.catalog.GetRefreshRequest`.
 * Removed `fullName` field for `com.databricks.sdk.service.catalog.ListRefreshesRequest`.
 * Added `tableName` field for `com.databricks.sdk.service.catalog.ListRefreshesRequest`.
 * Changed `quartzCronExpression` field for `com.databricks.sdk.service.catalog.MonitorCronSchedule` to be required.
 * Changed `timezoneId` field for `com.databricks.sdk.service.catalog.MonitorCronSchedule` to be required.
 * Removed `com.databricks.sdk.service.catalog.MonitorCustomMetric` class.
 * Removed `com.databricks.sdk.service.catalog.MonitorCustomMetricType` class.
 * Removed `com.databricks.sdk.service.catalog.MonitorDestinations` class.
 * Removed `com.databricks.sdk.service.catalog.MonitorInferenceLogProfileType` class.
 * Removed `com.databricks.sdk.service.catalog.MonitorInferenceLogProfileTypeProblemType` class.
 * Changed `customMetrics` field for `com.databricks.sdk.service.catalog.MonitorInfo` to `com.databricks.sdk.service.catalog.MonitorMetricList` class.
 * Changed `driftMetricsTableName` field for `com.databricks.sdk.service.catalog.MonitorInfo` to be required.
 * Changed `inferenceLog` field for `com.databricks.sdk.service.catalog.MonitorInfo` to `com.databricks.sdk.service.catalog.MonitorInferenceLog` class.
 * Changed `monitorVersion` field for `com.databricks.sdk.service.catalog.MonitorInfo` to be required.
 * Changed `notifications` field for `com.databricks.sdk.service.catalog.MonitorInfo` to `com.databricks.sdk.service.catalog.MonitorNotifications` class.
 * Changed `profileMetricsTableName` field for `com.databricks.sdk.service.catalog.MonitorInfo` to be required.
 * Changed `snapshot` field for `com.databricks.sdk.service.catalog.MonitorInfo` to `Object` class.
 * Changed `status` field for `com.databricks.sdk.service.catalog.MonitorInfo` to be required.
 * Changed `tableName` field for `com.databricks.sdk.service.catalog.MonitorInfo` to be required.
 * Changed `timeSeries` field for `com.databricks.sdk.service.catalog.MonitorInfo` to `com.databricks.sdk.service.catalog.MonitorTimeSeries` class.
 * Removed `com.databricks.sdk.service.catalog.MonitorNotificationsConfig` class.
 * Changed `refreshId` field for `com.databricks.sdk.service.catalog.MonitorRefreshInfo` to be required.
 * Changed `startTimeMs` field for `com.databricks.sdk.service.catalog.MonitorRefreshInfo` to be required.
 * Changed `state` field for `com.databricks.sdk.service.catalog.MonitorRefreshInfo` to be required.
 * Added `trigger` field for `com.databricks.sdk.service.catalog.MonitorRefreshInfo`.
 * Removed `Object` class.
 * Removed `com.databricks.sdk.service.catalog.MonitorTimeSeriesProfileType` class.
 * Removed `fullName` field for `com.databricks.sdk.service.catalog.RunRefreshRequest`.
 * Added `tableName` field for `com.databricks.sdk.service.catalog.RunRefreshRequest`.
 * Changed `azureManagedIdentity` field for `com.databricks.sdk.service.catalog.StorageCredentialInfo` to `com.databricks.sdk.service.catalog.AzureManagedIdentityResponse` class.
 * Removed `name` field for `com.databricks.sdk.service.catalog.TableRowFilter`.
 * Added `functionName` field for `com.databricks.sdk.service.catalog.TableRowFilter`.
 * Changed `customMetrics` field for `com.databricks.sdk.service.catalog.UpdateMonitor` to `com.databricks.sdk.service.catalog.MonitorMetricList` class.
 * Removed `fullName` field for `com.databricks.sdk.service.catalog.UpdateMonitor`.
 * Changed `inferenceLog` field for `com.databricks.sdk.service.catalog.UpdateMonitor` to `com.databricks.sdk.service.catalog.MonitorInferenceLog` class.
 * Changed `notifications` field for `com.databricks.sdk.service.catalog.UpdateMonitor` to `com.databricks.sdk.service.catalog.MonitorNotifications` class.
 * Changed `snapshot` field for `com.databricks.sdk.service.catalog.UpdateMonitor` to `Object` class.
 * Changed `timeSeries` field for `com.databricks.sdk.service.catalog.UpdateMonitor` to `com.databricks.sdk.service.catalog.MonitorTimeSeries` class.
 * Added `tableName` field for `com.databricks.sdk.service.catalog.UpdateMonitor`.
 * Changed `azureManagedIdentity` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential` to `com.databricks.sdk.service.catalog.AzureManagedIdentityResponse` class.
 * Changed `azureManagedIdentity` field for `com.databricks.sdk.service.catalog.ValidateStorageCredential` to `com.databricks.sdk.service.catalog.AzureManagedIdentityRequest` class.
 * Removed `operation` field for `com.databricks.sdk.service.catalog.ValidationResult`.
 * Added `awsOperation` field for `com.databricks.sdk.service.catalog.ValidationResult`.
 * Added `azureOperation` field for `com.databricks.sdk.service.catalog.ValidationResult`.
 * Added `gcpOperation` field for `com.databricks.sdk.service.catalog.ValidationResult`.
 * Removed `com.databricks.sdk.service.catalog.ValidationResultOperation` class.
 * Added `com.databricks.sdk.service.catalog.AzureManagedIdentityRequest` class.
 * Added `com.databricks.sdk.service.catalog.AzureManagedIdentityResponse` class.
 * Added `com.databricks.sdk.service.catalog.MonitorDestination` class.
 * Added `com.databricks.sdk.service.catalog.MonitorInferenceLog` class.
 * Added `com.databricks.sdk.service.catalog.MonitorInferenceLogProblemType` class.
 * Added `com.databricks.sdk.service.catalog.MonitorMetric` class.
 * Added `com.databricks.sdk.service.catalog.MonitorMetricType` class.
 * Added `com.databricks.sdk.service.catalog.MonitorNotifications` class.
 * Added `com.databricks.sdk.service.catalog.MonitorRefreshInfoTrigger` class.
 * Added `Object` class.
 * Added `com.databricks.sdk.service.catalog.MonitorTimeSeries` class.
 * Added `com.databricks.sdk.service.catalog.ValidationResultAwsOperation` class.
 * Added `com.databricks.sdk.service.catalog.ValidationResultAzureOperation` class.
 * Added `com.databricks.sdk.service.catalog.ValidationResultGcpOperation` class.
 * Added `cloneFrom` field for `com.databricks.sdk.service.compute.ClusterSpec`.
 * Removed `com.databricks.sdk.service.compute.ComputeSpec` class.
 * Removed `com.databricks.sdk.service.compute.ComputeSpecKind` class.
 * Added `cloneFrom` field for `com.databricks.sdk.service.compute.CreateCluster`.
 * Added `cloneFrom` field for `com.databricks.sdk.service.compute.EditCluster`.
 * Added `com.databricks.sdk.service.compute.CloneCluster` class.
 * Added `com.databricks.sdk.service.compute.Environment` class.
 * Changed `update()` method for `accountClient.workspaceAssignment()` service to return `com.databricks.sdk.service.iam.PermissionAssignment` class.
 * Removed `Object` class.
 * Removed `computeKey` field for `com.databricks.sdk.service.jobs.ClusterSpec`.
 * Removed `compute` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `environments` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Removed `com.databricks.sdk.service.jobs.JobCompute` class.
 * Removed `compute` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `environments` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Removed `computeKey` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Removed `com.databricks.sdk.service.jobs.TableTriggerConfiguration` class.
 * Removed `computeKey` field for `com.databricks.sdk.service.jobs.Task`.
 * Added `environmentKey` field for `com.databricks.sdk.service.jobs.Task`.
 * Changed `table` field for `com.databricks.sdk.service.jobs.TriggerSettings` to `com.databricks.sdk.service.jobs.TableUpdateTriggerConfiguration` class.
 * Changed `tableUpdate` field for `com.databricks.sdk.service.jobs.TriggerSettings` to `com.databricks.sdk.service.jobs.TableUpdateTriggerConfiguration` class.
 * Added `com.databricks.sdk.service.jobs.JobEnvironment` class.
 * Added `com.databricks.sdk.service.jobs.TableUpdateTriggerConfiguration` class.
 * Added `com.databricks.sdk.service.marketplace` package.

OpenAPI SHA: 94684175b8bd65f8701f89729351f8069e8309c9, Date: 2024-04-11


## Release v0.22.0 (2024-04-02)

Improvements and Bug Fixes
* Properly escape multi-segment path parameters ([#252](https://github.com/databricks/databricks-sdk-java/pull/252)).

API Changes:
* Added `migrate()` and `unpublish()` methods for `workspaceClient.lakeview()` service.
* Added `com.databricks.sdk.service.dashboards.MigrateDashboardRequest` and `com.databricks.sdk.service.dashboards.UnpublishDashboardRequest` class.
* Added `description`, `queueDuration` and `repairHistory` fields for `com.databricks.sdk.service.jobs.BaseRun`.
* Added `computeKey` and `jobClusterKey` field for `com.databricks.sdk.service.jobs.ClusterSpec`.
* Changed `left`, `op` and `right` fields for `com.databricks.sdk.service.jobs.ConditionTask` to be required.
* Changed `editMode` field for `com.databricks.sdk.service.jobs.CreateJob` to `com.databricks.sdk.service.jobs.JobEditMode` class.
* Replaced `com.databricks.sdk.service.jobs.CreateJobEditMode` class by `com.databricks.sdk.service.jobs.JobEditMode`.
* Changed `url` field for `com.databricks.sdk.service.jobs.FileArrivalTriggerConfiguration` to be required.
* Changed `errorMessageStats` field for `com.databricks.sdk.service.jobs.ForEachStats` to `com.databricks.sdk.service.jobs.ForEachTaskErrorMessageStatsList` class.
* Changed `newCluster` field for `com.databricks.sdk.service.jobs.JobCluster` to be required.
* Changed `editMode` field for `com.databricks.sdk.service.jobs.JobSettings` to `com.databricks.sdk.service.jobs.JobEditMode` class.
* Removed `com.databricks.sdk.service.jobs.JobSettingsEditMode` class.
* Changed `metric`, `op` and `value` fields for `com.databricks.sdk.service.jobs.JobsHealthRule` to be required.
* Changed `runType` field for `com.databricks.sdk.service.jobs.ListRunsRequest` to `com.databricks.sdk.service.jobs.RunType` class.
* Replaced `com.databricks.sdk.service.jobs.ListRunsRunType` class by `com.databricks.sdk.service.jobs.RunType`.
* Removed `com.databricks.sdk.service.jobs.ParamPairs` class.
* Changed `pipelineId` field for `com.databricks.sdk.service.jobs.PipelineTask` to be required.
* Changed `entryPoint` and `packageName` fields for `com.databricks.sdk.service.jobs.PythonWheelTask` to be required.
* Changed `jobParameters` field for `com.databricks.sdk.service.jobs.RepairRun` to Map<String,`String`> class.
* Changed `baseParameters` field for `com.databricks.sdk.service.jobs.ResolvedNotebookTaskValues` to Map<String,`String`> class.
* Changed `parameters` field for `com.databricks.sdk.service.jobs.ResolvedParamPairValues` to Map<String,`String`> class.
* Changed `namedParameters` field for `com.databricks.sdk.service.jobs.ResolvedPythonWheelTaskValues` to Map<String,`String`> class.
* Removed `namedParameters` field for `com.databricks.sdk.service.jobs.ResolvedRunJobTaskValues`.
* Changed `parameters` field for `com.databricks.sdk.service.jobs.ResolvedRunJobTaskValues` to Map<String,`String`> class.
* Added `jobParameters` field for `com.databricks.sdk.service.jobs.ResolvedRunJobTaskValues`.
* Added `description` and `queueDuration` fields for `com.databricks.sdk.service.jobs.Run`.
* Changed `op` field for `com.databricks.sdk.service.jobs.RunConditionTask` to `com.databricks.sdk.service.jobs.ConditionTaskOp` class.
* Removed `com.databricks.sdk.service.jobs.RunConditionTaskOp` class.
* Changed `inputs` and `task` field for `com.databricks.sdk.service.jobs.RunForEachTask` to be required.
* Changed `jobParameters` field for `com.databricks.sdk.service.jobs.RunJobTask` to Map<String,`String`> class.
* Added `dbtCommands`, `jarParams`, `notebookParams`, `pipelineParams`, `pythonNamedParams`, `pythonParams`, `sparkSubmitParams` and `sqlParams` fields for `com.databricks.sdk.service.jobs.RunJobTask`.
* Changed `jobParameters` field for `com.databricks.sdk.service.jobs.RunNow` to Map<String,`String`> class.
* Added `info` field for `com.databricks.sdk.service.jobs.RunOutput`.
* Removed `jobParameters` field for `com.databricks.sdk.service.jobs.RunParameters`.
* Changed `taskKey` field for `com.databricks.sdk.service.jobs.RunTask` to be required.
* Added `computeKey`, `emailNotifications`, `jobClusterKey`, `notificationSettings`, `runDuration`, `runPageUrl`, `timeoutSeconds` and `webhookNotifications` fields for `com.databricks.sdk.service.jobs.RunTask`.
* Added `endpointId` field for `com.databricks.sdk.service.jobs.SqlQueryOutput`.
* Added `conditionTask`, `dbtTask`, `notebookTask`, `pipelineTask`, `pythonWheelTask`, `runJobTask`, `sparkJarTask`, `sparkPythonTask`, `sparkSubmitTask` and `sqlTask` fields for `com.databricks.sdk.service.jobs.SubmitRun`.
* Added `description` field for `com.databricks.sdk.service.jobs.SubmitTask`.
* Added `disableAutoOptimization` field for `com.databricks.sdk.service.jobs.Task`.
* Added `noAlertForSkippedRuns` field for `com.databricks.sdk.service.jobs.TaskEmailNotifications`.
* Added `tableUpdate` field for `com.databricks.sdk.service.jobs.TriggerSettings`.
* Changed `id` field for `com.databricks.sdk.service.jobs.Webhook` to be required.
* Changed `onDurationWarningThresholdExceeded` field for `com.databricks.sdk.service.jobs.WebhookNotifications` to `com.databricks.sdk.service.jobs.WebhookList` class.
* Removed `com.databricks.sdk.service.jobs.WebhookNotificationsOnDurationWarningThresholdExceededItem` class.
* Added `com.databricks.sdk.service.jobs.JobEditMode` class.
* Replaced `com.databricks.sdk.service.serving.AwsBedrockConfig` class by `com.databricks.sdk.service.serving.AmazonBedrockConfig` class.
* Replaced `com.databricks.sdk.service.serving.AwsBedrockConfigBedrockProvider` class by `com.databricks.sdk.service.serving.AmazonBedrockConfigBedrockProvider` class.
* Replaced `awsBedrockConfig` field for `com.databricks.sdk.service.serving.ExternalModel` by `amazonBedrockConfig`.
* Changed `get()` method for `workspaceClient.ipAccessLists()` service . New request type is `com.databricks.sdk.service.settings.GetIpAccessListRequest` class.
* Replaced `com.databricks.sdk.service.settings.GetIpAccessList` class by `com.databricks.sdk.service.settings.GetIpAccessListRequest` class.

OpenAPI SHA: d38528c3e47dd81c9bdbd918272a3e49d36e09ce, Date: 2024-03-27


## Release v0.21.0 (2024-03-20)


API Changes:

 * Changed `list()` method for `workspaceClient.catalogs()` service to require request of `com.databricks.sdk.service.catalog.ListCatalogsRequest` class.
 * Changed `create()` method for `workspaceClient.onlineTables()` service . New request type is `com.databricks.sdk.service.catalog.CreateOnlineTableRequest` class.
 * Removed `com.databricks.sdk.service.catalog.AwsIamRole` class.
 * Changed `notifications` field for `com.databricks.sdk.service.catalog.CreateMonitor` to `com.databricks.sdk.service.catalog.MonitorNotificationsConfig` class.
 * Changed `awsIamRole` field for `com.databricks.sdk.service.catalog.CreateStorageCredential` to `com.databricks.sdk.service.catalog.AwsIamRoleRequest` class.
 * Added `browseOnly` field for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
 * Added `browseOnly` field for `com.databricks.sdk.service.catalog.FunctionInfo`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.GetCatalogRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.GetExternalLocationRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.GetFunctionRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.GetModelVersionRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.GetRegisteredModelRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.GetSchemaRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.GetTableRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.ListExternalLocationsRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.ListFunctionsRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.ListModelVersionsRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.ListRegisteredModelsRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.ListSchemasRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.ListTablesRequest`.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.ListVolumesRequest`.
 * Added `browseOnly` field for `com.databricks.sdk.service.catalog.ModelVersionInfo`.
 * Changed `notifications` field for `com.databricks.sdk.service.catalog.MonitorInfo` to `com.databricks.sdk.service.catalog.MonitorNotificationsConfig` class.
 * Added `includeBrowse` field for `com.databricks.sdk.service.catalog.ReadVolumeRequest`.
 * Added `browseOnly` field for `com.databricks.sdk.service.catalog.RegisteredModelInfo`.
 * Added `browseOnly` field for `com.databricks.sdk.service.catalog.SchemaInfo`.
 * Changed `awsIamRole` field for `com.databricks.sdk.service.catalog.StorageCredentialInfo` to `com.databricks.sdk.service.catalog.AwsIamRoleResponse` class.
 * Added `browseOnly` field for `com.databricks.sdk.service.catalog.TableInfo`.
 * Changed `notifications` field for `com.databricks.sdk.service.catalog.UpdateMonitor` to `com.databricks.sdk.service.catalog.MonitorNotificationsConfig` class.
 * Changed `awsIamRole` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential` to `com.databricks.sdk.service.catalog.AwsIamRoleRequest` class.
 * Changed `awsIamRole` field for `com.databricks.sdk.service.catalog.ValidateStorageCredential` to `com.databricks.sdk.service.catalog.AwsIamRoleRequest` class.
 * Removed `com.databricks.sdk.service.catalog.ViewData` class.
 * Added `browseOnly` field for `com.databricks.sdk.service.catalog.VolumeInfo`.
 * Added `com.databricks.sdk.service.catalog.AwsIamRoleRequest` class.
 * Added `com.databricks.sdk.service.catalog.AwsIamRoleResponse` class.
 * Added `com.databricks.sdk.service.catalog.CreateOnlineTableRequest` class.
 * Added `com.databricks.sdk.service.catalog.ListCatalogsRequest` class.
 * Changed `publish()` method for `workspaceClient.lakeview()` service to return `com.databricks.sdk.service.dashboards.PublishedDashboard` class.
 * Added `create()` method for `workspaceClient.lakeview()` service.
 * Added `get()` method for `workspaceClient.lakeview()` service.
 * Added `getPublished()` method for `workspaceClient.lakeview()` service.
 * Added `trash()` method for `workspaceClient.lakeview()` service.
 * Added `update()` method for `workspaceClient.lakeview()` service.
 * Removed `Object` class.
 * Added `com.databricks.sdk.service.dashboards.CreateDashboardRequest` class.
 * Added `com.databricks.sdk.service.dashboards.Dashboard` class.
 * Added `com.databricks.sdk.service.dashboards.GetDashboardRequest` class.
 * Added `com.databricks.sdk.service.dashboards.GetPublishedDashboardRequest` class.
 * Added `com.databricks.sdk.service.dashboards.LifecycleState` class.
 * Added `com.databricks.sdk.service.dashboards.PublishedDashboard` class.
 * Added `com.databricks.sdk.service.dashboards.TrashDashboardRequest` class.
 * Added `Object` class.
 * Added `com.databricks.sdk.service.dashboards.UpdateDashboardRequest` class.
 * Added `autoCaptureConfig` field for `com.databricks.sdk.service.serving.EndpointPendingConfig`.
 * Changed `get()` method for `workspaceClient.automaticClusterUpdate()` service . New request type is `com.databricks.sdk.service.settings.GetAutomaticClusterUpdateSettingRequest` class.
 * Changed `get()` method for `workspaceClient.cspEnablement()` service . New request type is `com.databricks.sdk.service.settings.GetCspEnablementSettingRequest` class.
 * Changed `get()` method for `accountClient.cspEnablementAccount()` service . New request type is `com.databricks.sdk.service.settings.GetCspEnablementAccountSettingRequest` class.
 * Changed `delete()` method for `workspaceClient.defaultNamespace()` service . New request type is `com.databricks.sdk.service.settings.DeleteDefaultNamespaceSettingRequest` class.
 * Changed `get()` method for `workspaceClient.defaultNamespace()` service . New request type is `com.databricks.sdk.service.settings.GetDefaultNamespaceSettingRequest` class.
 * Changed `get()` method for `workspaceClient.esmEnablement()` service . New request type is `com.databricks.sdk.service.settings.GetEsmEnablementSettingRequest` class.
 * Changed `get()` method for `accountClient.esmEnablementAccount()` service . New request type is `com.databricks.sdk.service.settings.GetEsmEnablementAccountSettingRequest` class.
 * Changed `get()` method for `workspaceClient.ipAccessLists()` service . New request type is `com.databricks.sdk.service.settings.GetIpAccessList` class.
 * Changed `delete()` method for `accountClient.personalCompute()` service . New request type is `com.databricks.sdk.service.settings.DeletePersonalComputeSettingRequest` class.
 * Changed `get()` method for `accountClient.personalCompute()` service . New request type is `com.databricks.sdk.service.settings.GetPersonalComputeSettingRequest` class.
 * Changed `delete()` method for `workspaceClient.restrictWorkspaceAdmins()` service . New request type is `com.databricks.sdk.service.settings.DeleteRestrictWorkspaceAdminsSettingRequest` class.
 * Changed `get()` method for `workspaceClient.restrictWorkspaceAdmins()` service . New request type is `com.databricks.sdk.service.settings.GetRestrictWorkspaceAdminsSettingRequest` class.
 * Removed `com.databricks.sdk.service.settings.DeleteDefaultNamespaceRequest` class.
 * Removed `com.databricks.sdk.service.settings.DeletePersonalComputeRequest` class.
 * Removed `com.databricks.sdk.service.settings.DeleteRestrictWorkspaceAdminRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetAutomaticClusterUpdateRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetCspEnablementAccountRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetCspEnablementRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetDefaultNamespaceRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetEsmEnablementAccountRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetEsmEnablementRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetIpAccessListRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetPersonalComputeRequest` class.
 * Removed `com.databricks.sdk.service.settings.GetRestrictWorkspaceAdminRequest` class.
 * Added `com.databricks.sdk.service.settings.DeleteDefaultNamespaceSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.DeletePersonalComputeSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.DeleteRestrictWorkspaceAdminsSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetAutomaticClusterUpdateSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetCspEnablementAccountSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetCspEnablementSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetDefaultNamespaceSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetEsmEnablementAccountSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetEsmEnablementSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetIpAccessList` class.
 * Added `com.databricks.sdk.service.settings.GetPersonalComputeSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.GetRestrictWorkspaceAdminsSettingRequest` class.
 * Changed `dataObjectType` field for `com.databricks.sdk.service.sharing.SharedDataObject` to `com.databricks.sdk.service.sharing.SharedDataObjectDataObjectType` class.
 * Added `content` field for `com.databricks.sdk.service.sharing.SharedDataObject`.
 * Added `com.databricks.sdk.service.sharing.SharedDataObjectDataObjectType` class.
 * Added `embeddingSourceColumns` field for `com.databricks.sdk.service.vectorsearch.DirectAccessVectorIndexSpec`.
 * Added `scoreThreshold` field for `com.databricks.sdk.service.vectorsearch.QueryVectorIndexRequest`.

OpenAPI SHA: 93763b0d7ae908520c229c786fff28b8fd623261, Date: 2024-03-20


## Release v0.20.0 (2024-03-04)

### Features and Improvements
  * Added basic support for HTTP proxies ([#241](https://github.com/databricks/databricks-sdk-java/pull/241)).
  * Fixed getWorkspaceClient() for GCP ([#224](https://github.com/databricks/databricks-sdk-java/pull/224)).
  * Note: Backwards incompatible changes - Settings are now nested, please see the API changes below.

### Internal Changes
  * Reading headers should be done in a case-insensitive manner ([#235](https://github.com/databricks/databricks-sdk-java/pull/235)).
  * Added integration tests for the Files API ([#236](https://github.com/databricks/databricks-sdk-java/pull/236)).
  * Supported subservices ([#237](https://github.com/databricks/databricks-sdk-java/pull/237)).
  * Handled empty types in the Java SDK ([#239](https://github.com/databricks/databricks-sdk-java/pull/239)).
  * Added tokei.rs lines of code badge ([#243](https://github.com/databricks/databricks-sdk-java/pull/243)).
  * Updated SDK to latest OpenAPI spec ([#245](https://github.com/databricks/databricks-sdk-java/pull/245)).

### API Changes:
 * Added the following services: 
    - `workspaceClient.permissionMigration()`
    - `workspaceClient.automaticClusterUpdate()`
    - `workspaceClient.cspEnablement()`
    - `accountClient.cspEnablementAccount()`
    - `workspaceClient.defaultNamespace()`
    - `workspaceClient.esmEnablement()`
    - `accountClient.esmEnablementAccount()`
    - `accountClient.personalCompute()`
    - `workspaceClient.restrictWorkspaceAdmins()`
 * Added the following classes: 
    - `com.databricks.sdk.service.iam.PermissionMigrationRequest`
    - `com.databricks.sdk.service.iam.PermissionMigrationResponse`
    - `com.databricks.sdk.service.settings.AutomaticClusterUpdateSetting`
    - `com.databricks.sdk.service.settings.ClusterAutoRestartMessage`
    - `com.databricks.sdk.service.settings.ClusterAutoRestartMessageEnablementDetails`
    - `com.databricks.sdk.service.settings.ClusterAutoRestartMessageMaintenanceWindow`
    - `com.databricks.sdk.service.settings.ClusterAutoRestartMessageMaintenanceWindowDayOfWeek`
    - `com.databricks.sdk.service.settings.ClusterAutoRestartMessageMaintenanceWindowWeekDayBasedSchedule`
    - `com.databricks.sdk.service.settings.ClusterAutoRestartMessageMaintenanceWindowWeekDayFrequency`
    - `com.databricks.sdk.service.settings.ClusterAutoRestartMessageMaintenanceWindowWindowStartTime`
    - `com.databricks.sdk.service.settings.ComplianceStandard`
    - `com.databricks.sdk.service.settings.CspEnablement`
    - `com.databricks.sdk.service.settings.CspEnablementAccount`
    - `com.databricks.sdk.service.settings.CspEnablementAccountSetting`
    - `com.databricks.sdk.service.settings.CspEnablementSetting`
    - `com.databricks.sdk.service.settings.DeleteDefaultNamespaceRequest`
    - `com.databricks.sdk.service.settings.DeletePersonalComputeRequest`
    - `com.databricks.sdk.service.settings.DeleteRestrictWorkspaceAdminRequest`
    - `com.databricks.sdk.service.settings.EsmEnablement`
    - `com.databricks.sdk.service.settings.EsmEnablementAccount`
    - `com.databricks.sdk.service.settings.EsmEnablementAccountSetting`
    - `com.databricks.sdk.service.settings.EsmEnablementSetting`
    - `com.databricks.sdk.service.settings.GetAutomaticClusterUpdateRequest`
    - `com.databricks.sdk.service.settings.GetCspEnablementAccountRequest`
    - `com.databricks.sdk.service.settings.GetCspEnablementRequest`
    - `com.databricks.sdk.service.settings.GetDefaultNamespaceRequest`
    - `com.databricks.sdk.service.settings.GetEsmEnablementAccountRequest`
    - `com.databricks.sdk.service.settings.GetEsmEnablementRequest`
    - `com.databricks.sdk.service.settings.GetPersonalComputeRequest`
    - `com.databricks.sdk.service.settings.GetRestrictWorkspaceAdminRequest`
    - `com.databricks.sdk.service.settings.NccAwsStableIpRule`
    - `com.databricks.sdk.service.settings.UpdateAutomaticClusterUpdateSettingRequest`
    - `com.databricks.sdk.service.settings.UpdateCspEnablementAccountSettingRequest`
    - `com.databricks.sdk.service.settings.UpdateCspEnablementSettingRequest`
    - `com.databricks.sdk.service.settings.UpdateEsmEnablementAccountSettingRequest`
    - `com.databricks.sdk.service.settings.UpdateEsmEnablementSettingRequest`
 * Removed the follogin classes: 
    - `com.databricks.sdk.service.settings.DeleteDefaultNamespaceSettingRequest`
    - `com.databricks.sdk.service.settings.DeletePersonalComputeSettingRequest`
    - `com.databricks.sdk.service.settings.DeleteRestrictWorkspaceAdminsSettingRequest`
    - `com.databricks.sdk.service.settings.GetDefaultNamespaceSettingRequest`
    - `com.databricks.sdk.service.settings.GetPersonalComputeSettingRequest`
    - `com.databricks.sdk.service.settings.GetRestrictWorkspaceAdminsSettingRequest`
 * Changed `version` field for `com.databricks.sdk.service.serving.AppManifest` to `com.databricks.sdk.service.serving.AnyValue` class.
 * Removed `deletePersonalComputeSetting()`, `getPersonalComputeSetting()` and `updatePersonalComputeSetting()` method for `accountClient.settings()` service.
 * Removed `deleteDefaultNamespaceSetting()`, `deleteRestrictWorkspaceAdminsSetting()`, `getDefaultNamespaceSetting()`, `getRestrictWorkspaceAdminsSetting()`, `updateDefaultNamespaceSetting()` and `updateRestrictWorkspaceAdminsSetting()` method for `workspaceClient.settings()` service.
 * Added `awsStableIpRule` field for `com.databricks.sdk.service.settings.NccEgressDefaultRules`.
 * Added `indexName` field for `com.databricks.sdk.service.vectorsearch.DeleteDataVectorIndexRequest`.
 * Added `embeddingModelEndpointName` field for `com.databricks.sdk.service.vectorsearch.EmbeddingSourceColumn`.
 * Added `indexName` field for `com.databricks.sdk.service.vectorsearch.UpsertDataVectorIndexRequest`.
 * Added `deltaSyncIndexSpec` field for `com.databricks.sdk.service.vectorsearch.VectorIndex`.
 * Added `directAccessIndexSpec` field for `com.databricks.sdk.service.vectorsearch.VectorIndex`.
 * Changed `deleteEndpoint()`, `createIndex()`, `deleteDataVectorIndex()` and `upsertDataVectorIndex()` method for `workspaceClient.vectorSearchEndpoints()` service with new required argument order.
 * Changed `endpointName` field for `com.databricks.sdk.service.vectorsearch.CreateVectorIndexRequest` to be required.
 * Removed `planningPhases` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Removed `name` field for `com.databricks.sdk.service.vectorsearch.DeleteDataVectorIndexRequest`.
 * Removed `name` field for `com.databricks.sdk.service.vectorsearch.DeleteEndpointRequest`.
 * Removed `com.databricks.sdk.service.vectorsearch.EmbeddingConfig` class.
 * Removed `embeddingConfig` field for `com.databricks.sdk.service.vectorsearch.EmbeddingSourceColumn`.
 * Removed `name` field for `com.databricks.sdk.service.vectorsearch.UpsertDataVectorIndexRequest`.
 * Removed `deltaSyncVectorIndexSpec` field for `com.databricks.sdk.service.vectorsearch.VectorIndex`.
 * Removed `directAccessVectorIndexSpec` field for `com.databricks.sdk.service.vectorsearch.VectorIndex`.

OpenAPI SHA: d855b30f25a06fe84f25214efa20e7f1fffcdf9e, Date: 2024-03-04


## Release v0.19.0 (2024-02-19)

Internal Changes:

* Support head operations ([#232](https://github.com/databricks/databricks-sdk-java/pull/232)).

API Changes:

 * Changed `delete()` method for `workspaceClient.connections()` service with new required argument order.
 * Changed `get()` method for `workspaceClient.connections()` service with new required argument order.
 * Changed `update()` method for `workspaceClient.connections()` service with new required argument order.
 * Changed `update()` method for `workspaceClient.lakehouseMonitors()` service with new required argument order.
 * Changed `delete()` method for `workspaceClient.volumes()` service with new required argument order.
 * Changed `read()` method for `workspaceClient.volumes()` service with new required argument order.
 * Changed `update()` method for `workspaceClient.volumes()` service with new required argument order.
 * Added `workspaceClient.onlineTables()` service.
 * Removed `nameArg` field for `com.databricks.sdk.service.catalog.DeleteConnectionRequest`.
 * Added `name` field for `com.databricks.sdk.service.catalog.DeleteConnectionRequest`.
 * Removed `fullNameArg` field for `com.databricks.sdk.service.catalog.DeleteVolumeRequest`.
 * Added `name` field for `com.databricks.sdk.service.catalog.DeleteVolumeRequest`.
 * Removed `nameArg` field for `com.databricks.sdk.service.catalog.GetConnectionRequest`.
 * Added `name` field for `com.databricks.sdk.service.catalog.GetConnectionRequest`.
 * Added `maxResults` field for `com.databricks.sdk.service.catalog.ListVolumesRequest`.
 * Added `pageToken` field for `com.databricks.sdk.service.catalog.ListVolumesRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.catalog.ListVolumesResponseContent`.
 * Removed `fullNameArg` field for `com.databricks.sdk.service.catalog.ReadVolumeRequest`.
 * Added `name` field for `com.databricks.sdk.service.catalog.ReadVolumeRequest`.
 * Removed `nameArg` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
 * Added `name` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
 * Removed `assetsDir` field for `com.databricks.sdk.service.catalog.UpdateMonitor`.
 * Removed `fullNameArg` field for `com.databricks.sdk.service.catalog.UpdateVolumeRequestContent`.
 * Added `name` field for `com.databricks.sdk.service.catalog.UpdateVolumeRequestContent`.
 * Added `com.databricks.sdk.service.catalog.ContinuousUpdateStatus` class.
 * Added `com.databricks.sdk.service.catalog.DeleteOnlineTableRequest` class.
 * Added `com.databricks.sdk.service.catalog.FailedStatus` class.
 * Added `com.databricks.sdk.service.catalog.GetOnlineTableRequest` class.
 * Added `com.databricks.sdk.service.catalog.OnlineTable` class.
 * Added `com.databricks.sdk.service.catalog.OnlineTableSpec` class.
 * Added `com.databricks.sdk.service.catalog.OnlineTableState` class.
 * Added `com.databricks.sdk.service.catalog.OnlineTableStatus` class.
 * Added `com.databricks.sdk.service.catalog.PipelineProgress` class.
 * Added `com.databricks.sdk.service.catalog.ProvisioningStatus` class.
 * Added `com.databricks.sdk.service.catalog.TriggeredUpdateStatus` class.
 * Added `com.databricks.sdk.service.catalog.ViewData` class.
 * Added `getDirectoryMetadata()` method for `workspaceClient.files()` service.
 * Added `getMetadata()` method for `workspaceClient.files()` service.
 * Added `contentLength` field for `com.databricks.sdk.service.files.DownloadResponse`.
 * Added `contentType` field for `com.databricks.sdk.service.files.DownloadResponse`.
 * Added `lastModified` field for `com.databricks.sdk.service.files.DownloadResponse`.
 * Added `com.databricks.sdk.service.files.FileSize` class.
 * Added `com.databricks.sdk.service.files.GetDirectoryMetadataRequest` class.
 * Added `com.databricks.sdk.service.files.GetMetadataRequest` class.
 * Added `com.databricks.sdk.service.files.GetMetadataResponse` class.
 * Added `com.databricks.sdk.service.files.LastModifiedHttpDate` class.
 * Removed `triggerHistory` field for `com.databricks.sdk.service.jobs.Job`.
 * Removed `com.databricks.sdk.service.jobs.TriggerEvaluation` class.
 * Removed `com.databricks.sdk.service.jobs.TriggerHistory` class.
 * Added `table` field for `com.databricks.sdk.service.jobs.TriggerSettings`.
 * Added `com.databricks.sdk.service.jobs.Condition` class.
 * Added `com.databricks.sdk.service.jobs.TableTriggerConfiguration` class.
 * Removed `config` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Added `ai21labsConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Added `anthropicConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Added `awsBedrockConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Added `cohereConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Added `databricksModelServingConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Added `openaiConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Added `palmConfig` field for `com.databricks.sdk.service.serving.ExternalModel`.
 * Removed `com.databricks.sdk.service.serving.ExternalModelConfig` class.
 * Added `maxProvisionedThroughput` field for `com.databricks.sdk.service.serving.ServedEntityInput`.
 * Added `minProvisionedThroughput` field for `com.databricks.sdk.service.serving.ServedEntityInput`.
 * Added `maxProvisionedThroughput` field for `com.databricks.sdk.service.serving.ServedEntityOutput`.
 * Added `minProvisionedThroughput` field for `com.databricks.sdk.service.serving.ServedEntityOutput`.
 * Changed `delete()` method for `workspaceClient.cleanRooms()` service with new required argument order.
 * Changed `get()` method for `workspaceClient.cleanRooms()` service with new required argument order.
 * Changed `update()` method for `workspaceClient.cleanRooms()` service with new required argument order.
 * Removed `nameArg` field for `com.databricks.sdk.service.sharing.DeleteCleanRoomRequest`.
 * Added `name` field for `com.databricks.sdk.service.sharing.DeleteCleanRoomRequest`.
 * Removed `nameArg` field for `com.databricks.sdk.service.sharing.GetCleanRoomRequest`.
 * Added `name` field for `com.databricks.sdk.service.sharing.GetCleanRoomRequest`.
 * Removed `nameArg` field for `com.databricks.sdk.service.sharing.UpdateCleanRoom`.
 * Added `name` field for `com.databricks.sdk.service.sharing.UpdateCleanRoom`.
 * Added `enumOptions` field for `com.databricks.sdk.service.sql.Parameter`.
 * Added `multiValuesOptions` field for `com.databricks.sdk.service.sql.Parameter`.
 * Added `queryId` field for `com.databricks.sdk.service.sql.Parameter`.
 * Added `com.databricks.sdk.service.sql.MultiValuesOptions` class.

OpenAPI SHA: cdd76a98a4fca7008572b3a94427566dd286c63b, Date: 2024-02-19


## Release v0.18.0 (2024-02-09)

* Derive config file name from attribute name ([#216](https://github.com/databricks/databricks-sdk-java/pull/216)).
```
This also renames

getAzureMSI -> getAzureMsi
setAzureMSI -> setAzureMsi
```
* Fix Databricks OAuth U2M on GCP ([#217](https://github.com/databricks/databricks-sdk-java/pull/217)).
* Make new workspace client from account client ([#218](https://github.com/databricks/databricks-sdk-java/pull/218)).
```
Example:

AccountClient a = new AccountClient();
Iterator<Workspace> workspaces = a.workspaces().list().iterator();
Workspace workspace = workspaces.next();
WorkspaceClient w = a.getWorkspaceClient(workspace);
w.currentUser().me();
```
* Only include request body when the OpenAPI operation indicates that there is a request body ([#223](https://github.com/databricks/databricks-sdk-java/pull/223)).

Internal Changes:
* Skip `AccountClientIT` test in GCP / Azure ([#222](https://github.com/databricks/databricks-sdk-java/pull/222)).
* Generate SDK ([#226](https://github.com/databricks/databricks-sdk-java/pull/226)).

API Changes:

Additions:
 * Added the following fields
    - Added `usePreemptibleExecutors`, `zoneId` fields for `com.databricks.sdk.service.compute.GcpAttributes`.
    - Added `abfss`, `gcs` fields for `com.databricks.sdk.service.compute.InitScriptInfo`.
    - Added `source` field for `com.databricks.sdk.service.jobs.DbtTask`.
    - Added `forEachTask` field for `com.databricks.sdk.service.jobs.RunTask`.
    - Added `source` field for `com.databricks.sdk.service.jobs.SqlTaskFile`.
    - Added `forEachTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
    - Added `forEachTask` field for `com.databricks.sdk.service.jobs.Task`.
    - Added `fieldMask` field for `com.databricks.sdk.service.settings.UpdatePersonalComputeSettingRequest`.
    - Added `deltaSyncIndexSpec` field for `com.databricks.sdk.service.vectorsearch.CreateVectorIndexRequest`.
    - Added `fileType` field for `com.databricks.sdk.service.workspace.ExportResponse`.
    - Added `resourceId` field for `com.databricks.sdk.service.workspace.ObjectInfo`.
 * Added the following methods
   - Added `cancelRefresh()`, `getRefresh()`, `listRefreshes()`, `runRefresh()` methods for `workspaceClient.lakehouseMonitors()` service.
   - Added `createDirectory()`, `deleteDirectory()`, `listDirectoryContents()` methods for `workspaceClient.files()` service. 
   - Added `getPersonalComputeSetting()` method for `accountClient.settings()` service.  
   - Added `deleteDefaultNamespaceSetting()`, `deleteRestrictWorkspaceAdminsSetting()`, `getDefaultNamespaceSetting()`, `getRestrictWorkspaceAdminsSetting()`, `updateDefaultNamespaceSetting()`, `updateRestrictWorkspaceAdminsSetting()` methods for `workspaceClient.settings()` service.
 * Added the following classes
   - Added `com.databricks.sdk.service.catalog.CancelRefreshRequest` class.
   - Added `com.databricks.sdk.service.catalog.GetRefreshRequest` class.
   - Added `com.databricks.sdk.service.catalog.ListRefreshesRequest` class.
   - Added `com.databricks.sdk.service.catalog.MonitorRefreshInfo` class.
   - Added `com.databricks.sdk.service.catalog.MonitorRefreshInfoState` class.
   - Added `com.databricks.sdk.service.catalog.RunRefreshRequest` class.
   - Added `com.databricks.sdk.service.compute.Adlsgen2Info` class. 
   - Added `com.databricks.sdk.service.compute.GcsStorageInfo` class.
   - Added `com.databricks.sdk.service.files.CreateDirectoryRequest` class. 
   - Added `com.databricks.sdk.service.files.DeleteDirectoryRequest` class. 
   - Added `com.databricks.sdk.service.files.DirectoryEntry` class. 
   - Added `com.databricks.sdk.service.files.ListDirectoryContentsRequest` class. 
   - Added `com.databricks.sdk.service.files.ListDirectoryResponse` class. 
   - Added `com.databricks.sdk.service.files.PageToken` class. 
   - Added `com.databricks.sdk.service.jobs.ForEachStats` class. 
   - Added `com.databricks.sdk.service.jobs.ForEachTask` class. 
   - Added `com.databricks.sdk.service.jobs.ForEachTaskErrorMessageStats` class. 
   - Added `com.databricks.sdk.service.jobs.ForEachTaskTaskRunStats` class. 
   - Added `com.databricks.sdk.service.jobs.RunForEachTask` class.
   - Added `com.databricks.sdk.service.pipelines.PipelineClusterAutoscale` class. 
   - Added `com.databricks.sdk.service.pipelines.PipelineClusterAutoscaleMode` class. 
   - Added `com.databricks.sdk.service.settings.DeleteDefaultNamespaceSettingRequest` class. 
   - Added `com.databricks.sdk.service.settings.DeleteDefaultNamespaceSettingResponse` class. 
   - Added `com.databricks.sdk.service.settings.DeleteRestrictWorkspaceAdminsSettingRequest` class. 
   - Added `com.databricks.sdk.service.settings.DeleteRestrictWorkspaceAdminsSettingResponse` class. 
   - Added `com.databricks.sdk.service.settings.GetDefaultNamespaceSettingRequest` class. 
   - Added `com.databricks.sdk.service.settings.GetPersonalComputeSettingRequest` class. 
   - Added `com.databricks.sdk.service.settings.GetRestrictWorkspaceAdminsSettingRequest` class. 
   - Added `com.databricks.sdk.service.settings.RestrictWorkspaceAdminsMessage` class. 
   - Added `com.databricks.sdk.service.settings.RestrictWorkspaceAdminsMessageStatus` class. 
   - Added `com.databricks.sdk.service.settings.RestrictWorkspaceAdminsSetting` class. 
   - Added `com.databricks.sdk.service.settings.UpdateDefaultNamespaceSettingRequest` class. 
   - Added `com.databricks.sdk.service.settings.UpdateRestrictWorkspaceAdminsSettingRequest` class.

Removals:
 * Removed the following fields
   - Removed `name` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
   - Removed `name` field for `com.databricks.sdk.service.catalog.UpdateMetastore`.
   - Removed `name` field for `com.databricks.sdk.service.catalog.UpdateRegisteredModelRequest`.
   - Removed `name` field for `com.databricks.sdk.service.catalog.UpdateSchema`.
   - Removed `name` field for `com.databricks.sdk.service.catalog.UpdateVolumeRequestContent`.
   - Removed `deltaSyncVectorIndexSpec` field for `com.databricks.sdk.service.vectorsearch.CreateVectorIndexRequest`.
 * Removed the following methods
   - Removed `getStatus()` method for `workspaceClient.files()` service. 
   - Removed `reset()` method for `workspaceClient.pipelines()` service. 
   - Removed `readPersonalComputeSetting()` method for `accountClient.settings()` service.  
   - Removed `deleteDefaultWorkspaceNamespace()`, `readDefaultWorkspaceNamespace()`, `updateDefaultWorkspaceNamespace()` methods for `workspaceClient.settings()` service.
 * Removed the following classes
   - Removed `com.databricks.sdk.service.pipelines.ResetRequest` class.
   - Removed `com.databricks.sdk.service.settings.DeleteDefaultWorkspaceNamespaceRequest` class. 
   - Removed `com.databricks.sdk.service.settings.DeleteDefaultWorkspaceNamespaceResponse` class. 
   - Changed `etag` field for `com.databricks.sdk.service.settings.DeletePersonalComputeSettingRequest` to no longer be required. 
   - Removed `com.databricks.sdk.service.settings.ReadDefaultWorkspaceNamespaceRequest` class. 
   - Removed `com.databricks.sdk.service.settings.ReadPersonalComputeSettingRequest` class. 
   - Removed `com.databricks.sdk.service.settings.UpdateDefaultWorkspaceNamespaceRequest` class.




Changes:
 * Changed the following fields
   - Changed `maxWorkers`, `minWorkers` fields for `com.databricks.sdk.service.compute.AutoScale` to no longer be required.
   - Changed `destination` field for `com.databricks.sdk.service.compute.DbfsStorageInfo` to be required.
   - Changed `destination` field for `com.databricks.sdk.service.compute.LocalFileInfo` to be required. 
   - Changed `destination` field for `com.databricks.sdk.service.compute.S3StorageInfo` to be required. 
   - Changed `destination` field for `com.databricks.sdk.service.compute.VolumesStorageInfo` to be required. 
   - Changed `clients` field for `com.databricks.sdk.service.compute.WorkloadType` to be required. 
   - Changed `destination` field for `com.databricks.sdk.service.compute.WorkspaceStorageInfo` to be required. 
   - Changed `autoscale` field for `com.databricks.sdk.service.pipelines.PipelineCluster` to `com.databricks.sdk.service.pipelines.PipelineClusterAutoscale` class.
   - Changed `allowMissing`, `setting` fields for `com.databricks.sdk.service.settings.UpdatePersonalComputeSettingRequest` to be required.
 * Changed the following methods 
   - Changed `deletePersonalComputeSetting()`, `updatePersonalComputeSetting()` methods for `accountClient.settings()` service with new required argument order.

OpenAPI SHA: 6b897bc95b23abed8b9f5eff0e6b8ec034046180, Date: 2024-02-08

Dependency updates:

 * Bump org.apache.maven.plugins:maven-failsafe-plugin from 3.1.2 to 3.2.5 ([#206](https://github.com/databricks/databricks-sdk-java/pull/206)).

## Release v0.17.1 (2024-01-29)

Major changes:

* Allow customizing APIs in WorkspaceClient/AccountClient ([#213](https://github.com/databricks/databricks-sdk-java/pull/213)).

Bug fixes:

* Make modifications to make Azure connection work ([#202](https://github.com/databricks/databricks-sdk-java/pull/202)).
* Tolerate missing GCP dependencies ([#214](https://github.com/databricks/databricks-sdk-java/pull/214)).



## Release v0.17.0 (2024-01-23)

Bugfixes:

* Update SDK to OpenAPI spec with bug fix ([#207](https://github.com/databricks/databricks-sdk-java/pull/207)).
* Fix Azure Databricks OAuth M2M ([#209](https://github.com/databricks/databricks-sdk-java/pull/209)).

API Changes:

 * Added `exists()` method for `workspaceClient.tables()` service.
 * Added `workspaceClient.lakehouseMonitors()` service.
 * Removed `com.databricks.sdk.service.catalog.TableConstraintList` class.
 * Added `initScripts` field for `com.databricks.sdk.service.pipelines.PipelineCluster`.
 * Added the following dataclasses: 
  `databricks.sdk.service.catalog.CreateMonitor`, 
  `databricks.sdk.service.catalog.DeleteLakehouseMonitorRequest`, 
  `databricks.sdk.service.catalog.ExistsRequest`, 
  `databricks.sdk.service.catalog.GetLakehouseMonitorRequest`, 
  `databricks.sdk.service.catalog.MonitorCronSchedule`, 
  `databricks.sdk.service.catalog.MonitorCronSchedulePauseStatus`, 
  `databricks.sdk.service.catalog.MonitorCustomMetric`, 
  `databricks.sdk.service.catalog.MonitorCustomMetricType`, 
  `databricks.sdk.service.catalog.MonitorDataClassificationConfig`, 
  `databricks.sdk.service.catalog.MonitorDestinations`, 
  `databricks.sdk.service.catalog.MonitorInferenceLogProfileType`,   
  `databricks.sdk.service.catalog.MonitorInferenceLogProfileTypeProblemType`, 
  `databricks.sdk.service.catalog.MonitorInfo`, 
  `databricks.sdk.service.catalog.MonitorInfoStatus`, 
  `databricks.sdk.service.catalog.MonitorNotificationsConfig`, 
  `databricks.sdk.service.catalog.MonitorTimeSeriesProfileType`, 
  `databricks.sdk.service.catalog.TableExistsResponse` and
  `databricks.sdk.service.catalog.UpdateMonitor`. 
 * Added `validateOnly` field for `com.databricks.sdk.service.pipelines.StartUpdate`.
 * Added `validateOnly` field for `com.databricks.sdk.service.pipelines.UpdateInfo`.
 * Changed `createOboToken()` method for `workspaceClient.tokenManagement()` service with new required argument order.
 * Changed `get()` method for `workspaceClient.tokenManagement()` service to return `com.databricks.sdk.service.settings.GetTokenResponse` class.
 * Changed `lifetimeSeconds` field for `com.databricks.sdk.service.settings.CreateOboTokenRequest` to no longer be required.
 * Added `com.databricks.sdk.service.settings.GetTokenResponse` class.
 * Changed `create()` method for `workspaceClient.dashboards()` service . New request type is `com.databricks.sdk.service.sql.DashboardPostContent` class.
 * Added `update()` method for `workspaceClient.dashboards()` service.
 * Removed `com.databricks.sdk.service.sql.CreateDashboardRequest` class.
 * Added `httpHeaders` field for `com.databricks.sdk.service.sql.ExternalLink`.
 * Added `runAsRole` field for `com.databricks.sdk.service.sql.QueryEditContent`.
 * Added `com.databricks.sdk.service.sql.DashboardEditContent` class.
 * Added `com.databricks.sdk.service.sql.DashboardPostContent` class.

OpenAPI SHA: e05401ed5dd4974c5333d737ec308a7d451f749f, Date: 2024-01-23


## Release v0.16.0 (2024-01-10)

* Update to OpenAPI spec ([#204](https://github.com/databricks/databricks-sdk-java/pull/204)).

Note: This release contains breaking changes, please see below.

API Changes:

 * [Breaking] Changed `list()` method for `workspaceClient.externalLocations()` service to require request of `com.databricks.sdk.service.catalog.ListExternalLocationsRequest` class, `workspaceClient.storageCredentials()` service to require request of `com.databricks.sdk.service.catalog.ListStorageCredentialsRequest` class and `workspaceClient.tokens()` service to return `com.databricks.sdk.service.settings.ListPublicTokensResponse` class and `com.databricks.sdk.service.catalog.ListSchemasResponse`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.catalog.ListExternalLocationsResponse`, `com.databricks.sdk.service.catalog.ListFunctionsResponse`, `com.databricks.sdk.service.catalog.ListSchemasResponse` and `com.databricks.sdk.service.catalog.ListStorageCredentialsResponse`.
 * Added `maxResults` field for `com.databricks.sdk.service.catalog.ListFunctionsRequest` and `com.databricks.sdk.service.catalog.ListSchemasRequest`.
 * Added `pageToken` field for `com.databricks.sdk.service.catalog.ListFunctionsRequest` and `com.databricks.sdk.service.catalog.ListSchemasRequest`.
 * Added `omitColumns` and `omitProperties` field for `com.databricks.sdk.service.catalog.ListTablesRequest`.
 * Added class: `com.databricks.sdk.service.catalog.ListExternalLocationsRequest`, `com.databricks.sdk.service.catalog.ListStorageCredentialsRequest` and `com.databricks.sdk.service.settings.ListPublicTokensResponse` class.
 * Added package: `com.databricks.sdk.service.dashboards` and `com.databricks.sdk.service.vectorsearch`.

OpenAPI SHA: a7a9dc025bb80303e676bf3708942c6aa06689f1, Date: 2024-01-04


## Release v0.15.0 (2023-12-20)

* Better Java examples ([#200](https://github.com/databricks/databricks-sdk-java/pull/200)).

API Changes:

 * Added `azureWorkspaceInfo` field for `com.databricks.sdk.service.provisioning.Workspace`.
 * Added `com.databricks.sdk.service.provisioning.AzureWorkspaceInfo` class.
 * Changed `updateConfig()` method for `workspaceClient.servingEndpoints()` service with new required argument order.
 * Changed `servedEntities` field for `com.databricks.sdk.service.serving.EndpointCoreConfigInput` to no longer be required.
 * Changed `create()` method for `accountClient.ipAccessLists()` service with new required argument order.
 * Changed `replace()` method for `accountClient.ipAccessLists()` service with new required argument order.
 * Changed `update()` method for `accountClient.ipAccessLists()` service with new required argument order.
 * Changed `create()` method for `workspaceClient.ipAccessLists()` service with new required argument order.
 * Changed `replace()` method for `workspaceClient.ipAccessLists()` service with new required argument order.
 * Changed `update()` method for `workspaceClient.ipAccessLists()` service with new required argument order.
 * Changed `ipAddresses` field for `com.databricks.sdk.service.settings.CreateIpAccessList` to no longer be required.
 * Changed `ipAddresses` field for `com.databricks.sdk.service.settings.ReplaceIpAccessList` to no longer be required.
 * Removed `listId` field for `com.databricks.sdk.service.settings.ReplaceIpAccessList`.
 * Changed `enabled` field for `com.databricks.sdk.service.settings.UpdateIpAccessList` to no longer be required.
 * Changed `ipAddresses` field for `com.databricks.sdk.service.settings.UpdateIpAccessList` to no longer be required.
 * Changed `label` field for `com.databricks.sdk.service.settings.UpdateIpAccessList` to no longer be required.
 * Removed `listId` field for `com.databricks.sdk.service.settings.UpdateIpAccessList`.
 * Changed `listType` field for `com.databricks.sdk.service.settings.UpdateIpAccessList` to no longer be required.

OpenAPI SHA: d3853c8dee5806d04da2ae8910f273ffb35719a5, Date: 2023-12-14


## Release v0.14.0 (2023-12-12)

Other changes:

* Added support for GCP auth ([#196](https://github.com/databricks/databricks-sdk-java/pull/196)).

API Changes:

 * Changed `update()` method for `workspaceClient.connections()` service with new required argument order.
 * Added `cloudflareApiToken` field for `com.databricks.sdk.service.catalog.CreateStorageCredential`.
 * Added `cloudflareApiToken` field for `com.databricks.sdk.service.catalog.StorageCredentialInfo`.
 * Changed `name` field for `com.databricks.sdk.service.catalog.UpdateCatalog` to be required.
 * Added `newName` field for `com.databricks.sdk.service.catalog.UpdateCatalog`.
 * Changed `name` field for `com.databricks.sdk.service.catalog.UpdateConnection` to no longer be required.
 * Added `newName` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
 * Changed `name` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation` to be required.
 * Added `newName` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.
 * Added `newName` field for `com.databricks.sdk.service.catalog.UpdateMetastore`.
 * Added `newName` field for `com.databricks.sdk.service.catalog.UpdateRegisteredModelRequest`.
 * Added `newName` field for `com.databricks.sdk.service.catalog.UpdateSchema`.
 * Changed `name` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential` to be required.
 * Added `cloudflareApiToken` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential`.
 * Added `newName` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential`.
 * Added `newName` field for `com.databricks.sdk.service.catalog.UpdateVolumeRequestContent`.
 * Added `cloudflareApiToken` field for `com.databricks.sdk.service.catalog.ValidateStorageCredential`.
 * Added `com.databricks.sdk.service.catalog.CloudflareApiToken` class.
 * Removed `continuous` field for `com.databricks.sdk.service.jobs.BaseRun`.
 * Removed `continuous` field for `com.databricks.sdk.service.jobs.Run`.
 * Changed `jobParameters` field for `com.databricks.sdk.service.jobs.RunJobTask` to `com.databricks.sdk.service.jobs.ParamPairs` class.
 * Added `runIf` field for `com.databricks.sdk.service.jobs.SubmitTask`.
 * Added `runJobTask` field for `com.databricks.sdk.service.jobs.SubmitTask`.
 * Changed `updateConfig()` method for `workspaceClient.servingEndpoints()` service with new required argument order.
 * Added `put()` method for `workspaceClient.servingEndpoints()` service.
 * Added `rateLimits` field for `com.databricks.sdk.service.serving.CreateServingEndpoint`.
 * Changed `servedModels` field for `com.databricks.sdk.service.serving.EndpointCoreConfigInput` to no longer be required.
 * Added `autoCaptureConfig` field for `com.databricks.sdk.service.serving.EndpointCoreConfigInput`.
 * Added `servedEntities` field for `com.databricks.sdk.service.serving.EndpointCoreConfigInput`.
 * Added `autoCaptureConfig` field for `com.databricks.sdk.service.serving.EndpointCoreConfigOutput`.
 * Added `servedEntities` field for `com.databricks.sdk.service.serving.EndpointCoreConfigOutput`.
 * Added `servedEntities` field for `com.databricks.sdk.service.serving.EndpointCoreConfigSummary`.
 * Added `servedEntities` field for `com.databricks.sdk.service.serving.EndpointPendingConfig`.
 * Added `extraParams` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Added `input` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Added `maxTokens` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Added `messages` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Added `n` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Added `prompt` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Added `stop` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Added `stream` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Added `temperature` field for `com.databricks.sdk.service.serving.QueryEndpointInput`.
 * Changed `predictions` field for `com.databricks.sdk.service.serving.QueryEndpointResponse` to no longer be required.
 * Added `choices` field for `com.databricks.sdk.service.serving.QueryEndpointResponse`.
 * Added `created` field for `com.databricks.sdk.service.serving.QueryEndpointResponse`.
 * Added `data` field for `com.databricks.sdk.service.serving.QueryEndpointResponse`.
 * Added `id` field for `com.databricks.sdk.service.serving.QueryEndpointResponse`.
 * Added `model` field for `com.databricks.sdk.service.serving.QueryEndpointResponse`.
 * Added `object` field for `com.databricks.sdk.service.serving.QueryEndpointResponse`.
 * Added `usage` field for `com.databricks.sdk.service.serving.QueryEndpointResponse`.
 * Changed `workloadSize` field for `com.databricks.sdk.service.serving.ServedModelInput` to `com.databricks.sdk.service.serving.ServedModelInputWorkloadSize` class.
 * Changed `workloadType` field for `com.databricks.sdk.service.serving.ServedModelInput` to `com.databricks.sdk.service.serving.ServedModelInputWorkloadType` class.
 * Added `task` field for `com.databricks.sdk.service.serving.ServingEndpoint`.
 * Added `task` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
 * Added `com.databricks.sdk.service.serving.Ai21LabsConfig` class.
 * Added `com.databricks.sdk.service.serving.AnthropicConfig` class.
 * Added `com.databricks.sdk.service.serving.AutoCaptureConfigInput` class.
 * Added `com.databricks.sdk.service.serving.AutoCaptureConfigOutput` class.
 * Added `com.databricks.sdk.service.serving.AutoCaptureState` class.
 * Added `com.databricks.sdk.service.serving.AwsBedrockConfig` class.
 * Added `com.databricks.sdk.service.serving.AwsBedrockConfigBedrockProvider` class.
 * Added `com.databricks.sdk.service.serving.ChatMessage` class.
 * Added `com.databricks.sdk.service.serving.ChatMessageRole` class.
 * Added `com.databricks.sdk.service.serving.CohereConfig` class.
 * Added `com.databricks.sdk.service.serving.DatabricksModelServingConfig` class.
 * Added `com.databricks.sdk.service.serving.EmbeddingsV1ResponseEmbeddingElement` class.
 * Added `com.databricks.sdk.service.serving.EmbeddingsV1ResponseEmbeddingElementObject` class.
 * Added `com.databricks.sdk.service.serving.ExternalModel` class.
 * Added `com.databricks.sdk.service.serving.ExternalModelConfig` class.
 * Added `com.databricks.sdk.service.serving.ExternalModelProvider` class.
 * Added `com.databricks.sdk.service.serving.ExternalModelUsageElement` class.
 * Added `com.databricks.sdk.service.serving.FoundationModel` class.
 * Added `com.databricks.sdk.service.serving.OpenAiConfig` class.
 * Added `com.databricks.sdk.service.serving.PaLmConfig` class.
 * Added `com.databricks.sdk.service.serving.PayloadTable` class.
 * Added `com.databricks.sdk.service.serving.PutRequest` class.
 * Added `com.databricks.sdk.service.serving.PutResponse` class.
 * Added `com.databricks.sdk.service.serving.QueryEndpointResponseObject` class.
 * Added `com.databricks.sdk.service.serving.RateLimit` class.
 * Added `com.databricks.sdk.service.serving.RateLimitKey` class.
 * Added `com.databricks.sdk.service.serving.RateLimitRenewalPeriod` class.
 * Added `com.databricks.sdk.service.serving.ServedEntityInput` class.
 * Added `com.databricks.sdk.service.serving.ServedEntityOutput` class.
 * Added `com.databricks.sdk.service.serving.ServedEntitySpec` class.
 * Added `com.databricks.sdk.service.serving.ServedModelInputWorkloadSize` class.
 * Added `com.databricks.sdk.service.serving.ServedModelInputWorkloadType` class.
 * Added `com.databricks.sdk.service.serving.V1ResponseChoiceElement` class.
 * Removed `accountClient.networkPolicy()` service.
 * Removed `com.databricks.sdk.service.settings.AccountNetworkPolicyMessage` class.
 * Removed `com.databricks.sdk.service.settings.DeleteAccountNetworkPolicyRequest` class.
 * Removed `com.databricks.sdk.service.settings.DeleteAccountNetworkPolicyResponse` class.
 * Removed `com.databricks.sdk.service.settings.ReadAccountNetworkPolicyRequest` class.
 * Removed `com.databricks.sdk.service.settings.UpdateAccountNetworkPolicyRequest` class.
 * Removed `name` field for `com.databricks.sdk.service.sharing.UpdateCleanRoom`.
 * Changed `name` field for `com.databricks.sdk.service.sharing.UpdateProvider` to be required.
 * Added `newName` field for `com.databricks.sdk.service.sharing.UpdateProvider`.
 * Changed `name` field for `com.databricks.sdk.service.sharing.UpdateRecipient` to be required.
 * Added `newName` field for `com.databricks.sdk.service.sharing.UpdateRecipient`.
 * Changed `name` field for `com.databricks.sdk.service.sharing.UpdateShare` to be required.
 * Added `newName` field for `com.databricks.sdk.service.sharing.UpdateShare`.
 * Added `statementIds` field for `com.databricks.sdk.service.sql.QueryFilter`.
 * Added `com.databricks.sdk.service.sql.StatementId` class.

OpenAPI SHA: 63caa3cb0c05045e81d3dcf2451fa990d8670f36, Date: 2023-12-12


## Release v0.13.0 (2023-11-29)

Bug fixes:

* Fix databricks CLI authentication on Windows ([#192](https://github.com/databricks/databricks-sdk-java/pull/192)).
* Fix SCIM pagination ([#193](https://github.com/databricks/databricks-sdk-java/pull/193)).

Other changes:

* Add more detailed error message on default credentials not found error ([#180](https://github.com/databricks/databricks-sdk-java/pull/180)).
* Support custom scopes and redirectUrl for U2M OAuth flow ([#190](https://github.com/databricks/databricks-sdk-java/pull/190)).

API Changes:

 * Removed `enableOptimization()` method for `workspaceClient.metastores()` service.
 * Added `pipelineId` field for `com.databricks.sdk.service.catalog.TableInfo`.
 * Added `enablePredictiveOptimization` field for `com.databricks.sdk.service.catalog.UpdateCatalog` and `com.databricks.sdk.service.catalog.UpdateSchema`.
 * Removed `com.databricks.sdk.service.catalog.UpdatePredictiveOptimization` and `com.databricks.sdk.service.catalog.UpdatePredictiveOptimizationResponse` class.
 * Added `description` field for `com.databricks.sdk.service.jobs.CreateJob` and `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `listNetworkConnectivityConfigurations()` and `listPrivateEndpointRules()` methods for `accountClient.networkConnectivity()` service.
 * Added `com.databricks.sdk.service.settings.ListNccAzurePrivateEndpointRulesResponse`, `com.databricks.sdk.service.settings.ListNetworkConnectivityConfigurationsRequest`, `com.databricks.sdk.service.settings.ListNetworkConnectivityConfigurationsResponse`, and `com.databricks.sdk.service.settings.ListPrivateEndpointRulesRequest` classes.
 * Added `stringSharedAs` field for `com.databricks.sdk.service.sharing.SharedDataObject`.

OpenAPI SHA: 22f09783eb8a84d52026f856be3b2068f9498db3, Date: 2023-11-23

## Release v0.12.0 (2023-11-10)

* Implemented notebook-native auth for the Java SDK ([#171](https://github.com/databricks/databricks-sdk-java/pull/171)).
* Addeded regression question to github issue template ([#176](https://github.com/databricks/databricks-sdk-java/pull/176)).
* Marked Java SDK as Beta ([#177](https://github.com/databricks/databricks-sdk-java/pull/177)).
* Updated SDK to latest OpenAPI Spec ([#181](https://github.com/databricks/databricks-sdk-java/pull/181)).

API Changes:

 * Changed `create()` method for `workspaceClient.functions()` and `workspaceClient.metastores()` service. 
 * Changed the following fields:
   * `inputParams` field for `com.databricks.sdk.service.catalog.CreateFunction` to `com.databricks.sdk.service.catalog.FunctionParameterInfos` class.
   * `properties` field for `com.databricks.sdk.service.catalog.CreateFunction` to `String` class.
   * `returnParams` field for `com.databricks.sdk.service.catalog.CreateFunction` to `com.databricks.sdk.service.catalog.FunctionParameterInfos` class.
   * `storageRoot` field for `com.databricks.sdk.service.catalog.CreateMetastore` to no longer be required.
   * `inputParams` field for `com.databricks.sdk.service.catalog.FunctionInfo` to `com.databricks.sdk.service.catalog.FunctionParameterInfos` class.
   * `properties` field for `com.databricks.sdk.service.catalog.FunctionInfo` to `String` class.
   * `returnParams` field for `com.databricks.sdk.service.catalog.FunctionInfo` to `com.databricks.sdk.service.catalog.FunctionParameterInfos` class.
 * Added the following fields:
   * `skipValidation` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.
   * `libraries` field for `com.databricks.sdk.service.compute.CreatePolicy`, `com.databricks.sdk.service.compute.EditPolicy` and `com.databricks.sdk.service.compute.Policy`.
   * `initScripts` field for `com.databricks.sdk.service.compute.EventDetails`.
   * `file` field for `com.databricks.sdk.service.compute.InitScriptInfo`.
   * `zoneId` field for `com.databricks.sdk.service.compute.InstancePoolGcpAttributes`.
   * `editMode` field for `com.databricks.sdk.service.jobs.CreateJob` and `com.databricks.sdk.service.jobs.JobSettings`.
   * `includeResolvedValues` field for `com.databricks.sdk.service.jobs.GetRunRequest`.
   * `networkConnectivityConfigId` field for `com.databricks.sdk.service.provisioning.UpdateWorkspaceRequest`.
   * `containerLogs` and `extraInfo` field for `com.databricks.sdk.service.serving.DeploymentStatus`.
* Added `deleteApp()`, `getApp()`, `getAppDeploymentStatus()`, `getApps()` and `getEvents()` method for `workspaceClient.apps()` service.
 * Added `accountClient.networkConnectivity()` service. 
 * Added the following classses: 
   * `com.databricks.sdk.service.compute`: `LocalFileInfo`, `InitScriptInfoAndExecutionDetails`, `InitScriptEventDetails`, `InitScriptExecutionDetails` and `InitScriptExecutionDetailsStatus`.
   * `com.databricks.sdk.service.jobs`: `JobSettingsEditMode` and `CreateJobEditMode`.
   * `com.databricks.sdk.service.catalog`: `CreateFunctionRequest`, `DependencyList` and `FunctionParameterInfos`.
   * `com.databricks.sdk.service.serving`: `AppEvents`, `AppServiceStatus`, `DeleteAppResponse`, `GetAppDeploymentStatusRequest`, `GetAppResponse`, `GetEventsRequest`, `ListAppEventsResponse` and `ListAppsResponse`.
   * `com.databricks.sdk.service.settings`: `CreateNetworkConnectivityConfigRequest`, `CreatePrivateEndpointRuleRequest`, `CreatePrivateEndpointRuleRequestGroupId`, `DeleteNetworkConnectivityConfigurationRequest`, `DeletePrivateEndpointRuleRequest`, `GetNetworkConnectivityConfigurationRequest`, `GetPrivateEndpointRuleRequest`, `NccAzurePrivateEndpointRule`, `NccAzurePrivateEndpointRuleConnectionState`, `NccAzurePrivateEndpointRuleGroupId`, `NccAzureServiceEndpointRule`, `NccEgressConfig`, `NccEgressDefaultRules`, `NccEgressTargetRules` and `NetworkConnectivityConfiguration`.
 * Removed the following fields:
   * `uiState` field for `com.databricks.sdk.service.jobs.CreateJob`.
   * `uiState` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Removed `delete()` and `get()` method for `workspaceClient.apps()` service.
 * Removed `accountClient.oAuthEnrollment()` service.
 * Removed the following classes: `com.databricks.sdk.service.jobs.CreateJobUiState`, `com.databricks.sdk.service.jobs.JobSettingsUiState`, `com.databricks.sdk.service.oauth2.CreateOAuthEnrollment` and `com.databricks.sdk.service.oauth2.OAuthEnrollmentStatus`.

OpenAPI SHA: e7b127cb07af8dd4d8c61c7cc045c8910cdbb02a, Date: 2023-11-08


## Release v0.11.0 (2023-10-25)

* Adjust token expiry window to 40 seconds because of Azure ([#170](https://github.com/databricks/databricks-sdk-java/pull/170)).
* Use same logic as Go SDK for DatabricksConfig.isAzure() ([#174](https://github.com/databricks/databricks-sdk-java/pull/174)).

API Changes:

 * Added `attributes`, `count`, `excludedAttributes`, `filter`, `sortBy`, `sortOrder`, and `startIndex` fields for `com.databricks.sdk.service.iam.GetAccountUserRequest` and `com.databricks.sdk.service.iam.GetUserRequest`.
 * Added `schemas` field for `com.databricks.sdk.service.iam.Group`, `com.databricks.sdk.service.iam.ListGroupsResponse`, `com.databricks.sdk.service.iam.ListServicePrincipalResponse`, `com.databricks.sdk.service.iam.ListUsersResponse`, `com.databricks.sdk.service.iam.ServicePrincipal`, and `com.databricks.sdk.service.iam.User`.
 * Added `com.databricks.sdk.service.iam.GetSortOrder`, `com.databricks.sdk.service.iam.GroupSchema`, `com.databricks.sdk.service.iam.ListResponseSchema`, `com.databricks.sdk.service.iam.ServicePrincipalSchema`, and `com.databricks.sdk.service.iam.UserSchema` class.
 * Added `webhookNotifications` field for `com.databricks.sdk.service.jobs.SubmitTask`.
 * Added `workspaceClient.apps()` service and related classes.
 * Added `accountClient.networkPolicy()` service and related classes.

OpenAPI SHA: 5903bb39137fd76ac384b2044e425f9c56840e00, Date: 2023-10-23

Dependency updates:

 * Bump org.junit:junit-bom from 5.9.3 to 5.10.0 ([#124](https://github.com/databricks/databricks-sdk-java/pull/124)).
 * Bump org.slf4j:slf4j-api from 2.0.7 to 2.0.9 ([#146](https://github.com/databricks/databricks-sdk-java/pull/146)).
 * Bump org.slf4j:slf4j-reload4j from 2.0.7 to 2.0.9 ([#147](https://github.com/databricks/databricks-sdk-java/pull/147)).
 * Bump org.apache.maven.plugins:maven-javadoc-plugin from 3.5.0 to 3.6.0 ([#156](https://github.com/databricks/databricks-sdk-java/pull/156)).

## Release v0.10.0 (2023-10-12)

* Don't fail codegen if the tree was already removed ([#164](https://github.com/databricks/databricks-sdk-java/pull/164)).
* Update OpenAPI spec to 12 Oct 2023 ([#165](https://github.com/databricks/databricks-sdk-java/pull/165)).

API Changes:

 * Changed `download()` method for `accountClient.billableUsage()` service to start returning `com.databricks.sdk.service.billing.DownloadResponse` class.
 * Added `com.databricks.sdk.service.billing.DownloadResponse` class.
 * Changed `delete()` method for `accountClient.storageCredentials()` service with new required argument order.
 * Changed `get()` method for `accountClient.storageCredentials()` service with new required argument order.
 * Changed `update()` method for `accountClient.storageCredentials()` service with new required argument order.
 * Added `getBindings()` method for `workspaceClient.workspaceBindings()` service.
 * Added `updateBindings()` method for `workspaceClient.workspaceBindings()` service.
 * Removed `name` field for `com.databricks.sdk.service.catalog.AccountsUpdateStorageCredential`.
 * Added `storageCredentialName` field for `com.databricks.sdk.service.catalog.AccountsUpdateStorageCredential`.
 * Removed `name` field for `com.databricks.sdk.service.catalog.DeleteAccountStorageCredentialRequest`.
 * Added `storageCredentialName` field for `com.databricks.sdk.service.catalog.DeleteAccountStorageCredentialRequest`.
 * Removed `name` field for `com.databricks.sdk.service.catalog.GetAccountStorageCredentialRequest`.
 * Added `storageCredentialName` field for `com.databricks.sdk.service.catalog.GetAccountStorageCredentialRequest`.
 * Added `owner` field for `com.databricks.sdk.service.catalog.UpdateConnection`.
 * Added `com.databricks.sdk.service.catalog.GetBindingsRequest` class.
 * Added `com.databricks.sdk.service.catalog.UpdateWorkspaceBindingsParameters` class.
 * Added `com.databricks.sdk.service.catalog.WorkspaceBinding` class.
 * Added `com.databricks.sdk.service.catalog.WorkspaceBindingBindingType` class.
 * Added `com.databricks.sdk.service.catalog.WorkspaceBindingsResponse` class.
 * Added `spec` field for `com.databricks.sdk.service.compute.ClusterDetails`.
 * Added `applyPolicyDefaultValues` field for `com.databricks.sdk.service.compute.ClusterSpec`.
 * Removed `awsAttributes` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Removed `azureAttributes` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Removed `diskSpec` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Removed `enableElasticDisk` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Removed `gcpAttributes` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Removed `preloadedDockerImages` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Removed `preloadedSparkVersions` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Added `deployment` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `uiState` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `deployment` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `uiState` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Removed `conditionTask` field for `com.databricks.sdk.service.jobs.RunOutput`.
 * Added `webhookNotifications` field for `com.databricks.sdk.service.jobs.Task`.
 * Added `com.databricks.sdk.service.jobs.CreateJobUiState` class.
 * Added `com.databricks.sdk.service.jobs.JobDeployment` class.
 * Added `com.databricks.sdk.service.jobs.JobDeploymentKind` class.
 * Added `com.databricks.sdk.service.jobs.JobSettingsUiState` class.
 * Added `workloadType` field for `com.databricks.sdk.service.serving.ServedModelInput`.
 * Added `workloadType` field for `com.databricks.sdk.service.serving.ServedModelOutput`.
 * Removed `accountClient.networkPolicy()` service.
 * Changed `list()` method for `workspaceClient.ipAccessLists()` service to return `com.databricks.sdk.service.settings.ListIpAccessListResponse` class.
 * Removed `com.databricks.sdk.service.settings.AccountNetworkPolicyMessage` class.
 * Removed `com.databricks.sdk.service.settings.DeleteAccountNetworkPolicyRequest` class.
 * Removed `com.databricks.sdk.service.settings.DeleteAccountNetworkPolicyResponse` class.
 * Removed `ipAccessLists` field for `com.databricks.sdk.service.settings.GetIpAccessListResponse`.
 * Added `ipAccessList` field for `com.databricks.sdk.service.settings.GetIpAccessListResponse`.
 * Removed `com.databricks.sdk.service.settings.ReadAccountNetworkPolicyRequest` class.
 * Removed `com.databricks.sdk.service.settings.UpdateAccountNetworkPolicyRequest` class.
 * Added `com.databricks.sdk.service.settings.ListIpAccessListResponse` class.

OpenAPI SHA: 493a76554afd3afdd15dc858773d01643f80352a, Date: 2023-10-12


## Release v0.9.0 (2023-10-03)

* Add additional error metadata to API errors ([#153](https://github.com/databricks/databricks-sdk-java/pull/153)).
* Bugfix: Chunk streaming request bodies only ([#157](https://github.com/databricks/databricks-sdk-java/pull/157)).
* Relicense the Java SDK using the Apache 2.0 license ([#158](https://github.com/databricks/databricks-sdk-java/pull/158)).

Breaking API Changes:

 * Changed `list()` method for `accountClient.metastoreAssignments()` service to return `com.databricks.sdk.service.catalog.ListAccountMetastoreAssignmentsResponse` class.
 * Changed `artifactMatchers` field for `com.databricks.sdk.service.catalog.ArtifactAllowlistInfo` to `com.databricks.sdk.service.catalog.ArtifactMatcherList` class.
 * Removed `owner` field for `com.databricks.sdk.service.catalog.CreateConnection`. Use instead the `owner` field of `UpdateConnection`.
 * Changed `artifactMatchers` field for `com.databricks.sdk.service.catalog.SetArtifactAllowlist` to `com.databricks.sdk.service.catalog.ArtifactMatcherList` class.
 * Removed `options` field for `com.databricks.sdk.service.catalog.UpdateCatalog`.
 * Changed `cancelAllRuns()` method for `workspaceClient.jobs()` service with new required argument order.
 * Changed `jobId` field for `com.databricks.sdk.service.jobs.CancelAllRuns` to no longer be required.
 * Changed `jobParameters` field for `com.databricks.sdk.service.jobs.RunNow` to `com.databricks.sdk.service.jobs.ParamPairs` class.
 * Changed `query()` method for `workspaceClient.servingEndpoints()` service. New request type is `com.databricks.sdk.service.serving.QueryEndpointInput` class.
 * Removed `com.databricks.sdk.service.serving.QueryRequest` class.
 * Changed `list()` method for `workspaceClient.cleanRooms()` service to require request of `com.databricks.sdk.service.sharing.ListCleanRoomsRequest` class.
 * Changed `executeStatement()` method for `workspaceClient.statementExecution()` service with new required argument order.
 * Renamed `com.databricks.sdk.service.sql.ChunkInfo` class to `BaseChunkInfo`.
 * Changed `onWaitTimeout` field for `com.databricks.sdk.service.sql.ExecuteStatementRequest` to `com.databricks.sdk.service.sql.ExecuteStatementRequestOnWaitTimeout` class.
 * Changed `statement` field for `com.databricks.sdk.service.sql.ExecuteStatementRequest` to be required.
 * Changed `warehouseId` field for `com.databricks.sdk.service.sql.ExecuteStatementRequest` to be required.
 * Changed `chunks` field for `com.databricks.sdk.service.sql.ResultManifest` to `com.databricks.sdk.service.sql.BaseChunkInfoList` class.
 * Renamed `com.databricks.sdk.service.sql.TimeoutAction` class to `ExecuteStatementRequestOnWaitTimeout`.

API Changes:

 * Added `com.databricks.sdk.service.catalog.ListAccountMetastoreAssignmentsResponse` class.
 * Added `com.databricks.sdk.service.catalog.WorkspaceId` class.
 * Added `allQueuedRuns` field for `com.databricks.sdk.service.jobs.CancelAllRuns`.
 * Added `queue` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `queue` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `jobParameters` field for `com.databricks.sdk.service.jobs.RepairRun`.
 * Added `queue` field for `com.databricks.sdk.service.jobs.RunNow`.
 * Added `jobParameters` field for `com.databricks.sdk.service.jobs.RunParameters`.
 * Added `queueReason` field for `com.databricks.sdk.service.jobs.RunState`.
 * Added `queueDuration` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Added `queue` field for `com.databricks.sdk.service.jobs.SubmitRun`.
 * Added `com.databricks.sdk.service.jobs.QueueSettings` class.
 * Added `accountClient.oAuthPublishedApps()` service.
 * Added `com.databricks.sdk.service.oauth2.GetPublishedAppsOutput` class.
 * Added `com.databricks.sdk.service.oauth2.ListOAuthPublishedAppsRequest` class.
 * Added `com.databricks.sdk.service.oauth2.PublishedAppOutput` class.
 * Added `notifications` field for `com.databricks.sdk.service.pipelines.CreatePipeline`.
 * Added `notifications` field for `com.databricks.sdk.service.pipelines.EditPipeline`.
 * Added `notifications` field for `com.databricks.sdk.service.pipelines.PipelineSpec`.
 * Added `com.databricks.sdk.service.pipelines.Notifications` class.
 * Added `patch()` method for `workspaceClient.servingEndpoints()` service.
 * Added `tags` field for `com.databricks.sdk.service.serving.CreateServingEndpoint`.
 * Added `tags` field for `com.databricks.sdk.service.serving.ServingEndpoint`.
 * Added `tags` field for `com.databricks.sdk.service.serving.ServingEndpointDetailed`.
 * Added `com.databricks.sdk.service.serving.DataframeSplitInput` class.
 * Added `com.databricks.sdk.service.serving.EndpointTag` class.
 * Added `com.databricks.sdk.service.serving.PatchServingEndpointTags` class.
 * Added `com.databricks.sdk.service.serving.QueryEndpointInput` class.
 * Added `workspaceClient.credentialsManager()` service.
 * Added `workspaceClient.settings()` service.
 * Added `com.databricks.sdk.service.settings.DefaultNamespaceSetting` class.
 * Added `com.databricks.sdk.service.settings.DeleteDefaultWorkspaceNamespaceRequest` class.
 * Added `com.databricks.sdk.service.settings.DeleteDefaultWorkspaceNamespaceResponse` class.
 * Added `com.databricks.sdk.service.settings.ExchangeToken` class.
 * Added `com.databricks.sdk.service.settings.ExchangeTokenRequest` class.
 * Added `com.databricks.sdk.service.settings.ExchangeTokenResponse` class.
 * Added `com.databricks.sdk.service.settings.PartitionId` class.
 * Added `com.databricks.sdk.service.settings.ReadDefaultWorkspaceNamespaceRequest` class.
 * Added `com.databricks.sdk.service.settings.StringMessage` class.
 * Added `com.databricks.sdk.service.settings.TokenType` class.
 * Added `com.databricks.sdk.service.settings.UpdateDefaultWorkspaceNamespaceRequest` class.
 * Added `nextPageToken` field for `com.databricks.sdk.service.sharing.ListCleanRoomsResponse`.
 * Added `com.databricks.sdk.service.sharing.ListCleanRoomsRequest` class.
 * Added `emptyResultState` field for `com.databricks.sdk.service.sql.AlertOptions`.
 * Added `truncated` field for `com.databricks.sdk.service.sql.ResultManifest`.
 * Added `com.databricks.sdk.service.sql.AlertOptionsEmptyResultState` class.

OpenAPI SHA: bcbf6e851e3d82fd910940910dd31c10c059746c, Date: 2023-10-02


## Release v0.8.1 (2023-09-11)

* Added support for Azure authentication when WorkspaceResourceID is provided ([#145](https://github.com/databricks/databricks-sdk-java/pull/145)).
* Fixed Files API integration test ([#150](https://github.com/databricks/databricks-sdk-java/pull/150)).


## Release v0.8.0 (2023-09-05)

* Adding mock constructor method for WorkspaceClient to support mocked ApiClient ([#144](https://github.com/databricks/databricks-sdk-java/pull/144)).

API Changes:

* Renamed permissions APIs to no longer include the service name, for example:
  * `getJobPermissionLevels` -> `getPermissionLevels`
  * `getJobPermissions` -> `getPermissions`
  * `setJobPermissions` -> `setPermissions`
  * `updateJobPermissions` -> `updatePermissions`
* Changed `create()` method for `workspaceClient.volumes()` service with new required argument order.
* Added `supportsElasticDisk` field for `com.databricks.sdk.service.compute.NodeType`.
* Changed `create()` method for `workspaceClient.dashboards()` service with new required argument order.
* Added `workspaceClient.dashboardWidgets()` service.
* Added `workspaceClient.queryVisualizations()` service.
* Changed `name` field for `com.databricks.sdk.service.sql.CreateDashboardRequest` to be required.
* Added `dashboardFiltersEnabled` field for `com.databricks.sdk.service.sql.CreateDashboardRequest`.
* Added `runAsRole` field for `com.databricks.sdk.service.sql.CreateDashboardRequest`.
* Added `runAsRole` field for `com.databricks.sdk.service.sql.Query`.
* Added `runAsRole` field for `com.databricks.sdk.service.sql.QueryPostContent`.
* Removed `dashboardId` field for `com.databricks.sdk.service.sql.WidgetOptions`.
* Changed `position` field for `com.databricks.sdk.service.sql.WidgetOptions` to `com.databricks.sdk.service.sql.WidgetPosition` class.
* Removed `text` field for `com.databricks.sdk.service.sql.WidgetOptions`.
* Added `description` field for `com.databricks.sdk.service.sql.WidgetOptions`.
* Added `title` field for `com.databricks.sdk.service.sql.WidgetOptions`.
* Added `com.databricks.sdk.service.sql.CreateQueryVisualizationRequest` class.
* Added `com.databricks.sdk.service.sql.CreateWidget` class.
* Added `com.databricks.sdk.service.sql.DeleteDashboardWidgetRequest` class.
* Added `com.databricks.sdk.service.sql.DeleteQueryVisualizationRequest` class.
* Added `com.databricks.sdk.service.sql.RunAsRole` class.
* Added `com.databricks.sdk.service.sql.WidgetPosition` class.

OpenAPI SHA: 09a7fa63d9ae243e5407941f200960ca14d48b07, Date: 2023-09-04
## Release v0.7.0 (2023-08-29)

* Added support for propagating Request Headers through API Client ([#135](https://github.com/databricks/databricks-sdk-java/pull/135)).
* Added support for InputStream for streaming request and response bodies ([#138](https://github.com/databricks/databricks-sdk-java/pull/138)).
* Fixed query param serialization for requests with enums ([#140](https://github.com/databricks/databricks-sdk-java/pull/140)).

Breaking API Changes:
 * Changed `list()` method for `accountClient.storageCredentials()` service to return `com.databricks.sdk.service.catalog.StorageCredentialInfoList` class.
 * Removed `workspaceClient.securableTags()` service and all related classes.
 * Removed `workspaceClient.subentityTags()` service and all related classes.
 * Renamed `provisioningState` field for `com.databricks.sdk.service.catalog.ConnectionInfo` to `provisioningInfo`.
 * Removed `instancePoolFleetAttributes` field for `com.databricks.sdk.service.compute.CreateInstancePool`.
 * Removed `instancePoolFleetAttributes` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Removed `com.databricks.sdk.service.compute.FleetLaunchTemplateOverride` class.
 * Removed `com.databricks.sdk.service.compute.FleetOnDemandOption` class.
 * Removed `com.databricks.sdk.service.compute.FleetOnDemandOptionAllocationStrategy` class.
 * Removed `com.databricks.sdk.service.compute.FleetSpotOption` class.
 * Removed `com.databricks.sdk.service.compute.FleetSpotOptionAllocationStrategy` class.
 * Removed `instancePoolFleetAttributes` field for `com.databricks.sdk.service.compute.GetInstancePool`.
 * Removed `instancePoolFleetAttributes` field for `com.databricks.sdk.service.compute.InstancePoolAndStats`.
 * Removed `com.databricks.sdk.service.compute.InstancePoolFleetAttributes` class.
 * Changed `getByName()` method for `workspaceClient.experiments()` service to return `com.databricks.sdk.service.ml.GetExperimentResponse` class.
 * Changed `getExperiment()` method for `workspaceClient.experiments()` service to return `com.databricks.sdk.service.ml.GetExperimentResponse` class.
 * Renamed `com.databricks.sdk.service.ml.GetExperimentByNameResponse` class to `com.databricks.sdk.service.ml.GetExperimentResponse`.

API Changes:

 * Added `workspaceClient.modelVersions()` service.
 * Added `workspaceClient.registeredModels()` service.
 * Added `browseOnly` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Added `fullName` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Added `provisioningInfo` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Added `securableKind` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Added `securableType` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Added `options` field for `com.databricks.sdk.service.catalog.CreateCatalog`.
 * Added `options` field for `com.databricks.sdk.service.catalog.UpdateCatalog`.
 * Added `com.databricks.sdk.service.catalog.CatalogInfoSecurableKind` class.
 * Added `com.databricks.sdk.service.catalog.CreateRegisteredModelRequest` class.
 * Added `com.databricks.sdk.service.catalog.DeleteAliasRequest` class.
 * Added `com.databricks.sdk.service.catalog.DeleteModelVersionRequest` class.
 * Added `com.databricks.sdk.service.catalog.DeleteRegisteredModelRequest` class.
 * Added `com.databricks.sdk.service.catalog.GetByAliasRequest` class.
 * Added `com.databricks.sdk.service.catalog.GetModelVersionRequest` class.
 * Added `com.databricks.sdk.service.catalog.GetRegisteredModelRequest` class.
 * Added `com.databricks.sdk.service.catalog.ListModelVersionsRequest` class.
 * Added `com.databricks.sdk.service.catalog.ListModelVersionsResponse` class.
 * Added `com.databricks.sdk.service.catalog.ListRegisteredModelsRequest` class.
 * Added `com.databricks.sdk.service.catalog.ListRegisteredModelsResponse` class.
 * Added `com.databricks.sdk.service.catalog.ModelVersionInfo` class.
 * Added `com.databricks.sdk.service.catalog.ModelVersionInfoStatus` class.
 * Added `com.databricks.sdk.service.catalog.ProvisioningInfo` class.
 * Added `com.databricks.sdk.service.catalog.ProvisioningInfoState` class.
 * Added `com.databricks.sdk.service.catalog.RegisteredModelAlias` class.
 * Added `com.databricks.sdk.service.catalog.RegisteredModelInfo` class.
 * Added `com.databricks.sdk.service.catalog.SetRegisteredModelAliasRequest` class.
 * Added `com.databricks.sdk.service.catalog.UpdateModelVersionRequest` class.
 * Added `com.databricks.sdk.service.catalog.UpdateRegisteredModelRequest` class.
 * Added `volumes` field for `com.databricks.sdk.service.compute.InitScriptInfo`.
 * Added `com.databricks.sdk.service.compute.VolumesStorageInfo` class.
 * Added `workspaceClient.files()` service.
 * Added `com.databricks.sdk.service.files.DeleteFileRequest` class.
 * Added `com.databricks.sdk.service.files.DownloadRequest` class.
 * Added `com.databricks.sdk.service.files.DownloadResponse` class.
 * Added `com.databricks.sdk.service.files.UploadRequest` class.
 * Added `customTags` field for `com.databricks.sdk.service.provisioning.CreateWorkspaceRequest`.
 * Added `customTags` field for `com.databricks.sdk.service.provisioning.UpdateWorkspaceRequest`.
 * Added `customTags` field for `com.databricks.sdk.service.provisioning.Workspace`.
 * Added `com.databricks.sdk.service.provisioning.CustomTags` class.
 * Added `parameters` field for `com.databricks.sdk.service.sql.ExecuteStatementRequest`.
 * Added `rowLimit` field for `com.databricks.sdk.service.sql.ExecuteStatementRequest`.
 * Added `com.databricks.sdk.service.sql.StatementParameterListItem` class.

OpenAPI SHA: 5d0ccbb790d341eae8e85321a685a9e9e2d5bf24, Date: 2023-08-29
## Release v0.6.0 (2023-08-18)

* Added support for `dbutils.secrets` ([#132](https://github.com/databricks/databricks-sdk-java/pull/132)).
* Added retry in `w.clusters().ensureClusterIsRunning(id)` when cluster is simultaneously started by two different processes ([#134](https://github.com/databricks/databricks-sdk-java/pull/134)).
* Set necessary headers when authenticating via Azure CLI ([#136](https://github.com/databricks/databricks-sdk-java/pull/136)).

New Services:

 * Added `workspaceClient.artifactAllowlists()` service.
 * Added `workspaceClient.securableTags()` service.
 * Added `workspaceClient.subentityTags()` service.
 * Added `com.databricks.sdk.service.catalog.ArtifactAllowlistInfo` class.
 * Added `com.databricks.sdk.service.catalog.ArtifactMatcher` class.
 * Added `com.databricks.sdk.service.catalog.ArtifactType` class.
 * Added `com.databricks.sdk.service.catalog.GetArtifactAllowlistRequest` class.
 * Added `com.databricks.sdk.service.catalog.ListSecurableTagsRequest` class.
 * Added `com.databricks.sdk.service.catalog.ListSecurableType` class.
 * Added `com.databricks.sdk.service.catalog.ListSubentityTagsRequest` class.
 * Added `com.databricks.sdk.service.catalog.MatchType` class.
 * Added `com.databricks.sdk.service.catalog.SetArtifactAllowlist` class.
 * Added `com.databricks.sdk.service.catalog.TagChanges` class.
 * Added `com.databricks.sdk.service.catalog.TagKeyValuePair` class.
 * Added `com.databricks.sdk.service.catalog.TagSecurable` class.
 * Added `com.databricks.sdk.service.catalog.TagSecurableAssignment` class.
 * Added `com.databricks.sdk.service.catalog.TagSecurableAssignmentsList` class.
 * Added `com.databricks.sdk.service.catalog.TagSubentity` class.
 * Added `com.databricks.sdk.service.catalog.TagSubentityAssignmentsList` class.
 * Added `com.databricks.sdk.service.catalog.TagsSubentityAssignment` class.
 * Added `com.databricks.sdk.service.catalog.UpdateSecurableType` class.
 * Added `com.databricks.sdk.service.catalog.UpdateTags` class.

New APIs:

 * Added `deleteRuns()` method for `workspaceClient.experiments()` service.
 * Added `restoreRuns()` method for `workspaceClient.experiments()` service.
 * Added `com.databricks.sdk.service.ml.DeleteRuns` class.
 * Added `com.databricks.sdk.service.ml.DeleteRunsResponse` class.
 * Added `com.databricks.sdk.service.ml.RestoreRuns` class.
 * Added `com.databricks.sdk.service.ml.RestoreRunsResponse` class.
 * Added `getSecret()` method for `workspaceClient.secrets()` service.
 * Added `com.databricks.sdk.service.workspace.GetSecretRequest` class.
 * Added `com.databricks.sdk.service.workspace.GetSecretResponse` class.

API Renames:

 * Renamed `effectiveAutoMaintenanceFlag` field to `effectivePredictiveOptimizationFlag` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Renamed `enableAutoMaintenance` field to `enablePredictiveOptimization` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Renamed `com.databricks.sdk.service.catalog.EffectiveAutoMaintenanceFlag` class to `com.databricks.sdk.service.catalog.EffectivePredictiveOptimizationFlag` class.
 * Renamed `com.databricks.sdk.service.catalog.EffectiveAutoMaintenanceFlagInheritedFromType` class to `com.databricks.sdk.service.catalog.EffectivePredictiveOptimizationFlagInheritedFromType`.
 * Renamed `com.databricks.sdk.service.catalog.EnableAutoMaintenance` class to `com.databricks.sdk.service.catalog.EnablePredictiveOptimization`.
 * Renamed `effectiveAutoMaintenanceFlag` field to `effectivePredictiveOptimizationFlag` field for `com.databricks.sdk.service.catalog.SchemaInfo`.
 * Renamed `enableAutoMaintenance` field to `enablePredictiveOptimization` field for `com.databricks.sdk.service.catalog.SchemaInfo`.
 * Renamed `effectiveAutoMaintenanceFlag` field to `effectivePredictiveOptimizationFlag` field for `com.databricks.sdk.service.catalog.TableInfo`.
 * Renamed `enableAutoMaintenance` field to `enablePredictiveOptimization` field for `com.databricks.sdk.service.catalog.TableInfo`.

OpenAPI SHA: beff621d7b3e1d59244e2e34fc53a496f310e130, Date: 2023-08-17


## Release v0.5.0 (2023-08-14)


API Changes:

 * Changed `create()` method for `accountClient.storageCredentials()` service to return `com.databricks.sdk.service.catalog.AccountsStorageCredentialInfo` class.
 * Changed `get()` method for `accountClient.storageCredentials()` service to return `com.databricks.sdk.service.catalog.AccountsStorageCredentialInfo` class.
 * Changed `update()` method for `accountClient.storageCredentials()` service to return `com.databricks.sdk.service.catalog.AccountsStorageCredentialInfo` class.
 * Changed `create()` method for `workspaceClient.connections()` service with new required argument order.
 * Changed `update()` method for `workspaceClient.connections()` service with new required argument order.
 * Added `provisioningState` field for `com.databricks.sdk.service.catalog.ConnectionInfo`.
 * Added `securableKind` field for `com.databricks.sdk.service.catalog.ConnectionInfo`.
 * Added `securableType` field for `com.databricks.sdk.service.catalog.ConnectionInfo`.
 * Changed `algorithm` field for `com.databricks.sdk.service.catalog.SseEncryptionDetails` to no longer be required.
 * Added `com.databricks.sdk.service.catalog.AccountsStorageCredentialInfo` class.
 * Added `com.databricks.sdk.service.catalog.ConnectionInfoSecurableKind` class.
 * Added `com.databricks.sdk.service.catalog.ProvisioningState` class.
 * Added `dataSecurityMode` field for `com.databricks.sdk.service.compute.CreateCluster`.
 * Added `dockerImage` field for `com.databricks.sdk.service.compute.CreateCluster`.
 * Added `singleUserName` field for `com.databricks.sdk.service.compute.CreateCluster`.

Bug fixes:

 * Renamed `optionsKvpairs` field to `options` for `com.databricks.sdk.service.catalog.ConnectionInfo`.
 * Renamed `propertiesKvpairs` field to `properties` for `com.databricks.sdk.service.catalog.ConnectionInfo`.
 * Renamed `optionsKvpairs` field to `options` for `com.databricks.sdk.service.catalog.CreateConnection`.
 * Renamed `propertiesKvpairs` field to `properties` for `com.databricks.sdk.service.catalog.CreateConnection`.
 * Renamed `optionsKvpairs` field to `options` for `com.databricks.sdk.service.catalog.UpdateConnection`.
 * Renamed `schema` field to `schemas` for `com.databricks.sdk.service.iam.PartialUpdate`.

OpenAPI SHA: 1e3533f94335f0e6c5d9262bc1fea95b3ddcb0e1, Date: 2023-08-11


## Release v0.4.0 (2023-08-07)

To simplify documentation and management of object permissions, this release features a major reorganization of how permissions APIs are structured in the SDK. Rather than using a single `Permissions.Get()` API for all services, each service supporting permissions has its own permissions APIs. Follow these steps to migrate to the current SDK:

 * Change `w.permissions().get()` and `w.permissions().getByRequestOgjectIdAndRequestObjectType()` to `w.<Service>.get<Service>Permissions()`
 * Change `w.permissions().getPermissionLevels()` to `w.<Service>.getServicePermissionLevels()`
 * Change `w.permissions().set()` to `w.<Service>.set<Service>Permissions()`
 * Change `w.permissions().update()` to `w.<Service>.update<Service>Permissions()`


API Changes:

 * Added `getClusterPolicyPermissionLevels()` method for `workspaceClient.clusterPolicies()` service.
 * Added `getClusterPolicyPermissions()` method for `workspaceClient.clusterPolicies()` service.
 * Added `setClusterPolicyPermissions()` method for `workspaceClient.clusterPolicies()` service.
 * Added `updateClusterPolicyPermissions()` method for `workspaceClient.clusterPolicies()` service.
 * Added `getClusterPermissionLevels()` method for `workspaceClient.clusters()` service.
 * Added `getClusterPermissions()` method for `workspaceClient.clusters()` service.
 * Added `setClusterPermissions()` method for `workspaceClient.clusters()` service.
 * Added `updateClusterPermissions()` method for `workspaceClient.clusters()` service.
 * Added `getInstancePoolPermissionLevels()` method for `workspaceClient.instancePools()` service.
 * Added `getInstancePoolPermissions()` method for `workspaceClient.instancePools()` service.
 * Added `setInstancePoolPermissions()` method for `workspaceClient.instancePools()` service.
 * Added `updateInstancePoolPermissions()` method for `workspaceClient.instancePools()` service.
 * Added `com.databricks.sdk.service.compute.ClusterAccessControlRequest` class.
 * Added `com.databricks.sdk.service.compute.ClusterAccessControlResponse` class.
 * Added `com.databricks.sdk.service.compute.ClusterPermission` class.
 * Added `com.databricks.sdk.service.compute.ClusterPermissionLevel` class.
 * Added `com.databricks.sdk.service.compute.ClusterPermissions` class.
 * Added `com.databricks.sdk.service.compute.ClusterPermissionsDescription` class.
 * Added `com.databricks.sdk.service.compute.ClusterPermissionsRequest` class.
 * Added `com.databricks.sdk.service.compute.ClusterPolicyAccessControlRequest` class.
 * Added `com.databricks.sdk.service.compute.ClusterPolicyAccessControlResponse` class.
 * Added `com.databricks.sdk.service.compute.ClusterPolicyPermission` class.
 * Added `com.databricks.sdk.service.compute.ClusterPolicyPermissionLevel` class.
 * Added `com.databricks.sdk.service.compute.ClusterPolicyPermissions` class.
 * Added `com.databricks.sdk.service.compute.ClusterPolicyPermissionsDescription` class.
 * Added `com.databricks.sdk.service.compute.ClusterPolicyPermissionsRequest` class.
 * Added `com.databricks.sdk.service.compute.GetClusterPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.compute.GetClusterPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.compute.GetClusterPermissionsRequest` class.
 * Added `com.databricks.sdk.service.compute.GetClusterPolicyPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.compute.GetClusterPolicyPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.compute.GetClusterPolicyPermissionsRequest` class.
 * Added `com.databricks.sdk.service.compute.GetInstancePoolPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.compute.GetInstancePoolPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.compute.GetInstancePoolPermissionsRequest` class.
 * Added `com.databricks.sdk.service.compute.InstancePoolAccessControlRequest` class.
 * Added `com.databricks.sdk.service.compute.InstancePoolAccessControlResponse` class.
 * Added `com.databricks.sdk.service.compute.InstancePoolPermission` class.
 * Added `com.databricks.sdk.service.compute.InstancePoolPermissionLevel` class.
 * Added `com.databricks.sdk.service.compute.InstancePoolPermissions` class.
 * Added `com.databricks.sdk.service.compute.InstancePoolPermissionsDescription` class.
 * Added `com.databricks.sdk.service.compute.InstancePoolPermissionsRequest` class.
 * Changed `set()` method for `workspaceClient.permissions()` service to start returning `com.databricks.sdk.service.iam.ObjectPermissions` class.
 * Changed `update()` method for `workspaceClient.permissions()` service to start returning `com.databricks.sdk.service.iam.ObjectPermissions` class.
 * Added `getPasswordPermissionLevels()` method for `workspaceClient.users()` service.
 * Added `getPasswordPermissions()` method for `workspaceClient.users()` service.
 * Added `setPasswordPermissions()` method for `workspaceClient.users()` service.
 * Added `updatePasswordPermissions()` method for `workspaceClient.users()` service.
 * Added `displayName` field for `com.databricks.sdk.service.iam.AccessControlResponse`.
 * Changed `roles` field for `com.databricks.sdk.service.iam.GetAssignableRolesForResourceResponse` to `com.databricks.sdk.service.iam.RoleList` class.
 * Added `com.databricks.sdk.service.iam.GetPasswordPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.iam.PasswordAccessControlRequest` class.
 * Added `com.databricks.sdk.service.iam.PasswordAccessControlResponse` class.
 * Added `com.databricks.sdk.service.iam.PasswordPermission` class.
 * Added `com.databricks.sdk.service.iam.PasswordPermissionLevel` class.
 * Added `com.databricks.sdk.service.iam.PasswordPermissions` class.
 * Added `com.databricks.sdk.service.iam.PasswordPermissionsDescription` class.
 * Added `com.databricks.sdk.service.iam.PasswordPermissionsRequest` class.
 * Added `com.databricks.sdk.service.iam.Role` class.
 * Added `getJobPermissionLevels()` method for `workspaceClient.jobs()` service.
 * Added `getJobPermissions()` method for `workspaceClient.jobs()` service.
 * Added `setJobPermissions()` method for `workspaceClient.jobs()` service.
 * Added `updateJobPermissions()` method for `workspaceClient.jobs()` service.
 * Added `com.databricks.sdk.service.jobs.GetJobPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.jobs.GetJobPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.jobs.GetJobPermissionsRequest` class.
 * Added `com.databricks.sdk.service.jobs.JobAccessControlRequest` class.
 * Added `com.databricks.sdk.service.jobs.JobAccessControlResponse` class.
 * Added `com.databricks.sdk.service.jobs.JobPermission` class.
 * Added `com.databricks.sdk.service.jobs.JobPermissionLevel` class.
 * Added `com.databricks.sdk.service.jobs.JobPermissions` class.
 * Added `com.databricks.sdk.service.jobs.JobPermissionsDescription` class.
 * Added `com.databricks.sdk.service.jobs.JobPermissionsRequest` class.
 * Added `getExperimentPermissionLevels()` method for `workspaceClient.experiments()` service.
 * Added `getExperimentPermissions()` method for `workspaceClient.experiments()` service.
 * Added `setExperimentPermissions()` method for `workspaceClient.experiments()` service.
 * Added `updateExperimentPermissions()` method for `workspaceClient.experiments()` service.
 * Added `getRegisteredModelPermissionLevels()` method for `workspaceClient.modelRegistry()` service.
 * Added `getRegisteredModelPermissions()` method for `workspaceClient.modelRegistry()` service.
 * Added `setRegisteredModelPermissions()` method for `workspaceClient.modelRegistry()` service.
 * Added `updateRegisteredModelPermissions()` method for `workspaceClient.modelRegistry()` service.
 * Added `com.databricks.sdk.service.ml.ExperimentAccessControlRequest` class.
 * Added `com.databricks.sdk.service.ml.ExperimentAccessControlResponse` class.
 * Added `com.databricks.sdk.service.ml.ExperimentPermission` class.
 * Added `com.databricks.sdk.service.ml.ExperimentPermissionLevel` class.
 * Added `com.databricks.sdk.service.ml.ExperimentPermissions` class.
 * Added `com.databricks.sdk.service.ml.ExperimentPermissionsDescription` class.
 * Added `com.databricks.sdk.service.ml.ExperimentPermissionsRequest` class.
 * Added `com.databricks.sdk.service.ml.GetExperimentPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.ml.GetExperimentPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.ml.GetExperimentPermissionsRequest` class.
 * Added `com.databricks.sdk.service.ml.GetRegisteredModelPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.ml.GetRegisteredModelPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.ml.GetRegisteredModelPermissionsRequest` class.
 * Added `com.databricks.sdk.service.ml.RegisteredModelAccessControlRequest` class.
 * Added `com.databricks.sdk.service.ml.RegisteredModelAccessControlResponse` class.
 * Added `com.databricks.sdk.service.ml.RegisteredModelPermission` class.
 * Added `com.databricks.sdk.service.ml.RegisteredModelPermissionLevel` class.
 * Added `com.databricks.sdk.service.ml.RegisteredModelPermissions` class.
 * Added `com.databricks.sdk.service.ml.RegisteredModelPermissionsDescription` class.
 * Added `com.databricks.sdk.service.ml.RegisteredModelPermissionsRequest` class.
 * Added `scopes` field for `com.databricks.sdk.service.oauth2.CreateCustomAppIntegration`.
 * Added `getPipelinePermissionLevels()` method for `workspaceClient.pipelines()` service.
 * Added `getPipelinePermissions()` method for `workspaceClient.pipelines()` service.
 * Added `setPipelinePermissions()` method for `workspaceClient.pipelines()` service.
 * Added `updatePipelinePermissions()` method for `workspaceClient.pipelines()` service.
 * Added `com.databricks.sdk.service.pipelines.GetPipelinePermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.pipelines.GetPipelinePermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.pipelines.GetPipelinePermissionsRequest` class.
 * Added `com.databricks.sdk.service.pipelines.PipelineAccessControlRequest` class.
 * Added `com.databricks.sdk.service.pipelines.PipelineAccessControlResponse` class.
 * Added `com.databricks.sdk.service.pipelines.PipelinePermission` class.
 * Added `com.databricks.sdk.service.pipelines.PipelinePermissionLevel` class.
 * Added `com.databricks.sdk.service.pipelines.PipelinePermissions` class.
 * Added `com.databricks.sdk.service.pipelines.PipelinePermissionsDescription` class.
 * Added `com.databricks.sdk.service.pipelines.PipelinePermissionsRequest` class.
 * Added `gcpManagedNetworkConfig` field for `com.databricks.sdk.service.provisioning.CreateWorkspaceRequest`.
 * Added `gkeConfig` field for `com.databricks.sdk.service.provisioning.CreateWorkspaceRequest`.
 * Added `getServingEndpointPermissionLevels()` method for `workspaceClient.servingEndpoints()` service.
 * Added `getServingEndpointPermissions()` method for `workspaceClient.servingEndpoints()` service.
 * Added `setServingEndpointPermissions()` method for `workspaceClient.servingEndpoints()` service.
 * Added `updateServingEndpointPermissions()` method for `workspaceClient.servingEndpoints()` service.
 * Added `instanceProfileArn` field for `com.databricks.sdk.service.serving.ServedModelInput`.
 * Added `instanceProfileArn` field for `com.databricks.sdk.service.serving.ServedModelOutput`.
 * Added `com.databricks.sdk.service.serving.GetServingEndpointPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.serving.GetServingEndpointPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.serving.GetServingEndpointPermissionsRequest` class.
 * Added `com.databricks.sdk.service.serving.ServingEndpointAccessControlRequest` class.
 * Added `com.databricks.sdk.service.serving.ServingEndpointAccessControlResponse` class.
 * Added `com.databricks.sdk.service.serving.ServingEndpointPermission` class.
 * Added `com.databricks.sdk.service.serving.ServingEndpointPermissionLevel` class.
 * Added `com.databricks.sdk.service.serving.ServingEndpointPermissions` class.
 * Added `com.databricks.sdk.service.serving.ServingEndpointPermissionsDescription` class.
 * Added `com.databricks.sdk.service.serving.ServingEndpointPermissionsRequest` class.
 * Added `getTokenPermissionLevels()` method for `workspaceClient.tokenManagement()` service.
 * Added `getTokenPermissions()` method for `workspaceClient.tokenManagement()` service.
 * Added `setTokenPermissions()` method for `workspaceClient.tokenManagement()` service.
 * Added `updateTokenPermissions()` method for `workspaceClient.tokenManagement()` service.
 * Added `com.databricks.sdk.service.settings.GetTokenPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.settings.TokenAccessControlRequest` class.
 * Added `com.databricks.sdk.service.settings.TokenAccessControlResponse` class.
 * Added `com.databricks.sdk.service.settings.TokenPermission` class.
 * Added `com.databricks.sdk.service.settings.TokenPermissionLevel` class.
 * Added `com.databricks.sdk.service.settings.TokenPermissions` class.
 * Added `com.databricks.sdk.service.settings.TokenPermissionsDescription` class.
 * Added `com.databricks.sdk.service.settings.TokenPermissionsRequest` class.
 * Added `getWarehousePermissionLevels()` method for `workspaceClient.warehouses()` service.
 * Added `getWarehousePermissions()` method for `workspaceClient.warehouses()` service.
 * Added `setWarehousePermissions()` method for `workspaceClient.warehouses()` service.
 * Added `updateWarehousePermissions()` method for `workspaceClient.warehouses()` service.
 * Added `canSubscribeToLiveQuery` field for `com.databricks.sdk.service.sql.QueryInfo`.
 * Removed `queuedOverloadTimeMs` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Removed `queuedProvisioningTimeMs` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Removed `totalFilesCount` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Removed `totalPartitionsCount` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `metadataTimeMs` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `overloadingQueueStartTimestamp` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `planningPhases` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `planningTimeMs` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `provisioningQueueStartTimestamp` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `prunedBytes` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `prunedFilesCount` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `queryCompilationStartTimestamp` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `queryExecutionTimeMs` field for `com.databricks.sdk.service.sql.QueryMetrics`.
 * Added `com.databricks.sdk.service.sql.GetWarehousePermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.sql.GetWarehousePermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.sql.GetWarehousePermissionsRequest` class.
 * Added `com.databricks.sdk.service.sql.WarehouseAccessControlRequest` class.
 * Added `com.databricks.sdk.service.sql.WarehouseAccessControlResponse` class.
 * Added `com.databricks.sdk.service.sql.WarehousePermission` class.
 * Added `com.databricks.sdk.service.sql.WarehousePermissionLevel` class.
 * Added `com.databricks.sdk.service.sql.WarehousePermissions` class.
 * Added `com.databricks.sdk.service.sql.WarehousePermissionsDescription` class.
 * Added `com.databricks.sdk.service.sql.WarehousePermissionsRequest` class.
 * Added `getRepoPermissionLevels()` method for `workspaceClient.repos()` service.
 * Added `getRepoPermissions()` method for `workspaceClient.repos()` service.
 * Added `setRepoPermissions()` method for `workspaceClient.repos()` service.
 * Added `updateRepoPermissions()` method for `workspaceClient.repos()` service.
 * Added `getWorkspaceObjectPermissionLevels()` method for `workspaceClient.workspace()` service.
 * Added `getWorkspaceObjectPermissions()` method for `workspaceClient.workspace()` service.
 * Added `setWorkspaceObjectPermissions()` method for `workspaceClient.workspace()` service.
 * Added `updateWorkspaceObjectPermissions()` method for `workspaceClient.workspace()` service.
 * Added `com.databricks.sdk.service.workspace.GetRepoPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.workspace.GetRepoPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.workspace.GetRepoPermissionsRequest` class.
 * Added `com.databricks.sdk.service.workspace.GetWorkspaceObjectPermissionLevelsRequest` class.
 * Added `com.databricks.sdk.service.workspace.GetWorkspaceObjectPermissionLevelsResponse` class.
 * Added `com.databricks.sdk.service.workspace.GetWorkspaceObjectPermissionsRequest` class.
 * Added `com.databricks.sdk.service.workspace.RepoAccessControlRequest` class.
 * Added `com.databricks.sdk.service.workspace.RepoAccessControlResponse` class.
 * Added `com.databricks.sdk.service.workspace.RepoPermission` class.
 * Added `com.databricks.sdk.service.workspace.RepoPermissionLevel` class.
 * Added `com.databricks.sdk.service.workspace.RepoPermissions` class.
 * Added `com.databricks.sdk.service.workspace.RepoPermissionsDescription` class.
 * Added `com.databricks.sdk.service.workspace.RepoPermissionsRequest` class.
 * Added `com.databricks.sdk.service.workspace.WorkspaceObjectAccessControlRequest` class.
 * Added `com.databricks.sdk.service.workspace.WorkspaceObjectAccessControlResponse` class.
 * Added `com.databricks.sdk.service.workspace.WorkspaceObjectPermission` class.
 * Added `com.databricks.sdk.service.workspace.WorkspaceObjectPermissionLevel` class.
 * Added `com.databricks.sdk.service.workspace.WorkspaceObjectPermissions` class.
 * Added `com.databricks.sdk.service.workspace.WorkspaceObjectPermissionsDescription` class.
 * Added `com.databricks.sdk.service.workspace.WorkspaceObjectPermissionsRequest` class.

OpenAPI SHA: 386b65ecdc825b9c3ed4aa7ca88e2e5baf9d87df, Date: 2023-08-07


## Release v0.3.0 (2023-07-27)

* Handled nested query parameters in ApiClient.withQuery ([#125](https://github.com/databricks/databricks-sdk-java/pull/125)). This fixes issues with filters when listing query history.

API Changes:

 * Changed `create()` method for `accountClient.metastoreAssignments()` service to no longer return `com.databricks.sdk.service.catalog.CreateMetastoreAssignmentsResponseItemList` class.
 * Added `connectionName` field for `com.databricks.sdk.service.catalog.CreateCatalog`.
 * Added `accessPoint` field for `com.databricks.sdk.service.catalog.CreateExternalLocation`.
 * Added `encryptionDetails` field for `com.databricks.sdk.service.catalog.CreateExternalLocation`.
 * Removed `com.databricks.sdk.service.catalog.CreateMetastoreAssignmentsResponseItem` class.
 * Added `accessPoint` field for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
 * Added `encryptionDetails` field for `com.databricks.sdk.service.catalog.ExternalLocationInfo`.
 * Added `accessPoint` field for `com.databricks.sdk.service.catalog.TableInfo`.
 * Added `encryptionDetails` field for `com.databricks.sdk.service.catalog.TableInfo`.
 * Added `accessPoint` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.
 * Added `encryptionDetails` field for `com.databricks.sdk.service.catalog.UpdateExternalLocation`.
 * Added `accessPoint` field for `com.databricks.sdk.service.catalog.VolumeInfo`.
 * Added `encryptionDetails` field for `com.databricks.sdk.service.catalog.VolumeInfo`.
 * Added `com.databricks.sdk.service.catalog.EncryptionDetails` class.
 * Added `com.databricks.sdk.service.catalog.SseEncryptionDetails` class.
 * Added `com.databricks.sdk.service.catalog.SseEncryptionDetailsAlgorithm` class.
 * Added `accountClient.networkPolicy()` service.
 * Added `com.databricks.sdk.service.settings.AccountNetworkPolicyMessage` class.
 * Added `com.databricks.sdk.service.settings.DeleteAccountNetworkPolicyRequest` class.
 * Added `com.databricks.sdk.service.settings.DeleteAccountNetworkPolicyResponse` class.
 * Added `com.databricks.sdk.service.settings.ReadAccountNetworkPolicyRequest` class.
 * Added `com.databricks.sdk.service.settings.UpdateAccountNetworkPolicyRequest` class.

OpenAPI SHA: fbdd0fa3e83fed2c798a58d376529bdb1285b915, Date: 2023-07-26


## Release v0.2.0 (2023-07-18)

* Synchronize auth permutation tests with Go SDK ([#108](https://github.com/databricks/databricks-sdk-java/pull/108)).
* Regenerated from OpenAPI spec ([#112](https://github.com/databricks/databricks-sdk-java/pull/112)).
* Add issue template ([#113](https://github.com/databricks/databricks-sdk-java/pull/113)).
* Add accounts-dod support in the Java SDK ([#114](https://github.com/databricks/databricks-sdk-java/pull/114)).
* Regenerate Java SDK using recent OpenAPI Specification ([#115](https://github.com/databricks/databricks-sdk-java/pull/115)).
* Rerun OpenAPI Generator ([#117](https://github.com/databricks/databricks-sdk-java/pull/117)).
* Integrate with auto-release toolchain ([#118](https://github.com/databricks/databricks-sdk-java/pull/118)).
* Updated CLI token source `parseExpiry` method to account for different time format ([#116](https://github.com/databricks/databricks-sdk-java/pull/116)).
* Added support for using new `databricks` CLI with backwards compatibility check ([#121](https://github.com/databricks/databricks-sdk-java/pull/121)).

API Changes:

 * Changed `create()` method for `accountClient.metastoreAssignments()` service . New request type is `com.databricks.sdk.service.catalog.AccountsCreateMetastoreAssignment` class.
 * Changed `create()` method for `accountClient.metastoreAssignments()` service to return `com.databricks.sdk.service.catalog.CreateMetastoreAssignmentsResponseItemList` class.
 * Changed `get()` method for `accountClient.metastoreAssignments()` service to return `com.databricks.sdk.service.catalog.AccountsMetastoreAssignment` class.
 * Changed `update()` method for `accountClient.metastoreAssignments()` service . New request type is `com.databricks.sdk.service.catalog.AccountsUpdateMetastoreAssignment` class.
 * Changed `update()` method for `accountClient.metastoreAssignments()` service to no longer return `com.databricks.sdk.service.catalog.MetastoreAssignment` class.
 * Changed `create()` method for `accountClient.metastores()` service . New request type is `com.databricks.sdk.service.catalog.AccountsCreateMetastore` class.
 * Changed `create()` method for `accountClient.metastores()` service to return `com.databricks.sdk.service.catalog.AccountsMetastoreInfo` class.
 * Changed `get()` method for `accountClient.metastores()` service to return `com.databricks.sdk.service.catalog.AccountsMetastoreInfo` class.
 * Changed `update()` method for `accountClient.metastores()` service . New request type is `com.databricks.sdk.service.catalog.AccountsUpdateMetastore` class.
 * Changed `update()` method for `accountClient.metastores()` service to return `com.databricks.sdk.service.catalog.AccountsMetastoreInfo` class.
 * Changed `create()` method for `accountClient.storageCredentials()` service . New request type is `com.databricks.sdk.service.catalog.AccountsCreateStorageCredential` class.
 * Changed `update()` method for `accountClient.storageCredentials()` service . New request type is `com.databricks.sdk.service.catalog.AccountsUpdateStorageCredential` class.
 * Removed `maintenance()` method for `workspaceClient.metastores()` service.
 * Added `enableOptimization()` method for `workspaceClient.metastores()` service.
 * Added `update()` method for `workspaceClient.tables()` service.
 * Changed `get()` method for `workspaceClient.workspaceBindings()` service to return `com.databricks.sdk.service.catalog.CurrentWorkspaceBindings` class.
 * Changed `update()` method for `workspaceClient.workspaceBindings()` service to return `com.databricks.sdk.service.catalog.CurrentWorkspaceBindings` class.
 * Added `workspaceClient.connections()` service.
 * Added `workspaceClient.systemSchemas()` service.
 * Added `connectionName` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Added `options` field for `com.databricks.sdk.service.catalog.CatalogInfo`.
 * Removed `gcpServiceAccountKey` field for `com.databricks.sdk.service.catalog.CreateStorageCredential`.
 * Removed `metastoreId` field for `com.databricks.sdk.service.catalog.CreateStorageCredential`.
 * Added `azureManagedIdentity` field for `com.databricks.sdk.service.catalog.CreateStorageCredential`.
 * Added `databricksGcpServiceAccount` field for `com.databricks.sdk.service.catalog.CreateStorageCredential`.
 * Added `force` field for `com.databricks.sdk.service.catalog.DeleteAccountMetastoreRequest`.
 * Added `force` field for `com.databricks.sdk.service.catalog.DeleteAccountStorageCredentialRequest`.
 * Removed `com.databricks.sdk.service.catalog.GcpServiceAccountKey` class.
 * Removed `schemas` field for `com.databricks.sdk.service.catalog.ListFunctionsResponse`.
 * Added `functions` field for `com.databricks.sdk.service.catalog.ListFunctionsResponse`.
 * Removed `gcpServiceAccountKey` field for `com.databricks.sdk.service.catalog.StorageCredentialInfo`.
 * Added `azureManagedIdentity` field for `com.databricks.sdk.service.catalog.StorageCredentialInfo`.
 * Added `databricksGcpServiceAccount` field for `com.databricks.sdk.service.catalog.StorageCredentialInfo`.
 * Removed `com.databricks.sdk.service.catalog.UpdateAutoMaintenance` class.
 * Removed `com.databricks.sdk.service.catalog.UpdateAutoMaintenanceResponse` class.
 * Removed `metastoreId` field for `com.databricks.sdk.service.catalog.UpdateMetastore`.
 * Removed `gcpServiceAccountKey` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential`.
 * Removed `metastoreId` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential`.
 * Added `azureManagedIdentity` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential`.
 * Added `databricksGcpServiceAccount` field for `com.databricks.sdk.service.catalog.UpdateStorageCredential`.
 * Changed `assignWorkspaces` field for `com.databricks.sdk.service.catalog.UpdateWorkspaceBindings` to `com.databricks.sdk.service.catalog.List` class.
 * Changed `unassignWorkspaces` field for `com.databricks.sdk.service.catalog.UpdateWorkspaceBindings` to `com.databricks.sdk.service.catalog.List` class.
 * Removed `gcpServiceAccountKey` field for `com.databricks.sdk.service.catalog.ValidateStorageCredential`.
 * Added `azureManagedIdentity` field for `com.databricks.sdk.service.catalog.ValidateStorageCredential`.
 * Added `databricksGcpServiceAccount` field for `com.databricks.sdk.service.catalog.ValidateStorageCredential`.
 * Removed `com.databricks.sdk.service.catalog.WorkspaceId` class.
 * Added `com.databricks.sdk.service.catalog.AccountsCreateMetastore` class.
 * Added `com.databricks.sdk.service.catalog.AccountsCreateMetastoreAssignment` class.
 * Added `com.databricks.sdk.service.catalog.AccountsCreateStorageCredential` class.
 * Added `com.databricks.sdk.service.catalog.AccountsMetastoreAssignment` class.
 * Added `com.databricks.sdk.service.catalog.AccountsMetastoreInfo` class.
 * Added `com.databricks.sdk.service.catalog.AccountsUpdateMetastore` class.
 * Added `com.databricks.sdk.service.catalog.AccountsUpdateMetastoreAssignment` class.
 * Added `com.databricks.sdk.service.catalog.AccountsUpdateStorageCredential` class.
 * Added `com.databricks.sdk.service.catalog.AzureManagedIdentity` class.
 * Added `com.databricks.sdk.service.catalog.ConnectionInfo` class.
 * Added `com.databricks.sdk.service.catalog.ConnectionType` class.
 * Added `com.databricks.sdk.service.catalog.CreateConnection` class.
 * Added `com.databricks.sdk.service.catalog.CreateMetastoreAssignmentsResponseItem` class.
 * Added `com.databricks.sdk.service.catalog.CredentialType` class.
 * Added `com.databricks.sdk.service.catalog.CurrentWorkspaceBindings` class.
 * Added `com.databricks.sdk.service.catalog.DatabricksGcpServiceAccountResponse` class.
 * Added `com.databricks.sdk.service.catalog.DeleteConnectionRequest` class.
 * Added `com.databricks.sdk.service.catalog.DisableRequest` class.
 * Added `com.databricks.sdk.service.catalog.DisableSchemaName` class.
 * Added `com.databricks.sdk.service.catalog.EnableRequest` class.
 * Added `com.databricks.sdk.service.catalog.EnableSchemaName` class.
 * Added `com.databricks.sdk.service.catalog.GetConnectionRequest` class.
 * Added `com.databricks.sdk.service.catalog.ListConnectionsResponse` class.
 * Added `com.databricks.sdk.service.catalog.ListSystemSchemasRequest` class.
 * Added `com.databricks.sdk.service.catalog.ListSystemSchemasResponse` class.
 * Added `com.databricks.sdk.service.catalog.PropertiesKvPairs` class.
 * Added `com.databricks.sdk.service.catalog.SecurableOptionsMap` class.
 * Added `com.databricks.sdk.service.catalog.SystemSchemaInfo` class.
 * Added `com.databricks.sdk.service.catalog.SystemSchemaInfoState` class.
 * Added `com.databricks.sdk.service.catalog.UpdateConnection` class.
 * Added `com.databricks.sdk.service.catalog.UpdatePredictiveOptimization` class.
 * Added `com.databricks.sdk.service.catalog.UpdatePredictiveOptimizationResponse` class.
 * Added `com.databricks.sdk.service.catalog.UpdateTableRequest` class.
 * Changed `get()` method for `workspaceClient.clusters()` service to return `com.databricks.sdk.service.compute.ClusterDetails` class.
 * Removed `com.databricks.sdk.service.compute.BaseClusterInfo` class.
 * Added `dataSecurityMode` field for `com.databricks.sdk.service.compute.ClusterAttributes`.
 * Added `dockerImage` field for `com.databricks.sdk.service.compute.ClusterAttributes`.
 * Added `singleUserName` field for `com.databricks.sdk.service.compute.ClusterAttributes`.
 * Removed `com.databricks.sdk.service.compute.ClusterInfo` class.
 * Added `gcpAttributes` field for `com.databricks.sdk.service.compute.CreateInstancePool`.
 * Added `dataSecurityMode` field for `com.databricks.sdk.service.compute.EditCluster`.
 * Added `dockerImage` field for `com.databricks.sdk.service.compute.EditCluster`.
 * Added `singleUserName` field for `com.databricks.sdk.service.compute.EditCluster`.
 * Added `gcpAttributes` field for `com.databricks.sdk.service.compute.EditInstancePool`.
 * Added `localSsdCount` field for `com.databricks.sdk.service.compute.GcpAttributes`.
 * Added `gcpAttributes` field for `com.databricks.sdk.service.compute.GetInstancePool`.
 * Added `gcpAttributes` field for `com.databricks.sdk.service.compute.InstancePoolAndStats`.
 * Changed `clusters` field for `com.databricks.sdk.service.compute.ListClustersResponse` to `com.databricks.sdk.service.compute.ClusterDetailsList` class.
 * Added `com.databricks.sdk.service.compute.ClusterDetails` class.
 * Added `com.databricks.sdk.service.compute.ClusterSpec` class.
 * Added `com.databricks.sdk.service.compute.ComputeSpec` class.
 * Added `com.databricks.sdk.service.compute.ComputeSpecKind` class.
 * Added `com.databricks.sdk.service.compute.InstancePoolGcpAttributes` class.
 * Added `accountClient.accessControl()` service.
 * Added `workspaceClient.accessControlProxy()` service.
 * Added `meta` field for `com.databricks.sdk.service.iam.Group`.
 * Added `schema` field for `com.databricks.sdk.service.iam.PartialUpdate`.
 * Added `com.databricks.sdk.service.iam.GetAssignableRolesForResourceRequest` class.
 * Added `com.databricks.sdk.service.iam.GetAssignableRolesForResourceResponse` class.
 * Added `com.databricks.sdk.service.iam.GetRuleSetRequest` class.
 * Added `com.databricks.sdk.service.iam.GrantRule` class.
 * Added `com.databricks.sdk.service.iam.PatchSchema` class.
 * Added `com.databricks.sdk.service.iam.Principal` class.
 * Added `com.databricks.sdk.service.iam.ResourceMeta` class.
 * Added `com.databricks.sdk.service.iam.RuleSetResponse` class.
 * Added `com.databricks.sdk.service.iam.RuleSetUpdateRequest` class.
 * Added `com.databricks.sdk.service.iam.UpdateRuleSetRequest` class.
 * Added `jobParameters` field for `com.databricks.sdk.service.jobs.BaseRun`.
 * Added `triggerInfo` field for `com.databricks.sdk.service.jobs.BaseRun`.
 * Changed `newCluster` field for `com.databricks.sdk.service.jobs.ClusterSpec` to `com.databricks.sdk.service.compute.ClusterSpec` class.
 * Changed `pauseStatus` field for `com.databricks.sdk.service.jobs.Continuous` to `com.databricks.sdk.service.jobs.PauseStatus` class.
 * Removed `com.databricks.sdk.service.jobs.ContinuousPauseStatus` class.
 * Changed `format` field for `com.databricks.sdk.service.jobs.CreateJob` to `com.databricks.sdk.service.jobs.Format` class.
 * Changed `tasks` field for `com.databricks.sdk.service.jobs.CreateJob` to `com.databricks.sdk.service.jobs.TaskList` class.
 * Changed `webhookNotifications` field for `com.databricks.sdk.service.jobs.CreateJob` to `com.databricks.sdk.service.jobs.WebhookNotifications` class.
 * Added `compute` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `health` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `parameters` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Added `runAs` field for `com.databricks.sdk.service.jobs.CreateJob`.
 * Removed `com.databricks.sdk.service.jobs.CreateJobFormat` class.
 * Changed `pauseStatus` field for `com.databricks.sdk.service.jobs.CronSchedule` to `com.databricks.sdk.service.jobs.PauseStatus` class.
 * Removed `com.databricks.sdk.service.jobs.CronSchedulePauseStatus` class.
 * Removed `com.databricks.sdk.service.jobs.FileArrivalTriggerSettings` class.
 * Changed `gitProvider` field for `com.databricks.sdk.service.jobs.GitSource` to `com.databricks.sdk.service.jobs.GitProvider` class.
 * Added `jobSource` field for `com.databricks.sdk.service.jobs.GitSource`.
 * Removed `com.databricks.sdk.service.jobs.GitSourceGitProvider` class.
 * Changed `newCluster` field for `com.databricks.sdk.service.jobs.JobCluster` to `com.databricks.sdk.service.compute.ClusterSpec` class.
 * Added `onDurationWarningThresholdExceeded` field for `com.databricks.sdk.service.jobs.JobEmailNotifications`.
 * Changed `format` field for `com.databricks.sdk.service.jobs.JobSettings` to `com.databricks.sdk.service.jobs.Format` class.
 * Changed `tasks` field for `com.databricks.sdk.service.jobs.JobSettings` to `com.databricks.sdk.service.jobs.TaskList` class.
 * Changed `webhookNotifications` field for `com.databricks.sdk.service.jobs.JobSettings` to `com.databricks.sdk.service.jobs.WebhookNotifications` class.
 * Added `compute` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `health` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `parameters` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Added `runAs` field for `com.databricks.sdk.service.jobs.JobSettings`.
 * Removed `com.databricks.sdk.service.jobs.JobSettingsFormat` class.
 * Removed `com.databricks.sdk.service.jobs.JobTaskSettings` class.
 * Removed `com.databricks.sdk.service.jobs.JobWebhookNotifications` class.
 * Removed `com.databricks.sdk.service.jobs.JobWebhookNotificationsOnFailureItem` class.
 * Removed `com.databricks.sdk.service.jobs.JobWebhookNotificationsOnStartItem` class.
 * Removed `com.databricks.sdk.service.jobs.JobWebhookNotificationsOnSuccessItem` class.
 * Added `pageToken` field for `com.databricks.sdk.service.jobs.ListJobsRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.jobs.ListJobsResponse`.
 * Added `prevPageToken` field for `com.databricks.sdk.service.jobs.ListJobsResponse`.
 * Added `pageToken` field for `com.databricks.sdk.service.jobs.ListRunsRequest`.
 * Added `nextPageToken` field for `com.databricks.sdk.service.jobs.ListRunsResponse`.
 * Added `prevPageToken` field for `com.databricks.sdk.service.jobs.ListRunsResponse`.
 * Changed `source` field for `com.databricks.sdk.service.jobs.NotebookTask` to `com.databricks.sdk.service.jobs.Source` class.
 * Removed `com.databricks.sdk.service.jobs.NotebookTaskSource` class.
 * Added `rerunDependentTasks` field for `com.databricks.sdk.service.jobs.RepairRun`.
 * Added `jobParameters` field for `com.databricks.sdk.service.jobs.Run`.
 * Added `triggerInfo` field for `com.databricks.sdk.service.jobs.Run`.
 * Added `jobParameters` field for `com.databricks.sdk.service.jobs.RunNow`.
 * Added `conditionTask` field for `com.databricks.sdk.service.jobs.RunOutput`.
 * Added `runJobOutput` field for `com.databricks.sdk.service.jobs.RunOutput`.
 * Removed `com.databricks.sdk.service.jobs.RunSubmitTaskSettings` class.
 * Changed `dependsOn` field for `com.databricks.sdk.service.jobs.RunTask` to `com.databricks.sdk.service.jobs.TaskDependencyList` class.
 * Changed `newCluster` field for `com.databricks.sdk.service.jobs.RunTask` to `com.databricks.sdk.service.compute.ClusterSpec` class.
 * Added `conditionTask` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Added `resolvedValues` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Added `runIf` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Added `runJobTask` field for `com.databricks.sdk.service.jobs.RunTask`.
 * Changed `source` field for `com.databricks.sdk.service.jobs.SparkPythonTask` to `com.databricks.sdk.service.jobs.Source` class.
 * Removed `com.databricks.sdk.service.jobs.SparkPythonTaskSource` class.
 * Changed `widgets` field for `com.databricks.sdk.service.jobs.SqlDashboardOutput` to `com.databricks.sdk.service.jobs.SqlDashboardWidgetOutputList` class.
 * Changed `tasks` field for `com.databricks.sdk.service.jobs.SubmitRun` to `com.databricks.sdk.service.jobs.SubmitTaskList` class.
 * Changed `webhookNotifications` field for `com.databricks.sdk.service.jobs.SubmitRun` to `com.databricks.sdk.service.jobs.WebhookNotifications` class.
 * Added `emailNotifications` field for `com.databricks.sdk.service.jobs.SubmitRun`.
 * Added `health` field for `com.databricks.sdk.service.jobs.SubmitRun`.
 * Removed `com.databricks.sdk.service.jobs.TaskDependenciesItem` class.
 * Added `onDurationWarningThresholdExceeded` field for `com.databricks.sdk.service.jobs.TaskEmailNotifications`.
 * Changed `fileArrival` field for `com.databricks.sdk.service.jobs.TriggerSettings` to `com.databricks.sdk.service.jobs.FileArrivalTriggerConfiguration` class.
 * Changed `pauseStatus` field for `com.databricks.sdk.service.jobs.TriggerSettings` to `com.databricks.sdk.service.jobs.PauseStatus` class.
 * Removed `com.databricks.sdk.service.jobs.TriggerSettingsPauseStatus` class.
 * Added `com.databricks.sdk.service.jobs.ConditionTask` class.
 * Added `com.databricks.sdk.service.jobs.ConditionTaskOp` class.
 * Added `com.databricks.sdk.service.jobs.FileArrivalTriggerConfiguration` class.
 * Added `com.databricks.sdk.service.jobs.Format` class.
 * Added `com.databricks.sdk.service.jobs.GitProvider` class.
 * Added `com.databricks.sdk.service.jobs.JobCompute` class.
 * Added `com.databricks.sdk.service.jobs.JobParameter` class.
 * Added `com.databricks.sdk.service.jobs.JobParameterDefinition` class.
 * Added `com.databricks.sdk.service.jobs.JobRunAs` class.
 * Added `com.databricks.sdk.service.jobs.JobSource` class.
 * Added `com.databricks.sdk.service.jobs.JobSourceDirtyState` class.
 * Added `com.databricks.sdk.service.jobs.JobsHealthMetric` class.
 * Added `com.databricks.sdk.service.jobs.JobsHealthOperator` class.
 * Added `com.databricks.sdk.service.jobs.JobsHealthRule` class.
 * Added `com.databricks.sdk.service.jobs.JobsHealthRules` class.
 * Added `com.databricks.sdk.service.jobs.ParamPairs` class.
 * Added `com.databricks.sdk.service.jobs.PauseStatus` class.
 * Added `com.databricks.sdk.service.jobs.ResolvedConditionTaskValues` class.
 * Added `com.databricks.sdk.service.jobs.ResolvedDbtTaskValues` class.
 * Added `com.databricks.sdk.service.jobs.ResolvedNotebookTaskValues` class.
 * Added `com.databricks.sdk.service.jobs.ResolvedParamPairValues` class.
 * Added `com.databricks.sdk.service.jobs.ResolvedPythonWheelTaskValues` class.
 * Added `com.databricks.sdk.service.jobs.ResolvedRunJobTaskValues` class.
 * Added `com.databricks.sdk.service.jobs.ResolvedStringParamsValues` class.
 * Added `com.databricks.sdk.service.jobs.ResolvedValues` class.
 * Added `com.databricks.sdk.service.jobs.RunConditionTask` class.
 * Added `com.databricks.sdk.service.jobs.RunConditionTaskOp` class.
 * Added `com.databricks.sdk.service.jobs.RunIf` class.
 * Added `com.databricks.sdk.service.jobs.RunJobOutput` class.
 * Added `com.databricks.sdk.service.jobs.RunJobTask` class.
 * Added `com.databricks.sdk.service.jobs.Source` class.
 * Added `com.databricks.sdk.service.jobs.SubmitTask` class.
 * Added `com.databricks.sdk.service.jobs.Task` class.
 * Added `com.databricks.sdk.service.jobs.TaskDependency` class.
 * Added `com.databricks.sdk.service.jobs.TriggerInfo` class.
 * Added `com.databricks.sdk.service.jobs.Webhook` class.
 * Added `com.databricks.sdk.service.jobs.WebhookNotifications` class.
 * Added `com.databricks.sdk.service.jobs.WebhookNotificationsOnDurationWarningThresholdExceededItem` class.
 * Removed `registeredModel` field for `com.databricks.sdk.service.ml.GetModelResponse`.
 * Added `registeredModelDatabricks` field for `com.databricks.sdk.service.ml.GetModelResponse`.
 * Removed `whl` field for `com.databricks.sdk.service.pipelines.PipelineLibrary`.
 * Added `environmentVars` field for `com.databricks.sdk.service.serving.ServedModelInput`.
 * Added `environmentVars` field for `com.databricks.sdk.service.serving.ServedModelOutput`.
 * Added `accountClient.settings()` service.
 * Added `com.databricks.sdk.service.settings.DeletePersonalComputeSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.DeletePersonalComputeSettingResponse` class.
 * Added `com.databricks.sdk.service.settings.PersonalComputeMessage` class.
 * Added `com.databricks.sdk.service.settings.PersonalComputeMessageEnum` class.
 * Added `com.databricks.sdk.service.settings.PersonalComputeSetting` class.
 * Added `com.databricks.sdk.service.settings.ReadPersonalComputeSettingRequest` class.
 * Added `com.databricks.sdk.service.settings.UpdatePersonalComputeSettingRequest` class.
 * Added `workspaceClient.cleanRooms()` service.
 * Added `historyDataSharingStatus` field for `com.databricks.sdk.service.sharing.SharedDataObject`.
 * Added `com.databricks.sdk.service.sharing.CentralCleanRoomInfo` class.
 * Added `com.databricks.sdk.service.sharing.CleanRoomAssetInfo` class.
 * Added `com.databricks.sdk.service.sharing.CleanRoomCatalog` class.
 * Added `com.databricks.sdk.service.sharing.CleanRoomCatalogUpdate` class.
 * Added `com.databricks.sdk.service.sharing.CleanRoomCollaboratorInfo` class.
 * Added `com.databricks.sdk.service.sharing.CleanRoomInfo` class.
 * Added `com.databricks.sdk.service.sharing.CleanRoomNotebookInfo` class.
 * Added `com.databricks.sdk.service.sharing.CleanRoomTableInfo` class.
 * Added `com.databricks.sdk.service.sharing.ColumnInfo` class.
 * Added `com.databricks.sdk.service.sharing.ColumnMask` class.
 * Added `com.databricks.sdk.service.sharing.ColumnTypeName` class.
 * Added `com.databricks.sdk.service.sharing.CreateCleanRoom` class.
 * Added `com.databricks.sdk.service.sharing.DeleteCleanRoomRequest` class.
 * Added `com.databricks.sdk.service.sharing.GetCleanRoomRequest` class.
 * Added `com.databricks.sdk.service.sharing.ListCleanRoomsResponse` class.
 * Added `com.databricks.sdk.service.sharing.SharedDataObjectHistoryDataSharingStatus` class.
 * Added `com.databricks.sdk.service.sharing.UpdateCleanRoom` class.
 * Changed `query` field for `com.databricks.sdk.service.sql.Alert` to `com.databricks.sdk.service.sql.AlertQuery` class.
 * Changed `value` field for `com.databricks.sdk.service.sql.AlertOptions` to `Object` class.
 * Removed `isDbAdmin` field for `com.databricks.sdk.service.sql.User`.
 * Removed `profileImageUrl` field for `com.databricks.sdk.service.sql.User`.
 * Added `com.databricks.sdk.service.sql.AlertQuery` class.
 * Removed `keyvaultMetadata` field for `com.databricks.sdk.service.workspace.CreateScope`.
 * Added `backendAzureKeyvault` field for `com.databricks.sdk.service.workspace.CreateScope`.
 * Changed `format` field for `com.databricks.sdk.service.workspace.Import` to `com.databricks.sdk.service.workspace.ImportFormat` class.
 * Added `com.databricks.sdk.service.workspace.ImportFormat` class.

OpenAPI SHA: 0a1949ba96f71680dad30e06973eaae85b1307bb, Date: 2023-07-18

Dependency updates:

 * Bump commons-io from 2.12.0 to 2.13.0 ([#105](https://github.com/databricks/databricks-sdk-java/pull/105)).
 * Bump jackson.version from 2.15.1 to 2.15.2 ([#101](https://github.com/databricks/databricks-sdk-java/pull/101)).
 * Bump maven-failsafe-plugin from 3.1.0 to 3.1.2 ([#103](https://github.com/databricks/databricks-sdk-java/pull/103)).

## Release v0.1.1 (2023-06-08)

 * Usable version

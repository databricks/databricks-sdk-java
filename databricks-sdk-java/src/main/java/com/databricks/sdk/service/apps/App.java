// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.apps;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * An app that runs on Databricks Apps. The app runs on managed compute in the workspace and is
 * deployed from a workspace folder or a Git repository. Each app acts as its own dedicated service
 * principal.
 */
@Generated
public class App {
  /**
   * The active deployment of the app. A deployment is considered active when it has been deployed
   * to the app compute.
   */
  @JsonProperty("active_deployment")
  private AppDeployment activeDeployment;

  /** Status of the application process on the app compute, as reported by the app runtime. */
  @JsonProperty("app_status")
  private ApplicationStatus appStatus;

  /**
   * ID of the serverless budget policy that the app's compute usage is attributed to. Budget
   * policies and usage policies are alternatives: set at most one of `budget_policy_id` and
   * `usage_policy_id`.
   */
  @JsonProperty("budget_policy_id")
  private String budgetPolicyId;

  /**
   * Maximum number of app instances the app is configured to run. Must be set together with
   * `compute_min_instances`.
   */
  @JsonProperty("compute_max_instances")
  private Long computeMaxInstances;

  /**
   * Minimum number of app instances the app is configured to run. Must be set together with
   * `compute_max_instances`.
   */
  @JsonProperty("compute_min_instances")
  private Long computeMinInstances;

  /**
   * Size of the compute instances the app runs on. Defaults to MEDIUM. Larger sizes provide more
   * CPU and memory at a higher hourly cost. Leave unset for an app in a space: apps in a space
   * always run on space compute and reject any other size. See
   * https://docs.databricks.com/aws/en/dev-tools/databricks-apps/compute-size.
   */
  @JsonProperty("compute_size")
  private ComputeSize computeSize;

  /** Status of the compute that runs the app. */
  @JsonProperty("compute_status")
  private ComputeStatus computeStatus;

  /**
   * The kind of compute the app asks for. LIQUID requires a space. PROVISIONED is available outside
   * a space and is the default there. Omitting this field in a space creates a micro app. The kind
   * of compute can't change after the app is created. This field returns the last value the client
   * set and is omitted if the client never set it; effective_compute_type has the kind of compute
   * the app runs on.
   */
  @JsonProperty("compute_type")
  private AppComputeType computeType;

  /** The creation time of the app. Formatted timestamp in ISO 8601. */
  @JsonProperty("create_time")
  private String createTime;

  /** The email of the user that created the app. */
  @JsonProperty("creator")
  private String creator;

  /**
   * The Git source of the app's most recent active deployment, including the repository
   * configuration and the resolved reference. Populated by the system after a Git-based deployment
   * and used as the default reference when automatic deployments are enabled.
   */
  @JsonProperty("default_git_source")
  private GitSource defaultGitSource;

  /**
   * The default workspace file system path of the source code from which app deployment are
   * created. This field tracks the workspace source code path of the last active deployment.
   */
  @JsonProperty("default_source_code_path")
  private String defaultSourceCodePath;

  /** The description of the app. */
  @JsonProperty("description")
  private String description;

  /** ID of the budget policy in effect for the app, after Databricks applies any defaults. */
  @JsonProperty("effective_budget_policy_id")
  private String effectiveBudgetPolicyId;

  /** The kind of compute the app runs on. Omitted for a micro app created without compute_type. */
  @JsonProperty("effective_compute_type")
  private AppComputeType effectiveComputeType;

  /**
   * Resources added to the app, plus the resources it inherits from its space. Empty for apps that
   * are not in a space.
   */
  @JsonProperty("effective_resources")
  private Collection<AppResource> effectiveResources;

  /** ID of the usage policy in effect for the app, after Databricks applies any defaults. */
  @JsonProperty("effective_usage_policy_id")
  private String effectiveUsagePolicyId;

  /** The effective api scopes granted to the user access token. */
  @JsonProperty("effective_user_api_scopes")
  private Collection<String> effectiveUserApiScopes;

  /**
   * Forward the user's access token to the app. Requires stopping and starting app compute to take
   * effect.
   */
  @JsonProperty("forward_user_access_token")
  private Boolean forwardUserAccessToken;

  /**
   * Git repository configuration for app deployments. When specified, deployments can reference
   * code from this repository by providing only the git reference (branch, tag, or commit).
   */
  @JsonProperty("git_repository")
  private GitRepository gitRepository;

  /**
   * The Git source to deploy from, specifying the reference to check out (branch, tag, or commit)
   * and an optional path to the app source code within the repository configured in git_repository.
   */
  @JsonProperty("git_source")
  private GitSource gitSource;

  /** The unique identifier of the app. */
  @JsonProperty("id")
  private String id;

  /**
   * The name of the app. The name must contain only lowercase alphanumeric characters and hyphens.
   * It must be unique within the workspace.
   */
  @JsonProperty("name")
  private String name;

  /** OAuth client ID of the app integration that signs in the app's users. */
  @JsonProperty("oauth2_app_client_id")
  private String oauth2AppClientId;

  /** ID of the OAuth app integration that Databricks creates for the app to sign in its users. */
  @JsonProperty("oauth2_app_integration_id")
  private String oauth2AppIntegrationId;

  /**
   * The pending deployment of the app. A deployment is considered pending when it is being prepared
   * for deployment to the app compute.
   */
  @JsonProperty("pending_deployment")
  private AppDeployment pendingDeployment;

  /**
   * Databricks resources the app depends on. Each entry grants the app's service principal the
   * listed permission on one resource and makes that resource available to the app under the
   * entry's name.
   */
  @JsonProperty("resources")
  private Collection<AppResource> resources;

  /**
   * OAuth client ID of the app's service principal. The app runtime exposes it to the app as the
   * DATABRICKS_CLIENT_ID environment variable.
   */
  @JsonProperty("service_principal_client_id")
  private String servicePrincipalClientId;

  /**
   * Numeric ID of the service principal the app runs as. Databricks creates a dedicated service
   * principal for each app and deletes it with the app. Apps in some older spaces run as the
   * space's shared service principal instead.
   */
  @JsonProperty("service_principal_id")
  private Long servicePrincipalId;

  /** Display name of the app's service principal. */
  @JsonProperty("service_principal_name")
  private String servicePrincipalName;

  /**
   * Workspace file system path of the app source code. On create, the app is deployed from this
   * path. Alternative to `git_source`.
   */
  @JsonProperty("source_code_path")
  private String sourceCodePath;

  /** Name of the space this app belongs to. */
  @JsonProperty("space")
  private String space;

  /**
   * Destinations that receive the app's OpenTelemetry logs, metrics and traces. Changes take effect
   * when the app is next deployed.
   */
  @JsonProperty("telemetry_export_destinations")
  private Collection<TelemetryExportDestination> telemetryExportDestinations;

  /** The URL of the thumbnail image for the app. */
  @JsonProperty("thumbnail_url")
  private String thumbnailUrl;

  /** The update time of the app. Formatted timestamp in ISO 8601. */
  @JsonProperty("update_time")
  private String updateTime;

  /** The email of the user that last updated the app. */
  @JsonProperty("updater")
  private String updater;

  /** The URL of the app once it is deployed. */
  @JsonProperty("url")
  private String url;

  /**
   * ID of the usage policy that the app's compute usage is attributed to. Alternative to
   * `budget_policy_id`.
   */
  @JsonProperty("usage_policy_id")
  private String usagePolicyId;

  /**
   * API scopes the app requests for user authorization. The user access token that Databricks
   * forwards to the app is limited to these scopes plus the default identity scopes, so the app can
   * act on the user's behalf only within them. Workspace admins can restrict which scopes apps in
   * the workspace may request. See
   * https://docs.databricks.com/aws/en/dev-tools/databricks-apps/auth.
   */
  @JsonProperty("user_api_scopes")
  private Collection<String> userApiScopes;

  public App setActiveDeployment(AppDeployment activeDeployment) {
    this.activeDeployment = activeDeployment;
    return this;
  }

  public AppDeployment getActiveDeployment() {
    return activeDeployment;
  }

  public App setAppStatus(ApplicationStatus appStatus) {
    this.appStatus = appStatus;
    return this;
  }

  public ApplicationStatus getAppStatus() {
    return appStatus;
  }

  public App setBudgetPolicyId(String budgetPolicyId) {
    this.budgetPolicyId = budgetPolicyId;
    return this;
  }

  public String getBudgetPolicyId() {
    return budgetPolicyId;
  }

  public App setComputeMaxInstances(Long computeMaxInstances) {
    this.computeMaxInstances = computeMaxInstances;
    return this;
  }

  public Long getComputeMaxInstances() {
    return computeMaxInstances;
  }

  public App setComputeMinInstances(Long computeMinInstances) {
    this.computeMinInstances = computeMinInstances;
    return this;
  }

  public Long getComputeMinInstances() {
    return computeMinInstances;
  }

  public App setComputeSize(ComputeSize computeSize) {
    this.computeSize = computeSize;
    return this;
  }

  public ComputeSize getComputeSize() {
    return computeSize;
  }

  public App setComputeStatus(ComputeStatus computeStatus) {
    this.computeStatus = computeStatus;
    return this;
  }

  public ComputeStatus getComputeStatus() {
    return computeStatus;
  }

  public App setComputeType(AppComputeType computeType) {
    this.computeType = computeType;
    return this;
  }

  public AppComputeType getComputeType() {
    return computeType;
  }

  public App setCreateTime(String createTime) {
    this.createTime = createTime;
    return this;
  }

  public String getCreateTime() {
    return createTime;
  }

  public App setCreator(String creator) {
    this.creator = creator;
    return this;
  }

  public String getCreator() {
    return creator;
  }

  public App setDefaultGitSource(GitSource defaultGitSource) {
    this.defaultGitSource = defaultGitSource;
    return this;
  }

  public GitSource getDefaultGitSource() {
    return defaultGitSource;
  }

  public App setDefaultSourceCodePath(String defaultSourceCodePath) {
    this.defaultSourceCodePath = defaultSourceCodePath;
    return this;
  }

  public String getDefaultSourceCodePath() {
    return defaultSourceCodePath;
  }

  public App setDescription(String description) {
    this.description = description;
    return this;
  }

  public String getDescription() {
    return description;
  }

  public App setEffectiveBudgetPolicyId(String effectiveBudgetPolicyId) {
    this.effectiveBudgetPolicyId = effectiveBudgetPolicyId;
    return this;
  }

  public String getEffectiveBudgetPolicyId() {
    return effectiveBudgetPolicyId;
  }

  public App setEffectiveComputeType(AppComputeType effectiveComputeType) {
    this.effectiveComputeType = effectiveComputeType;
    return this;
  }

  public AppComputeType getEffectiveComputeType() {
    return effectiveComputeType;
  }

  public App setEffectiveResources(Collection<AppResource> effectiveResources) {
    this.effectiveResources = effectiveResources;
    return this;
  }

  public Collection<AppResource> getEffectiveResources() {
    return effectiveResources;
  }

  public App setEffectiveUsagePolicyId(String effectiveUsagePolicyId) {
    this.effectiveUsagePolicyId = effectiveUsagePolicyId;
    return this;
  }

  public String getEffectiveUsagePolicyId() {
    return effectiveUsagePolicyId;
  }

  public App setEffectiveUserApiScopes(Collection<String> effectiveUserApiScopes) {
    this.effectiveUserApiScopes = effectiveUserApiScopes;
    return this;
  }

  public Collection<String> getEffectiveUserApiScopes() {
    return effectiveUserApiScopes;
  }

  public App setForwardUserAccessToken(Boolean forwardUserAccessToken) {
    this.forwardUserAccessToken = forwardUserAccessToken;
    return this;
  }

  public Boolean getForwardUserAccessToken() {
    return forwardUserAccessToken;
  }

  public App setGitRepository(GitRepository gitRepository) {
    this.gitRepository = gitRepository;
    return this;
  }

  public GitRepository getGitRepository() {
    return gitRepository;
  }

  public App setGitSource(GitSource gitSource) {
    this.gitSource = gitSource;
    return this;
  }

  public GitSource getGitSource() {
    return gitSource;
  }

  public App setId(String id) {
    this.id = id;
    return this;
  }

  public String getId() {
    return id;
  }

  public App setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public App setOauth2AppClientId(String oauth2AppClientId) {
    this.oauth2AppClientId = oauth2AppClientId;
    return this;
  }

  public String getOauth2AppClientId() {
    return oauth2AppClientId;
  }

  public App setOauth2AppIntegrationId(String oauth2AppIntegrationId) {
    this.oauth2AppIntegrationId = oauth2AppIntegrationId;
    return this;
  }

  public String getOauth2AppIntegrationId() {
    return oauth2AppIntegrationId;
  }

  public App setPendingDeployment(AppDeployment pendingDeployment) {
    this.pendingDeployment = pendingDeployment;
    return this;
  }

  public AppDeployment getPendingDeployment() {
    return pendingDeployment;
  }

  public App setResources(Collection<AppResource> resources) {
    this.resources = resources;
    return this;
  }

  public Collection<AppResource> getResources() {
    return resources;
  }

  public App setServicePrincipalClientId(String servicePrincipalClientId) {
    this.servicePrincipalClientId = servicePrincipalClientId;
    return this;
  }

  public String getServicePrincipalClientId() {
    return servicePrincipalClientId;
  }

  public App setServicePrincipalId(Long servicePrincipalId) {
    this.servicePrincipalId = servicePrincipalId;
    return this;
  }

  public Long getServicePrincipalId() {
    return servicePrincipalId;
  }

  public App setServicePrincipalName(String servicePrincipalName) {
    this.servicePrincipalName = servicePrincipalName;
    return this;
  }

  public String getServicePrincipalName() {
    return servicePrincipalName;
  }

  public App setSourceCodePath(String sourceCodePath) {
    this.sourceCodePath = sourceCodePath;
    return this;
  }

  public String getSourceCodePath() {
    return sourceCodePath;
  }

  public App setSpace(String space) {
    this.space = space;
    return this;
  }

  public String getSpace() {
    return space;
  }

  public App setTelemetryExportDestinations(
      Collection<TelemetryExportDestination> telemetryExportDestinations) {
    this.telemetryExportDestinations = telemetryExportDestinations;
    return this;
  }

  public Collection<TelemetryExportDestination> getTelemetryExportDestinations() {
    return telemetryExportDestinations;
  }

  public App setThumbnailUrl(String thumbnailUrl) {
    this.thumbnailUrl = thumbnailUrl;
    return this;
  }

  public String getThumbnailUrl() {
    return thumbnailUrl;
  }

  public App setUpdateTime(String updateTime) {
    this.updateTime = updateTime;
    return this;
  }

  public String getUpdateTime() {
    return updateTime;
  }

  public App setUpdater(String updater) {
    this.updater = updater;
    return this;
  }

  public String getUpdater() {
    return updater;
  }

  public App setUrl(String url) {
    this.url = url;
    return this;
  }

  public String getUrl() {
    return url;
  }

  public App setUsagePolicyId(String usagePolicyId) {
    this.usagePolicyId = usagePolicyId;
    return this;
  }

  public String getUsagePolicyId() {
    return usagePolicyId;
  }

  public App setUserApiScopes(Collection<String> userApiScopes) {
    this.userApiScopes = userApiScopes;
    return this;
  }

  public Collection<String> getUserApiScopes() {
    return userApiScopes;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    App that = (App) o;
    return Objects.equals(activeDeployment, that.activeDeployment)
        && Objects.equals(appStatus, that.appStatus)
        && Objects.equals(budgetPolicyId, that.budgetPolicyId)
        && Objects.equals(computeMaxInstances, that.computeMaxInstances)
        && Objects.equals(computeMinInstances, that.computeMinInstances)
        && Objects.equals(computeSize, that.computeSize)
        && Objects.equals(computeStatus, that.computeStatus)
        && Objects.equals(computeType, that.computeType)
        && Objects.equals(createTime, that.createTime)
        && Objects.equals(creator, that.creator)
        && Objects.equals(defaultGitSource, that.defaultGitSource)
        && Objects.equals(defaultSourceCodePath, that.defaultSourceCodePath)
        && Objects.equals(description, that.description)
        && Objects.equals(effectiveBudgetPolicyId, that.effectiveBudgetPolicyId)
        && Objects.equals(effectiveComputeType, that.effectiveComputeType)
        && Objects.equals(effectiveResources, that.effectiveResources)
        && Objects.equals(effectiveUsagePolicyId, that.effectiveUsagePolicyId)
        && Objects.equals(effectiveUserApiScopes, that.effectiveUserApiScopes)
        && Objects.equals(forwardUserAccessToken, that.forwardUserAccessToken)
        && Objects.equals(gitRepository, that.gitRepository)
        && Objects.equals(gitSource, that.gitSource)
        && Objects.equals(id, that.id)
        && Objects.equals(name, that.name)
        && Objects.equals(oauth2AppClientId, that.oauth2AppClientId)
        && Objects.equals(oauth2AppIntegrationId, that.oauth2AppIntegrationId)
        && Objects.equals(pendingDeployment, that.pendingDeployment)
        && Objects.equals(resources, that.resources)
        && Objects.equals(servicePrincipalClientId, that.servicePrincipalClientId)
        && Objects.equals(servicePrincipalId, that.servicePrincipalId)
        && Objects.equals(servicePrincipalName, that.servicePrincipalName)
        && Objects.equals(sourceCodePath, that.sourceCodePath)
        && Objects.equals(space, that.space)
        && Objects.equals(telemetryExportDestinations, that.telemetryExportDestinations)
        && Objects.equals(thumbnailUrl, that.thumbnailUrl)
        && Objects.equals(updateTime, that.updateTime)
        && Objects.equals(updater, that.updater)
        && Objects.equals(url, that.url)
        && Objects.equals(usagePolicyId, that.usagePolicyId)
        && Objects.equals(userApiScopes, that.userApiScopes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        activeDeployment,
        appStatus,
        budgetPolicyId,
        computeMaxInstances,
        computeMinInstances,
        computeSize,
        computeStatus,
        computeType,
        createTime,
        creator,
        defaultGitSource,
        defaultSourceCodePath,
        description,
        effectiveBudgetPolicyId,
        effectiveComputeType,
        effectiveResources,
        effectiveUsagePolicyId,
        effectiveUserApiScopes,
        forwardUserAccessToken,
        gitRepository,
        gitSource,
        id,
        name,
        oauth2AppClientId,
        oauth2AppIntegrationId,
        pendingDeployment,
        resources,
        servicePrincipalClientId,
        servicePrincipalId,
        servicePrincipalName,
        sourceCodePath,
        space,
        telemetryExportDestinations,
        thumbnailUrl,
        updateTime,
        updater,
        url,
        usagePolicyId,
        userApiScopes);
  }

  @Override
  public String toString() {
    return new ToStringer(App.class)
        .add("activeDeployment", activeDeployment)
        .add("appStatus", appStatus)
        .add("budgetPolicyId", budgetPolicyId)
        .add("computeMaxInstances", computeMaxInstances)
        .add("computeMinInstances", computeMinInstances)
        .add("computeSize", computeSize)
        .add("computeStatus", computeStatus)
        .add("computeType", computeType)
        .add("createTime", createTime)
        .add("creator", creator)
        .add("defaultGitSource", defaultGitSource)
        .add("defaultSourceCodePath", defaultSourceCodePath)
        .add("description", description)
        .add("effectiveBudgetPolicyId", effectiveBudgetPolicyId)
        .add("effectiveComputeType", effectiveComputeType)
        .add("effectiveResources", effectiveResources)
        .add("effectiveUsagePolicyId", effectiveUsagePolicyId)
        .add("effectiveUserApiScopes", effectiveUserApiScopes)
        .add("forwardUserAccessToken", forwardUserAccessToken)
        .add("gitRepository", gitRepository)
        .add("gitSource", gitSource)
        .add("id", id)
        .add("name", name)
        .add("oauth2AppClientId", oauth2AppClientId)
        .add("oauth2AppIntegrationId", oauth2AppIntegrationId)
        .add("pendingDeployment", pendingDeployment)
        .add("resources", resources)
        .add("servicePrincipalClientId", servicePrincipalClientId)
        .add("servicePrincipalId", servicePrincipalId)
        .add("servicePrincipalName", servicePrincipalName)
        .add("sourceCodePath", sourceCodePath)
        .add("space", space)
        .add("telemetryExportDestinations", telemetryExportDestinations)
        .add("thumbnailUrl", thumbnailUrl)
        .add("updateTime", updateTime)
        .add("updater", updater)
        .add("url", url)
        .add("usagePolicyId", usagePolicyId)
        .add("userApiScopes", userApiScopes)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settingsv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * A setting and its value at the workspace or account scope. Each setting has one value type, so
 * one value field applies to it: a primitive wrapper (boolean_val, string_val or integer_val) or a
 * setting-specific message. The settings metadata endpoint reports the field each setting uses.
 * When updating a setting, set only the value field that matches its type. Responses return that
 * field with the value configured at this scope, if one is set, together with the matching
 * effective_* field, which holds the value in effect after Databricks applies account policies and
 * defaults.
 */
@Generated
public class Setting {
  /**
   * Setting value for aibi_dashboard_embedding_access_policy setting. This is the setting value set
   * by consumers, check effective_aibi_dashboard_embedding_access_policy for final setting value.
   */
  @JsonProperty("aibi_dashboard_embedding_access_policy")
  private AibiDashboardEmbeddingAccessPolicy aibiDashboardEmbeddingAccessPolicy;

  /**
   * Setting value for aibi_dashboard_embedding_approved_domains setting. This is the setting value
   * set by consumers, check effective_aibi_dashboard_embedding_approved_domains for final setting
   * value.
   */
  @JsonProperty("aibi_dashboard_embedding_approved_domains")
  private AibiDashboardEmbeddingApprovedDomains aibiDashboardEmbeddingApprovedDomains;

  /**
   * Setting value for allowed_apps_user_api_scopes setting. This is the setting value set by
   * consumers, check effective_allowed_apps_user_api_scopes for final setting value.
   */
  @JsonProperty("allowed_apps_user_api_scopes")
  private AllowedAppsUserApiScopesMessage allowedAppsUserApiScopes;

  /**
   * Setting value for automatic_cluster_update_workspace setting. This is the setting value set by
   * consumers, check effective_automatic_cluster_update_workspace for final setting value.
   */
  @JsonProperty("automatic_cluster_update_workspace")
  private ClusterAutoRestartMessage automaticClusterUpdateWorkspace;

  /**
   * Setting value for boolean type setting. This is the setting value set by consumers, check
   * effective_boolean_val for final setting value.
   */
  @JsonProperty("boolean_val")
  private BooleanMessage booleanVal;

  /**
   * Setting value for collaboration_platform_connectivity setting. This is the setting value set by
   * consumers, check effective_collaboration_platform_connectivity for final setting value.
   */
  @JsonProperty("collaboration_platform_connectivity")
  private CollaborationPlatformConnectivityMessage collaborationPlatformConnectivity;

  /**
   * Effective setting value for aibi_dashboard_embedding_access_policy setting. This is the final
   * effective value of setting. To set a value use aibi_dashboard_embedding_access_policy.
   */
  @JsonProperty("effective_aibi_dashboard_embedding_access_policy")
  private AibiDashboardEmbeddingAccessPolicy effectiveAibiDashboardEmbeddingAccessPolicy;

  /**
   * Effective setting value for aibi_dashboard_embedding_approved_domains setting. This is the
   * final effective value of setting. To set a value use aibi_dashboard_embedding_approved_domains.
   */
  @JsonProperty("effective_aibi_dashboard_embedding_approved_domains")
  private AibiDashboardEmbeddingApprovedDomains effectiveAibiDashboardEmbeddingApprovedDomains;

  /**
   * Effective setting value for allowed_apps_user_api_scopes setting. This is the final effective
   * value of setting. To set a value use allowed_apps_user_api_scopes.
   */
  @JsonProperty("effective_allowed_apps_user_api_scopes")
  private AllowedAppsUserApiScopesMessage effectiveAllowedAppsUserApiScopes;

  /**
   * Effective setting value for automatic_cluster_update_workspace setting. This is the final
   * effective value of setting. To set a value use automatic_cluster_update_workspace.
   */
  @JsonProperty("effective_automatic_cluster_update_workspace")
  private ClusterAutoRestartMessage effectiveAutomaticClusterUpdateWorkspace;

  /**
   * Effective setting value for boolean type setting. This is the final effective value of setting.
   * To set a value use boolean_val.
   */
  @JsonProperty("effective_boolean_val")
  private BooleanMessage effectiveBooleanVal;

  /**
   * Effective setting value for collaboration_platform_connectivity setting. This is the final
   * effective value of setting. To set a value use collaboration_platform_connectivity.
   */
  @JsonProperty("effective_collaboration_platform_connectivity")
  private CollaborationPlatformConnectivityMessage effectiveCollaborationPlatformConnectivity;

  /**
   * Effective setting value for integer type setting. This is the final effective value of setting.
   * To set a value use integer_val.
   */
  @JsonProperty("effective_integer_val")
  private IntegerMessage effectiveIntegerVal;

  /**
   * Effective setting value for operational_email_custom_recipient setting. This is the final
   * effective value of setting. To set a value use operational_email_custom_recipient.
   */
  @JsonProperty("effective_operational_email_custom_recipient")
  private OperationalEmailCustomRecipientMessage effectiveOperationalEmailCustomRecipient;

  /**
   * Effective setting value for personal_compute setting. This is the final effective value of
   * setting. To set a value use personal_compute.
   */
  @JsonProperty("effective_personal_compute")
  private PersonalComputeMessage effectivePersonalCompute;

  /** Evaluated Git folder allowlist permission. To set a value, use repo_allowlist_permission. */
  @JsonProperty("effective_repo_allowlist_permission")
  private ReposAllowListPermissionMessage effectiveRepoAllowlistPermission;

  /**
   * Effective setting value for restrict_workspace_admins setting. This is the final effective
   * value of setting. To set a value use restrict_workspace_admins.
   */
  @JsonProperty("effective_restrict_workspace_admins")
  private RestrictWorkspaceAdminsMessage effectiveRestrictWorkspaceAdmins;

  /**
   * Effective setting value for string type setting. This is the final effective value of setting.
   * To set a value use string_val.
   */
  @JsonProperty("effective_string_val")
  private StringMessage effectiveStringVal;

  /**
   * Effective setting value for the workspace_dashboard_theme setting. This is the final effective
   * value of the setting. To set a value, use workspace_dashboard_theme.
   */
  @JsonProperty("effective_workspace_dashboard_theme")
  private DashboardTheme effectiveWorkspaceDashboardTheme;

  /**
   * Effective setting value for workspace_label setting. This is the final effective value of
   * setting. To set a value use workspace_label.
   */
  @JsonProperty("effective_workspace_label")
  private WorkspaceLabelMessage effectiveWorkspaceLabel;

  /**
   * Setting value for integer type setting. This is the setting value set by consumers, check
   * effective_integer_val for final setting value.
   */
  @JsonProperty("integer_val")
  private IntegerMessage integerVal;

  /**
   * Name of the setting. The settings metadata endpoint lists the names available at each scope.
   */
  @JsonProperty("name")
  private String name;

  /**
   * Setting value for operational_email_custom_recipient setting. This is the setting value set by
   * consumers, check effective_operational_email_custom_recipient for final setting value.
   */
  @JsonProperty("operational_email_custom_recipient")
  private OperationalEmailCustomRecipientMessage operationalEmailCustomRecipient;

  /**
   * Setting value for personal_compute setting. This is the setting value set by consumers, check
   * effective_personal_compute for final setting value.
   */
  @JsonProperty("personal_compute")
  private PersonalComputeMessage personalCompute;

  /**
   * Saved Git folder allowlist permission. Check effective_repo_allowlist_permission for the
   * evaluated value.
   */
  @JsonProperty("repo_allowlist_permission")
  private ReposAllowListPermissionMessage repoAllowlistPermission;

  /**
   * Setting value for restrict_workspace_admins setting. This is the setting value set by
   * consumers, check effective_restrict_workspace_admins for final setting value.
   */
  @JsonProperty("restrict_workspace_admins")
  private RestrictWorkspaceAdminsMessage restrictWorkspaceAdmins;

  /**
   * Setting value for string type setting. This is the setting value set by consumers, check
   * effective_string_val for final setting value.
   */
  @JsonProperty("string_val")
  private StringMessage stringVal;

  /**
   * Setting value for the workspace_dashboard_theme setting. This is the setting value set by
   * consumers. Check effective_workspace_dashboard_theme for the final setting value.
   */
  @JsonProperty("workspace_dashboard_theme")
  private DashboardTheme workspaceDashboardTheme;

  /**
   * Setting value for workspace_label setting. This is the setting value set by consumers, check
   * effective_workspace_label for final setting value.
   */
  @JsonProperty("workspace_label")
  private WorkspaceLabelMessage workspaceLabel;

  public Setting setAibiDashboardEmbeddingAccessPolicy(
      AibiDashboardEmbeddingAccessPolicy aibiDashboardEmbeddingAccessPolicy) {
    this.aibiDashboardEmbeddingAccessPolicy = aibiDashboardEmbeddingAccessPolicy;
    return this;
  }

  public AibiDashboardEmbeddingAccessPolicy getAibiDashboardEmbeddingAccessPolicy() {
    return aibiDashboardEmbeddingAccessPolicy;
  }

  public Setting setAibiDashboardEmbeddingApprovedDomains(
      AibiDashboardEmbeddingApprovedDomains aibiDashboardEmbeddingApprovedDomains) {
    this.aibiDashboardEmbeddingApprovedDomains = aibiDashboardEmbeddingApprovedDomains;
    return this;
  }

  public AibiDashboardEmbeddingApprovedDomains getAibiDashboardEmbeddingApprovedDomains() {
    return aibiDashboardEmbeddingApprovedDomains;
  }

  public Setting setAllowedAppsUserApiScopes(
      AllowedAppsUserApiScopesMessage allowedAppsUserApiScopes) {
    this.allowedAppsUserApiScopes = allowedAppsUserApiScopes;
    return this;
  }

  public AllowedAppsUserApiScopesMessage getAllowedAppsUserApiScopes() {
    return allowedAppsUserApiScopes;
  }

  public Setting setAutomaticClusterUpdateWorkspace(
      ClusterAutoRestartMessage automaticClusterUpdateWorkspace) {
    this.automaticClusterUpdateWorkspace = automaticClusterUpdateWorkspace;
    return this;
  }

  public ClusterAutoRestartMessage getAutomaticClusterUpdateWorkspace() {
    return automaticClusterUpdateWorkspace;
  }

  public Setting setBooleanVal(BooleanMessage booleanVal) {
    this.booleanVal = booleanVal;
    return this;
  }

  public BooleanMessage getBooleanVal() {
    return booleanVal;
  }

  public Setting setCollaborationPlatformConnectivity(
      CollaborationPlatformConnectivityMessage collaborationPlatformConnectivity) {
    this.collaborationPlatformConnectivity = collaborationPlatformConnectivity;
    return this;
  }

  public CollaborationPlatformConnectivityMessage getCollaborationPlatformConnectivity() {
    return collaborationPlatformConnectivity;
  }

  public Setting setEffectiveAibiDashboardEmbeddingAccessPolicy(
      AibiDashboardEmbeddingAccessPolicy effectiveAibiDashboardEmbeddingAccessPolicy) {
    this.effectiveAibiDashboardEmbeddingAccessPolicy = effectiveAibiDashboardEmbeddingAccessPolicy;
    return this;
  }

  public AibiDashboardEmbeddingAccessPolicy getEffectiveAibiDashboardEmbeddingAccessPolicy() {
    return effectiveAibiDashboardEmbeddingAccessPolicy;
  }

  public Setting setEffectiveAibiDashboardEmbeddingApprovedDomains(
      AibiDashboardEmbeddingApprovedDomains effectiveAibiDashboardEmbeddingApprovedDomains) {
    this.effectiveAibiDashboardEmbeddingApprovedDomains =
        effectiveAibiDashboardEmbeddingApprovedDomains;
    return this;
  }

  public AibiDashboardEmbeddingApprovedDomains getEffectiveAibiDashboardEmbeddingApprovedDomains() {
    return effectiveAibiDashboardEmbeddingApprovedDomains;
  }

  public Setting setEffectiveAllowedAppsUserApiScopes(
      AllowedAppsUserApiScopesMessage effectiveAllowedAppsUserApiScopes) {
    this.effectiveAllowedAppsUserApiScopes = effectiveAllowedAppsUserApiScopes;
    return this;
  }

  public AllowedAppsUserApiScopesMessage getEffectiveAllowedAppsUserApiScopes() {
    return effectiveAllowedAppsUserApiScopes;
  }

  public Setting setEffectiveAutomaticClusterUpdateWorkspace(
      ClusterAutoRestartMessage effectiveAutomaticClusterUpdateWorkspace) {
    this.effectiveAutomaticClusterUpdateWorkspace = effectiveAutomaticClusterUpdateWorkspace;
    return this;
  }

  public ClusterAutoRestartMessage getEffectiveAutomaticClusterUpdateWorkspace() {
    return effectiveAutomaticClusterUpdateWorkspace;
  }

  public Setting setEffectiveBooleanVal(BooleanMessage effectiveBooleanVal) {
    this.effectiveBooleanVal = effectiveBooleanVal;
    return this;
  }

  public BooleanMessage getEffectiveBooleanVal() {
    return effectiveBooleanVal;
  }

  public Setting setEffectiveCollaborationPlatformConnectivity(
      CollaborationPlatformConnectivityMessage effectiveCollaborationPlatformConnectivity) {
    this.effectiveCollaborationPlatformConnectivity = effectiveCollaborationPlatformConnectivity;
    return this;
  }

  public CollaborationPlatformConnectivityMessage getEffectiveCollaborationPlatformConnectivity() {
    return effectiveCollaborationPlatformConnectivity;
  }

  public Setting setEffectiveIntegerVal(IntegerMessage effectiveIntegerVal) {
    this.effectiveIntegerVal = effectiveIntegerVal;
    return this;
  }

  public IntegerMessage getEffectiveIntegerVal() {
    return effectiveIntegerVal;
  }

  public Setting setEffectiveOperationalEmailCustomRecipient(
      OperationalEmailCustomRecipientMessage effectiveOperationalEmailCustomRecipient) {
    this.effectiveOperationalEmailCustomRecipient = effectiveOperationalEmailCustomRecipient;
    return this;
  }

  public OperationalEmailCustomRecipientMessage getEffectiveOperationalEmailCustomRecipient() {
    return effectiveOperationalEmailCustomRecipient;
  }

  public Setting setEffectivePersonalCompute(PersonalComputeMessage effectivePersonalCompute) {
    this.effectivePersonalCompute = effectivePersonalCompute;
    return this;
  }

  public PersonalComputeMessage getEffectivePersonalCompute() {
    return effectivePersonalCompute;
  }

  public Setting setEffectiveRepoAllowlistPermission(
      ReposAllowListPermissionMessage effectiveRepoAllowlistPermission) {
    this.effectiveRepoAllowlistPermission = effectiveRepoAllowlistPermission;
    return this;
  }

  public ReposAllowListPermissionMessage getEffectiveRepoAllowlistPermission() {
    return effectiveRepoAllowlistPermission;
  }

  public Setting setEffectiveRestrictWorkspaceAdmins(
      RestrictWorkspaceAdminsMessage effectiveRestrictWorkspaceAdmins) {
    this.effectiveRestrictWorkspaceAdmins = effectiveRestrictWorkspaceAdmins;
    return this;
  }

  public RestrictWorkspaceAdminsMessage getEffectiveRestrictWorkspaceAdmins() {
    return effectiveRestrictWorkspaceAdmins;
  }

  public Setting setEffectiveStringVal(StringMessage effectiveStringVal) {
    this.effectiveStringVal = effectiveStringVal;
    return this;
  }

  public StringMessage getEffectiveStringVal() {
    return effectiveStringVal;
  }

  public Setting setEffectiveWorkspaceDashboardTheme(
      DashboardTheme effectiveWorkspaceDashboardTheme) {
    this.effectiveWorkspaceDashboardTheme = effectiveWorkspaceDashboardTheme;
    return this;
  }

  public DashboardTheme getEffectiveWorkspaceDashboardTheme() {
    return effectiveWorkspaceDashboardTheme;
  }

  public Setting setEffectiveWorkspaceLabel(WorkspaceLabelMessage effectiveWorkspaceLabel) {
    this.effectiveWorkspaceLabel = effectiveWorkspaceLabel;
    return this;
  }

  public WorkspaceLabelMessage getEffectiveWorkspaceLabel() {
    return effectiveWorkspaceLabel;
  }

  public Setting setIntegerVal(IntegerMessage integerVal) {
    this.integerVal = integerVal;
    return this;
  }

  public IntegerMessage getIntegerVal() {
    return integerVal;
  }

  public Setting setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public Setting setOperationalEmailCustomRecipient(
      OperationalEmailCustomRecipientMessage operationalEmailCustomRecipient) {
    this.operationalEmailCustomRecipient = operationalEmailCustomRecipient;
    return this;
  }

  public OperationalEmailCustomRecipientMessage getOperationalEmailCustomRecipient() {
    return operationalEmailCustomRecipient;
  }

  public Setting setPersonalCompute(PersonalComputeMessage personalCompute) {
    this.personalCompute = personalCompute;
    return this;
  }

  public PersonalComputeMessage getPersonalCompute() {
    return personalCompute;
  }

  public Setting setRepoAllowlistPermission(
      ReposAllowListPermissionMessage repoAllowlistPermission) {
    this.repoAllowlistPermission = repoAllowlistPermission;
    return this;
  }

  public ReposAllowListPermissionMessage getRepoAllowlistPermission() {
    return repoAllowlistPermission;
  }

  public Setting setRestrictWorkspaceAdmins(
      RestrictWorkspaceAdminsMessage restrictWorkspaceAdmins) {
    this.restrictWorkspaceAdmins = restrictWorkspaceAdmins;
    return this;
  }

  public RestrictWorkspaceAdminsMessage getRestrictWorkspaceAdmins() {
    return restrictWorkspaceAdmins;
  }

  public Setting setStringVal(StringMessage stringVal) {
    this.stringVal = stringVal;
    return this;
  }

  public StringMessage getStringVal() {
    return stringVal;
  }

  public Setting setWorkspaceDashboardTheme(DashboardTheme workspaceDashboardTheme) {
    this.workspaceDashboardTheme = workspaceDashboardTheme;
    return this;
  }

  public DashboardTheme getWorkspaceDashboardTheme() {
    return workspaceDashboardTheme;
  }

  public Setting setWorkspaceLabel(WorkspaceLabelMessage workspaceLabel) {
    this.workspaceLabel = workspaceLabel;
    return this;
  }

  public WorkspaceLabelMessage getWorkspaceLabel() {
    return workspaceLabel;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Setting that = (Setting) o;
    return Objects.equals(
            aibiDashboardEmbeddingAccessPolicy, that.aibiDashboardEmbeddingAccessPolicy)
        && Objects.equals(
            aibiDashboardEmbeddingApprovedDomains, that.aibiDashboardEmbeddingApprovedDomains)
        && Objects.equals(allowedAppsUserApiScopes, that.allowedAppsUserApiScopes)
        && Objects.equals(automaticClusterUpdateWorkspace, that.automaticClusterUpdateWorkspace)
        && Objects.equals(booleanVal, that.booleanVal)
        && Objects.equals(collaborationPlatformConnectivity, that.collaborationPlatformConnectivity)
        && Objects.equals(
            effectiveAibiDashboardEmbeddingAccessPolicy,
            that.effectiveAibiDashboardEmbeddingAccessPolicy)
        && Objects.equals(
            effectiveAibiDashboardEmbeddingApprovedDomains,
            that.effectiveAibiDashboardEmbeddingApprovedDomains)
        && Objects.equals(effectiveAllowedAppsUserApiScopes, that.effectiveAllowedAppsUserApiScopes)
        && Objects.equals(
            effectiveAutomaticClusterUpdateWorkspace, that.effectiveAutomaticClusterUpdateWorkspace)
        && Objects.equals(effectiveBooleanVal, that.effectiveBooleanVal)
        && Objects.equals(
            effectiveCollaborationPlatformConnectivity,
            that.effectiveCollaborationPlatformConnectivity)
        && Objects.equals(effectiveIntegerVal, that.effectiveIntegerVal)
        && Objects.equals(
            effectiveOperationalEmailCustomRecipient, that.effectiveOperationalEmailCustomRecipient)
        && Objects.equals(effectivePersonalCompute, that.effectivePersonalCompute)
        && Objects.equals(effectiveRepoAllowlistPermission, that.effectiveRepoAllowlistPermission)
        && Objects.equals(effectiveRestrictWorkspaceAdmins, that.effectiveRestrictWorkspaceAdmins)
        && Objects.equals(effectiveStringVal, that.effectiveStringVal)
        && Objects.equals(effectiveWorkspaceDashboardTheme, that.effectiveWorkspaceDashboardTheme)
        && Objects.equals(effectiveWorkspaceLabel, that.effectiveWorkspaceLabel)
        && Objects.equals(integerVal, that.integerVal)
        && Objects.equals(name, that.name)
        && Objects.equals(operationalEmailCustomRecipient, that.operationalEmailCustomRecipient)
        && Objects.equals(personalCompute, that.personalCompute)
        && Objects.equals(repoAllowlistPermission, that.repoAllowlistPermission)
        && Objects.equals(restrictWorkspaceAdmins, that.restrictWorkspaceAdmins)
        && Objects.equals(stringVal, that.stringVal)
        && Objects.equals(workspaceDashboardTheme, that.workspaceDashboardTheme)
        && Objects.equals(workspaceLabel, that.workspaceLabel);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        aibiDashboardEmbeddingAccessPolicy,
        aibiDashboardEmbeddingApprovedDomains,
        allowedAppsUserApiScopes,
        automaticClusterUpdateWorkspace,
        booleanVal,
        collaborationPlatformConnectivity,
        effectiveAibiDashboardEmbeddingAccessPolicy,
        effectiveAibiDashboardEmbeddingApprovedDomains,
        effectiveAllowedAppsUserApiScopes,
        effectiveAutomaticClusterUpdateWorkspace,
        effectiveBooleanVal,
        effectiveCollaborationPlatformConnectivity,
        effectiveIntegerVal,
        effectiveOperationalEmailCustomRecipient,
        effectivePersonalCompute,
        effectiveRepoAllowlistPermission,
        effectiveRestrictWorkspaceAdmins,
        effectiveStringVal,
        effectiveWorkspaceDashboardTheme,
        effectiveWorkspaceLabel,
        integerVal,
        name,
        operationalEmailCustomRecipient,
        personalCompute,
        repoAllowlistPermission,
        restrictWorkspaceAdmins,
        stringVal,
        workspaceDashboardTheme,
        workspaceLabel);
  }

  @Override
  public String toString() {
    return new ToStringer(Setting.class)
        .add("aibiDashboardEmbeddingAccessPolicy", aibiDashboardEmbeddingAccessPolicy)
        .add("aibiDashboardEmbeddingApprovedDomains", aibiDashboardEmbeddingApprovedDomains)
        .add("allowedAppsUserApiScopes", allowedAppsUserApiScopes)
        .add("automaticClusterUpdateWorkspace", automaticClusterUpdateWorkspace)
        .add("booleanVal", booleanVal)
        .add("collaborationPlatformConnectivity", collaborationPlatformConnectivity)
        .add(
            "effectiveAibiDashboardEmbeddingAccessPolicy",
            effectiveAibiDashboardEmbeddingAccessPolicy)
        .add(
            "effectiveAibiDashboardEmbeddingApprovedDomains",
            effectiveAibiDashboardEmbeddingApprovedDomains)
        .add("effectiveAllowedAppsUserApiScopes", effectiveAllowedAppsUserApiScopes)
        .add("effectiveAutomaticClusterUpdateWorkspace", effectiveAutomaticClusterUpdateWorkspace)
        .add("effectiveBooleanVal", effectiveBooleanVal)
        .add(
            "effectiveCollaborationPlatformConnectivity",
            effectiveCollaborationPlatformConnectivity)
        .add("effectiveIntegerVal", effectiveIntegerVal)
        .add("effectiveOperationalEmailCustomRecipient", effectiveOperationalEmailCustomRecipient)
        .add("effectivePersonalCompute", effectivePersonalCompute)
        .add("effectiveRepoAllowlistPermission", effectiveRepoAllowlistPermission)
        .add("effectiveRestrictWorkspaceAdmins", effectiveRestrictWorkspaceAdmins)
        .add("effectiveStringVal", effectiveStringVal)
        .add("effectiveWorkspaceDashboardTheme", effectiveWorkspaceDashboardTheme)
        .add("effectiveWorkspaceLabel", effectiveWorkspaceLabel)
        .add("integerVal", integerVal)
        .add("name", name)
        .add("operationalEmailCustomRecipient", operationalEmailCustomRecipient)
        .add("personalCompute", personalCompute)
        .add("repoAllowlistPermission", repoAllowlistPermission)
        .add("restrictWorkspaceAdmins", restrictWorkspaceAdmins)
        .add("stringVal", stringVal)
        .add("workspaceDashboardTheme", workspaceDashboardTheme)
        .add("workspaceLabel", workspaceLabel)
        .toString();
  }
}

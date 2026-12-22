// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Objects;

/**
 * Genie ZeroOps Agents run in the background to maintain jobs and other Databricks resources. They
 * discover issues, investigate root causes, and propose fixes to keep data and AI assets healthy.
 *
 * <p>A ZeroOps Agent defines which assets to monitor, which identity to use when investigating
 * issues, and other maintenance settings.
 */
@Generated
public class ZeroOpsAgent {
  /**
   * Configures automatic maintenance. This field must be explicitly set.
   *
   * <p>Automatic maintenance is coming soon. `BASIC_RETRY_ONLY` will not trigger retries yet.
   */
  @JsonProperty("automatic_maintenance")
  private ZeroOpsAgentAutomaticMaintenance automaticMaintenance;

  /** Time the agent was created, in UTC. */
  @JsonProperty("create_time")
  private Timestamp createTime;

  /**
   * Path to a workspace file containing custom instructions for the agent.
   *
   * <p>Custom instructions may contain guidance for the agent, such as "Treat failures in
   * development jobs as low priority."
   *
   * <p>Paths must start with `/Workspace/`, for example, `/Workspace/Shared/zero_ops`. Backslashes
   * and `.` or `..` path segments are not supported.
   */
  @JsonProperty("custom_instructions_path")
  private String customInstructionsPath;

  /** User-provided description of the agent, at most 1,024 Unicode characters. May be empty. */
  @JsonProperty("description")
  private String description;

  /**
   * User-provided display name for the agent, between 1 and 63 Unicode characters. Must not be
   * blank. Does not need to be unique. May be unset on existing agents.
   */
  @JsonProperty("display_name")
  private String displayName;

  /**
   * The agent's immutable resource name, in the format `agents/{zero_ops_agent_id}`. Ignored when
   * creating an agent; identifies the agent when updating it.
   */
  @JsonProperty("name")
  private String name;

  /**
   * Controls whether the agent investigates new issues. When unspecified, the behavior defaults to
   * `UNPAUSED`. If the agent was previously unpaused, pausing it does not automatically disable
   * data quality monitoring for referenced schemas.
   */
  @JsonProperty("pause_status")
  private ZeroOpsAgentPauseStatus pauseStatus;

  /**
   * The identity used to investigate issues. Create requests and update requests that change this
   * field must set it to the caller or to a service principal for which the caller has the
   * `CAN_USE` permission. Update requests that resend the unchanged identity don't require this
   * permission.
   *
   * <p>The agent can monitor assets and query data only if the `run_as` identity can access them.
   */
  @JsonProperty("run_as")
  private ExecutionIdentity runAs;

  /**
   * Rules defining which assets the agent monitors. If the scope is omitted or its inclusion list
   * is empty, the agent does not monitor any assets. When determining the scope, all "include"
   * rules are applied first, and then all "exclude" rules are applied afterwards.
   */
  @JsonProperty("scope")
  private ZeroOpsAgentScope scope;

  /** Time the agent configuration last changed, in UTC. */
  @JsonProperty("update_time")
  private Timestamp updateTime;

  public ZeroOpsAgent setAutomaticMaintenance(
      ZeroOpsAgentAutomaticMaintenance automaticMaintenance) {
    this.automaticMaintenance = automaticMaintenance;
    return this;
  }

  public ZeroOpsAgentAutomaticMaintenance getAutomaticMaintenance() {
    return automaticMaintenance;
  }

  public ZeroOpsAgent setCreateTime(Timestamp createTime) {
    this.createTime = createTime;
    return this;
  }

  public Timestamp getCreateTime() {
    return createTime;
  }

  public ZeroOpsAgent setCustomInstructionsPath(String customInstructionsPath) {
    this.customInstructionsPath = customInstructionsPath;
    return this;
  }

  public String getCustomInstructionsPath() {
    return customInstructionsPath;
  }

  public ZeroOpsAgent setDescription(String description) {
    this.description = description;
    return this;
  }

  public String getDescription() {
    return description;
  }

  public ZeroOpsAgent setDisplayName(String displayName) {
    this.displayName = displayName;
    return this;
  }

  public String getDisplayName() {
    return displayName;
  }

  public ZeroOpsAgent setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public ZeroOpsAgent setPauseStatus(ZeroOpsAgentPauseStatus pauseStatus) {
    this.pauseStatus = pauseStatus;
    return this;
  }

  public ZeroOpsAgentPauseStatus getPauseStatus() {
    return pauseStatus;
  }

  public ZeroOpsAgent setRunAs(ExecutionIdentity runAs) {
    this.runAs = runAs;
    return this;
  }

  public ExecutionIdentity getRunAs() {
    return runAs;
  }

  public ZeroOpsAgent setScope(ZeroOpsAgentScope scope) {
    this.scope = scope;
    return this;
  }

  public ZeroOpsAgentScope getScope() {
    return scope;
  }

  public ZeroOpsAgent setUpdateTime(Timestamp updateTime) {
    this.updateTime = updateTime;
    return this;
  }

  public Timestamp getUpdateTime() {
    return updateTime;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ZeroOpsAgent that = (ZeroOpsAgent) o;
    return Objects.equals(automaticMaintenance, that.automaticMaintenance)
        && Objects.equals(createTime, that.createTime)
        && Objects.equals(customInstructionsPath, that.customInstructionsPath)
        && Objects.equals(description, that.description)
        && Objects.equals(displayName, that.displayName)
        && Objects.equals(name, that.name)
        && Objects.equals(pauseStatus, that.pauseStatus)
        && Objects.equals(runAs, that.runAs)
        && Objects.equals(scope, that.scope)
        && Objects.equals(updateTime, that.updateTime);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        automaticMaintenance,
        createTime,
        customInstructionsPath,
        description,
        displayName,
        name,
        pauseStatus,
        runAs,
        scope,
        updateTime);
  }

  @Override
  public String toString() {
    return new ToStringer(ZeroOpsAgent.class)
        .add("automaticMaintenance", automaticMaintenance)
        .add("createTime", createTime)
        .add("customInstructionsPath", customInstructionsPath)
        .add("description", description)
        .add("displayName", displayName)
        .add("name", name)
        .add("pauseStatus", pauseStatus)
        .add("runAs", runAs)
        .add("scope", scope)
        .add("updateTime", updateTime)
        .toString();
  }
}

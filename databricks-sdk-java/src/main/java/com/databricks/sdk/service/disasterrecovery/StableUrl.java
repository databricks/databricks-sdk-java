// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.disasterrecovery;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * A stable URL provides a failover-aware endpoint for accessing a workspace. Its lifecycle is
 * independent of any failover group.
 */
@Generated
public class StableUrl {
  /**
   * The workspace this stable URL currently routes to. Set to `initial_workspace_id` at creation,
   * advanced to the failover group's primary while attached (including across a failover), and
   * preserved when the stable URL is detached from its failover group. Read this to see where an
   * unattached stable URL points: after a failover followed by a detach it reflects the
   * post-failover primary, not `initial_workspace_id`.
   */
  @JsonProperty("effective_workspace_id")
  private String effectiveWorkspaceId;

  /**
   * Fully qualified resource name of the FailoverGroup this stable URL is currently linked to, in
   * the format `accounts/{account_id}/failover-groups/{failover_group_id}`. Empty when the stable
   * URL is not attached to any failover group.
   */
  @JsonProperty("failover_group_name")
  private String failoverGroupName;

  /**
   * The workspace this stable URL is initially bound to. Used only in Create requests to associate
   * the stable URL with a workspace. Not returned in responses.
   */
  @JsonProperty("initial_workspace_id")
  private String initialWorkspaceId;

  /**
   * Fully qualified resource name. Format: accounts/{account_id}/stable-urls/{stable_url_id}. The
   * server builds the name from `stable_url_id` on create and ignores any value set in the create
   * request.
   */
  @JsonProperty("name")
  private String name;

  /**
   * The stable workspace ID for this stable URL. Generated on creation and immutable thereafter;
   * identifies the URL across failovers and is the same value embedded in the `url` (as the `w=`
   * query parameter for SPOG URLs, or in the `conn-<id>` hostname for Private-Link URLs).
   */
  @JsonProperty("stable_workspace_id")
  private String stableWorkspaceId;

  /**
   * The stable URL endpoint. Generated on creation and immutable thereafter. For non-Private-Link
   * workspaces this is `https://<spog_host>/?w=<connection_id>`. For Private-Link workspaces this
   * is the per-connection hostname.
   */
  @JsonProperty("url")
  private String url;

  public StableUrl setEffectiveWorkspaceId(String effectiveWorkspaceId) {
    this.effectiveWorkspaceId = effectiveWorkspaceId;
    return this;
  }

  public String getEffectiveWorkspaceId() {
    return effectiveWorkspaceId;
  }

  public StableUrl setFailoverGroupName(String failoverGroupName) {
    this.failoverGroupName = failoverGroupName;
    return this;
  }

  public String getFailoverGroupName() {
    return failoverGroupName;
  }

  public StableUrl setInitialWorkspaceId(String initialWorkspaceId) {
    this.initialWorkspaceId = initialWorkspaceId;
    return this;
  }

  public String getInitialWorkspaceId() {
    return initialWorkspaceId;
  }

  public StableUrl setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public StableUrl setStableWorkspaceId(String stableWorkspaceId) {
    this.stableWorkspaceId = stableWorkspaceId;
    return this;
  }

  public String getStableWorkspaceId() {
    return stableWorkspaceId;
  }

  public StableUrl setUrl(String url) {
    this.url = url;
    return this;
  }

  public String getUrl() {
    return url;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    StableUrl that = (StableUrl) o;
    return Objects.equals(effectiveWorkspaceId, that.effectiveWorkspaceId)
        && Objects.equals(failoverGroupName, that.failoverGroupName)
        && Objects.equals(initialWorkspaceId, that.initialWorkspaceId)
        && Objects.equals(name, that.name)
        && Objects.equals(stableWorkspaceId, that.stableWorkspaceId)
        && Objects.equals(url, that.url);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        effectiveWorkspaceId, failoverGroupName, initialWorkspaceId, name, stableWorkspaceId, url);
  }

  @Override
  public String toString() {
    return new ToStringer(StableUrl.class)
        .add("effectiveWorkspaceId", effectiveWorkspaceId)
        .add("failoverGroupName", failoverGroupName)
        .add("initialWorkspaceId", initialWorkspaceId)
        .add("name", name)
        .add("stableWorkspaceId", stableWorkspaceId)
        .add("url", url)
        .toString();
  }
}

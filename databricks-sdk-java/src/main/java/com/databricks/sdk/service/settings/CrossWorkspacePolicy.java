// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Cross-workspace controls for the workspaces bound to this account network policy. */
@Generated
public class CrossWorkspacePolicy {
  /**
   * Rules that allow cross-workspace traffic in RESTRICTED_ACCESS mode. COMPATIBILITY_MODE accepts
   * only the rule that Databricks creates when it migrates the workspace destinations previously
   * allowed for egress, which keeps those destinations reachable.
   */
  @JsonProperty("allow_rules")
  private Collection<CrossWorkspacePolicyCrossWorkspaceRule> allowRules;

  /** Evaluated at ingress only, before allow rules. */
  @JsonProperty("deny_rules")
  private Collection<CrossWorkspacePolicyCrossWorkspaceRule> denyRules;

  /** One mode for ingress and egress. Absent or unspecified means compatibility mode. */
  @JsonProperty("restriction_mode")
  private CrossWorkspacePolicyRestrictionMode restrictionMode;

  public CrossWorkspacePolicy setAllowRules(
      Collection<CrossWorkspacePolicyCrossWorkspaceRule> allowRules) {
    this.allowRules = allowRules;
    return this;
  }

  public Collection<CrossWorkspacePolicyCrossWorkspaceRule> getAllowRules() {
    return allowRules;
  }

  public CrossWorkspacePolicy setDenyRules(
      Collection<CrossWorkspacePolicyCrossWorkspaceRule> denyRules) {
    this.denyRules = denyRules;
    return this;
  }

  public Collection<CrossWorkspacePolicyCrossWorkspaceRule> getDenyRules() {
    return denyRules;
  }

  public CrossWorkspacePolicy setRestrictionMode(
      CrossWorkspacePolicyRestrictionMode restrictionMode) {
    this.restrictionMode = restrictionMode;
    return this;
  }

  public CrossWorkspacePolicyRestrictionMode getRestrictionMode() {
    return restrictionMode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CrossWorkspacePolicy that = (CrossWorkspacePolicy) o;
    return Objects.equals(allowRules, that.allowRules)
        && Objects.equals(denyRules, that.denyRules)
        && Objects.equals(restrictionMode, that.restrictionMode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(allowRules, denyRules, restrictionMode);
  }

  @Override
  public String toString() {
    return new ToStringer(CrossWorkspacePolicy.class)
        .add("allowRules", allowRules)
        .add("denyRules", denyRules)
        .add("restrictionMode", restrictionMode)
        .toString();
  }
}

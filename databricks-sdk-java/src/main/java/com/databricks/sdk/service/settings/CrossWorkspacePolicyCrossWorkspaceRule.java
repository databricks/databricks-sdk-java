// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Matches a directed source-to-destination relationship with optional ingress constraints. */
@Generated
public class CrossWorkspacePolicyCrossWorkspaceRule {
  /** Principal constraint, evaluated only at ingress. */
  @JsonProperty("authentication")
  private CustomerFacingIngressNetworkPolicyAuthentication authentication;

  /** API constraint, evaluated only at ingress. */
  @JsonProperty("destination_scope")
  private CustomerFacingIngressNetworkPolicyRequestDestination destinationScope;

  /** Destination workspaces to which the rule applies. */
  @JsonProperty("destination_workspaces")
  private CrossWorkspacePolicyDestinationWorkspaces destinationWorkspaces;

  /** Optional label identifying the rule in policy logs. */
  @JsonProperty("label")
  private String label;

  /** Source workspaces to which the rule applies. */
  @JsonProperty("source_workspaces")
  private CrossWorkspacePolicySourceWorkspaces sourceWorkspaces;

  public CrossWorkspacePolicyCrossWorkspaceRule setAuthentication(
      CustomerFacingIngressNetworkPolicyAuthentication authentication) {
    this.authentication = authentication;
    return this;
  }

  public CustomerFacingIngressNetworkPolicyAuthentication getAuthentication() {
    return authentication;
  }

  public CrossWorkspacePolicyCrossWorkspaceRule setDestinationScope(
      CustomerFacingIngressNetworkPolicyRequestDestination destinationScope) {
    this.destinationScope = destinationScope;
    return this;
  }

  public CustomerFacingIngressNetworkPolicyRequestDestination getDestinationScope() {
    return destinationScope;
  }

  public CrossWorkspacePolicyCrossWorkspaceRule setDestinationWorkspaces(
      CrossWorkspacePolicyDestinationWorkspaces destinationWorkspaces) {
    this.destinationWorkspaces = destinationWorkspaces;
    return this;
  }

  public CrossWorkspacePolicyDestinationWorkspaces getDestinationWorkspaces() {
    return destinationWorkspaces;
  }

  public CrossWorkspacePolicyCrossWorkspaceRule setLabel(String label) {
    this.label = label;
    return this;
  }

  public String getLabel() {
    return label;
  }

  public CrossWorkspacePolicyCrossWorkspaceRule setSourceWorkspaces(
      CrossWorkspacePolicySourceWorkspaces sourceWorkspaces) {
    this.sourceWorkspaces = sourceWorkspaces;
    return this;
  }

  public CrossWorkspacePolicySourceWorkspaces getSourceWorkspaces() {
    return sourceWorkspaces;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CrossWorkspacePolicyCrossWorkspaceRule that = (CrossWorkspacePolicyCrossWorkspaceRule) o;
    return Objects.equals(authentication, that.authentication)
        && Objects.equals(destinationScope, that.destinationScope)
        && Objects.equals(destinationWorkspaces, that.destinationWorkspaces)
        && Objects.equals(label, that.label)
        && Objects.equals(sourceWorkspaces, that.sourceWorkspaces);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        authentication, destinationScope, destinationWorkspaces, label, sourceWorkspaces);
  }

  @Override
  public String toString() {
    return new ToStringer(CrossWorkspacePolicyCrossWorkspaceRule.class)
        .add("authentication", authentication)
        .add("destinationScope", destinationScope)
        .add("destinationWorkspaces", destinationWorkspaces)
        .add("label", label)
        .add("sourceWorkspaces", sourceWorkspaces)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Selects the destination workspaces matched by a rule. */
@Generated
public class CrossWorkspacePolicyDestinationWorkspaces {
  /** Match all destination workspaces. Must be true when selected. */
  @JsonProperty("all_workspaces")
  private Boolean allWorkspaces;

  /** Match workspaces currently bound to this policy. Must be true when selected. */
  @JsonProperty("attached_workspaces")
  private Boolean attachedWorkspaces;

  /** Match an explicit list of destination workspaces. */
  @JsonProperty("selected_workspaces")
  private CrossWorkspacePolicyWorkspaceIdList selectedWorkspaces;

  public CrossWorkspacePolicyDestinationWorkspaces setAllWorkspaces(Boolean allWorkspaces) {
    this.allWorkspaces = allWorkspaces;
    return this;
  }

  public Boolean getAllWorkspaces() {
    return allWorkspaces;
  }

  public CrossWorkspacePolicyDestinationWorkspaces setAttachedWorkspaces(
      Boolean attachedWorkspaces) {
    this.attachedWorkspaces = attachedWorkspaces;
    return this;
  }

  public Boolean getAttachedWorkspaces() {
    return attachedWorkspaces;
  }

  public CrossWorkspacePolicyDestinationWorkspaces setSelectedWorkspaces(
      CrossWorkspacePolicyWorkspaceIdList selectedWorkspaces) {
    this.selectedWorkspaces = selectedWorkspaces;
    return this;
  }

  public CrossWorkspacePolicyWorkspaceIdList getSelectedWorkspaces() {
    return selectedWorkspaces;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CrossWorkspacePolicyDestinationWorkspaces that = (CrossWorkspacePolicyDestinationWorkspaces) o;
    return Objects.equals(allWorkspaces, that.allWorkspaces)
        && Objects.equals(attachedWorkspaces, that.attachedWorkspaces)
        && Objects.equals(selectedWorkspaces, that.selectedWorkspaces);
  }

  @Override
  public int hashCode() {
    return Objects.hash(allWorkspaces, attachedWorkspaces, selectedWorkspaces);
  }

  @Override
  public String toString() {
    return new ToStringer(CrossWorkspacePolicyDestinationWorkspaces.class)
        .add("allWorkspaces", allWorkspaces)
        .add("attachedWorkspaces", attachedWorkspaces)
        .add("selectedWorkspaces", selectedWorkspaces)
        .toString();
  }
}

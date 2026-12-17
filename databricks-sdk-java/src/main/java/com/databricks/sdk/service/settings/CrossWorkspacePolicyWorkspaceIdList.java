// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** An explicit list of workspace IDs selected by a rule. */
@Generated
public class CrossWorkspacePolicyWorkspaceIdList {
  /** Workspace IDs selected by this rule. */
  @JsonProperty("workspace_ids")
  private Collection<Long> workspaceIds;

  public CrossWorkspacePolicyWorkspaceIdList setWorkspaceIds(Collection<Long> workspaceIds) {
    this.workspaceIds = workspaceIds;
    return this;
  }

  public Collection<Long> getWorkspaceIds() {
    return workspaceIds;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CrossWorkspacePolicyWorkspaceIdList that = (CrossWorkspacePolicyWorkspaceIdList) o;
    return Objects.equals(workspaceIds, that.workspaceIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(workspaceIds);
  }

  @Override
  public String toString() {
    return new ToStringer(CrossWorkspacePolicyWorkspaceIdList.class)
        .add("workspaceIds", workspaceIds)
        .toString();
  }
}

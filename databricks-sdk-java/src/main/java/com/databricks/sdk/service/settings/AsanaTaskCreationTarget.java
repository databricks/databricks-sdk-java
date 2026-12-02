// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Asana project that an Asana destination adds a task to for each notification. The task's title
 * and notes are derived from the notification.
 */
@Generated
public class AsanaTaskCreationTarget {
  /** Numeric ID of the Asana project. */
  @JsonProperty("project_gid")
  private String projectGid;

  public AsanaTaskCreationTarget setProjectGid(String projectGid) {
    this.projectGid = projectGid;
    return this;
  }

  public String getProjectGid() {
    return projectGid;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AsanaTaskCreationTarget that = (AsanaTaskCreationTarget) o;
    return Objects.equals(projectGid, that.projectGid);
  }

  @Override
  public int hashCode() {
    return Objects.hash(projectGid);
  }

  @Override
  public String toString() {
    return new ToStringer(AsanaTaskCreationTarget.class).add("projectGid", projectGid).toString();
  }
}

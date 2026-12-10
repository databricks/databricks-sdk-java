// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.workspacefilesv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Additional metadata about a directory. */
@Generated
public class ObjectInfoDirectoryInfo {
  /**
   * Whether the directory is a Git folder, whose contents are version-controlled by a remote Git
   * repository.
   */
  @JsonProperty("is_git_folder")
  private Boolean isGitFolder;

  public ObjectInfoDirectoryInfo setIsGitFolder(Boolean isGitFolder) {
    this.isGitFolder = isGitFolder;
    return this;
  }

  public Boolean getIsGitFolder() {
    return isGitFolder;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ObjectInfoDirectoryInfo that = (ObjectInfoDirectoryInfo) o;
    return Objects.equals(isGitFolder, that.isGitFolder);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isGitFolder);
  }

  @Override
  public String toString() {
    return new ToStringer(ObjectInfoDirectoryInfo.class).add("isGitFolder", isGitFolder).toString();
  }
}

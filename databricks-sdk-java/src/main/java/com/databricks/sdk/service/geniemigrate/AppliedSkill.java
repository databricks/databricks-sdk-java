// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.geniemigrate;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A custom skill file that was read during the source file's conversion. */
@Generated
public class AppliedSkill {
  /**
   * The workspace path of the skill file. For example,
   * `/Workspace/Users/someone@example.com/.assistant/skills/my-skill/SKILL.md`.
   */
  @JsonProperty("path")
  private String path;

  public AppliedSkill setPath(String path) {
    this.path = path;
    return this;
  }

  public String getPath() {
    return path;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AppliedSkill that = (AppliedSkill) o;
    return Objects.equals(path, that.path);
  }

  @Override
  public int hashCode() {
    return Objects.hash(path);
  }

  @Override
  public String toString() {
    return new ToStringer(AppliedSkill.class).add("path", path).toString();
  }
}

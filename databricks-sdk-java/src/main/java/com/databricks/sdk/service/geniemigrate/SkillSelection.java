// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.geniemigrate;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** How a conversion chooses custom skills. */
@Generated
public class SkillSelection {
  /** Defaults to automatic discovery. `paths` must be empty unless the mode is `EXPLICIT`. */
  @JsonProperty("mode")
  private SkillSelectionMode mode;

  /**
   * Custom skills to use in `EXPLICIT` mode, as workspace paths of skill folders. Each folder must
   * contain a `SKILL.md` file and be directly inside a skills folder, such as
   * `<home>/.assistant/skills` or `/Workspace/.assistant/skills`. At most 10 paths. An empty list
   * selects no custom skills.
   */
  @JsonProperty("paths")
  private Collection<String> paths;

  public SkillSelection setMode(SkillSelectionMode mode) {
    this.mode = mode;
    return this;
  }

  public SkillSelectionMode getMode() {
    return mode;
  }

  public SkillSelection setPaths(Collection<String> paths) {
    this.paths = paths;
    return this;
  }

  public Collection<String> getPaths() {
    return paths;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    SkillSelection that = (SkillSelection) o;
    return Objects.equals(mode, that.mode) && Objects.equals(paths, that.paths);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mode, paths);
  }

  @Override
  public String toString() {
    return new ToStringer(SkillSelection.class).add("mode", mode).add("paths", paths).toString();
  }
}

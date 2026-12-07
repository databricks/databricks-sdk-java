// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.geniemigrate;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** The request to convert files of a migration project. */
@Generated
public class ConvertProjectFilesRequest {
  /**
   * The files to convert, 1 to 500 per request, in the format
   * `projects/{project_id}/files/{file_id}`. For example, `projects/123/files/789`. All files must
   * belong to `parent`.
   */
  @JsonProperty("names")
  private Collection<String> names;

  /**
   * The resource name of the project whose files to convert, in the format `projects/{project_id}`.
   * For example, `projects/123`.
   */
  @JsonIgnore private String parent;

  /**
   * Which custom skills the conversion uses. Omit it to discover skills automatically. To use only
   * specific skills, or none, set `mode` to `EXPLICIT` and list the skill folders in `paths`.
   */
  @JsonProperty("skill_selection")
  private SkillSelection skillSelection;

  /**
   * Whether to convert each selected file from scratch instead of continuing from its previous
   * results (changes, to-do items, blockers, and notes). Supported only for SQL-source projects
   * with target framework `TARGET_FRAMEWORK_SQL` or `TARGET_FRAMEWORK_PYSPARK`. Defaults to
   * `false`.
   */
  @JsonProperty("start_over")
  private Boolean startOver;

  public ConvertProjectFilesRequest setNames(Collection<String> names) {
    this.names = names;
    return this;
  }

  public Collection<String> getNames() {
    return names;
  }

  public ConvertProjectFilesRequest setParent(String parent) {
    this.parent = parent;
    return this;
  }

  public String getParent() {
    return parent;
  }

  public ConvertProjectFilesRequest setSkillSelection(SkillSelection skillSelection) {
    this.skillSelection = skillSelection;
    return this;
  }

  public SkillSelection getSkillSelection() {
    return skillSelection;
  }

  public ConvertProjectFilesRequest setStartOver(Boolean startOver) {
    this.startOver = startOver;
    return this;
  }

  public Boolean getStartOver() {
    return startOver;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ConvertProjectFilesRequest that = (ConvertProjectFilesRequest) o;
    return Objects.equals(names, that.names)
        && Objects.equals(parent, that.parent)
        && Objects.equals(skillSelection, that.skillSelection)
        && Objects.equals(startOver, that.startOver);
  }

  @Override
  public int hashCode() {
    return Objects.hash(names, parent, skillSelection, startOver);
  }

  @Override
  public String toString() {
    return new ToStringer(ConvertProjectFilesRequest.class)
        .add("names", names)
        .add("parent", parent)
        .add("skillSelection", skillSelection)
        .add("startOver", startOver)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.jobs;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A SQL file used as a trigger condition. */
@Generated
public class SqlConditionFile {
  /**
   * Absolute path of the SQL file in the workspace, for example
   * `/Workspace/Users/someone@example.com/conditions/orders_ready.sql`. The path must start with
   * `/Workspace/`.
   */
  @JsonProperty("path")
  private String path;

  /**
   * Where the SQL file is stored. Only `WORKSPACE` is supported. When unset, `WORKSPACE` is used.
   *
   * <p>* `WORKSPACE`: SQL file is located in the Databricks workspace. * `GIT`: Not supported for
   * SQL conditions.
   */
  @JsonProperty("source")
  private Source source;

  public SqlConditionFile setPath(String path) {
    this.path = path;
    return this;
  }

  public String getPath() {
    return path;
  }

  public SqlConditionFile setSource(Source source) {
    this.source = source;
    return this;
  }

  public Source getSource() {
    return source;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    SqlConditionFile that = (SqlConditionFile) o;
    return Objects.equals(path, that.path) && Objects.equals(source, that.source);
  }

  @Override
  public int hashCode() {
    return Objects.hash(path, source);
  }

  @Override
  public String toString() {
    return new ToStringer(SqlConditionFile.class)
        .add("path", path)
        .add("source", source)
        .toString();
  }
}

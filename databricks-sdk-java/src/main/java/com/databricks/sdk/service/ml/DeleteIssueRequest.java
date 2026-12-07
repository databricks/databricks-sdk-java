// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class DeleteIssueRequest {
  /**
   * Whether to also delete the assessments that reference the Issue on the experiment's Unity
   * Catalog traces. Defaults to false.
   */
  @JsonIgnore
  @QueryParam("force")
  private Boolean force;

  /**
   * The Issue to delete, as `experiments/{experiment}/issues/{issue}`, where `{experiment}` is the
   * experiment ID and `{issue}` is the Issue ID: `iss-` followed by 32 lowercase hex digits. For
   * example, `experiments/1234567890/issues/iss-0123456789abcdef0123456789abcdef`.
   */
  @JsonIgnore private String name;

  /**
   * The SQL warehouse that searches and deletes the Issue's assessments. Required when the
   * experiment's traces are stored in Unity Catalog.
   */
  @JsonIgnore
  @QueryParam("sql_warehouse_id")
  private String sqlWarehouseId;

  public DeleteIssueRequest setForce(Boolean force) {
    this.force = force;
    return this;
  }

  public Boolean getForce() {
    return force;
  }

  public DeleteIssueRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public DeleteIssueRequest setSqlWarehouseId(String sqlWarehouseId) {
    this.sqlWarehouseId = sqlWarehouseId;
    return this;
  }

  public String getSqlWarehouseId() {
    return sqlWarehouseId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    DeleteIssueRequest that = (DeleteIssueRequest) o;
    return Objects.equals(force, that.force)
        && Objects.equals(name, that.name)
        && Objects.equals(sqlWarehouseId, that.sqlWarehouseId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(force, name, sqlWarehouseId);
  }

  @Override
  public String toString() {
    return new ToStringer(DeleteIssueRequest.class)
        .add("force", force)
        .add("name", name)
        .add("sqlWarehouseId", sqlWarehouseId)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * A repair request where every destination table in tables_to_repair is repaired using the same
 * action defined by action and params.
 */
@Generated
public class RepairRequest {
  /** Action to be executed for repairing a broken destination table. */
  @JsonProperty("action")
  private RepairAction action;

  /**
   * Params for the REPOSITION_CURSOR or RECONCILE_COMPLETE_SNAPSHOT_AND_REPOSITION_CURSOR action.
   */
  @JsonProperty("reposition_cursor_params")
  private RepositionCursorParams repositionCursorParams;

  /**
   * List of destination tables for repair, must be non-empty. Use the "*" wildcard to repair all
   * tables. Use the same format as refresh_selection.
   */
  @JsonProperty("tables_to_repair")
  private Collection<String> tablesToRepair;

  public RepairRequest setAction(RepairAction action) {
    this.action = action;
    return this;
  }

  public RepairAction getAction() {
    return action;
  }

  public RepairRequest setRepositionCursorParams(RepositionCursorParams repositionCursorParams) {
    this.repositionCursorParams = repositionCursorParams;
    return this;
  }

  public RepositionCursorParams getRepositionCursorParams() {
    return repositionCursorParams;
  }

  public RepairRequest setTablesToRepair(Collection<String> tablesToRepair) {
    this.tablesToRepair = tablesToRepair;
    return this;
  }

  public Collection<String> getTablesToRepair() {
    return tablesToRepair;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RepairRequest that = (RepairRequest) o;
    return Objects.equals(action, that.action)
        && Objects.equals(repositionCursorParams, that.repositionCursorParams)
        && Objects.equals(tablesToRepair, that.tablesToRepair);
  }

  @Override
  public int hashCode() {
    return Objects.hash(action, repositionCursorParams, tablesToRepair);
  }

  @Override
  public String toString() {
    return new ToStringer(RepairRequest.class)
        .add("action", action)
        .add("repositionCursorParams", repositionCursorParams)
        .add("tablesToRepair", tablesToRepair)
        .toString();
  }
}

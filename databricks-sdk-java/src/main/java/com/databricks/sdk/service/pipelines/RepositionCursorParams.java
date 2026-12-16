// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Params required for the REPOSITION_CURSOR and RECONCILE_COMPLETE_SNAPSHOT_AND_REPOSITION_CURSOR
 * action.
 */
@Generated
public class RepositionCursorParams {
  /** Strategy for choosing new CDC cursor after reposition. */
  @JsonProperty("strategy")
  private RepositionCursorParamsRepositionCursorStrategy strategy;

  public RepositionCursorParams setStrategy(
      RepositionCursorParamsRepositionCursorStrategy strategy) {
    this.strategy = strategy;
    return this;
  }

  public RepositionCursorParamsRepositionCursorStrategy getStrategy() {
    return strategy;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RepositionCursorParams that = (RepositionCursorParams) o;
    return Objects.equals(strategy, that.strategy);
  }

  @Override
  public int hashCode() {
    return Objects.hash(strategy);
  }

  @Override
  public String toString() {
    return new ToStringer(RepositionCursorParams.class).add("strategy", strategy).toString();
  }
}

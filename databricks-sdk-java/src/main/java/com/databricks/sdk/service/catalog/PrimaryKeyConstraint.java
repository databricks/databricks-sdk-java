// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

@Generated
public class PrimaryKeyConstraint {
  /**
   * The names of the primary key columns, in key order. Each column must exist in the table and
   * must not be nullable.
   */
  @JsonProperty("child_columns")
  private Collection<String> childColumns;

  /** The name of the constraint. */
  @JsonProperty("name")
  private String name;

  /**
   * True if the constraint is RELY, false or unset if NORELY. With RELY, the query optimizer can
   * assume that the constraint holds and use it to rewrite queries.
   */
  @JsonProperty("rely")
  private Boolean rely;

  /**
   * The primary key column that orders the rows as a time series, as declared with the `TIMESERIES`
   * keyword in SQL. At most one column is allowed. It must be one of `child_columns` and have type
   * `BIGINT`, `DATE`, `TIMESTAMP` or `STRING`.
   */
  @JsonProperty("timeseries_columns")
  private Collection<String> timeseriesColumns;

  public PrimaryKeyConstraint setChildColumns(Collection<String> childColumns) {
    this.childColumns = childColumns;
    return this;
  }

  public Collection<String> getChildColumns() {
    return childColumns;
  }

  public PrimaryKeyConstraint setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public PrimaryKeyConstraint setRely(Boolean rely) {
    this.rely = rely;
    return this;
  }

  public Boolean getRely() {
    return rely;
  }

  public PrimaryKeyConstraint setTimeseriesColumns(Collection<String> timeseriesColumns) {
    this.timeseriesColumns = timeseriesColumns;
    return this;
  }

  public Collection<String> getTimeseriesColumns() {
    return timeseriesColumns;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    PrimaryKeyConstraint that = (PrimaryKeyConstraint) o;
    return Objects.equals(childColumns, that.childColumns)
        && Objects.equals(name, that.name)
        && Objects.equals(rely, that.rely)
        && Objects.equals(timeseriesColumns, that.timeseriesColumns);
  }

  @Override
  public int hashCode() {
    return Objects.hash(childColumns, name, rely, timeseriesColumns);
  }

  @Override
  public String toString() {
    return new ToStringer(PrimaryKeyConstraint.class)
        .add("childColumns", childColumns)
        .add("name", name)
        .add("rely", rely)
        .add("timeseriesColumns", timeseriesColumns)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * A table constraint, as defined by *one* of the following fields being set:
 * __primary_key_constraint__, __foreign_key_constraint__, __named_table_constraint__. Constraints
 * are informational: Databricks stores them as table metadata and does not enforce them on the
 * data. A constraint name must be unique among the constraints in the table's schema.
 */
@Generated
public class TableConstraint {
  /** A foreign key constraint that references a key of a parent table. */
  @JsonProperty("foreign_key_constraint")
  private ForeignKeyConstraint foreignKeyConstraint;

  /** A constraint that is identified only by its name. */
  @JsonProperty("named_table_constraint")
  private NamedTableConstraint namedTableConstraint;

  /** A primary key constraint. A table can have at most one primary key. */
  @JsonProperty("primary_key_constraint")
  private PrimaryKeyConstraint primaryKeyConstraint;

  public TableConstraint setForeignKeyConstraint(ForeignKeyConstraint foreignKeyConstraint) {
    this.foreignKeyConstraint = foreignKeyConstraint;
    return this;
  }

  public ForeignKeyConstraint getForeignKeyConstraint() {
    return foreignKeyConstraint;
  }

  public TableConstraint setNamedTableConstraint(NamedTableConstraint namedTableConstraint) {
    this.namedTableConstraint = namedTableConstraint;
    return this;
  }

  public NamedTableConstraint getNamedTableConstraint() {
    return namedTableConstraint;
  }

  public TableConstraint setPrimaryKeyConstraint(PrimaryKeyConstraint primaryKeyConstraint) {
    this.primaryKeyConstraint = primaryKeyConstraint;
    return this;
  }

  public PrimaryKeyConstraint getPrimaryKeyConstraint() {
    return primaryKeyConstraint;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    TableConstraint that = (TableConstraint) o;
    return Objects.equals(foreignKeyConstraint, that.foreignKeyConstraint)
        && Objects.equals(namedTableConstraint, that.namedTableConstraint)
        && Objects.equals(primaryKeyConstraint, that.primaryKeyConstraint);
  }

  @Override
  public int hashCode() {
    return Objects.hash(foreignKeyConstraint, namedTableConstraint, primaryKeyConstraint);
  }

  @Override
  public String toString() {
    return new ToStringer(TableConstraint.class)
        .add("foreignKeyConstraint", foreignKeyConstraint)
        .add("namedTableConstraint", namedTableConstraint)
        .add("primaryKeyConstraint", primaryKeyConstraint)
        .toString();
  }
}

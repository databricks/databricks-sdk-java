// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Returns the last value. */
@Generated
public class LastFunction {
  /** When true, rows whose input is NULL are skipped. */
  @JsonProperty("ignore_nulls")
  private Boolean ignoreNulls;

  /** The input column from which the last value is returned. */
  @JsonProperty("input")
  private String input;

  public LastFunction setIgnoreNulls(Boolean ignoreNulls) {
    this.ignoreNulls = ignoreNulls;
    return this;
  }

  public Boolean getIgnoreNulls() {
    return ignoreNulls;
  }

  public LastFunction setInput(String input) {
    this.input = input;
    return this;
  }

  public String getInput() {
    return input;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    LastFunction that = (LastFunction) o;
    return Objects.equals(ignoreNulls, that.ignoreNulls) && Objects.equals(input, that.input);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ignoreNulls, input);
  }

  @Override
  public String toString() {
    return new ToStringer(LastFunction.class)
        .add("ignoreNulls", ignoreNulls)
        .add("input", input)
        .toString();
  }
}

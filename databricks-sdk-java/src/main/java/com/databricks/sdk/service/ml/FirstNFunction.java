// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Returns the first N values, ordered by the feature's timeseries column. */
@Generated
public class FirstNFunction {
  /** When true, rows whose input is NULL are skipped. */
  @JsonProperty("ignore_nulls")
  private Boolean ignoreNulls;

  /** The input column from which the first N values are returned. */
  @JsonProperty("input")
  private String input;

  /** The number of values to return. */
  @JsonProperty("n")
  private Long n;

  public FirstNFunction setIgnoreNulls(Boolean ignoreNulls) {
    this.ignoreNulls = ignoreNulls;
    return this;
  }

  public Boolean getIgnoreNulls() {
    return ignoreNulls;
  }

  public FirstNFunction setInput(String input) {
    this.input = input;
    return this;
  }

  public String getInput() {
    return input;
  }

  public FirstNFunction setN(Long n) {
    this.n = n;
    return this;
  }

  public Long getN() {
    return n;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    FirstNFunction that = (FirstNFunction) o;
    return Objects.equals(ignoreNulls, that.ignoreNulls)
        && Objects.equals(input, that.input)
        && Objects.equals(n, that.n);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ignoreNulls, input, n);
  }

  @Override
  public String toString() {
    return new ToStringer(FirstNFunction.class)
        .add("ignoreNulls", ignoreNulls)
        .add("input", input)
        .add("n", n)
        .toString();
  }
}

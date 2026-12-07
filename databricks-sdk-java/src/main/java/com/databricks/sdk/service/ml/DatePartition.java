// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Optional pruning hint relating a source column to event time. */
@Generated
public class DatePartition {
  /**
   * Name of a DATE, TIMESTAMP, TIMESTAMP_NTZ, or formatted STRING column exposed after the source
   * transformation. Specify a date column that partitions the source to enable data pruning, making
   * training set generation and feature materialization more efficient.
   */
  @JsonProperty("column")
  private String column;

  /**
   * Spark datetime pattern. Required for STRING columns; omit for DATE, TIMESTAMP, and
   * TIMESTAMP_NTZ columns. Pruning uses a single contiguous range of partition values. For formats
   * with recurring values, such as MM-dd, this range may include additional partitions or retain
   * all partitions. Exact event-time filters still apply.
   */
  @JsonProperty("spark_datetime_format")
  private String sparkDatetimeFormat;

  public DatePartition setColumn(String column) {
    this.column = column;
    return this;
  }

  public String getColumn() {
    return column;
  }

  public DatePartition setSparkDatetimeFormat(String sparkDatetimeFormat) {
    this.sparkDatetimeFormat = sparkDatetimeFormat;
    return this;
  }

  public String getSparkDatetimeFormat() {
    return sparkDatetimeFormat;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    DatePartition that = (DatePartition) o;
    return Objects.equals(column, that.column)
        && Objects.equals(sparkDatetimeFormat, that.sparkDatetimeFormat);
  }

  @Override
  public int hashCode() {
    return Objects.hash(column, sparkDatetimeFormat);
  }

  @Override
  public String toString() {
    return new ToStringer(DatePartition.class)
        .add("column", column)
        .add("sparkDatetimeFormat", sparkDatetimeFormat)
        .toString();
  }
}

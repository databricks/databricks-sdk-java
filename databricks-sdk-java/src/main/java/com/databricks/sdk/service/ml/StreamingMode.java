// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** The streaming mode configuration for a streaming materialization pipeline. */
@Generated
public class StreamingMode {
  /**
   * The desired data freshness for feature materialization, expressed as a duration string (e.g. "1
   * minute").
   */
  @JsonProperty("freshness_target")
  private String freshnessTarget;

  /**
   * Maximum rows per second written to the online store by this feature's streaming flow. Unset
   * means no cap. Rolling-window and sawtooth-window aggregation features support it on their
   * streaming leg; column-selection features do not. Materialized features which are computed
   * together use the smallest value set among them.
   */
  @JsonProperty("max_rows_per_second")
  private Long maxRowsPerSecond;

  /** The type of streaming mode used by the materialization pipeline. */
  @JsonProperty("mode")
  private StreamingModeStreamingModeType mode;

  /**
   * Number of shuffle partitions for streaming materialization of this feature. Higher values
   * process high-throughput features with more parallelism at higher compute cost. Materialized
   * features which are computed together will use the largest value set among them.
   */
  @JsonProperty("shuffle_partitions")
  private Long shufflePartitions;

  public StreamingMode setFreshnessTarget(String freshnessTarget) {
    this.freshnessTarget = freshnessTarget;
    return this;
  }

  public String getFreshnessTarget() {
    return freshnessTarget;
  }

  public StreamingMode setMaxRowsPerSecond(Long maxRowsPerSecond) {
    this.maxRowsPerSecond = maxRowsPerSecond;
    return this;
  }

  public Long getMaxRowsPerSecond() {
    return maxRowsPerSecond;
  }

  public StreamingMode setMode(StreamingModeStreamingModeType mode) {
    this.mode = mode;
    return this;
  }

  public StreamingModeStreamingModeType getMode() {
    return mode;
  }

  public StreamingMode setShufflePartitions(Long shufflePartitions) {
    this.shufflePartitions = shufflePartitions;
    return this;
  }

  public Long getShufflePartitions() {
    return shufflePartitions;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    StreamingMode that = (StreamingMode) o;
    return Objects.equals(freshnessTarget, that.freshnessTarget)
        && Objects.equals(maxRowsPerSecond, that.maxRowsPerSecond)
        && Objects.equals(mode, that.mode)
        && Objects.equals(shufflePartitions, that.shufflePartitions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(freshnessTarget, maxRowsPerSecond, mode, shufflePartitions);
  }

  @Override
  public String toString() {
    return new ToStringer(StreamingMode.class)
        .add("freshnessTarget", freshnessTarget)
        .add("maxRowsPerSecond", maxRowsPerSecond)
        .add("mode", mode)
        .add("shufflePartitions", shufflePartitions)
        .toString();
  }
}

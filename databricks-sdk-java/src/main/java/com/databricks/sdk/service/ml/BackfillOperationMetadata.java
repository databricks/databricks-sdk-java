// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Collection;
import java.util.Objects;

/** Progress and configuration for a backfill. */
@Generated
public class BackfillOperationMetadata {
  /**
   * The requested time ranges, each aligned outward to the boundaries at which the features emit
   * values. Ranges that overlap after alignment are combined into one. The backfill stops at the
   * most recent materialized values, so a range may extend past the values that it recomputed. With
   * range_mode OUTPUT_RANGE, these are ranges of feature value times instead of source data.
   */
  @JsonProperty("backfill_ranges")
  private Collection<BackfillRange> backfillRanges;

  /**
   * Estimated completion time of offline feature computation. Unset before any progress is made,
   * after offline computation finishes, once the backfill ends, or when feature_statuses is empty
   * or the total amount of work is unknown.
   */
  @JsonProperty("estimated_end_time")
  private Timestamp estimatedEndTime;

  /** Full names of the features targeted by the backfill. */
  @JsonProperty("feature_full_names")
  private Collection<String> featureFullNames;

  /**
   * One entry per requested feature (feature_full_names). Empty when no requested feature has
   * offline output (e.g. a column-selection-only backfill).
   */
  @JsonProperty("feature_statuses")
  private Collection<FeatureBackfillStatus> featureStatuses;

  /**
   * When the backfill last recorded progress. Unset before the first progress report or when
   * feature_statuses is empty.
   */
  @JsonProperty("last_progress_time")
  private Timestamp lastProgressTime;

  /**
   * Rows written to offline tables so far, summed over all offline table writes. Unset until an
   * offline write succeeds or when feature_statuses is empty.
   */
  @JsonProperty("offline_rows_written")
  private Long offlineRowsWritten;

  /**
   * Overall completion percentage across all features, from 0 to 100: 0 before it starts, 100 once
   * SUCCEEDED, and the share finished once FAILED or CANCELLED. Unset when feature_statuses is
   * empty or the total amount of work is unknown.
   */
  @JsonProperty("percent_complete")
  private Double percentComplete;

  /**
   * The phase the backfill is in now. Unset when the backfill isn't running or when
   * feature_statuses is empty.
   */
  @JsonProperty("phase")
  private BackfillOperationMetadataPhase phase;

  /** How backfill_ranges are read. */
  @JsonProperty("range_mode")
  private BackfillRangeMode rangeMode;

  /** Current state of the backfill. */
  @JsonProperty("state")
  private BackfillOperationMetadataState state;

  public BackfillOperationMetadata setBackfillRanges(Collection<BackfillRange> backfillRanges) {
    this.backfillRanges = backfillRanges;
    return this;
  }

  public Collection<BackfillRange> getBackfillRanges() {
    return backfillRanges;
  }

  public BackfillOperationMetadata setEstimatedEndTime(Timestamp estimatedEndTime) {
    this.estimatedEndTime = estimatedEndTime;
    return this;
  }

  public Timestamp getEstimatedEndTime() {
    return estimatedEndTime;
  }

  public BackfillOperationMetadata setFeatureFullNames(Collection<String> featureFullNames) {
    this.featureFullNames = featureFullNames;
    return this;
  }

  public Collection<String> getFeatureFullNames() {
    return featureFullNames;
  }

  public BackfillOperationMetadata setFeatureStatuses(
      Collection<FeatureBackfillStatus> featureStatuses) {
    this.featureStatuses = featureStatuses;
    return this;
  }

  public Collection<FeatureBackfillStatus> getFeatureStatuses() {
    return featureStatuses;
  }

  public BackfillOperationMetadata setLastProgressTime(Timestamp lastProgressTime) {
    this.lastProgressTime = lastProgressTime;
    return this;
  }

  public Timestamp getLastProgressTime() {
    return lastProgressTime;
  }

  public BackfillOperationMetadata setOfflineRowsWritten(Long offlineRowsWritten) {
    this.offlineRowsWritten = offlineRowsWritten;
    return this;
  }

  public Long getOfflineRowsWritten() {
    return offlineRowsWritten;
  }

  public BackfillOperationMetadata setPercentComplete(Double percentComplete) {
    this.percentComplete = percentComplete;
    return this;
  }

  public Double getPercentComplete() {
    return percentComplete;
  }

  public BackfillOperationMetadata setPhase(BackfillOperationMetadataPhase phase) {
    this.phase = phase;
    return this;
  }

  public BackfillOperationMetadataPhase getPhase() {
    return phase;
  }

  public BackfillOperationMetadata setRangeMode(BackfillRangeMode rangeMode) {
    this.rangeMode = rangeMode;
    return this;
  }

  public BackfillRangeMode getRangeMode() {
    return rangeMode;
  }

  public BackfillOperationMetadata setState(BackfillOperationMetadataState state) {
    this.state = state;
    return this;
  }

  public BackfillOperationMetadataState getState() {
    return state;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    BackfillOperationMetadata that = (BackfillOperationMetadata) o;
    return Objects.equals(backfillRanges, that.backfillRanges)
        && Objects.equals(estimatedEndTime, that.estimatedEndTime)
        && Objects.equals(featureFullNames, that.featureFullNames)
        && Objects.equals(featureStatuses, that.featureStatuses)
        && Objects.equals(lastProgressTime, that.lastProgressTime)
        && Objects.equals(offlineRowsWritten, that.offlineRowsWritten)
        && Objects.equals(percentComplete, that.percentComplete)
        && Objects.equals(phase, that.phase)
        && Objects.equals(rangeMode, that.rangeMode)
        && Objects.equals(state, that.state);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        backfillRanges,
        estimatedEndTime,
        featureFullNames,
        featureStatuses,
        lastProgressTime,
        offlineRowsWritten,
        percentComplete,
        phase,
        rangeMode,
        state);
  }

  @Override
  public String toString() {
    return new ToStringer(BackfillOperationMetadata.class)
        .add("backfillRanges", backfillRanges)
        .add("estimatedEndTime", estimatedEndTime)
        .add("featureFullNames", featureFullNames)
        .add("featureStatuses", featureStatuses)
        .add("lastProgressTime", lastProgressTime)
        .add("offlineRowsWritten", offlineRowsWritten)
        .add("percentComplete", percentComplete)
        .add("phase", phase)
        .add("rangeMode", rangeMode)
        .add("state", state)
        .toString();
  }
}

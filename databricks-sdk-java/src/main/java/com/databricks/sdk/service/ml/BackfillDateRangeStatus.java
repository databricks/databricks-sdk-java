// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Backfill state of a range of output dates. */
@Generated
public class BackfillDateRangeStatus {
  /**
   * Output dates, not source data. Unlike in a request, an unset start or end means that side is
   * unbounded.
   */
  @JsonProperty("date_range")
  private BackfillRange dateRange;

  /**
   * For PENDING, RUNNING and CANCELLED ranges, the earliest phase that still has pending work; for
   * FAILED, the phase it failed in. Unset for SUCCEEDED.
   */
  @JsonProperty("phase")
  private BackfillOperationMetadataPhase phase;

  /**
   * Backfill state of these dates: PENDING (queued, not started yet), RUNNING (a chunk covering
   * these dates has started, and their offline write isn't done yet), SUCCEEDED, FAILED or
   * CANCELLED.
   */
  @JsonProperty("state")
  private BackfillOperationMetadataState state;

  public BackfillDateRangeStatus setDateRange(BackfillRange dateRange) {
    this.dateRange = dateRange;
    return this;
  }

  public BackfillRange getDateRange() {
    return dateRange;
  }

  public BackfillDateRangeStatus setPhase(BackfillOperationMetadataPhase phase) {
    this.phase = phase;
    return this;
  }

  public BackfillOperationMetadataPhase getPhase() {
    return phase;
  }

  public BackfillDateRangeStatus setState(BackfillOperationMetadataState state) {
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
    BackfillDateRangeStatus that = (BackfillDateRangeStatus) o;
    return Objects.equals(dateRange, that.dateRange)
        && Objects.equals(phase, that.phase)
        && Objects.equals(state, that.state);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dateRange, phase, state);
  }

  @Override
  public String toString() {
    return new ToStringer(BackfillDateRangeStatus.class)
        .add("dateRange", dateRange)
        .add("phase", phase)
        .add("state", state)
        .toString();
  }
}

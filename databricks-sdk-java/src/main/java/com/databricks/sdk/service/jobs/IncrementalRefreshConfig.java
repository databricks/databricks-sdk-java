// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.jobs;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Configuration for Power BI incremental refresh applied to all IMPORT mode tables. When set,
 * IMPORT tables with incremental_refresh_datetime_column will use date-based partitioning for
 * incremental imports instead of full refreshes. The refresh windows and mode are shared across all
 * tables; the partition column is specified per-table on PowerBiTable.
 */
@Generated
public class IncrementalRefreshConfig {
  /** Granularity for the archive window. Default: MONTH */
  @JsonProperty("archive_window_granularity")
  private RefreshGranularity archiveWindowGranularity;

  /**
   * Number of periods in the archive window (total data retained). Must be greater than the refresh
   * window when using the same granularity. Default: 3 (with YEAR granularity = 3 years)
   */
  @JsonProperty("archive_window_periods")
  private Long archiveWindowPeriods;

  /**
   * If true, Power BI will check whether data has changed in each partition before reimporting.
   * Partitions with unchanged data are skipped, reducing refresh cost further. Uses
   * MAX(datetime_column) as the change detector.
   */
  @JsonProperty("detect_data_changes")
  private Boolean detectDataChanges;

  /**
   * The refresh policy mode. Hybrid adds a real-time DirectQuery partition for the most recent
   * data; Import uses only batch-imported partitions. Default: HYBRID
   */
  @JsonProperty("mode")
  private RefreshPolicyMode mode;

  /** If true, only refresh complete periods (e.g., skip today's partial data). */
  @JsonProperty("only_refresh_complete_periods")
  private Boolean onlyRefreshCompletePeriods;

  /** Granularity for the refresh window. Default: DAY */
  @JsonProperty("refresh_window_granularity")
  private RefreshGranularity refreshWindowGranularity;

  /**
   * Number of periods in the rolling refresh window. Partitions within this window are re-imported
   * on each refresh. Default: 1
   */
  @JsonProperty("refresh_window_periods")
  private Long refreshWindowPeriods;

  public IncrementalRefreshConfig setArchiveWindowGranularity(
      RefreshGranularity archiveWindowGranularity) {
    this.archiveWindowGranularity = archiveWindowGranularity;
    return this;
  }

  public RefreshGranularity getArchiveWindowGranularity() {
    return archiveWindowGranularity;
  }

  public IncrementalRefreshConfig setArchiveWindowPeriods(Long archiveWindowPeriods) {
    this.archiveWindowPeriods = archiveWindowPeriods;
    return this;
  }

  public Long getArchiveWindowPeriods() {
    return archiveWindowPeriods;
  }

  public IncrementalRefreshConfig setDetectDataChanges(Boolean detectDataChanges) {
    this.detectDataChanges = detectDataChanges;
    return this;
  }

  public Boolean getDetectDataChanges() {
    return detectDataChanges;
  }

  public IncrementalRefreshConfig setMode(RefreshPolicyMode mode) {
    this.mode = mode;
    return this;
  }

  public RefreshPolicyMode getMode() {
    return mode;
  }

  public IncrementalRefreshConfig setOnlyRefreshCompletePeriods(
      Boolean onlyRefreshCompletePeriods) {
    this.onlyRefreshCompletePeriods = onlyRefreshCompletePeriods;
    return this;
  }

  public Boolean getOnlyRefreshCompletePeriods() {
    return onlyRefreshCompletePeriods;
  }

  public IncrementalRefreshConfig setRefreshWindowGranularity(
      RefreshGranularity refreshWindowGranularity) {
    this.refreshWindowGranularity = refreshWindowGranularity;
    return this;
  }

  public RefreshGranularity getRefreshWindowGranularity() {
    return refreshWindowGranularity;
  }

  public IncrementalRefreshConfig setRefreshWindowPeriods(Long refreshWindowPeriods) {
    this.refreshWindowPeriods = refreshWindowPeriods;
    return this;
  }

  public Long getRefreshWindowPeriods() {
    return refreshWindowPeriods;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    IncrementalRefreshConfig that = (IncrementalRefreshConfig) o;
    return Objects.equals(archiveWindowGranularity, that.archiveWindowGranularity)
        && Objects.equals(archiveWindowPeriods, that.archiveWindowPeriods)
        && Objects.equals(detectDataChanges, that.detectDataChanges)
        && Objects.equals(mode, that.mode)
        && Objects.equals(onlyRefreshCompletePeriods, that.onlyRefreshCompletePeriods)
        && Objects.equals(refreshWindowGranularity, that.refreshWindowGranularity)
        && Objects.equals(refreshWindowPeriods, that.refreshWindowPeriods);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        archiveWindowGranularity,
        archiveWindowPeriods,
        detectDataChanges,
        mode,
        onlyRefreshCompletePeriods,
        refreshWindowGranularity,
        refreshWindowPeriods);
  }

  @Override
  public String toString() {
    return new ToStringer(IncrementalRefreshConfig.class)
        .add("archiveWindowGranularity", archiveWindowGranularity)
        .add("archiveWindowPeriods", archiveWindowPeriods)
        .add("detectDataChanges", detectDataChanges)
        .add("mode", mode)
        .add("onlyRefreshCompletePeriods", onlyRefreshCompletePeriods)
        .add("refreshWindowGranularity", refreshWindowGranularity)
        .add("refreshWindowPeriods", refreshWindowPeriods)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Adobe Analytics connector options, set in each `custom_report` table object's
 * connector_options.adobe_analytics_options. aggregation_window, sync_start_date and
 * custom_report_options are read per table, not source-wide.
 */
@Generated
public class AdobeAnalyticsOptions {
  /** (Required) Aggregation window selecting the report's leading time dimension. */
  @JsonProperty("aggregation_window")
  private AdobeAnalyticsOptionsAdobeAnalyticsAggregationWindow aggregationWindow;

  /**
   * (Required) Custom report definition. Every Adobe Analytics table is a custom report built from
   * the report suites, metrics, calculated metrics, dimensions, and segments specified here.
   */
  @JsonProperty("custom_report_options")
  private AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions customReportOptions;

  /** (Required) Start date for the initial sync in YYYY-MM-DD format. Must not be in the future. */
  @JsonProperty("sync_start_date")
  private String syncStartDate;

  public AdobeAnalyticsOptions setAggregationWindow(
      AdobeAnalyticsOptionsAdobeAnalyticsAggregationWindow aggregationWindow) {
    this.aggregationWindow = aggregationWindow;
    return this;
  }

  public AdobeAnalyticsOptionsAdobeAnalyticsAggregationWindow getAggregationWindow() {
    return aggregationWindow;
  }

  public AdobeAnalyticsOptions setCustomReportOptions(
      AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions customReportOptions) {
    this.customReportOptions = customReportOptions;
    return this;
  }

  public AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions getCustomReportOptions() {
    return customReportOptions;
  }

  public AdobeAnalyticsOptions setSyncStartDate(String syncStartDate) {
    this.syncStartDate = syncStartDate;
    return this;
  }

  public String getSyncStartDate() {
    return syncStartDate;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AdobeAnalyticsOptions that = (AdobeAnalyticsOptions) o;
    return Objects.equals(aggregationWindow, that.aggregationWindow)
        && Objects.equals(customReportOptions, that.customReportOptions)
        && Objects.equals(syncStartDate, that.syncStartDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(aggregationWindow, customReportOptions, syncStartDate);
  }

  @Override
  public String toString() {
    return new ToStringer(AdobeAnalyticsOptions.class)
        .add("aggregationWindow", aggregationWindow)
        .add("customReportOptions", customReportOptions)
        .add("syncStartDate", syncStartDate)
        .toString();
  }
}

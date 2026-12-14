// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * User-defined custom report for the Adobe Analytics connector. Only supported on table-type
 * objects, since a custom report requires a destination table.
 */
@Generated
public class AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions {
  /** (Optional) Calculated metrics to fetch for the report (e.g. "cm<company_id>_<metric_id>"). */
  @JsonProperty("calculated_metrics")
  private Collection<String> calculatedMetrics;

  /**
   * (Optional) Dimensions to break down the report (e.g. "variables/mobiledevicetype"). At most
   * five.
   */
  @JsonProperty("dimensions")
  private Collection<String> dimensions;

  /**
   * (Required) Whether to run the report against every report suite the credential can access. When
   * false, include_specific_report_suites must be set.
   */
  @JsonProperty("include_all_report_suites")
  private Boolean includeAllReportSuites;

  /**
   * (Optional) Report suites to fetch the report against (e.g. "myreportsuite"). Required when
   * include_all_report_suites is false.
   */
  @JsonProperty("include_specific_report_suites")
  private Collection<String> includeSpecificReportSuites;

  /**
   * (Optional) Metrics to fetch for the report (e.g. "metrics/occurrences"). At least one metric or
   * calculated metric is required.
   */
  @JsonProperty("metrics")
  private Collection<String> metrics;

  /** (Optional) Segments to filter the data in the report (e.g. "s<company_id>_<segment_id>"). */
  @JsonProperty("segments")
  private Collection<String> segments;

  public AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions setCalculatedMetrics(
      Collection<String> calculatedMetrics) {
    this.calculatedMetrics = calculatedMetrics;
    return this;
  }

  public Collection<String> getCalculatedMetrics() {
    return calculatedMetrics;
  }

  public AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions setDimensions(
      Collection<String> dimensions) {
    this.dimensions = dimensions;
    return this;
  }

  public Collection<String> getDimensions() {
    return dimensions;
  }

  public AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions setIncludeAllReportSuites(
      Boolean includeAllReportSuites) {
    this.includeAllReportSuites = includeAllReportSuites;
    return this;
  }

  public Boolean getIncludeAllReportSuites() {
    return includeAllReportSuites;
  }

  public AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions setIncludeSpecificReportSuites(
      Collection<String> includeSpecificReportSuites) {
    this.includeSpecificReportSuites = includeSpecificReportSuites;
    return this;
  }

  public Collection<String> getIncludeSpecificReportSuites() {
    return includeSpecificReportSuites;
  }

  public AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions setMetrics(
      Collection<String> metrics) {
    this.metrics = metrics;
    return this;
  }

  public Collection<String> getMetrics() {
    return metrics;
  }

  public AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions setSegments(
      Collection<String> segments) {
    this.segments = segments;
    return this;
  }

  public Collection<String> getSegments() {
    return segments;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions that =
        (AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions) o;
    return Objects.equals(calculatedMetrics, that.calculatedMetrics)
        && Objects.equals(dimensions, that.dimensions)
        && Objects.equals(includeAllReportSuites, that.includeAllReportSuites)
        && Objects.equals(includeSpecificReportSuites, that.includeSpecificReportSuites)
        && Objects.equals(metrics, that.metrics)
        && Objects.equals(segments, that.segments);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        calculatedMetrics,
        dimensions,
        includeAllReportSuites,
        includeSpecificReportSuites,
        metrics,
        segments);
  }

  @Override
  public String toString() {
    return new ToStringer(AdobeAnalyticsOptionsAdobeAnalyticsCustomReportOptions.class)
        .add("calculatedMetrics", calculatedMetrics)
        .add("dimensions", dimensions)
        .add("includeAllReportSuites", includeAllReportSuites)
        .add("includeSpecificReportSuites", includeSpecificReportSuites)
        .add("metrics", metrics)
        .add("segments", segments)
        .toString();
  }
}

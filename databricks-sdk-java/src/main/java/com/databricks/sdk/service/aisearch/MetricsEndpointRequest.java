// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Duration;
import com.google.protobuf.Timestamp;
import java.util.Collection;
import java.util.Objects;

/** Request to read the metrics of an AI Search endpoint over a time range. */
@Generated
public class MetricsEndpointRequest {
  /**
   * End of the time range, rounded down to the minute. Defaults to the current time. Must be later
   * than `start_time`.
   */
  @JsonProperty("end_time")
  private Timestamp endTime;

  /**
   * Requested interval between data points, in whole seconds. Defaults to 60 seconds, which is also
   * the minimum. The server may return a finer or coarser interval, such as one point per hour for
   * peak metrics; read the interval from the returned points.
   */
  @JsonProperty("granularity")
  private Duration granularity;

  /**
   * Metrics to read. Must not be empty. Each entry names a metric and optionally narrows it with
   * labels or a percentile.
   */
  @JsonProperty("metrics")
  private Collection<EndpointMetric> metrics;

  /**
   * Full resource name of the endpoint. Format: `workspaces/{workspace_id}/endpoints/{endpoint_id}`
   */
  @JsonIgnore private String name;

  /**
   * Maximum number of series to return in one page. Must not be negative. Defaults to 100; values
   * above 10000 are reduced to 10000.
   */
  @JsonProperty("page_size")
  private Long pageSize;

  /**
   * Page token from a previous response. If not provided, returns the first page. All other request
   * fields except `page_size` must match the request that returned the token. Later pages keep the
   * end time of the first page, so a read without `end_time` covers one time range across pages.
   */
  @JsonProperty("page_token")
  private String pageToken;

  /** Start of the time range, rounded down to the minute. Must be within the last 169 hours. */
  @JsonProperty("start_time")
  private Timestamp startTime;

  public MetricsEndpointRequest setEndTime(Timestamp endTime) {
    this.endTime = endTime;
    return this;
  }

  public Timestamp getEndTime() {
    return endTime;
  }

  public MetricsEndpointRequest setGranularity(Duration granularity) {
    this.granularity = granularity;
    return this;
  }

  public Duration getGranularity() {
    return granularity;
  }

  public MetricsEndpointRequest setMetrics(Collection<EndpointMetric> metrics) {
    this.metrics = metrics;
    return this;
  }

  public Collection<EndpointMetric> getMetrics() {
    return metrics;
  }

  public MetricsEndpointRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public MetricsEndpointRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public MetricsEndpointRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public MetricsEndpointRequest setStartTime(Timestamp startTime) {
    this.startTime = startTime;
    return this;
  }

  public Timestamp getStartTime() {
    return startTime;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    MetricsEndpointRequest that = (MetricsEndpointRequest) o;
    return Objects.equals(endTime, that.endTime)
        && Objects.equals(granularity, that.granularity)
        && Objects.equals(metrics, that.metrics)
        && Objects.equals(name, that.name)
        && Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(startTime, that.startTime);
  }

  @Override
  public int hashCode() {
    return Objects.hash(endTime, granularity, metrics, name, pageSize, pageToken, startTime);
  }

  @Override
  public String toString() {
    return new ToStringer(MetricsEndpointRequest.class)
        .add("endTime", endTime)
        .add("granularity", granularity)
        .add("metrics", metrics)
        .add("name", name)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("startTime", startTime)
        .toString();
  }
}

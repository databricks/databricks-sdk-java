// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** An endpoint metric, optionally narrowed by labels or a percentile. */
@Generated
public class EndpointMetric {
  /**
   * Labels that restrict the metric to matching series and split it by their values. Endpoint-level
   * metrics, such as `EndpointHealthStatus`, and peak metrics accept no labels.
   */
  @JsonProperty("labels")
  private Collection<EndpointMetricLabel> labels;

  /**
   * Metric name, such as `IndexRequestCount` or `IndexRequestLatency`. An unknown name fails the
   * request with an error that lists the available names. Not every metric is available on every
   * endpoint; requesting one that isn't fails the request.
   */
  @JsonProperty("name")
  private String name;

  /**
   * Percentile, required for the latency metrics `IndexRequestLatency` and
   * `IndexRequestPhaseLatency`. One of 0.5, 0.75, 0.9, 0.95, or 0.99.
   */
  @JsonProperty("percentile")
  private Double percentile;

  public EndpointMetric setLabels(Collection<EndpointMetricLabel> labels) {
    this.labels = labels;
    return this;
  }

  public Collection<EndpointMetricLabel> getLabels() {
    return labels;
  }

  public EndpointMetric setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public EndpointMetric setPercentile(Double percentile) {
    this.percentile = percentile;
    return this;
  }

  public Double getPercentile() {
    return percentile;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EndpointMetric that = (EndpointMetric) o;
    return Objects.equals(labels, that.labels)
        && Objects.equals(name, that.name)
        && Objects.equals(percentile, that.percentile);
  }

  @Override
  public int hashCode() {
    return Objects.hash(labels, name, percentile);
  }

  @Override
  public String toString() {
    return new ToStringer(EndpointMetric.class)
        .add("labels", labels)
        .add("name", name)
        .add("percentile", percentile)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** One time series of an endpoint metric. */
@Generated
public class EndpointMetricSeries {
  /** The metric this series was computed for, with the label values that identify the series. */
  @JsonProperty("metric")
  private EndpointMetric metric;

  /** Data points of the series, in time order. */
  @JsonProperty("points")
  private Collection<EndpointMetricPoint> points;

  public EndpointMetricSeries setMetric(EndpointMetric metric) {
    this.metric = metric;
    return this;
  }

  public EndpointMetric getMetric() {
    return metric;
  }

  public EndpointMetricSeries setPoints(Collection<EndpointMetricPoint> points) {
    this.points = points;
    return this;
  }

  public Collection<EndpointMetricPoint> getPoints() {
    return points;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EndpointMetricSeries that = (EndpointMetricSeries) o;
    return Objects.equals(metric, that.metric) && Objects.equals(points, that.points);
  }

  @Override
  public int hashCode() {
    return Objects.hash(metric, points);
  }

  @Override
  public String toString() {
    return new ToStringer(EndpointMetricSeries.class)
        .add("metric", metric)
        .add("points", points)
        .toString();
  }
}

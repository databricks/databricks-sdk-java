// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Objects;

/** One data point of an endpoint metric series. */
@Generated
public class EndpointMetricPoint {
  /** Time of the data point. */
  @JsonProperty("sample_time")
  private Timestamp sampleTime;

  /** Value of the metric at `sample_time`. */
  @JsonProperty("value")
  private Double value;

  public EndpointMetricPoint setSampleTime(Timestamp sampleTime) {
    this.sampleTime = sampleTime;
    return this;
  }

  public Timestamp getSampleTime() {
    return sampleTime;
  }

  public EndpointMetricPoint setValue(Double value) {
    this.value = value;
    return this;
  }

  public Double getValue() {
    return value;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EndpointMetricPoint that = (EndpointMetricPoint) o;
    return Objects.equals(sampleTime, that.sampleTime) && Objects.equals(value, that.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sampleTime, value);
  }

  @Override
  public String toString() {
    return new ToStringer(EndpointMetricPoint.class)
        .add("sampleTime", sampleTime)
        .add("value", value)
        .toString();
  }
}

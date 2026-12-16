// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A label that narrows and splits an endpoint metric. */
@Generated
public class EndpointMetricLabel {
  /**
   * Label name, such as `index_name`, `request_path`, `query_type` or `response_code`. Supported
   * labels depend on the metric.
   */
  @JsonProperty("name")
  private String name;

  /**
   * In a request, an RE2 regular expression the label value must fully match. The label also splits
   * the result by its values, so `.+` returns one series per value. `operation` and `reason` accept
   * only `.+`, `.*`, or their values joined by `|`, such as `UPDATE|DELETE`. In a response, the
   * label value of the series.
   */
  @JsonProperty("value")
  private String value;

  public EndpointMetricLabel setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public EndpointMetricLabel setValue(String value) {
    this.value = value;
    return this;
  }

  public String getValue() {
    return value;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EndpointMetricLabel that = (EndpointMetricLabel) o;
    return Objects.equals(name, that.name) && Objects.equals(value, that.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, value);
  }

  @Override
  public String toString() {
    return new ToStringer(EndpointMetricLabel.class)
        .add("name", name)
        .add("value", value)
        .toString();
  }
}

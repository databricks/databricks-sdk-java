// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** The metric series read for an AI Search endpoint over the requested time range. */
@Generated
public class MetricsEndpointResponse {
  /**
   * A token that can be used to get the next page of results. Empty when there are no more results.
   */
  @JsonProperty("next_page_token")
  private String nextPageToken;

  /** One series for each requested metric and each combination of label values it was split by. */
  @JsonProperty("series")
  private Collection<EndpointMetricSeries> series;

  public MetricsEndpointResponse setNextPageToken(String nextPageToken) {
    this.nextPageToken = nextPageToken;
    return this;
  }

  public String getNextPageToken() {
    return nextPageToken;
  }

  public MetricsEndpointResponse setSeries(Collection<EndpointMetricSeries> series) {
    this.series = series;
    return this;
  }

  public Collection<EndpointMetricSeries> getSeries() {
    return series;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    MetricsEndpointResponse that = (MetricsEndpointResponse) o;
    return Objects.equals(nextPageToken, that.nextPageToken) && Objects.equals(series, that.series);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nextPageToken, series);
  }

  @Override
  public String toString() {
    return new ToStringer(MetricsEndpointResponse.class)
        .add("nextPageToken", nextPageToken)
        .add("series", series)
        .toString();
  }
}

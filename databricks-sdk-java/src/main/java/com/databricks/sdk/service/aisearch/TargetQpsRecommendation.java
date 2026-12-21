// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A lower Target QPS that would still serve the endpoint's recent peak query traffic. */
@Generated
public class TargetQpsRecommendation {
  /** Severity of this recommendation. */
  @JsonProperty("level")
  private TargetQpsRecommendationRecommendationLevel level;

  /** Highest hourly query rate over the last 7 days, in queries per second. */
  @JsonProperty("peak_qps")
  private Double peakQps;

  /** Highest hourly endpoint utilization percentage over the last 7 days. */
  @JsonProperty("peak_utilization_percent")
  private Double peakUtilizationPercent;

  /** Suggested Target QPS. */
  @JsonProperty("suggested_target_qps")
  private Long suggestedTargetQps;

  public TargetQpsRecommendation setLevel(TargetQpsRecommendationRecommendationLevel level) {
    this.level = level;
    return this;
  }

  public TargetQpsRecommendationRecommendationLevel getLevel() {
    return level;
  }

  public TargetQpsRecommendation setPeakQps(Double peakQps) {
    this.peakQps = peakQps;
    return this;
  }

  public Double getPeakQps() {
    return peakQps;
  }

  public TargetQpsRecommendation setPeakUtilizationPercent(Double peakUtilizationPercent) {
    this.peakUtilizationPercent = peakUtilizationPercent;
    return this;
  }

  public Double getPeakUtilizationPercent() {
    return peakUtilizationPercent;
  }

  public TargetQpsRecommendation setSuggestedTargetQps(Long suggestedTargetQps) {
    this.suggestedTargetQps = suggestedTargetQps;
    return this;
  }

  public Long getSuggestedTargetQps() {
    return suggestedTargetQps;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    TargetQpsRecommendation that = (TargetQpsRecommendation) o;
    return Objects.equals(level, that.level)
        && Objects.equals(peakQps, that.peakQps)
        && Objects.equals(peakUtilizationPercent, that.peakUtilizationPercent)
        && Objects.equals(suggestedTargetQps, that.suggestedTargetQps);
  }

  @Override
  public int hashCode() {
    return Objects.hash(level, peakQps, peakUtilizationPercent, suggestedTargetQps);
  }

  @Override
  public String toString() {
    return new ToStringer(TargetQpsRecommendation.class)
        .add("level", level)
        .add("peakQps", peakQps)
        .add("peakUtilizationPercent", peakUtilizationPercent)
        .add("suggestedTargetQps", suggestedTargetQps)
        .toString();
  }
}

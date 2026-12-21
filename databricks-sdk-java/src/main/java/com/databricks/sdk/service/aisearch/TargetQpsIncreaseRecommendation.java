// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * A higher Target QPS for the endpoint's recent traffic, or a starting Target QPS when none is set.
 * Field observations cover the evaluation window: the last 7 days, or since Target QPS last changed
 * if that is later.
 */
@Generated
public class TargetQpsIncreaseRecommendation {
  /** Guidance type this recommendation backs. */
  @JsonProperty("guidance_type")
  private GuidanceType guidanceType;

  /** Why the suggestion is limited. */
  @JsonProperty("limit")
  private TargetQpsIncreaseRecommendationLimit limit;

  /**
   * Highest hourly served plus capacity-rejected query rate in the evaluation window, in queries
   * per second. For `NEAR_TARGET_QPS`, the served query rate only.
   */
  @JsonProperty("peak_demand_qps")
  private Double peakDemandQps;

  /** Highest hourly endpoint utilization percentage in the evaluation window. */
  @JsonProperty("peak_utilization_percent")
  private Double peakUtilizationPercent;

  /** Capacity-rejected queries in the evaluation window. */
  @JsonProperty("rejected_query_count")
  private Long rejectedQueryCount;

  /** Suggested Target QPS; unset for `AT_MAX_TARGET_QPS` and `CAPACITY_LIMIT`. */
  @JsonProperty("suggested_target_qps")
  private Long suggestedTargetQps;

  public TargetQpsIncreaseRecommendation setGuidanceType(GuidanceType guidanceType) {
    this.guidanceType = guidanceType;
    return this;
  }

  public GuidanceType getGuidanceType() {
    return guidanceType;
  }

  public TargetQpsIncreaseRecommendation setLimit(TargetQpsIncreaseRecommendationLimit limit) {
    this.limit = limit;
    return this;
  }

  public TargetQpsIncreaseRecommendationLimit getLimit() {
    return limit;
  }

  public TargetQpsIncreaseRecommendation setPeakDemandQps(Double peakDemandQps) {
    this.peakDemandQps = peakDemandQps;
    return this;
  }

  public Double getPeakDemandQps() {
    return peakDemandQps;
  }

  public TargetQpsIncreaseRecommendation setPeakUtilizationPercent(Double peakUtilizationPercent) {
    this.peakUtilizationPercent = peakUtilizationPercent;
    return this;
  }

  public Double getPeakUtilizationPercent() {
    return peakUtilizationPercent;
  }

  public TargetQpsIncreaseRecommendation setRejectedQueryCount(Long rejectedQueryCount) {
    this.rejectedQueryCount = rejectedQueryCount;
    return this;
  }

  public Long getRejectedQueryCount() {
    return rejectedQueryCount;
  }

  public TargetQpsIncreaseRecommendation setSuggestedTargetQps(Long suggestedTargetQps) {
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
    TargetQpsIncreaseRecommendation that = (TargetQpsIncreaseRecommendation) o;
    return Objects.equals(guidanceType, that.guidanceType)
        && Objects.equals(limit, that.limit)
        && Objects.equals(peakDemandQps, that.peakDemandQps)
        && Objects.equals(peakUtilizationPercent, that.peakUtilizationPercent)
        && Objects.equals(rejectedQueryCount, that.rejectedQueryCount)
        && Objects.equals(suggestedTargetQps, that.suggestedTargetQps);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        guidanceType,
        limit,
        peakDemandQps,
        peakUtilizationPercent,
        rejectedQueryCount,
        suggestedTargetQps);
  }

  @Override
  public String toString() {
    return new ToStringer(TargetQpsIncreaseRecommendation.class)
        .add("guidanceType", guidanceType)
        .add("limit", limit)
        .add("peakDemandQps", peakDemandQps)
        .add("peakUtilizationPercent", peakUtilizationPercent)
        .add("rejectedQueryCount", rejectedQueryCount)
        .add("suggestedTargetQps", suggestedTargetQps)
        .toString();
  }
}

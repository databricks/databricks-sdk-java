// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.aisearch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Collection;
import java.util.Objects;

/** Guidance that applies to an AI Search endpoint. */
@Generated
public class EndpointGuidance {
  /**
   * Guidance types that can apply to this endpoint's type. Empty for Storage Optimized endpoints.
   * When the endpoint's Target QPS can't be read, the Target QPS types (`TARGET_QPS_NOT_SET`,
   * `RAISE_TARGET_QPS`, `REDUCE_TARGET_QPS` and `NEAR_TARGET_QPS`) are left out.
   */
  @JsonProperty("applicable_types")
  private Collection<GuidanceType> applicableTypes;

  /**
   * A higher or starting Target QPS for the endpoint's recent query traffic. Set only when the
   * request sets `include_target_qps_recommendation`; best effort, so it can be unset even then.
   */
  @JsonProperty("target_qps_increase")
  private TargetQpsIncreaseRecommendation targetQpsIncrease;

  /**
   * A lower Target QPS that would still serve the endpoint's recent peak query traffic. Set only
   * when the request sets `include_target_qps_recommendation`; best effort, so it can be unset even
   * then.
   */
  @JsonProperty("target_qps_recommendation")
  private TargetQpsRecommendation targetQpsRecommendation;

  /**
   * When Target QPS was last changed. Unset when it has never been changed or the time is not
   * available.
   */
  @JsonProperty("target_qps_update_time")
  private Timestamp targetQpsUpdateTime;

  public EndpointGuidance setApplicableTypes(Collection<GuidanceType> applicableTypes) {
    this.applicableTypes = applicableTypes;
    return this;
  }

  public Collection<GuidanceType> getApplicableTypes() {
    return applicableTypes;
  }

  public EndpointGuidance setTargetQpsIncrease(TargetQpsIncreaseRecommendation targetQpsIncrease) {
    this.targetQpsIncrease = targetQpsIncrease;
    return this;
  }

  public TargetQpsIncreaseRecommendation getTargetQpsIncrease() {
    return targetQpsIncrease;
  }

  public EndpointGuidance setTargetQpsRecommendation(
      TargetQpsRecommendation targetQpsRecommendation) {
    this.targetQpsRecommendation = targetQpsRecommendation;
    return this;
  }

  public TargetQpsRecommendation getTargetQpsRecommendation() {
    return targetQpsRecommendation;
  }

  public EndpointGuidance setTargetQpsUpdateTime(Timestamp targetQpsUpdateTime) {
    this.targetQpsUpdateTime = targetQpsUpdateTime;
    return this;
  }

  public Timestamp getTargetQpsUpdateTime() {
    return targetQpsUpdateTime;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EndpointGuidance that = (EndpointGuidance) o;
    return Objects.equals(applicableTypes, that.applicableTypes)
        && Objects.equals(targetQpsIncrease, that.targetQpsIncrease)
        && Objects.equals(targetQpsRecommendation, that.targetQpsRecommendation)
        && Objects.equals(targetQpsUpdateTime, that.targetQpsUpdateTime);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        applicableTypes, targetQpsIncrease, targetQpsRecommendation, targetQpsUpdateTime);
  }

  @Override
  public String toString() {
    return new ToStringer(EndpointGuidance.class)
        .add("applicableTypes", applicableTypes)
        .add("targetQpsIncrease", targetQpsIncrease)
        .add("targetQpsRecommendation", targetQpsRecommendation)
        .add("targetQpsUpdateTime", targetQpsUpdateTime)
        .toString();
  }
}

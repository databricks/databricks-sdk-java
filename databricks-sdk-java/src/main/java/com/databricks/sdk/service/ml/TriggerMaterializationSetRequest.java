// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Objects;

/** Request to trigger materialization for a materialization set. */
@Generated
public class TriggerMaterializationSetRequest {
  /** The ID of the materialization set to trigger. */
  @JsonIgnore private String materializationSetId;

  /**
   * Time used to evaluate feature values. If omitted, materialization uses the current time.
   * Configured windows and delays still apply. Precision is milliseconds; sub-millisecond fractions
   * are truncated.
   *
   * <p>Must not be in the future. Batch jobs reject a time earlier than a target snapshot's
   * retained evaluation time. That check occurs during execution: the affected run fails with
   * "materialization_time ... precedes the snapshot evaluation time ...", and the failure is
   * reported in the operation's run progress.
   *
   * <p>Uses source data available at execution time. Does not guarantee recomputation of previously
   * materialized values.
   */
  @JsonProperty("materialization_time")
  private Timestamp materializationTime;

  /**
   * Idempotency token in UUID format. Reusing it returns the original operation without starting
   * additional runs, even if the request differs or the operation has finished. If omitted, each
   * request triggers independently. Supply a token to recover an uncertain submission by retrying
   * with the same request_id; requests without one cannot resume it.
   */
  @JsonProperty("request_id")
  private String requestId;

  public TriggerMaterializationSetRequest setMaterializationSetId(String materializationSetId) {
    this.materializationSetId = materializationSetId;
    return this;
  }

  public String getMaterializationSetId() {
    return materializationSetId;
  }

  public TriggerMaterializationSetRequest setMaterializationTime(Timestamp materializationTime) {
    this.materializationTime = materializationTime;
    return this;
  }

  public Timestamp getMaterializationTime() {
    return materializationTime;
  }

  public TriggerMaterializationSetRequest setRequestId(String requestId) {
    this.requestId = requestId;
    return this;
  }

  public String getRequestId() {
    return requestId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    TriggerMaterializationSetRequest that = (TriggerMaterializationSetRequest) o;
    return Objects.equals(materializationSetId, that.materializationSetId)
        && Objects.equals(materializationTime, that.materializationTime)
        && Objects.equals(requestId, that.requestId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(materializationSetId, materializationTime, requestId);
  }

  @Override
  public String toString() {
    return new ToStringer(TriggerMaterializationSetRequest.class)
        .add("materializationSetId", materializationSetId)
        .add("materializationTime", materializationTime)
        .add("requestId", requestId)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.FieldMask;
import java.util.Objects;

@Generated
public class UpdateMaterializationSetRequest {
  /**
   * The desired state of the materialization set. `materialization_set_id` identifies the set.
   *
   * <p>A request that changes pause settings must leave the same effective `paused` value for all
   * retained eligible batch members with a cron schedule or table trigger. Streaming and sawtooth
   * materializations retain their existing pause settings.
   */
  @JsonProperty("materialization_set")
  private MaterializationSet materializationSet;

  /** Server-assigned unique identifier for the materialization set. */
  @JsonIgnore private String materializationSetId;

  /**
   * Idempotency token for the request. A second request carrying a token that has already been used
   * returns the operation the first one created, whatever state it reached, and changes nothing
   * further. The token is not checked against the rest of the request. Omit it and each request
   * updates independently.
   */
  @JsonIgnore
  @QueryParam("request_id")
  private String requestId;

  /**
   * The fields to update, relative to the materialization set. Supported values are
   * `materialized_features`, `*`, the notifications-only path
   * `materialized_features.*.notifications`, and the pause-only paths
   * `materialized_features.*.cron_schedule_trigger.paused` and
   * `materialized_features.*.table_trigger.paused`.
   *
   * <p>The `materialized_features` mask updates retained members and deletes omitted materialized
   * features. The `*` mask selects all fields of the set and follows the same membership rules.
   * Adding members is not supported.
   *
   * <p>Broad masks support changing pause and notifications together. Include every member to
   * preserve membership. An omitted `paused` is reset to `false`.
   *
   * <p>The notifications-only path updates the batch jobs for the supplied members. Identify each
   * member by feature name, online store name (for online destinations), and streaming mode, as for
   * pause-only paths. Omitted notifications clear them for the affected job. Omitted members stay
   * in the set. Other fields are ignored. This path cannot be combined with broad or pause-only
   * paths.
   *
   * <p>Pause-only paths may be combined with each other, but cannot be mixed with
   * `materialized_features` or `*`, whose omitted-member semantics differ. Each supplied member
   * identifies an existing member by feature name, online store name (for online destinations), and
   * streaming mode. Supply its matching cron or table trigger with `paused`; other settings need
   * not be supplied and are ignored. The wildcard addresses supplied members, not array positions.
   * Omitted members are unchanged, never deleted. Adding members or changing trigger types is not
   * supported. A selected, omitted `paused` means `false`. Eligible automatic batch members must
   * have a uniform pause value. Streaming and sawtooth members are unchanged by pause updates.
   *
   * <p>Fields outside the mask are unchanged. With broad masks, trigger types and settings other
   * than `paused` must remain unchanged in the request.
   */
  @JsonIgnore
  @QueryParam("update_mask")
  private FieldMask updateMask;

  public UpdateMaterializationSetRequest setMaterializationSet(
      MaterializationSet materializationSet) {
    this.materializationSet = materializationSet;
    return this;
  }

  public MaterializationSet getMaterializationSet() {
    return materializationSet;
  }

  public UpdateMaterializationSetRequest setMaterializationSetId(String materializationSetId) {
    this.materializationSetId = materializationSetId;
    return this;
  }

  public String getMaterializationSetId() {
    return materializationSetId;
  }

  public UpdateMaterializationSetRequest setRequestId(String requestId) {
    this.requestId = requestId;
    return this;
  }

  public String getRequestId() {
    return requestId;
  }

  public UpdateMaterializationSetRequest setUpdateMask(FieldMask updateMask) {
    this.updateMask = updateMask;
    return this;
  }

  public FieldMask getUpdateMask() {
    return updateMask;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UpdateMaterializationSetRequest that = (UpdateMaterializationSetRequest) o;
    return Objects.equals(materializationSet, that.materializationSet)
        && Objects.equals(materializationSetId, that.materializationSetId)
        && Objects.equals(requestId, that.requestId)
        && Objects.equals(updateMask, that.updateMask);
  }

  @Override
  public int hashCode() {
    return Objects.hash(materializationSet, materializationSetId, requestId, updateMask);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdateMaterializationSetRequest.class)
        .add("materializationSet", materializationSet)
        .add("materializationSetId", materializationSetId)
        .add("requestId", requestId)
        .add("updateMask", updateMask)
        .toString();
  }
}

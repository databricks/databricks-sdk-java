// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Collection;
import java.util.Objects;

/**
 * Progress and outcomes of the runs requested by `TriggerMaterializationSet`. Run outcomes are read
 * from Jobs, including after the operation finishes. If Jobs no longer provides a run's status,
 * reading the operation returns a status-read error.
 *
 * <p>Once all requested runs have finished, the operation fails if any run failed. Otherwise, it is
 * cancelled if any run was cancelled, and succeeds if all runs succeeded.
 */
@Generated
public class MaterializationSetTriggerProgress {
  /**
   * The requested materialization time at millisecond precision. Unset if no time was specified in
   * the request.
   */
  @JsonProperty("materialization_time")
  private Timestamp materializationTime;

  /** One entry per requested run, including runs that fail or are cancelled before submission. */
  @JsonProperty("runs")
  private Collection<MaterializationRunProgress> runs;

  public MaterializationSetTriggerProgress setMaterializationTime(Timestamp materializationTime) {
    this.materializationTime = materializationTime;
    return this;
  }

  public Timestamp getMaterializationTime() {
    return materializationTime;
  }

  public MaterializationSetTriggerProgress setRuns(Collection<MaterializationRunProgress> runs) {
    this.runs = runs;
    return this;
  }

  public Collection<MaterializationRunProgress> getRuns() {
    return runs;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    MaterializationSetTriggerProgress that = (MaterializationSetTriggerProgress) o;
    return Objects.equals(materializationTime, that.materializationTime)
        && Objects.equals(runs, that.runs);
  }

  @Override
  public int hashCode() {
    return Objects.hash(materializationTime, runs);
  }

  @Override
  public String toString() {
    return new ToStringer(MaterializationSetTriggerProgress.class)
        .add("materializationTime", materializationTime)
        .add("runs", runs)
        .toString();
  }
}

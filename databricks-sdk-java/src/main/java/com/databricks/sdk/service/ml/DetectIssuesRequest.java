// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** A request to start an issue detection run over an experiment's traces. */
@Generated
public class DetectIssuesRequest {
  /**
   * Restricts the run to traces that match this filter, written in MLflow's trace search syntax:
   * conditions joined with AND, on fields such as trace.status, trace.name, trace.timestamp_ms,
   * trace.execution_time_ms, tags.<key> and metadata.<key>. For example: `trace.timestamp_ms >
   * 1711089570679 AND tags.env = 'prod'`. DetectIssues doesn't parse the filter, so a filter that
   * MLflow rejects fails the run. The filter can be at most 2048 UTF-8 bytes, with no control
   * characters.
   *
   * <p>The run has no default time window. When the filter has no bounds on trace.timestamp_ms, or
   * is unset, the run's agent chooses which matching traces to analyze. It starts with a broad
   * search of the most recent traces, and adds targeted searches, such as for traces with errors,
   * slow traces and particular trace names. Each search returns at most 100 traces. That limit
   * applies to each search rather than to the run, and the run doesn't promise to cover every
   * matching trace: it analyzes the traces its searches return, without sampling them at random.
   */
  @JsonProperty("filter_string")
  private String filterString;

  /**
   * A token the caller generates to make the request safe to retry. Generate a new token, such as a
   * random UUID, for each run to start, and send the same token when retrying that request. A
   * request with the same token as the caller's earlier request in the experiment returns the run
   * that request started, instead of starting another. Requests with different tokens, or without
   * one, each start a run. The token can be any string of at most 64 characters, with no control
   * characters. For example, `6b2d1c7e-4f3a-4e8b-9a1d-2c5e7f9b0a13`.
   */
  @JsonProperty("idempotency_token")
  private String idempotencyToken;

  /**
   * The experiment whose traces the run analyzes, as `experiments/{experiment}`, where
   * `{experiment}` is the experiment ID. For example, `experiments/1234567890`.
   */
  @JsonIgnore private String parent;

  /**
   * The SQL warehouse the run reads the experiment's traces through. If set, every trace read uses
   * this warehouse; when unset, the run uses the compute the experiment's traces page would choose
   * for the caller.
   */
  @JsonProperty("sql_warehouse_id")
  private String sqlWarehouseId;

  /**
   * Restricts the run to exactly these traces, such as the traces a user selected. When set, the
   * run's agent reads only these traces, and the request can't also set `filter_string`. Each ID is
   * a Unity Catalog trace ID: 32 lowercase hex digits, with no `tr-` prefix. The list can hold at
   * most 100 distinct IDs. For example, `5b8aedc3e2a4f1b09c7d6e5f4a3b2c1d`.
   */
  @JsonProperty("trace_ids")
  private Collection<String> traceIds;

  public DetectIssuesRequest setFilterString(String filterString) {
    this.filterString = filterString;
    return this;
  }

  public String getFilterString() {
    return filterString;
  }

  public DetectIssuesRequest setIdempotencyToken(String idempotencyToken) {
    this.idempotencyToken = idempotencyToken;
    return this;
  }

  public String getIdempotencyToken() {
    return idempotencyToken;
  }

  public DetectIssuesRequest setParent(String parent) {
    this.parent = parent;
    return this;
  }

  public String getParent() {
    return parent;
  }

  public DetectIssuesRequest setSqlWarehouseId(String sqlWarehouseId) {
    this.sqlWarehouseId = sqlWarehouseId;
    return this;
  }

  public String getSqlWarehouseId() {
    return sqlWarehouseId;
  }

  public DetectIssuesRequest setTraceIds(Collection<String> traceIds) {
    this.traceIds = traceIds;
    return this;
  }

  public Collection<String> getTraceIds() {
    return traceIds;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    DetectIssuesRequest that = (DetectIssuesRequest) o;
    return Objects.equals(filterString, that.filterString)
        && Objects.equals(idempotencyToken, that.idempotencyToken)
        && Objects.equals(parent, that.parent)
        && Objects.equals(sqlWarehouseId, that.sqlWarehouseId)
        && Objects.equals(traceIds, that.traceIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(filterString, idempotencyToken, parent, sqlWarehouseId, traceIds);
  }

  @Override
  public String toString() {
    return new ToStringer(DetectIssuesRequest.class)
        .add("filterString", filterString)
        .add("idempotencyToken", idempotencyToken)
        .add("parent", parent)
        .add("sqlWarehouseId", sqlWarehouseId)
        .add("traceIds", traceIds)
        .toString();
  }
}

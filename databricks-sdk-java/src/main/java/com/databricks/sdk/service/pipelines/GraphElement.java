// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** One element of a pipeline update's graph: a dataset, sink or flow. */
@Generated
public class GraphElement {
  /** Set when the element is a dataset defined by the pipeline; see Dataset.dataset_type. */
  @JsonProperty("dataset")
  private Dataset dataset;

  /**
   * Set when the element is a flow: a query that reads data and writes to one dataset or sink.
   * Every flow is returned as an element, including the flow that defines a materialized view or
   * view.
   */
  @JsonProperty("flow")
  private Flow flow;

  /**
   * Always set. Fully qualified and unquoted, e.g. `main.sales.orders`, when the pipeline qualifies
   * the element. Unique among elements of the same kind.
   */
  @JsonProperty("identifier")
  private String identifier;

  /**
   * Set when the element is a sink: an external destination written by the pipeline, such as a
   * Kafka topic or Delta table.
   */
  @JsonProperty("sink")
  private Sink sink;

  public GraphElement setDataset(Dataset dataset) {
    this.dataset = dataset;
    return this;
  }

  public Dataset getDataset() {
    return dataset;
  }

  public GraphElement setFlow(Flow flow) {
    this.flow = flow;
    return this;
  }

  public Flow getFlow() {
    return flow;
  }

  public GraphElement setIdentifier(String identifier) {
    this.identifier = identifier;
    return this;
  }

  public String getIdentifier() {
    return identifier;
  }

  public GraphElement setSink(Sink sink) {
    this.sink = sink;
    return this;
  }

  public Sink getSink() {
    return sink;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    GraphElement that = (GraphElement) o;
    return Objects.equals(dataset, that.dataset)
        && Objects.equals(flow, that.flow)
        && Objects.equals(identifier, that.identifier)
        && Objects.equals(sink, that.sink);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataset, flow, identifier, sink);
  }

  @Override
  public String toString() {
    return new ToStringer(GraphElement.class)
        .add("dataset", dataset)
        .add("flow", flow)
        .add("identifier", identifier)
        .add("sink", sink)
        .toString();
  }
}

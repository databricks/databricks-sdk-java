// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** A flow defined by the pipeline. */
@Generated
public class Flow {
  /** The type of the flow. INCREMENTAL is deprecated and never returned. */
  @JsonProperty("flow_type")
  private FlowType flowType;

  /**
   * The datasets of this pipeline this flow reads. Reads outside the pipeline are not represented.
   */
  @JsonProperty("input_datasets")
  private Collection<String> inputDatasets;

  /** The dataset this flow writes. */
  @JsonProperty("output_dataset")
  private String outputDataset;

  /** The sink this flow writes. */
  @JsonProperty("output_sink")
  private String outputSink;

  public Flow setFlowType(FlowType flowType) {
    this.flowType = flowType;
    return this;
  }

  public FlowType getFlowType() {
    return flowType;
  }

  public Flow setInputDatasets(Collection<String> inputDatasets) {
    this.inputDatasets = inputDatasets;
    return this;
  }

  public Collection<String> getInputDatasets() {
    return inputDatasets;
  }

  public Flow setOutputDataset(String outputDataset) {
    this.outputDataset = outputDataset;
    return this;
  }

  public String getOutputDataset() {
    return outputDataset;
  }

  public Flow setOutputSink(String outputSink) {
    this.outputSink = outputSink;
    return this;
  }

  public String getOutputSink() {
    return outputSink;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Flow that = (Flow) o;
    return Objects.equals(flowType, that.flowType)
        && Objects.equals(inputDatasets, that.inputDatasets)
        && Objects.equals(outputDataset, that.outputDataset)
        && Objects.equals(outputSink, that.outputSink);
  }

  @Override
  public int hashCode() {
    return Objects.hash(flowType, inputDatasets, outputDataset, outputSink);
  }

  @Override
  public String toString() {
    return new ToStringer(Flow.class)
        .add("flowType", flowType)
        .add("inputDatasets", inputDatasets)
        .add("outputDataset", outputDataset)
        .add("outputSink", outputSink)
        .toString();
  }
}

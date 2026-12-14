// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** A dataset defined by the pipeline. */
@Generated
public class Dataset {
  /** The type of the dataset. TABLE is deprecated and never returned. */
  @JsonProperty("dataset_type")
  private DatasetType datasetType;

  /** The flows that write to this dataset. */
  @JsonProperty("input_flows")
  private Collection<String> inputFlows;

  /** Whether the dataset is private to the pipeline, i.e. not published to the catalog. */
  @JsonProperty("is_private")
  private Boolean isPrivate;

  public Dataset setDatasetType(DatasetType datasetType) {
    this.datasetType = datasetType;
    return this;
  }

  public DatasetType getDatasetType() {
    return datasetType;
  }

  public Dataset setInputFlows(Collection<String> inputFlows) {
    this.inputFlows = inputFlows;
    return this;
  }

  public Collection<String> getInputFlows() {
    return inputFlows;
  }

  public Dataset setIsPrivate(Boolean isPrivate) {
    this.isPrivate = isPrivate;
    return this;
  }

  public Boolean getIsPrivate() {
    return isPrivate;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Dataset that = (Dataset) o;
    return Objects.equals(datasetType, that.datasetType)
        && Objects.equals(inputFlows, that.inputFlows)
        && Objects.equals(isPrivate, that.isPrivate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(datasetType, inputFlows, isPrivate);
  }

  @Override
  public String toString() {
    return new ToStringer(Dataset.class)
        .add("datasetType", datasetType)
        .add("inputFlows", inputFlows)
        .add("isPrivate", isPrivate)
        .toString();
  }
}

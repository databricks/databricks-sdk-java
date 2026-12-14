// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** A sink defined by the pipeline. */
@Generated
public class Sink {
  /** The format of the sink, e.g. "delta" or "kafka". */
  @JsonProperty("format")
  private String format;

  /** The flows that write to this sink. */
  @JsonProperty("input_flows")
  private Collection<String> inputFlows;

  public Sink setFormat(String format) {
    this.format = format;
    return this;
  }

  public String getFormat() {
    return format;
  }

  public Sink setInputFlows(Collection<String> inputFlows) {
    this.inputFlows = inputFlows;
    return this;
  }

  public Collection<String> getInputFlows() {
    return inputFlows;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Sink that = (Sink) o;
    return Objects.equals(format, that.format) && Objects.equals(inputFlows, that.inputFlows);
  }

  @Override
  public int hashCode() {
    return Objects.hash(format, inputFlows);
  }

  @Override
  public String toString() {
    return new ToStringer(Sink.class)
        .add("format", format)
        .add("inputFlows", inputFlows)
        .toString();
  }
}

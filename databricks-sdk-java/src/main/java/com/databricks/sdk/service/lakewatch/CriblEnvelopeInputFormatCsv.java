// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.Objects;

/** `_raw` contains one CSV row. */
@Generated
public class CriblEnvelopeInputFormatCsv {
  /** Parsing options supported by the from_csv function. */
  @JsonProperty("options")
  private Map<String, String> options;

  public CriblEnvelopeInputFormatCsv setOptions(Map<String, String> options) {
    this.options = options;
    return this;
  }

  public Map<String, String> getOptions() {
    return options;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CriblEnvelopeInputFormatCsv that = (CriblEnvelopeInputFormatCsv) o;
    return Objects.equals(options, that.options);
  }

  @Override
  public int hashCode() {
    return Objects.hash(options);
  }

  @Override
  public String toString() {
    return new ToStringer(CriblEnvelopeInputFormatCsv.class).add("options", options).toString();
  }
}

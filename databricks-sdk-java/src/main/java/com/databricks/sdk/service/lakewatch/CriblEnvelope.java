// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Promotes the object in a Cribl event's `_raw` field to the event body. */
@Generated
public class CriblEnvelope {
  /**
   * Whether to retain every field outside `_raw` under `data.lw_header`. The event in `_raw`
   * remains at the root. When retained, this header replaces an existing `lw_header` field in that
   * event. Must be set explicitly.
   */
  @JsonProperty("header_retention")
  private Boolean headerRetention;

  /** Format-specific configuration for `_raw`. Must be specified explicitly. */
  @JsonProperty("input_format")
  private CriblEnvelopeInputFormat inputFormat;

  public CriblEnvelope setHeaderRetention(Boolean headerRetention) {
    this.headerRetention = headerRetention;
    return this;
  }

  public Boolean getHeaderRetention() {
    return headerRetention;
  }

  public CriblEnvelope setInputFormat(CriblEnvelopeInputFormat inputFormat) {
    this.inputFormat = inputFormat;
    return this;
  }

  public CriblEnvelopeInputFormat getInputFormat() {
    return inputFormat;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CriblEnvelope that = (CriblEnvelope) o;
    return Objects.equals(headerRetention, that.headerRetention)
        && Objects.equals(inputFormat, that.inputFormat);
  }

  @Override
  public int hashCode() {
    return Objects.hash(headerRetention, inputFormat);
  }

  @Override
  public String toString() {
    return new ToStringer(CriblEnvelope.class)
        .add("headerRetention", headerRetention)
        .add("inputFormat", inputFormat)
        .toString();
  }
}

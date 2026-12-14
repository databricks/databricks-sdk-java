// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Format of the event held in `_raw`. Exactly one variant must be set. */
@Generated
public class CriblEnvelopeInputFormat {
  /** `_raw` is a single CSV row with from_csv options. */
  @JsonProperty("csv")
  private CriblEnvelopeInputFormatCsv csv;

  /** `_raw` is already a JSON object. */
  @JsonProperty("json_object")
  private CriblEnvelopeInputFormatJsonObject jsonObject;

  /** `_raw` is a string containing an encoded JSON object. */
  @JsonProperty("json_string")
  private CriblEnvelopeInputFormatJsonString jsonString;

  /** `_raw` is a single XML event with XML-specific options. */
  @JsonProperty("xml")
  private CriblEnvelopeInputFormatXml xml;

  public CriblEnvelopeInputFormat setCsv(CriblEnvelopeInputFormatCsv csv) {
    this.csv = csv;
    return this;
  }

  public CriblEnvelopeInputFormatCsv getCsv() {
    return csv;
  }

  public CriblEnvelopeInputFormat setJsonObject(CriblEnvelopeInputFormatJsonObject jsonObject) {
    this.jsonObject = jsonObject;
    return this;
  }

  public CriblEnvelopeInputFormatJsonObject getJsonObject() {
    return jsonObject;
  }

  public CriblEnvelopeInputFormat setJsonString(CriblEnvelopeInputFormatJsonString jsonString) {
    this.jsonString = jsonString;
    return this;
  }

  public CriblEnvelopeInputFormatJsonString getJsonString() {
    return jsonString;
  }

  public CriblEnvelopeInputFormat setXml(CriblEnvelopeInputFormatXml xml) {
    this.xml = xml;
    return this;
  }

  public CriblEnvelopeInputFormatXml getXml() {
    return xml;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CriblEnvelopeInputFormat that = (CriblEnvelopeInputFormat) o;
    return Objects.equals(csv, that.csv)
        && Objects.equals(jsonObject, that.jsonObject)
        && Objects.equals(jsonString, that.jsonString)
        && Objects.equals(xml, that.xml);
  }

  @Override
  public int hashCode() {
    return Objects.hash(csv, jsonObject, jsonString, xml);
  }

  @Override
  public String toString() {
    return new ToStringer(CriblEnvelopeInputFormat.class)
        .add("csv", csv)
        .add("jsonObject", jsonObject)
        .add("jsonString", jsonString)
        .add("xml", xml)
        .toString();
  }
}

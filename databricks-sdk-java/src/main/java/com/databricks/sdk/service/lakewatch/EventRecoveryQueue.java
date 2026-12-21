// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Settings for event recovery, which keeps the records a datasource reads but cannot parse or match
 * in a recovery table, where they can be queried and recovered. The other records continue to their
 * usual tables. Event recovery retains records that no parser matched. On an Auto Loader datasource
 * it also retains malformed records in the JSON, JSONL, CSV and XML formats, and source records
 * that the configured `envelope` could not unwrap.
 */
@Generated
public class EventRecoveryQueue {
  /**
   * Whether event recovery retains the records the datasource cannot parse or match. On create, an
   * omitted value defaults to enabled for a datasource that supports event recovery, and to
   * disabled otherwise. On update, clearing this value leaves the saved setting unchanged. A change
   * takes effect on the next ingestion run. Turning event recovery on for a datasource that does
   * not support it is rejected. With no parsers, only an Auto Loader datasource in the JSON, JSONL,
   * CSV or XML format retains records: its malformed records and the records that could not be
   * unwrapped. Any other datasource with no parsers retains nothing.
   */
  @JsonProperty("enabled")
  private Boolean enabled;

  public EventRecoveryQueue setEnabled(Boolean enabled) {
    this.enabled = enabled;
    return this;
  }

  public Boolean getEnabled() {
    return enabled;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    EventRecoveryQueue that = (EventRecoveryQueue) o;
    return Objects.equals(enabled, that.enabled);
  }

  @Override
  public int hashCode() {
    return Objects.hash(enabled);
  }

  @Override
  public String toString() {
    return new ToStringer(EventRecoveryQueue.class).add("enabled", enabled).toString();
  }
}

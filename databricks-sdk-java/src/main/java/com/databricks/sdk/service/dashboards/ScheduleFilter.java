// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.dashboards;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A value applied to one filter widget on the dashboard when the schedule runs. */
@Generated
public class ScheduleFilter {
  /** When true, the filter excludes the given values instead of including them. */
  @JsonProperty("is_exclude")
  private Boolean isExclude;

  /**
   * The URL identifier of the page containing the filter widget. This is the value of the `name`
   * field of the corresponding entry under `pages` in the serialized dashboard definition.
   */
  @JsonProperty("page_id")
  private String pageId;

  /**
   * The filter value. The format depends on the filter type: - For text and single-select filters,
   * provide a single value (e.g. `"value"`). - For date and datetime filters, provide the value in
   * ISO 8601 format (e.g. `"2000-01-01T00:00:00"`). - For multi-select filters, provide a JSON
   * array of values (e.g. `"[\"value1\",\"value2\"]"`). - For range and date range filters, provide
   * a JSON object with `start` and `end` (e.g. `"{\"start\":\"1\",\"end\":\"10\"}"`). To select the
   * empty string, include `""` in a JSON array (e.g. `"[\"\"]"`).
   */
  @JsonProperty("value")
  private String value;

  /**
   * The URL identifier of the filter widget. This is the value of the `name` field of the
   * corresponding widget under that page's `layout` in the serialized dashboard definition.
   */
  @JsonProperty("widget_id")
  private String widgetId;

  public ScheduleFilter setIsExclude(Boolean isExclude) {
    this.isExclude = isExclude;
    return this;
  }

  public Boolean getIsExclude() {
    return isExclude;
  }

  public ScheduleFilter setPageId(String pageId) {
    this.pageId = pageId;
    return this;
  }

  public String getPageId() {
    return pageId;
  }

  public ScheduleFilter setValue(String value) {
    this.value = value;
    return this;
  }

  public String getValue() {
    return value;
  }

  public ScheduleFilter setWidgetId(String widgetId) {
    this.widgetId = widgetId;
    return this;
  }

  public String getWidgetId() {
    return widgetId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ScheduleFilter that = (ScheduleFilter) o;
    return Objects.equals(isExclude, that.isExclude)
        && Objects.equals(pageId, that.pageId)
        && Objects.equals(value, that.value)
        && Objects.equals(widgetId, that.widgetId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isExclude, pageId, value, widgetId);
  }

  @Override
  public String toString() {
    return new ToStringer(ScheduleFilter.class)
        .add("isExclude", isExclude)
        .add("pageId", pageId)
        .add("value", value)
        .add("widgetId", widgetId)
        .toString();
  }
}

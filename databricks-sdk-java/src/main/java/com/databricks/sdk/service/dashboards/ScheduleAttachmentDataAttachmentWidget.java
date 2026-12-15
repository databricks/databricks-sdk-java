// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.dashboards;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Identifies the dashboard widget whose data is attached. */
@Generated
public class ScheduleAttachmentDataAttachmentWidget {
  /**
   * The URL identifier of the page containing the widget. This is the value of the `name` field of
   * the corresponding entry under `pages` in the serialized dashboard definition.
   */
  @JsonProperty("page_id")
  private String pageId;

  /**
   * The URL identifier of the widget. This is the value of the `name` field of the corresponding
   * widget under that page's `layout` in the serialized dashboard definition.
   */
  @JsonProperty("widget_id")
  private String widgetId;

  public ScheduleAttachmentDataAttachmentWidget setPageId(String pageId) {
    this.pageId = pageId;
    return this;
  }

  public String getPageId() {
    return pageId;
  }

  public ScheduleAttachmentDataAttachmentWidget setWidgetId(String widgetId) {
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
    ScheduleAttachmentDataAttachmentWidget that = (ScheduleAttachmentDataAttachmentWidget) o;
    return Objects.equals(pageId, that.pageId) && Objects.equals(widgetId, that.widgetId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageId, widgetId);
  }

  @Override
  public String toString() {
    return new ToStringer(ScheduleAttachmentDataAttachmentWidget.class)
        .add("pageId", pageId)
        .add("widgetId", widgetId)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.dashboards;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * The configuration for the tabular data files attached to the dashboard snapshot. `widgets` lists
 * the widgets whose data is exported and `file_format` is the output format.
 */
@Generated
public class ScheduleAttachmentDataAttachment {
  /**
   * The file format of the exported tabular data files. Required: one of `FILE_FORMAT_CSV`,
   * `FILE_FORMAT_TSV`, or `FILE_FORMAT_EXCEL`.
   */
  @JsonProperty("file_format")
  private ScheduleAttachmentDataAttachmentFileFormat fileFormat;

  /**
   * When true, the dashboard filter values applied when the schedule runs are included alongside
   * the tabular data as an additional attached file.
   */
  @JsonProperty("include_applied_filters")
  private Boolean includeAppliedFilters;

  /**
   * The widgets whose underlying data is exported. At least one widget must be referenced unless
   * `include_applied_filters` is true. The number of widgets per schedule is limited to 5 by
   * default, across all pages. This limit is configurable on the server. Requests that exceed the
   * configured limit are rejected.
   */
  @JsonProperty("widgets")
  private Collection<ScheduleAttachmentDataAttachmentWidget> widgets;

  public ScheduleAttachmentDataAttachment setFileFormat(
      ScheduleAttachmentDataAttachmentFileFormat fileFormat) {
    this.fileFormat = fileFormat;
    return this;
  }

  public ScheduleAttachmentDataAttachmentFileFormat getFileFormat() {
    return fileFormat;
  }

  public ScheduleAttachmentDataAttachment setIncludeAppliedFilters(Boolean includeAppliedFilters) {
    this.includeAppliedFilters = includeAppliedFilters;
    return this;
  }

  public Boolean getIncludeAppliedFilters() {
    return includeAppliedFilters;
  }

  public ScheduleAttachmentDataAttachment setWidgets(
      Collection<ScheduleAttachmentDataAttachmentWidget> widgets) {
    this.widgets = widgets;
    return this;
  }

  public Collection<ScheduleAttachmentDataAttachmentWidget> getWidgets() {
    return widgets;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ScheduleAttachmentDataAttachment that = (ScheduleAttachmentDataAttachment) o;
    return Objects.equals(fileFormat, that.fileFormat)
        && Objects.equals(includeAppliedFilters, that.includeAppliedFilters)
        && Objects.equals(widgets, that.widgets);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fileFormat, includeAppliedFilters, widgets);
  }

  @Override
  public String toString() {
    return new ToStringer(ScheduleAttachmentDataAttachment.class)
        .add("fileFormat", fileFormat)
        .add("includeAppliedFilters", includeAppliedFilters)
        .add("widgets", widgets)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.dashboards;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * A schedule periodically runs a dashboard on a cron cadence. Each run executes the dashboard's
 * queries to refresh its cached data and sends a snapshot of the dashboard to the schedule's
 * subscribers. See [Manage scheduled dashboard updates and subscriptions] for details.
 *
 * <p>[Manage scheduled dashboard updates and subscriptions]:
 * https://docs.databricks.com/dashboards/share/schedule-subscribe
 */
@Generated
public class Schedule {
  /**
   * The configuration for the files attached to the dashboard snapshot notification. It controls
   * the underlying data of dashboard widgets that are attached as data files and which pages are
   * included in the attached PDF. If not specified, only the first dashboard page is included in
   * the attached PDF, and no tabular data files are attached.
   */
  @JsonProperty("attachment")
  private ScheduleAttachment attachment;

  /** A timestamp indicating when the schedule was created. */
  @JsonProperty("create_time")
  private String createTime;

  /** The cron expression and time zone that define when the schedule runs. */
  @JsonProperty("cron_schedule")
  private CronSchedule cronSchedule;

  /** Allows users to specify a custom subject line on the email sent to subscribers. */
  @JsonProperty("custom_subject")
  private String customSubject;

  /** UUID identifying the dashboard to which the schedule belongs. */
  @JsonProperty("dashboard_id")
  private String dashboardId;

  /** The name of the schedule, as shown in the dashboard's list of schedules. */
  @JsonProperty("display_name")
  private String displayName;

  /**
   * The etag for the schedule. Must be left empty on create, must be provided on updates to ensure
   * that the schedule has not been modified since the last read, and can be optionally provided on
   * delete.
   */
  @JsonProperty("etag")
  private String etag;

  /**
   * Dashboard filter values applied during schedule execution. Each entry targets a filter widget
   * by `page_id` and `widget_id`. The limit is server-configured.
   */
  @JsonProperty("filters")
  private Collection<ScheduleFilter> filters;

  /**
   * Whether the schedule is paused. A paused schedule keeps its configuration and subscribers, but
   * the dashboard is not refreshed and no notifications are sent until the schedule is unpaused.
   */
  @JsonProperty("pause_status")
  private SchedulePauseStatus pauseStatus;

  /** UUID identifying the schedule. */
  @JsonProperty("schedule_id")
  private String scheduleId;

  /** A timestamp indicating when the schedule was last updated. */
  @JsonProperty("update_time")
  private String updateTime;

  /**
   * The ID of the SQL warehouse that runs the dashboard's queries during scheduled refreshes. If
   * omitted, the warehouse of the published dashboard is used.
   */
  @JsonProperty("warehouse_id")
  private String warehouseId;

  public Schedule setAttachment(ScheduleAttachment attachment) {
    this.attachment = attachment;
    return this;
  }

  public ScheduleAttachment getAttachment() {
    return attachment;
  }

  public Schedule setCreateTime(String createTime) {
    this.createTime = createTime;
    return this;
  }

  public String getCreateTime() {
    return createTime;
  }

  public Schedule setCronSchedule(CronSchedule cronSchedule) {
    this.cronSchedule = cronSchedule;
    return this;
  }

  public CronSchedule getCronSchedule() {
    return cronSchedule;
  }

  public Schedule setCustomSubject(String customSubject) {
    this.customSubject = customSubject;
    return this;
  }

  public String getCustomSubject() {
    return customSubject;
  }

  public Schedule setDashboardId(String dashboardId) {
    this.dashboardId = dashboardId;
    return this;
  }

  public String getDashboardId() {
    return dashboardId;
  }

  public Schedule setDisplayName(String displayName) {
    this.displayName = displayName;
    return this;
  }

  public String getDisplayName() {
    return displayName;
  }

  public Schedule setEtag(String etag) {
    this.etag = etag;
    return this;
  }

  public String getEtag() {
    return etag;
  }

  public Schedule setFilters(Collection<ScheduleFilter> filters) {
    this.filters = filters;
    return this;
  }

  public Collection<ScheduleFilter> getFilters() {
    return filters;
  }

  public Schedule setPauseStatus(SchedulePauseStatus pauseStatus) {
    this.pauseStatus = pauseStatus;
    return this;
  }

  public SchedulePauseStatus getPauseStatus() {
    return pauseStatus;
  }

  public Schedule setScheduleId(String scheduleId) {
    this.scheduleId = scheduleId;
    return this;
  }

  public String getScheduleId() {
    return scheduleId;
  }

  public Schedule setUpdateTime(String updateTime) {
    this.updateTime = updateTime;
    return this;
  }

  public String getUpdateTime() {
    return updateTime;
  }

  public Schedule setWarehouseId(String warehouseId) {
    this.warehouseId = warehouseId;
    return this;
  }

  public String getWarehouseId() {
    return warehouseId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Schedule that = (Schedule) o;
    return Objects.equals(attachment, that.attachment)
        && Objects.equals(createTime, that.createTime)
        && Objects.equals(cronSchedule, that.cronSchedule)
        && Objects.equals(customSubject, that.customSubject)
        && Objects.equals(dashboardId, that.dashboardId)
        && Objects.equals(displayName, that.displayName)
        && Objects.equals(etag, that.etag)
        && Objects.equals(filters, that.filters)
        && Objects.equals(pauseStatus, that.pauseStatus)
        && Objects.equals(scheduleId, that.scheduleId)
        && Objects.equals(updateTime, that.updateTime)
        && Objects.equals(warehouseId, that.warehouseId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        attachment,
        createTime,
        cronSchedule,
        customSubject,
        dashboardId,
        displayName,
        etag,
        filters,
        pauseStatus,
        scheduleId,
        updateTime,
        warehouseId);
  }

  @Override
  public String toString() {
    return new ToStringer(Schedule.class)
        .add("attachment", attachment)
        .add("createTime", createTime)
        .add("cronSchedule", cronSchedule)
        .add("customSubject", customSubject)
        .add("dashboardId", dashboardId)
        .add("displayName", displayName)
        .add("etag", etag)
        .add("filters", filters)
        .add("pauseStatus", pauseStatus)
        .add("scheduleId", scheduleId)
        .add("updateTime", updateTime)
        .add("warehouseId", warehouseId)
        .toString();
  }
}

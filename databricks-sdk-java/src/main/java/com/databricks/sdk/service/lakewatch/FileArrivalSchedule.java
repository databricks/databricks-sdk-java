// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Timing for a datasource schedule that runs when new files arrive at the datasource's location.
 */
@Generated
public class FileArrivalSchedule {
  /**
   * Minimum time since the trigger last fired before it starts another run, as a duration string
   * (e.g. `10m`). Must be at least `1m`.
   */
  @JsonProperty("min_time_between_triggers")
  private String minTimeBetweenTriggers;

  /**
   * How long no new files must arrive before a run starts, as a duration string (e.g. `5m`). Each
   * new file restarts the wait. Must be at least `1m` when set; unset means no wait.
   */
  @JsonProperty("wait_after_last_change")
  private String waitAfterLastChange;

  public FileArrivalSchedule setMinTimeBetweenTriggers(String minTimeBetweenTriggers) {
    this.minTimeBetweenTriggers = minTimeBetweenTriggers;
    return this;
  }

  public String getMinTimeBetweenTriggers() {
    return minTimeBetweenTriggers;
  }

  public FileArrivalSchedule setWaitAfterLastChange(String waitAfterLastChange) {
    this.waitAfterLastChange = waitAfterLastChange;
    return this;
  }

  public String getWaitAfterLastChange() {
    return waitAfterLastChange;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    FileArrivalSchedule that = (FileArrivalSchedule) o;
    return Objects.equals(minTimeBetweenTriggers, that.minTimeBetweenTriggers)
        && Objects.equals(waitAfterLastChange, that.waitAfterLastChange);
  }

  @Override
  public int hashCode() {
    return Objects.hash(minTimeBetweenTriggers, waitAfterLastChange);
  }

  @Override
  public String toString() {
    return new ToStringer(FileArrivalSchedule.class)
        .add("minTimeBetweenTriggers", minTimeBetweenTriggers)
        .add("waitAfterLastChange", waitAfterLastChange)
        .toString();
  }
}

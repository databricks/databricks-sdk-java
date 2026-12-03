// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Duration;
import java.util.Objects;

/**
 * A sawtooth window served via the hybrid batch + streaming path. The batch pipeline maintains
 * daily partial aggregates for the bulk of the window while the streaming pipeline maintains the
 * most recent day(s), and serving merges them on read. Same field shape as RollingWindow, but a
 * distinct type so the control plane can explicitly identify hybrid (sawtooth) features rather than
 * inferring hybrid behavior from window_duration.
 */
@Generated
public class SawtoothWindow {
  /** Delay is not currently supported for Sawtooth windows. */
  @JsonProperty("delay")
  private Duration delay;

  /**
   * How often the batch-computed part of the window refreshes. The served window covers between
   * window_duration - step and window_duration of data. Must be one of 1h, 2h, 3h, 4h, 6h, 8h, 12h
   * or 24h, and window_duration must be more than twice the step. Defaults to 24h.
   */
  @JsonProperty("step")
  private Duration step;

  /**
   * The duration of the window. Must be positive and span more than twice the step (two days at the
   * default 24h step) when set, so that both the batch (N-1 day) and stale-path (N-2 day) partial
   * aggregates are well defined. The duration need not be a whole number of days (e.g. 3 days 15
   * minutes is allowed). Absent means lifetime (aggregate over the entity's entire history).
   */
  @JsonProperty("window_duration")
  private Duration windowDuration;

  public SawtoothWindow setDelay(Duration delay) {
    this.delay = delay;
    return this;
  }

  public Duration getDelay() {
    return delay;
  }

  public SawtoothWindow setStep(Duration step) {
    this.step = step;
    return this;
  }

  public Duration getStep() {
    return step;
  }

  public SawtoothWindow setWindowDuration(Duration windowDuration) {
    this.windowDuration = windowDuration;
    return this;
  }

  public Duration getWindowDuration() {
    return windowDuration;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    SawtoothWindow that = (SawtoothWindow) o;
    return Objects.equals(delay, that.delay)
        && Objects.equals(step, that.step)
        && Objects.equals(windowDuration, that.windowDuration);
  }

  @Override
  public int hashCode() {
    return Objects.hash(delay, step, windowDuration);
  }

  @Override
  public String toString() {
    return new ToStringer(SawtoothWindow.class)
        .add("delay", delay)
        .add("step", step)
        .add("windowDuration", windowDuration)
        .toString();
  }
}

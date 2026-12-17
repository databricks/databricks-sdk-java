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
   * The step in use, resolved when the feature was created. Always populated on read. Features
   * created before this field existed report their step_duration, or 24 hours when that is unset.
   */
  @JsonProperty("effective_step_duration")
  private Duration effectiveStepDuration;

  /**
   * When serving switches to a step's batch value, relative to the start of that step; before then
   * it serves the previous step's. Resolved from effective_step_duration on every read: 18 hours
   * for a 24-hour step. Training sets use it to match serving.
   */
  @JsonProperty("refresh_cutoff_offset")
  private Duration refreshCutoffOffset;

  /**
   * How often the batch-computed part of the window refreshes. The served window covers between
   * window_duration - step_duration and window_duration of data. Must be one of 1h, 2h, 3h, 4h, 6h,
   * 8h, 12h or 24h, and window_duration must be more than twice the step. Defaults to 24h.
   */
  @JsonProperty("step_duration")
  private Duration stepDuration;

  /** How the step is chosen. The value is returned exactly as it was sent at creation. */
  @JsonProperty("step_policy")
  private SawtoothWindowStepPolicy stepPolicy;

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

  public SawtoothWindow setEffectiveStepDuration(Duration effectiveStepDuration) {
    this.effectiveStepDuration = effectiveStepDuration;
    return this;
  }

  public Duration getEffectiveStepDuration() {
    return effectiveStepDuration;
  }

  public SawtoothWindow setRefreshCutoffOffset(Duration refreshCutoffOffset) {
    this.refreshCutoffOffset = refreshCutoffOffset;
    return this;
  }

  public Duration getRefreshCutoffOffset() {
    return refreshCutoffOffset;
  }

  public SawtoothWindow setStepDuration(Duration stepDuration) {
    this.stepDuration = stepDuration;
    return this;
  }

  public Duration getStepDuration() {
    return stepDuration;
  }

  public SawtoothWindow setStepPolicy(SawtoothWindowStepPolicy stepPolicy) {
    this.stepPolicy = stepPolicy;
    return this;
  }

  public SawtoothWindowStepPolicy getStepPolicy() {
    return stepPolicy;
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
        && Objects.equals(effectiveStepDuration, that.effectiveStepDuration)
        && Objects.equals(refreshCutoffOffset, that.refreshCutoffOffset)
        && Objects.equals(stepDuration, that.stepDuration)
        && Objects.equals(stepPolicy, that.stepPolicy)
        && Objects.equals(windowDuration, that.windowDuration);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        delay,
        effectiveStepDuration,
        refreshCutoffOffset,
        stepDuration,
        stepPolicy,
        windowDuration);
  }

  @Override
  public String toString() {
    return new ToStringer(SawtoothWindow.class)
        .add("delay", delay)
        .add("effectiveStepDuration", effectiveStepDuration)
        .add("refreshCutoffOffset", refreshCutoffOffset)
        .add("stepDuration", stepDuration)
        .add("stepPolicy", stepPolicy)
        .add("windowDuration", windowDuration)
        .toString();
  }
}

package com.databricks.sdk.mixin;

import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import java.time.Clock;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/**
 * Which endpoints of one client keep failing, so that its transfers stop paying a failed attempt on
 * them.
 *
 * <p>Only a failure that a later endpoint then made up for counts: if every endpoint fails, as for
 * a missing file, the request is at fault, not the endpoint. After {@code skipAfter} such transfers
 * in a row, the endpoint is skipped for a cool-off: transfers leave it out. Then one transfer
 * probes it. A success clears the endpoint, and a failed probe doubles its cool-off, up to the
 * maximum. Shared by every transfer of the client, so it takes a lock.
 */
final class FilesExtEndpointHealth {
  private static final Logger LOG = LoggerFactory.getLogger(FilesExtEndpointHealth.class);

  /** The skip thresholds: after how many failures, and the first and longest cool-off. */
  interface Thresholds {
    /** 0 or less turns skipping off. */
    int skipAfterFailures();

    Duration initialCoolOff();

    Duration maxCoolOff();
  }

  /** The endpoints one transfer walks, in order, and the ids of the probes it was given. */
  static final class Order {
    final List<FilesExtEndpoint> endpoints;
    final Map<FilesExtEndpoint, Long> probes;

    Order(List<FilesExtEndpoint> endpoints, Map<FilesExtEndpoint, Long> probes) {
      this.endpoints = Collections.unmodifiableList(endpoints);
      this.probes = Collections.unmodifiableMap(probes);
    }
  }

  private static final class State {
    /** Transfers in a row the endpoint failed and a later endpoint completed. */
    int failures;

    long coolOffMillis;

    /** While set, the endpoint is skipped until then, in the clock's millis. */
    Long skipUntilOrNull;

    /**
     * The probe one transfer was let through with to try the endpoint again after its cool-off. A
     * probe is re-issued with a new id if it hasn't reported within a cool-off, so a transfer that
     * outlives it can't end the newer one.
     */
    Long probeIdOrNull;
  }

  private final Supplier<Clock> clock;
  private final Thresholds thresholds;
  private final Map<FilesExtEndpoint, State> states = new HashMap<>();
  private long nextProbeId;

  /** {@code clock} and {@code thresholds} are read on every call, so tests may change them. */
  FilesExtEndpointHealth(Supplier<Clock> clock, Thresholds thresholds) {
    this.clock = clock;
    this.thresholds = thresholds;
  }

  private long now() {
    return clock.get().millis();
  }

  /**
   * The endpoints a new transfer should walk: all but the skipped ones. The last one is never
   * skipped, so that a transfer always has an endpoint, and keeps the retries the last endpoint
   * gets. The transfer must report the probes it was given, through {@link #recordFailure}, {@link
   * #recordSuccess} or {@link #returnProbe}.
   */
  synchronized Order order(List<FilesExtEndpoint> endpoints) {
    long now = now();
    List<FilesExtEndpoint> result = new ArrayList<>();
    Map<FilesExtEndpoint, Long> probes = new LinkedHashMap<>();
    for (int index = 0; index < endpoints.size(); index++) {
      FilesExtEndpoint endpoint = endpoints.get(index);
      State state = states.get(endpoint);
      if (index + 1 < endpoints.size() && state != null && state.skipUntilOrNull != null) {
        if (now < state.skipUntilOrNull) {
          continue;
        }
        // The cool-off is over: this transfer probes the endpoint, and others keep skipping it
        // until the probe is in. A probe that never reports is re-issued after another cool-off.
        state.probeIdOrNull = ++nextProbeId;
        state.skipUntilOrNull = now + state.coolOffMillis;
        probes.put(endpoint, state.probeIdOrNull);
      }
      result.add(endpoint);
    }
    return new Order(result, probes);
  }

  /**
   * Hands back a probe the transfer never tried the endpoint with, for example because an earlier
   * endpoint took it, so that the next transfer probes it instead of waiting another cool-off.
   */
  synchronized void returnProbe(FilesExtEndpoint endpoint, long probeId) {
    State state = states.get(endpoint);
    if (state != null && state.probeIdOrNull != null && state.probeIdOrNull == probeId) {
      state.probeIdOrNull = null;
      state.skipUntilOrNull = now();
    }
  }

  synchronized void recordSuccess(FilesExtEndpoint endpoint) {
    if (states.remove(endpoint) != null) {
      LOG.debug("{} completed a transfer, so it is no longer skipped", name(endpoint));
    }
  }

  /** {@code probeIdOrNull} is the probe the failed transfer was given for the endpoint, if any. */
  synchronized void recordFailure(FilesExtEndpoint endpoint, Long probeIdOrNull) {
    int skipAfter = thresholds.skipAfterFailures();
    if (skipAfter <= 0) {
      return;
    }
    long now = now();
    State state = states.computeIfAbsent(endpoint, e -> new State());
    if (probeIdOrNull != null && probeIdOrNull.equals(state.probeIdOrNull)) {
      state.probeIdOrNull = null;
      state.coolOffMillis = Math.min(2 * state.coolOffMillis, thresholds.maxCoolOff().toMillis());
      state.skipUntilOrNull = now + state.coolOffMillis;
      LOG.info("{} still fails, skipping it for {}s", name(endpoint), state.coolOffMillis / 1000);
      return;
    }
    if (state.skipUntilOrNull != null) {
      // Tried while skipped: by a transfer that started before the skip or holds a probe since
      // re-issued, while another transfer held the probe, or by an upload that needed it.
      return;
    }
    state.failures++;
    if (state.failures >= skipAfter) {
      state.coolOffMillis = thresholds.initialCoolOff().toMillis();
      state.skipUntilOrNull = now + state.coolOffMillis;
      LOG.warn(
          "{} failed {} transfers in a row that another endpoint then completed, skipping it for"
              + " {}s",
          name(endpoint),
          state.failures,
          state.coolOffMillis / 1000);
    }
  }

  /** The failures in a row counted for the endpoint, or null if it has no state: for tests. */
  synchronized Integer failuresOrNull(FilesExtEndpoint endpoint) {
    State state = states.get(endpoint);
    return state == null ? null : state.failures;
  }

  /** Whether the endpoint is being skipped, or probed, at the clock's time: for tests. */
  synchronized boolean skipping(FilesExtEndpoint endpoint) {
    State state = states.get(endpoint);
    return state != null && state.skipUntilOrNull != null;
  }

  private static String name(FilesExtEndpoint endpoint) {
    return endpoint.kind() + " at " + endpoint.baseUrl();
  }
}

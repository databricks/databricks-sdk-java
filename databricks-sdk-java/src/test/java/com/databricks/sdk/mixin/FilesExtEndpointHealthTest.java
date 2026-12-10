package com.databricks.sdk.mixin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.databricks.sdk.mixin.FilesExtRetry.Cancelled;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.EndpointClient;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

/**
 * The endpoint health of a client, and what the walk reports to it: skip after failures in a row,
 * one probe after the cool-off, recovery.
 */
public class FilesExtEndpointHealthTest {
  private static final FilesExtEndpoint A = new FilesExtEndpoint(Kind.IO_OFFLOAD, "http://a", true);
  private static final FilesExtEndpoint B =
      new FilesExtEndpoint(Kind.FILES_API_V2, "http://b", false);
  private static final List<FilesExtEndpoint> AB = Arrays.asList(A, B);

  /** A clock whose time, in seconds, the test sets. */
  static final class TestClock extends Clock {
    volatile long seconds;

    @Override
    public ZoneId getZone() {
      return ZoneOffset.UTC;
    }

    @Override
    public Clock withZone(ZoneId zone) {
      return this;
    }

    @Override
    public Instant instant() {
      return Instant.ofEpochSecond(seconds);
    }
  }

  /** Small thresholds for the tests: skip after 2, a 10 s cool-off, at most 25 s. */
  private static FilesExtEndpointHealth health(TestClock clock, int skipAfter) {
    return new FilesExtEndpointHealth(
        () -> clock,
        new FilesExtEndpointHealth.Thresholds() {
          @Override
          public int skipAfterFailures() {
            return skipAfter;
          }

          @Override
          public Duration initialCoolOff() {
            return Duration.ofSeconds(10);
          }

          @Override
          public Duration maxCoolOff() {
            return Duration.ofSeconds(25);
          }
        });
  }

  @Test
  void defaults_haveTheirSpecifiedValues() {
    FilesExt.Tuning defaults = new FilesExt.Tuning();
    assertEquals(3, defaults.skipAfterFailures());
    assertEquals(Duration.ofSeconds(120), defaults.initialCoolOff());
    assertEquals(Duration.ofSeconds(1800), defaults.maxCoolOff());
  }

  @Test
  void skipsAfterFailuresInARow_thenProbes() {
    TestClock clock = new TestClock();
    FilesExtEndpointHealth health = health(clock, 2);
    health.recordFailure(A, null);
    assertEquals(AB, health.order(AB).endpoints);
    health.recordFailure(A, null);
    assertEquals(Collections.singletonList(B), health.order(AB).endpoints);

    clock.seconds = 10;
    assertEquals(AB, health.order(AB).endpoints);
    // Only one transfer probes; the others keep skipping until it reports.
    assertEquals(Collections.singletonList(B), health.order(AB).endpoints);
    health.recordSuccess(A);
    assertEquals(AB, health.order(AB).endpoints);
  }

  @Test
  void doublesTheCoolOffAfterAFailedProbe_upToTheMaximum() {
    TestClock clock = new TestClock();
    FilesExtEndpointHealth health = health(clock, 1);
    health.recordFailure(A, null);
    List<Long> skippedFor = new ArrayList<>();
    for (int i = 0; i < 3; i++) {
      long start = clock.seconds;
      FilesExtEndpointHealth.Order order;
      while ((order = health.order(AB)).endpoints.equals(Collections.singletonList(B))) {
        clock.seconds++;
      }
      skippedFor.add(clock.seconds - start);
      health.recordFailure(A, order.probes.get(A));
    }

    assertEquals(Arrays.asList(10L, 20L, 25L), skippedFor);
  }

  @Test
  void neverSkipsTheLastEndpoint() {
    FilesExtEndpointHealth health = health(new TestClock(), 1);
    health.recordFailure(A, null);
    health.recordFailure(B, null);

    assertEquals(Collections.singletonList(B), health.order(AB).endpoints);
    assertEquals(
        Collections.singletonList(A), health.order(Collections.singletonList(A)).endpoints);
  }

  @Test
  void handsAReturnedProbeToTheNextTransfer() {
    TestClock clock = new TestClock();
    FilesExtEndpointHealth health = health(clock, 1);
    health.recordFailure(A, null);
    clock.seconds = 10;

    FilesExtEndpointHealth.Order first = health.order(AB);
    assertEquals(AB, first.endpoints);
    assertEquals(Collections.singleton(A), first.probes.keySet());
    // The transfer never tried A, for example because it planned no request there.
    health.returnProbe(A, first.probes.get(A));
    FilesExtEndpointHealth.Order second = health.order(AB);

    assertEquals(AB, second.endpoints);
    assertEquals(Collections.singleton(A), second.probes.keySet());
    // Without the probe back, a third transfer keeps skipping A until the second reports.
    assertEquals(Collections.singletonList(B), health.order(AB).endpoints);
  }

  @Test
  void ignoresAFailedProbeReportedAfterItWasReissued() {
    TestClock clock = new TestClock();
    FilesExtEndpointHealth health = health(clock, 1);
    health.recordFailure(A, null);
    clock.seconds = 10;
    FilesExtEndpointHealth.Order slow = health.order(AB);
    // The slow transfer hasn't reported within a cool-off, so the probe goes to another transfer.
    clock.seconds = 20;
    FilesExtEndpointHealth.Order fresh = health.order(AB);
    assertEquals(Collections.singleton(A), fresh.probes.keySet());

    health.recordFailure(A, slow.probes.get(A));

    // The late failure ended neither the fresh probe nor the cool-off it runs in.
    assertEquals(Collections.singletonList(B), health.order(AB).endpoints);
    clock.seconds = 30;
    assertEquals(AB, health.order(AB).endpoints);
  }

  @Test
  void ignoresAProbeReturnedAfterItWasReissued() {
    TestClock clock = new TestClock();
    FilesExtEndpointHealth health = health(clock, 1);
    health.recordFailure(A, null);
    clock.seconds = 10;
    FilesExtEndpointHealth.Order slow = health.order(AB);
    clock.seconds = 20;
    health.order(AB);

    health.returnProbe(A, slow.probes.get(A));

    // The fresh probe is still out, so no third transfer probes at once.
    assertEquals(Collections.singletonList(B), health.order(AB).endpoints);
  }

  @Test
  void ignoresFailuresOfTransfersThatStartedBeforeTheSkip_orHoldNoProbe() {
    TestClock clock = new TestClock();
    FilesExtEndpointHealth health = health(clock, 1);
    health.recordFailure(A, null);
    // A transfer that started before the skip: it doesn't re-arm the cool-off.
    clock.seconds = 5;
    health.recordFailure(A, null);
    clock.seconds = 10;
    assertEquals(Collections.singleton(A), health.order(AB).probes.keySet());
    // A transfer that holds no probe: it doesn't end the probe or double the cool-off.
    health.recordFailure(A, null);
    clock.seconds = 20;
    assertEquals(AB, health.order(AB).endpoints);
  }

  @Test
  void withSkippingOff_neverSkips() {
    FilesExtEndpointHealth health = health(new TestClock(), 0);
    for (int i = 0; i < 5; i++) {
      health.recordFailure(A, null);
    }

    assertEquals(AB, health.order(AB).endpoints);
  }

  @Test
  void isThreadSafe_oneSkip_andOneProbe() throws Exception {
    TestClock clock = new TestClock();
    FilesExtEndpointHealth health = health(clock, 50);
    CyclicBarrier start = new CyclicBarrier(8);
    List<Thread> threads = new ArrayList<>();
    for (int t = 0; t < 8; t++) {
      threads.add(
          new Thread(
              () -> {
                await(start);
                for (int i = 0; i < 100; i++) {
                  health.recordFailure(A, null);
                }
              }));
    }
    run(threads);
    // The skip started once, at exactly the 50th failure in a row.
    assertEquals(Integer.valueOf(50), health.failuresOrNull(A));
    assertTrue(health.skipping(A));

    clock.seconds = 10;
    AtomicInteger probes = new AtomicInteger();
    threads.clear();
    for (int t = 0; t < 8; t++) {
      threads.add(
          new Thread(
              () -> {
                await(start);
                if (health.order(AB).endpoints.get(0).equals(A)) {
                  probes.incrementAndGet();
                }
              }));
    }
    run(threads);
    assertEquals(1, probes.get());
  }

  private static void await(CyclicBarrier barrier) {
    try {
      barrier.await();
    } catch (Exception e) {
      throw new AssertionError(e);
    }
  }

  private static void run(List<Thread> threads) throws InterruptedException {
    for (Thread t : threads) {
      t.start();
    }
    for (Thread t : threads) {
      t.join();
    }
  }

  /** A walk client known by name. */
  private static final class Named implements EndpointClient {
    private final String name;

    Named(String name) {
      this.name = name;
    }

    @Override
    public String name() {
      return name;
    }
  }

  private static List<String> names(List<Named> clients) {
    List<String> names = new ArrayList<>();
    for (Named c : clients) {
      names.add(c.name);
    }
    return names;
  }

  @Test
  void theWalk_reportsOnlyFailuresALaterEndpointMadeUpFor() {
    Map<String, Failure> failures = new HashMap<>();
    failures.put("a", new Failure(new IllegalArgumentException("a"), Decision.WALK));
    failures.put("b", new Failure(new IllegalArgumentException("b"), Decision.WALK, true));
    failures.put("c", new Failure(new Cancelled(), Decision.WALK));
    List<Named> clients =
        Arrays.asList(new Named("a"), new Named("b"), new Named("c"), new Named("d"));
    List<List<String>> done = new ArrayList<>();

    FilesExtRetry.walkEndpoints(
        clients,
        (client, status) -> failures.get(client.name()),
        () -> true,
        () -> {},
        0,
        (walkedPast, tried) -> {
          done.add(names(walkedPast));
          done.add(names(tried));
        });

    assertEquals(
        Arrays.asList(Collections.singletonList("a"), Arrays.asList("a", "b", "c", "d")), done);
  }

  @Test
  void theWalk_reportsNothingWhenEveryEndpointFails() {
    List<Named> clients = Arrays.asList(new Named("a"), new Named("b"));
    List<Object> done = new ArrayList<>();

    assertThrows(
        IllegalArgumentException.class,
        () ->
            FilesExtRetry.walkEndpoints(
                clients,
                (client, status) ->
                    new Failure(new IllegalArgumentException(client.name()), Decision.WALK),
                () -> true,
                () -> {},
                0,
                (walkedPast, tried) -> done.add(tried)));

    assertEquals(Collections.emptyList(), done);
  }
}

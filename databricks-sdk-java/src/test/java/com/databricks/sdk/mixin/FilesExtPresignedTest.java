package com.databricks.sdk.mixin;

import static com.databricks.sdk.mixin.FilesExtClientHarness.PATH;
import static com.databricks.sdk.mixin.FilesExtClientHarness.awaitUninterruptibly;
import static com.databricks.sdk.mixin.FilesExtClientHarness.response;
import static com.databricks.sdk.mixin.FilesExtClientHarness.transferThreads;
import static com.databricks.sdk.mixin.FilesExtClientHarness.upload;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.error.platform.PermissionDenied;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.utils.FakeTimer;
import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * The presigned endpoint client, in the built-in order before the workspace, against the {@link
 * FilesExtFakeServer}.
 */
public class FilesExtPresignedTest {
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);

  @TempDir Path tempDir;

  @ParameterizedTest
  @ValueSource(booleans = {false, true})
  void presigned_multipartUpload_isStoredWithValidRequests(boolean parallel) throws IOException {
    FilesExtClientHarness h = new FilesExtClientHarness();

    upload(h.builtInOrder(), TEN, parallel, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    assertEquals(Collections.singletonList("offload"), h.fake.endpointsTouched());
    assertEquals(Integer.valueOf(3), h.fake.counts().get("offload.part"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.complete"));
    h.assertNoViolations();
  }

  @Test
  void presignedInitiateFailure_walksToTheWorkspace() throws IOException {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(
        "offload.initiate", FilesExtFakeServer.always(FilesExtFakeServer.Fault.status(403)));

    upload(h.builtInOrder(), TEN, false, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    assertEquals(Arrays.asList("offload", "floor"), h.fake.endpointsTouched());
    assertFalse(h.fake.aborted("offload"));
    h.assertNoViolations();
  }

  @Test
  void partFailureAfterCommit_raisesAndAbortsOnce() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(
        "offload.part", FilesExtFakeServer.onCalls(FilesExtFakeServer.Fault.status(403), 2));

    DatabricksError e =
        assertThrows(DatabricksError.class, () -> upload(h.builtInOrder(), TEN, false, 4));

    assertTrue(e instanceof PermissionDenied, e.toString());
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.abort"));
    assertNull(h.fake.counts().get("floor.single"));
    h.assertNoViolations();
  }

  @Test
  void expiredPartUrl_isRequestedAgainAndTheUploadSucceeds() throws IOException {
    AtomicInteger expiries = new AtomicInteger();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("cloud.example.com")
                      && expiries.getAndIncrement() == 0) {
                    FilesExtFakeServer.drain(request);
                    return response(
                        request,
                        403,
                        "<Error><Code>AccessDenied</Code><Message>Request has expired</Message></Error>",
                        Collections.emptyMap());
                  }
                  return fake.execute(request);
                });

    upload(h.builtInOrder(), TEN, false, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    // One URL per part, as the batch is 1, and the first part's again once it expired.
    assertEquals(Integer.valueOf(4), h.fake.counts().get("offload.part-urls"));
    h.assertNoViolations();
  }

  @Test
  void partUrlThatKeepsExpiring_walksAfterThreeRefreshes() {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("cloud.example.com")) {
                    FilesExtFakeServer.drain(request);
                    return response(
                        request,
                        403,
                        "<Error><Code>ExpiredToken</Code></Error>",
                        Collections.emptyMap());
                  }
                  return fake.execute(request);
                });
    FilesExtPresigned.PresignedClient presigned = h.presigned();

    IllegalArgumentException e =
        assertThrows(
            IllegalArgumentException.class,
            () ->
                FilesExtUploadWalk.upload(
                    Collections.singletonList(presigned),
                    FilesExtUploadData.fromStream(new ByteArrayInputStream(TEN)),
                    PATH,
                    null,
                    4,
                    1,
                    false,
                    null,
                    4));

    assertEquals("Unsuccessful chunk upload: upload URL expired after 3 retries", e.getMessage());
    assertEquals(Integer.valueOf(4), h.fake.counts().get("offload.part-urls"));
  }

  @Test
  void aMalformedPartUrlAnswer_namesTheBadEntryWithoutEchoingTheUrls() throws IOException {
    ObjectMapper mapper = new ObjectMapper();
    String signed = "https://cloud.example.com/part/1?X-Amz-Signature=secret-signature";
    List<String> answers =
        Arrays.asList(
            "{\"upload_part_urls\":[{\"part_number\":1,\"url\":\""
                + signed
                + "\"},{\"part_number\":2}]}",
            "{\"upload_part_urls\":[{\"part_number\":1,\"url\":\""
                + signed
                + "\"},{\"url\":\""
                + signed
                + "\"}]}",
            "{\"upload_part_urls\":[],\"other\":\"" + signed + "\"}");
    List<String> messages = new ArrayList<>();
    for (String answer : answers) {
      messages.add(
          assertThrows(
                  IllegalArgumentException.class,
                  () -> FilesExtPresigned.PresignedSession.parseUrls(mapper.readTree(answer)))
              .getMessage());
    }

    assertEquals(
        Arrays.asList(
            "Unexpected server response: upload_part_urls[1] has no url",
            "Unexpected server response: upload_part_urls[1] has no integer part_number",
            "Unexpected server response: upload_part_urls is missing, empty or not a list"),
        messages);
  }

  static Stream<Arguments> cloudErrorsOnAPart() {
    return Stream.of(
        Arguments.of(
            "S3 XML error with the signing details",
            "<Error><Code>SignatureDoesNotMatch</Code><Message>The request signature we calculated"
                + " does not match the signature you provided.</Message>"
                + "<AWSAccessKeyId>AKIAEXAMPLE</AWSAccessKeyId>"
                + "<StringToSign>AWS4-HMAC-SHA256 secret-scope</StringToSign>"
                + "<SignatureProvided>secret-signature</SignatureProvided>"
                + "<CanonicalRequest>PUT /part/1 X-Amz-Signature=secret-signature"
                + "</CanonicalRequest>"
                + "</Error>",
            "Unsuccessful chunk upload. Response status: 403, code: SignatureDoesNotMatch, message:"
                + " The request signature we calculated does not match the signature you"
                + " provided."),
        Arguments.of(
            "XML error whose message echoes the signed URL",
            "<Error><Code>AccessDenied</Code><Message>Denied for"
                + " https://cloud.example.com/part/1?X-Amz-Signature=secret-signature, check the"
                + " policy</Message></Error>",
            "Unsuccessful chunk upload. Response status: 403, code: AccessDenied, message: Denied"
                + " for https://cloud.example.com/part/1 check the policy"),
        Arguments.of(
            "JSON error echoing the signed URL",
            "{\"error_code\":\"PERMISSION_DENIED\",\"message\":\"denied:"
                + " https://cloud.example.com/part/1?X-Amz-Signature=secret-signature\"}",
            "Unsuccessful chunk upload. Response status: 403"));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("cloudErrorsOnAPart")
  void aCloudErrorOnAPart_keepsTheProvidersCodeAndMessageOnly(
      String name, String body, String expected) {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().getHost().equals("cloud.example.com")) {
                    FilesExtFakeServer.drain(request);
                    return response(request, 403, body, Collections.emptyMap());
                  }
                  return fake.execute(request);
                });

    DatabricksError e =
        assertThrows(
            DatabricksError.class,
            () -> upload(Collections.singletonList(h.presigned()), TEN, false, 4));

    assertEquals(expected, e.getMessage());
  }

  @Test
  void workspaceCalls_waitTheServersRetryAfter() throws IOException {
    AtomicBoolean throttled = new AtomicBoolean();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().toString().contains("action=initiate-upload")
                      && throttled.compareAndSet(false, true)) {
                    return response(
                        request,
                        429,
                        "{\"error_code\":\"TOO_MANY_REQUESTS\",\"message\":\"slow down\"}",
                        Collections.singletonMap("Retry-After", "7"));
                  }
                  return fake.execute(request);
                });

    upload(h.builtInOrder(), TEN, false, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    long waited = h.timer.getCurrentTime();
    assertTrue(waited >= 7000 && waited < 8000, waited + " ms");
  }

  @ParameterizedTest(name = "in-flight PUT answers {0}")
  @ValueSource(strings = {"200", "an expired URL"})
  void interruptedParallelUpload_overTheHttpClient_waitsForTheInFlightPut(String inFlightAnswer)
      throws Exception {
    CountDownLatch release = new CountDownLatch(1);
    CountDownLatch inFlight = new CountDownLatch(2);
    AtomicInteger partsAfterInterrupt = new AtomicInteger();
    AtomicBoolean interruptSent = new AtomicBoolean();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (Thread.currentThread().isInterrupted()) {
                    // As an interrupt-sensitive HTTP client would.
                    throw new IOException("refused on an interrupted thread");
                  }
                  boolean part = request.getUri().getHost().equals("cloud.example.com");
                  if (part && !request.getUri().getPath().endsWith("/1")) {
                    if (interruptSent.get()) {
                      partsAfterInterrupt.incrementAndGet();
                    }
                    inFlight.countDown();
                    // A request only the server ends: an HTTP client read isn't interruptible.
                    awaitUninterruptibly(release);
                    if (inFlightAnswer.equals("an expired URL")) {
                      FilesExtFakeServer.drain(request);
                      return response(
                          request,
                          403,
                          "<Error><Code>ExpiredToken</Code></Error>",
                          Collections.emptyMap());
                    }
                  }
                  return fake.execute(request);
                });
    Path file = Files.write(tempDir.resolve("source"), new byte[40]);
    FileChannel channel = FileChannel.open(file, StandardOpenOption.READ);
    AtomicReference<Throwable> thrown = new AtomicReference<>();
    AtomicBoolean interruptedOnReturn = new AtomicBoolean();
    Thread caller =
        new Thread(
            () -> {
              try {
                FilesExtUploadWalk.upload(
                    h.builtInOrder(),
                    FilesExtUploadData.fromChannel(channel),
                    PATH,
                    null,
                    4,
                    1,
                    true,
                    2,
                    4);
              } catch (Throwable t) {
                thrown.set(t);
              }
              interruptedOnReturn.set(Thread.currentThread().isInterrupted());
            });
    caller.start();
    assertTrue(inFlight.await(10, TimeUnit.SECONDS));

    interruptSent.set(true);
    caller.interrupt();
    caller.join(500);
    assertTrue(caller.isAlive());
    release.countDown();
    caller.join(10_000);

    assertFalse(caller.isAlive());
    assertTrue(thrown.get() instanceof DatabricksException, String.valueOf(thrown.get()));
    assertEquals("Current thread was interrupted", thrown.get().getMessage());
    assertTrue(interruptedOnReturn.get());
    assertEquals(0, partsAfterInterrupt.get());
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.abort"));
    assertNull(h.fake.counts().get("offload.complete"));
    assertTrue(channel.isOpen());
    assertEquals(Collections.emptyList(), transferThreads());
    h.assertNoViolations();
    channel.close();
  }

  @Test
  void malformedControlAnswer_walksWithoutRetrying() throws IOException {
    AtomicInteger initiates = new AtomicInteger();
    FilesExtClientHarness counting =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().toString().contains("action=initiate-upload")) {
                    initiates.incrementAndGet();
                    return response(request, 200, "<html>proxy</html>", Collections.emptyMap());
                  }
                  return fake.execute(request);
                });

    upload(counting.builtInOrder(), TEN, false, 4);

    assertArrayEquals(TEN, counting.fake.storedFile());
    assertEquals(1, initiates.get());
    assertEquals(Collections.singletonList("floor"), counting.fake.endpointsTouched());
  }

  @Test
  void cloudThrottling_backsOff_ignoringTheDefaultRetryAfter() throws IOException {
    List<Long> part2Attempts = new ArrayList<>();
    AtomicReference<FakeTimer> timer = new AtomicReference<>();
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake ->
                request -> {
                  if (request.getUri().toString().equals("https://cloud.example.com/part/2")) {
                    part2Attempts.add(timer.get().getCurrentTime());
                    if (part2Attempts.size() <= 2) {
                      FilesExtFakeServer.drain(request);
                      return response(
                          request,
                          429,
                          "<Error><Code>SlowDown</Code></Error>",
                          Collections.emptyMap());
                    }
                  }
                  return fake.execute(request);
                });
    timer.set(h.timer);

    upload(h.builtInOrder(), TEN, false, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    assertEquals(3, part2Attempts.size());
    // min(10, attempt) seconds plus jitter: 1 s, then 2 s. The 1 s default would make both 1 s.
    long second = part2Attempts.get(2) - part2Attempts.get(1);
    assertTrue(second >= 2000 && second < 3000, second + " ms");
  }

  @Test
  void firstPartFailureBeforeCommit_retriesOnceThenWalksAndAborts() throws IOException {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(
        "offload.part",
        call ->
            call == 1
                ? FilesExtFakeServer.Fault.status(503)
                : call == 2 ? FilesExtFakeServer.Fault.status(503) : null);

    upload(h.builtInOrder(), TEN, false, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    // One retry before commit, then the workspace.
    assertEquals(Integer.valueOf(2), h.fake.counts().get("offload.part"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.abort"));
    assertEquals(Integer.valueOf(1), h.fake.counts().get("floor.single"));
    h.assertNoViolations();
  }

  @Test
  void completeFailure_raisesAndAbortsOnce() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(
        "offload.complete", FilesExtFakeServer.always(FilesExtFakeServer.Fault.status(403)));

    assertThrows(PermissionDenied.class, () -> upload(h.builtInOrder(), TEN, false, 4));

    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.abort"));
    h.assertNoViolations();
  }

  @ParameterizedTest(name = "{0} fails, abort gets {1}")
  @CsvSource({"part, 503", "part, connection error", "complete, 503", "complete, connection error"})
  void failingAbort_isSentOnce_andTheUploadsErrorSurfaces(String failing, String abortFault) {
    FilesExtClientHarness h = new FilesExtClientHarness();
    if (failing.equals("part")) {
      h.cfg.faults.put(
          "offload.part", FilesExtFakeServer.onCalls(FilesExtFakeServer.Fault.status(403), 2));
    } else {
      h.cfg.faults.put(
          "offload.complete", FilesExtFakeServer.always(FilesExtFakeServer.Fault.status(403)));
    }
    h.cfg.faults.put(
        "offload.abort",
        FilesExtFakeServer.always(
            abortFault.equals("503")
                ? FilesExtFakeServer.Fault.status(503)
                : FilesExtFakeServer.Fault.connection()));

    assertThrows(PermissionDenied.class, () -> upload(h.builtInOrder(), TEN, false, 4));

    assertEquals(Integer.valueOf(1), h.fake.counts().get("offload.abort"));
    assertNull(h.fake.counts().get("floor.single"));
  }

  static Stream<Arguments> urlExpiryAnswers() {
    return Stream.of(
        Arguments.of("S3 ExpiredToken", 400, "<Error><Code>ExpiredToken</Code></Error>", true),
        Arguments.of(
            "Azure signature out of its time frame",
            403,
            "<Error><Code>AuthenticationFailed</Code><AuthenticationErrorDetail>Signature not valid"
                + " in the specified time frame: x</AuthenticationErrorDetail></Error>",
            true),
        Arguments.of(
            "GCS request has expired",
            403,
            "<Error><Code>AccessDenied</Code><Message>Request has expired</Message></Error>",
            true),
        Arguments.of(
            "access denied for another reason",
            403,
            "<Error><Code>AccessDenied</Code><Message>Access Denied</Message></Error>",
            false),
        Arguments.of("a 500", 500, "<Error><Code>ExpiredToken</Code></Error>", false),
        Arguments.of("not XML", 403, "not xml", false),
        Arguments.of(
            "a Code that isn't the root's own child",
            403,
            "<Error><Details><Code>ExpiredToken</Code></Details></Error>",
            false),
        Arguments.of(
            "a DOCTYPE, refused so there are no external entities",
            403,
            "<!DOCTYPE Error [<!ENTITY x \"ExpiredToken\">]><Error><Code>&x;</Code></Error>",
            false));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("urlExpiryAnswers")
  void isUrlExpired_knowsEachCloudsError(String name, int status, String body, boolean expired) {
    assertEquals(expired, FilesExtPresigned.isUrlExpired(status, body));
  }

  /**
   * A presigned client whose endpoint is not on the workspace host: the SDK's workspace is another
   * host, while the fake serves the offload calls where the endpoint is.
   */
  private static FilesExtPresigned.PresignedClient offWorkspace(
      FilesExtClientHarness h, List<Request> requests) {
    DatabricksConfig other =
        new DatabricksConfig()
            .setHost("http://ws.example.com")
            .setCredentialsProvider(new DummyCredentialsProvider());
    FilesExtEndpointClients.Transfer transfer =
        new FilesExtEndpointClients.Transfer(
            h.transfer.workspace,
            h.transfer.responses,
            request -> {
              synchronized (requests) {
                requests.add(request);
              }
              return h.transfer.cloud.execute(request);
            },
            "http://ws.example.com",
            null,
            h.timer,
            h.transfer.clock,
            Duration.ofMinutes(5),
            other);
    return new FilesExtPresigned.PresignedClient(
        transfer, new FilesExtEndpoint(Kind.IO_OFFLOAD, FilesExtClientHarness.HOST, true));
  }

  @Test
  void offTheWorkspace_theUrlsComeFromTheEndpointsHost_withCredentials_andTheDataGoesWithout()
      throws IOException {
    List<Request> requests = new ArrayList<>();
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.downloadContent = TEN;
    FilesExtPresigned.PresignedClient client = offWorkspace(h, requests);

    upload(Collections.singletonList(client), TEN, false, 4);
    FilesExtDownload.WalkingDownloadStream stream =
        new FilesExtDownload.WalkingDownloadStream(Collections.singletonList(client), PATH);
    byte[] read = new byte[TEN.length];
    int n = 0;
    for (int r; n < read.length && (r = stream.read(read, n, read.length - n)) >= 0; ) {
      n += r;
    }
    stream.close();

    assertArrayEquals(TEN, h.fake.storedFile());
    assertArrayEquals(TEN, read);
    // The fake checks credentials per operation: on the control calls, never on the cloud URLs.
    h.assertNoViolations();
    for (Request r : requests) {
      if (r.getUri().getHost().equals("localhost")) {
        // Sent to the endpoint's host as an authenticated request, not through the API client.
        assertEquals(Optional.of(false), r.getRedirectionBehavior(), r.toString());
      }
    }
    assertTrue(requests.stream().anyMatch(r -> r.getUri().getHost().equals("localhost")));
  }

  @Test
  void offTheWorkspace_aThrottledControlCall_waitsItsRetryAfter() throws IOException {
    FilesExtClientHarness h =
        new FilesExtClientHarness(
            fake -> {
              AtomicBoolean first = new AtomicBoolean(true);
              return request -> {
                if (request.getMethod().equals("POST")
                    && request.getUri().getQuery() != null
                    && request.getUri().getQuery().contains("action=initiate-upload")
                    && first.getAndSet(false)) {
                  return response(
                      request, 429, "slow down", Collections.singletonMap("Retry-After", "7"));
                }
                return fake.execute(request);
              };
            });

    upload(Collections.singletonList(offWorkspace(h, new ArrayList<>())), TEN, false, 4);

    assertArrayEquals(TEN, h.fake.storedFile());
    long waited = h.timer.getCurrentTime();
    assertTrue(waited >= 7000 && waited < 8000, "waited " + waited + " ms");
  }

  @Test
  void offTheWorkspace_controlCallsSpendTheBoundedBudget() {
    FilesExtClientHarness h = new FilesExtClientHarness();
    h.cfg.faults.put(
        "offload.initiate", FilesExtFakeServer.always(FilesExtFakeServer.Fault.status(503)));

    assertThrows(
        DatabricksException.class,
        () -> upload(Collections.singletonList(offWorkspace(h, new ArrayList<>())), TEN, false, 4));

    assertEquals(Integer.valueOf(3), h.fake.counts().get("offload.initiate"));
  }
}

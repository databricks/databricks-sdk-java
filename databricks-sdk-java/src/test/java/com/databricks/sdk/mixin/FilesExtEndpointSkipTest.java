package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.mixin.FilesExtEndpoint.Kind;
import com.databricks.sdk.mixin.FilesExtEndpointHealthTest.TestClock;
import com.databricks.sdk.mixin.FilesExtFakeServer.Fault;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Skipping an endpoint that keeps failing, end to end against {@link FilesExtFakeServer}: an
 * endpoint is skipped after 3 transfers in a row that failed on it and completed on a later one,
 * probed after the cool-off, and cleared by a success.
 */
public class FilesExtEndpointSkipTest {
  private static final String PATH = "/Volumes/catalog/schema/volume/file.bin";
  private static final byte[] LARGE = "0123456789abcdef".getBytes(UTF_8);
  private static final byte[] SMALL = "012".getBytes(UTF_8);
  private static final int SKIP_AFTER = 3;
  private static final long COOL_OFF_SECONDS = 120;

  @TempDir Path tempDir;

  private final FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
  private final FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
  private final TestClock clock = new TestClock();

  private static Map<String, Object> entry(
      String api, String version, String host, boolean multipart) {
    Map<String, Object> e = new LinkedHashMap<>();
    e.put("api", api);
    if (version != null) {
      e.put("api_version", version);
    }
    e.put("scheme", "http");
    e.put("hostname", host);
    e.put("multipart_upload_supported", multipart);
    return e;
  }

  /** A data-plane list: the storage proxy, presigned URLs, then the workspace. */
  private static List<Object> dataPlane() {
    return Arrays.asList(
        entry("FILES_API", "2.0", "proxy.example.com", true),
        entry("IO_OFFLOAD", null, "localhost", true),
        entry("FILES_API", "2.0", "localhost", false));
  }

  /** A FilesExt over the fake, on a fake clock: discovery on if {@code list} is not null. */
  private FilesExt files(List<Object> list) throws IOException {
    cfg.endpoints = list;
    cfg.downloadContent = LARGE;
    DatabricksConfig config =
        new DatabricksConfig()
            .setHost("http://localhost")
            .setCredentialsProvider(new DummyCredentialsProvider())
            .setHttpClient(fake);
    Path profile =
        Files.write(
            tempDir.resolve("databrickscfg-" + System.nanoTime()),
            Arrays.asList(
                "[files]",
                "host = http://localhost",
                "experimental_files_ext_enable_endpoints_api = " + (list != null)));
    config.setConfigFile(profile.toString()).setProfile("files");
    FilesExt files = new FilesExt(new ApiClient(config), config);
    files.tuning().timer = new FilesExtClientHarness.ConcurrentFakeTimer();
    files.tuning().clock = clock;
    files.tuning().minMultipartSize = 4;
    files.tuning().downloadPartSize = 4;
    files.tuning().downloadMinParallelSize = 4;
    return files;
  }

  private static byte[] read(InputStream in) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] buffer = new byte[5];
    for (int n; (n = in.read(buffer)) >= 0; ) {
      out.write(buffer, 0, n);
    }
    return out.toByteArray();
  }

  private byte[] download(FilesExt files, String mode) throws IOException {
    if (mode.equals("stream")) {
      try (InputStream in = files.download(PATH).getContents()) {
        return read(in);
      }
    }
    Path out = tempDir.resolve("out-" + System.nanoTime());
    files.downloadTo(
        PATH,
        out,
        FilesExt.DownloadToOptions.builder()
            .useParallel(mode.equals("parallel"))
            .parallelism(2)
            .build());
    return Files.readAllBytes(out);
  }

  private int count(String op) {
    Integer n = fake.counts().get(op);
    return n == null ? 0 : n;
  }

  /** Runs one download, which must complete, and tells whether it tried {@code op}. */
  private boolean triesOp(FilesExt files, String mode, String op) throws IOException {
    int before = count(op);
    assertArrayEquals(LARGE, download(files, mode));
    return count(op) > before;
  }

  private List<Boolean> tries(FilesExt files, String mode, String op, int n) throws IOException {
    List<Boolean> tried = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      tried.add(triesOp(files, mode, op));
    }
    return tried;
  }

  private static List<Boolean> repeat(boolean value, int n) {
    return new ArrayList<>(Collections.nCopies(n, value));
  }

  private static List<Boolean> concat(List<Boolean> a, List<Boolean> b) {
    List<Boolean> both = new ArrayList<>(a);
    both.addAll(b);
    return both;
  }

  @ParameterizedTest
  @ValueSource(strings = {"stream", "to-file", "parallel"})
  void anEndpointThatKeepsFailing_isSkipped_thenProbed(String mode) throws IOException {
    cfg.faults.put("dp.get", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(dataPlane());

    assertEquals(
        concat(repeat(true, SKIP_AFTER), repeat(false, 2)),
        tries(files, mode, "dp.get", SKIP_AFTER + 2));

    // After the cool-off, one transfer probes the storage proxy. It still fails, so the next skips.
    clock.seconds += COOL_OFF_SECONDS;
    assertEquals(Arrays.asList(true, false), tries(files, mode, "dp.get", 2));

    // The failed probe doubled the cool-off.
    clock.seconds += COOL_OFF_SECONDS;
    assertFalse(triesOp(files, mode, "dp.get"));
    clock.seconds += COOL_OFF_SECONDS;
    cfg.faults.remove("dp.get");
    // The probe succeeds, so every later transfer uses the storage proxy and nothing else.
    int offloadBefore = count("offload.get");
    assertEquals(repeat(true, 3), tries(files, mode, "dp.get", 3));
    assertEquals(offloadBefore, count("offload.get"));
  }

  @Test
  void anEndpointIsNotSkipped_whenEveryEndpointFails() throws IOException {
    cfg.faults.put("dp.get", FilesExtFakeServer.always(Fault.status(404)));
    cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(404)));
    cfg.faults.put("floor.get", FilesExtFakeServer.always(Fault.status(404)));
    FilesExt files = files(dataPlane());
    int n = SKIP_AFTER + 2;

    for (int i = 0; i < n; i++) {
      assertThrows(DatabricksError.class, () -> download(files, "stream"));
    }

    assertEquals(n, count("dp.get"));
    assertEquals(n, count("offload.download-url"));
  }

  @Test
  void anEndpointIsNotSkipped_forFailuresThatAreRetried() throws IOException {
    // A throttled or unavailable endpoint may recover on its own: it keeps getting the first try.
    cfg.faults.put("dp.get", FilesExtFakeServer.always(Fault.status(503)));
    FilesExt files = files(dataPlane());
    int n = SKIP_AFTER + 2;

    assertEquals(repeat(true, n), tries(files, "stream", "dp.get", n));
    assertEquals(n, count("offload.get"));
  }

  @Test
  void aSuccess_clearsTheFailureCount() throws IOException {
    // Fails every transfer but one in the middle, so the failures in a row never reach 3.
    cfg.faults.put("dp.get", FilesExtFakeServer.onCalls(Fault.status(500), 1, 2, 4, 5));
    FilesExt files = files(dataPlane());

    assertEquals(repeat(true, 6), tries(files, "stream", "dp.get", 6));
  }

  @Test
  void skippingCanBeTurnedOff() throws IOException {
    cfg.faults.put("dp.get", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(dataPlane());
    files.tuning().skipAfterFailures = 0;

    assertEquals(repeat(true, 5), tries(files, "stream", "dp.get", 5));
  }

  @Test
  void aSkippedEndpoint_isNotTried_evenWhenTheOthersFail() throws IOException {
    cfg.faults.put("dp.get", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(dataPlane());
    tries(files, "stream", "dp.get", SKIP_AFTER);
    // The storage proxy is skipped, then every other endpoint fails too.
    cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(500)));
    cfg.faults.put("floor.get", FilesExtFakeServer.always(Fault.status(500)));
    int dpBefore = count("dp.get");

    assertThrows(DatabricksError.class, () -> download(files, "stream"));

    assertEquals(dpBefore, count("dp.get"));
  }

  @ParameterizedTest
  @ValueSource(strings = {"stream", "to-file"})
  void theLastEndpoint_keepsItsRetries_whenAnEndpointIsSkipped(String mode) throws IOException {
    // Built-in order: presigned URLs, then the workspace. Presigned downloads keep failing.
    cfg.faults.put("offload.get", FilesExtFakeServer.always(Fault.status(403)));
    FilesExt files = files(null);
    tries(files, mode, "offload.get", SKIP_AFTER);
    int offloadBefore = count("offload.get");
    // The workspace throttles the next request once.
    cfg.faults.put(
        "floor.get", FilesExtFakeServer.onCalls(Fault.status(503), count("floor.get") + 1));

    assertArrayEquals(LARGE, download(files, mode));

    // The workspace is still last, so it retried the 503 rather than handing on to presigned URLs.
    assertEquals(offloadBefore, count("offload.get"));
  }

  @Test
  void aDownloadThatResumesToCompletion_leavesTheHealthUntouched() throws IOException {
    // Every presigned download breaks once and resumes: a passing fault, never the endpoint's.
    cfg.faults.put("offload.get", call -> call % 2 == 1 ? Fault.breakAfter(5) : null);
    FilesExt files = files(null);
    FilesExtEndpoint presigned = new FilesExtEndpoint(Kind.IO_OFFLOAD, "http://localhost", true);

    assertEquals(
        repeat(true, SKIP_AFTER + 2), tries(files, "stream", "offload.get", SKIP_AFTER + 2));

    assertNull(files.downloadHealth().failuresOrNull(presigned));
    assertFalse(files.downloadHealth().skipping(presigned));
    assertEquals(0, count("floor.get"));
  }

  @Test
  void aSpentRetryBudget_isRetryable_andNeverSkipsTheEndpoint() throws IOException {
    // Presigned initiate keeps answering 503, and the retry timeout is spent after one wait, so
    // each upload walks on a spent budget: the endpoint may recover, so it is never skipped.
    cfg.faults.put("offload.initiate", FilesExtFakeServer.always(Fault.status(503)));
    FilesExt files = files(null);
    files.tuning().retryTimeout = Duration.ofMillis(500);

    for (int i = 0; i < SKIP_AFTER + 2; i++) {
      int before = count("offload.initiate");
      uploadFile(files, LARGE);
      assertEquals(Collections.singletonList("floor"), fake.storedBy());
      assertTrue(count("offload.initiate") > before, "upload " + i + " skipped presigned URLs");
    }
  }

  @Test
  void aBreakBeforeTheFirstByte_isRetryable_andNeverSkipsTheEndpoint() throws IOException {
    // The presigned download breaks before its first byte, so it walks without a resume: a
    // passing fault, retryable, which never counts against presigned URLs.
    cfg.faults.put("offload.get", FilesExtFakeServer.always(Fault.breakAfter(0)));
    FilesExt files = files(null);
    FilesExtEndpoint presigned = new FilesExtEndpoint(Kind.IO_OFFLOAD, "http://localhost", true);

    assertEquals(
        repeat(true, SKIP_AFTER + 2), tries(files, "stream", "offload.get", SKIP_AFTER + 2));

    assertNull(files.downloadHealth().failuresOrNull(presigned));
  }

  @ParameterizedTest
  @ValueSource(strings = {"offload.download-url", "offload.part-urls"})
  void presignedUrlThrottling_doesNotCountAgainstPresignedUrls(String op) throws IOException {
    // Minting the URL keeps getting 429 until the retries before commit run out: a passing fault.
    cfg.faults.put(op, FilesExtFakeServer.always(Fault.status(429)));
    FilesExt files = files(null);
    int n = SKIP_AFTER + 2;

    for (int i = 0; i < n; i++) {
      int before = count(op);
      if (op.equals("offload.download-url")) {
        assertArrayEquals(LARGE, download(files, "stream"));
      } else {
        fake.clearStored();
        files.upload(PATH, new ByteArrayInputStream(LARGE));
        assertEquals(Collections.singletonList("floor"), fake.storedBy());
      }
      assertTrue(count(op) > before, "transfer " + i + " skipped presigned URLs");
    }
  }

  private void uploadFile(FilesExt files, byte[] data) throws IOException {
    fake.clearStored();
    Path file = Files.write(tempDir.resolve("source-" + System.nanoTime()), data);
    files.upload(PATH, file, FilesExt.UploadOptions.builder().partSize(4).build());
  }

  @Test
  void anUploadEndpointThatKeepsFailing_isSkipped() throws IOException {
    cfg.faults.put("dp.single", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(dataPlane());

    for (int i = 0; i < SKIP_AFTER + 2; i++) {
      uploadFile(files, SMALL);
      assertEquals(Collections.singletonList("floor"), fake.storedBy());
    }

    assertEquals(SKIP_AFTER, count("dp.single"));
  }

  @Test
  void downloadFailures_doNotChangeHowUploadsSendData() throws IOException {
    // Built-in order: presigned URLs, then the workspace. Presigned downloads keep failing.
    cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(null);
    tries(files, "stream", "offload.download-url", SKIP_AFTER);

    uploadFile(files, LARGE);

    // Still a multipart upload to presigned URLs, not a single shot to the workspace.
    assertEquals(Collections.singletonList("offload"), fake.storedBy());
  }

  @Test
  void aProbeATransferNeverTries_goesToTheNextTransfer() throws IOException {
    // Built-in order: presigned URLs, then the workspace.
    cfg.faults.put("offload.part-urls", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(null);
    for (int i = 0; i < SKIP_AFTER; i++) {
      uploadFile(files, LARGE);
      assertEquals(Collections.singletonList("floor"), fake.storedBy());
    }
    cfg.faults.clear();
    clock.seconds += COOL_OFF_SECONDS;
    // A small upload is ordered while presigned URLs are due a probe, but takes no presigned
    // request.
    uploadFile(files, SMALL);
    assertEquals(Collections.singletonList("floor"), fake.storedBy());

    uploadFile(files, LARGE);

    // The probe went to this upload, which tried presigned URLs first.
    assertEquals(Collections.singletonList("offload"), fake.storedBy());
  }

  /** An upload client that records what it was asked, with a single-shot cap or multipart. */
  private static final class FakeUploadClient implements FilesExtUploadWalk.UploadClient {
    final String name;
    final Long maxSingleShotOrNull;
    final boolean multipart;
    final List<String> calls = new ArrayList<>();

    FakeUploadClient(String name, Long maxSingleShotOrNull, boolean multipart) {
      this.name = name;
      this.maxSingleShotOrNull = maxSingleShotOrNull;
      this.multipart = multipart;
    }

    @Override
    public String name() {
      return name;
    }

    @Override
    public boolean supportsMultipart() {
      return multipart;
    }

    @Override
    public boolean supportsSingleShot() {
      return maxSingleShotOrNull != null;
    }

    @Override
    public Long maxSingleShotSizeOrNull() {
      return maxSingleShotOrNull;
    }

    @Override
    public Long maxPartSizeOrNull() {
      return null;
    }

    @Override
    public FilesExtRetry.Failure putFile(
        String path, Boolean overwrite, FilesExtUploadData data, FilesExtRetry.TransferStatus s) {
      calls.add("single");
      return null;
    }

    @Override
    public FilesExtRetry.Result<FilesExtUploadWalk.MultipartSession> initiateUpload(
        String path, Boolean overwrite, FilesExtRetry.TransferStatus s, int batchSize) {
      calls.add("multipart");
      return FilesExtRetry.Result.of(
          new FilesExtUploadWalk.MultipartSession() {
            @Override
            public FilesExtRetry.Result<String> putPart(
                int number, byte[] data, FilesExtRetry.TransferStatus status) {
              return FilesExtRetry.Result.of("etag");
            }

            @Override
            public FilesExtRetry.Failure complete(
                Map<Integer, String> etags, FilesExtRetry.TransferStatus status) {
              return null;
            }

            @Override
            public void abort() {}
          });
    }
  }

  private static void walk(
      List<FakeUploadClient> ordered, List<FakeUploadClient> every, FilesExtUploadData data)
      throws IOException {
    FilesExtUploadWalk.upload(
        () ->
            new FilesExtUploadWalk.Order(
                ordered, ordered.size(), every.size(), () -> every, (walkedPast, tried) -> {}),
        data,
        PATH,
        null,
        4,
        1,
        false,
        null,
        4);
  }

  @Test
  void theFallback_aKnownSizeNoEndpointLeftCanTake_isPlannedOverEveryEndpoint() throws IOException {
    FakeUploadClient skipped = new FakeUploadClient("skipped", null, true);
    FakeUploadClient small = new FakeUploadClient("small", 8L, false);
    Path file = Files.write(tempDir.resolve("known"), LARGE);

    walk(
        Collections.singletonList(small),
        Arrays.asList(skipped, small),
        FilesExtUploadData.fromFile(file));

    assertEquals(Collections.singletonList("multipart"), skipped.calls);
    assertEquals(Collections.emptyList(), small.calls);
  }

  @Test
  void theFallback_aKnownSizeAnEndpointLeftCanTake_doesNotUseTheSkippedOne() throws IOException {
    FakeUploadClient skipped = new FakeUploadClient("skipped", null, true);
    FakeUploadClient big = new FakeUploadClient("big", 100L, false);
    Path file = Files.write(tempDir.resolve("known"), LARGE);

    walk(
        Collections.singletonList(big),
        Arrays.asList(skipped, big),
        FilesExtUploadData.fromFile(file));

    assertEquals(Collections.emptyList(), skipped.calls);
    assertEquals(Collections.singletonList("single"), big.calls);
  }

  @Test
  void theFallback_anUnknownSizeWithAMultipartEndpointLeft_doesNotUseTheSkippedOne()
      throws IOException {
    FakeUploadClient skipped = new FakeUploadClient("skipped", null, true);
    FakeUploadClient left = new FakeUploadClient("left", null, true);

    walk(
        Collections.singletonList(left),
        Arrays.asList(skipped, left),
        FilesExtUploadData.fromStream(new ByteArrayInputStream(LARGE)));

    assertEquals(Collections.emptyList(), skipped.calls);
    assertEquals(Collections.singletonList("multipart"), left.calls);
  }

  @Test
  void theFallback_needsSomethingSkipped_andStillFailsWhenEveryEndpointIsTooSmall() {
    FakeUploadClient small = new FakeUploadClient("small", 8L, false);
    FakeUploadClient smaller = new FakeUploadClient("smaller", 4L, false);
    Path[] file = new Path[1];

    IllegalArgumentException e =
        assertThrows(
            IllegalArgumentException.class,
            () -> {
              file[0] = Files.write(tempDir.resolve("too-big"), LARGE);
              walk(
                  Collections.singletonList(small),
                  Arrays.asList(smaller, small),
                  FilesExtUploadData.fromFile(file[0]));
            });

    assertTrue(e.getMessage().startsWith("No endpoint can take this upload"), e.getMessage());
    assertEquals(Collections.emptyList(), small.calls);
    assertEquals(Collections.emptyList(), smaller.calls);
  }

  private static FilesExtEndpoint dpEndpoint() {
    return new FilesExtEndpoint(Kind.FILES_API_V2, "http://proxy.example.com", true);
  }

  @Test
  void anUploadOfUnknownSize_onlyASkippedMultipartEndpointCanTake_stillUsesIt() throws IOException {
    // Uploads fail on the storage proxy and presigned URLs and complete on the workspace, so both
    // are skipped, and only the workspace's single shot is left.
    cfg.faults.put("dp.initiate", FilesExtFakeServer.always(Fault.status(500)));
    cfg.faults.put("offload.initiate", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(dataPlane());
    for (int i = 0; i < SKIP_AFTER; i++) {
      uploadFile(files, LARGE);
      assertEquals(Collections.singletonList("floor"), fake.storedBy());
    }
    assertTrue(files.uploadHealth().skipping(dpEndpoint()));
    cfg.faults.clear();
    fake.clearStored();

    // A one-pass stream of unknown size: a single shot can't send it again, so it takes the
    // multipart endpoints even though they are skipped.
    files.upload(PATH, new ByteArrayInputStream(LARGE));

    assertEquals(Collections.singletonList("dp"), fake.storedBy());
  }

  @Test
  void anUploadTheEndpointsLeftCanTake_doesNotUseTheSkippedOne() throws IOException {
    cfg.faults.put("dp.single", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(dataPlane());
    for (int i = 0; i < SKIP_AFTER; i++) {
      uploadFile(files, SMALL);
    }
    cfg.faults.clear();
    int dpBefore = count("dp.single") + count("dp.initiate");

    uploadFile(files, SMALL);

    assertEquals(dpBefore, count("dp.single") + count("dp.initiate"));
    assertEquals(Collections.singletonList("floor"), fake.storedBy());
  }

  private static FilesExtEndpoint presignedEndpoint() {
    return new FilesExtEndpoint(Kind.IO_OFFLOAD, "http://localhost", true);
  }

  @Test
  void anEmptyFileStreamed_afterAWalk_countsTheFailure() throws IOException {
    // The stream is done at its end, without a byte to commit.
    cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(null);
    cfg.downloadContent = new byte[0];

    for (int i = 0; i < SKIP_AFTER; i++) {
      try (InputStream in = files.download(PATH).getContents()) {
        assertEquals(-1, in.read());
      }
    }

    assertTrue(files.downloadHealth().skipping(presignedEndpoint()));
  }

  @Test
  void aStreamClosedUnread_reportsNothing() throws IOException {
    cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(null);

    for (int i = 0; i < SKIP_AFTER + 1; i++) {
      // Opened, so it walked past presigned URLs, but never read: no transfer was done.
      files.download(PATH).getContents().close();
    }

    assertNull(files.downloadHealth().failuresOrNull(presignedEndpoint()));
  }

  @Test
  void aDownloadAnEarlierEndpointTook_handsBackTheProbeOfALaterOne() throws IOException {
    // The storage proxy and presigned URLs both fail, the workspace completes: both are skipped.
    cfg.faults.put("dp.get", FilesExtFakeServer.always(Fault.status(500)));
    cfg.faults.put("offload.download-url", FilesExtFakeServer.always(Fault.status(500)));
    FilesExt files = files(dataPlane());
    tries(files, "stream", "dp.get", SKIP_AFTER);
    cfg.faults.clear();
    clock.seconds += COOL_OFF_SECONDS;

    // Probes for both; the storage proxy, first, takes the download, so presigned URLs are never
    // tried and their probe is handed back.
    assertTrue(triesOp(files, "stream", "dp.get"));
    assertEquals(0, count("offload.get"));

    List<FilesExtEndpoint> every =
        Arrays.asList(
            dpEndpoint(),
            presignedEndpoint(),
            new FilesExtEndpoint(Kind.FILES_API_V2, "http://localhost", false));
    FilesExtEndpointHealth.Order next = files.downloadHealth().order(every);
    assertEquals(every, next.endpoints);
    assertEquals(Collections.singleton(presignedEndpoint()), next.probes.keySet());
  }
}

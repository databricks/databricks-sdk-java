package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.error.platform.AlreadyExists;
import com.databricks.sdk.core.error.platform.InternalError;
import com.databricks.sdk.core.error.platform.PermissionDenied;
import com.databricks.sdk.core.error.platform.ResourceAlreadyExists;
import com.databricks.sdk.service.files.DownloadRequest;
import com.databricks.sdk.service.files.DownloadResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Stream;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.api.io.TempDir;

/**
 * Checks this SDK's Files transfers against a recorded transfer contract.
 *
 * <p>The contract is a matrix of transfer scenarios, each recorded with its expected outcome and
 * the requests it makes. This test runs every scenario against {@code workspaceClient.files()}
 * through {@link FilesExtFakeServer}. The recording is not distributed with this module; outside
 * Bazel the test skips without it.
 *
 * <p>The ratchet: a scenario on neither list must match the contract, a scenario in {@code
 * known_gaps.txt} must not (remove it once it does), and a scenario in {@code deviations.txt} must
 * have its recorded outcome instead of the contract's. Some failures are never a gap and fail even
 * for a listed scenario: see {@link Result#unexcused}.
 */
public class FilesExtContractTest {
  private static final ObjectMapper MAPPER = new ObjectMapper();
  private static final String HEADER_FILE = "transfer_contract.json";
  private static final List<String> SCENARIO_FILES =
      Arrays.asList("transfer_contract_upload.jsonl", "transfer_contract_download.jsonl");
  private static final String KNOWN_GAPS_FILE = "known_gaps.txt";
  private static final String DEVIATIONS_FILE = "deviations.txt";

  private static final Duration SCENARIO_TIMEOUT = Duration.ofSeconds(30);
  private static final String SCENARIO_THREAD_NAME = "port-contract-scenario";

  @TempDir Path tempDir;

  /** How one scenario differs from the contract. */
  private static final class Result {
    /** Differences a listed gap excuses. */
    final List<String> mismatches = new ArrayList<>();

    /**
     * Failures no gap excuses: workspace credentials on a presigned URL, a hang, a success with the
     * wrong bytes, a malformed request on a contract operation (a protocol violation the fake
     * records), and probe or scim requests.
     */
    final List<String> unexcused = new ArrayList<>();

    boolean matches() {
      return mismatches.isEmpty() && unexcused.isEmpty();
    }
  }

  @TestFactory
  Stream<DynamicTest> transferContract() throws IOException {
    Contract contract = Contract.load();
    Map<String, List<String>> gaps = loadList(KNOWN_GAPS_FILE, 1);
    Map<String, List<String>> deviations = loadList(DEVIATIONS_FILE, 3);
    List<DynamicTest> tests = new ArrayList<>();
    for (Map<?, ?> scenario : contract.scenarios) {
      String id = (String) scenario.get("id");
      List<String> deviation = deviations.get(id);
      String want = deviation != null ? deviation.get(0) : expectedOutcome(scenario);
      boolean gap = gaps.containsKey(id);
      tests.add(
          DynamicTest.dynamicTest(
              id,
              () -> {
                Result result = runScenario(contract, scenario, want);
                if (!result.unexcused.isEmpty()) {
                  fail(
                      "breaks a rule no known gap excuses:\n"
                          + String.join("\n", result.unexcused));
                }
                if (gap && result.matches()) {
                  fail("passes now: remove it from " + KNOWN_GAPS_FILE);
                }
                if (!gap && !result.matches()) {
                  fail("does not match the contract:\n" + String.join("\n", result.mismatches));
                }
              }));
    }
    return tests.stream();
  }

  @Test
  void spentBudgets_mapToTheirOutcomes() {
    FilesExtRetry.Budget capped = new FilesExtRetry.Budget(3, Duration.ofMinutes(5));
    DatabricksError last = new DatabricksError("TEMPORARILY_UNAVAILABLE", "no", 503);

    assertEquals(
        "RETRY_ATTEMPTS_EXHAUSTED", outcome(FilesExtRetry.exhaustedError(capped, 4, last)));
    assertEquals("RETRY_TIMEOUT", outcome(FilesExtRetry.exhaustedError(capped, 2, last)));
    // Without the last failure, or as a subclass, it is not a spent budget.
    assertEquals("UNCLASSIFIED", outcome(FilesExtRetry.exhaustedError(capped, 4, null)));
    assertEquals("UNCLASSIFIED", outcome(new DatabricksError("X", "Timed out after PT5M", 500)));
  }

  @Test
  void listedScenarios_areContractScenarios() throws IOException {
    Set<String> ids = Contract.load().ids();
    List<String> unknown = new ArrayList<>();
    for (String file : Arrays.asList(KNOWN_GAPS_FILE, DEVIATIONS_FILE)) {
      for (String id : loadList(file, file.equals(KNOWN_GAPS_FILE) ? 1 : 3).keySet()) {
        if (!ids.contains(id)) {
          unknown.add(file + ": " + id);
        }
      }
    }
    if (!unknown.isEmpty()) {
      fail("listed but not contract scenarios; remove them:\n" + String.join("\n", unknown));
    }
  }

  /** Runs one scenario and returns how the result differs from the contract. */
  private Result runScenario(Contract contract, Map<?, ?> scenario, String wantOutcome)
      throws IOException {
    Result result = new Result();
    Map<?, ?> k = contract.constants;
    String filePath = (String) k.get("file_path");
    String transfer = (String) scenario.get("transfer");
    byte[] data = payload((int) number(contract.sizes.get(scenario.get("size"))));
    Map<?, ?> endpointList = (Map<?, ?>) contract.endpointLists.get(scenario.get("endpoint_list"));
    Map<?, ?> faults = (Map<?, ?>) scenario.get("faults");

    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    cfg.workspaceHost = (String) k.get("workspace_host");
    cfg.storageProxyHost = (String) k.get("storage_proxy_host");
    cfg.rigHost = (String) k.get("rig_host");
    cfg.cloudHost = (String) k.get("cloud_host");
    cfg.filePath = filePath;
    cfg.lastModified = (String) k.get("last_modified");
    Object endpointsApi = endpointList.get("endpoints_api");
    cfg.endpoints = endpointsApi == null ? null : new ArrayList<>((List<?>) endpointsApi);
    cfg.faults = decodeFaults(faults, (List<?>) k.get("fault_calls"));
    if (transfer.equals("download")) {
      cfg.downloadContent = data;
    }
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    // The configured retries stay on, as a user's client has them: the transfer extension sends
    // one attempt per call and retries on its own budgets, on a fake clock.
    DatabricksConfig transferConfig =
        new DatabricksConfig()
            .setHost("http://" + cfg.workspaceHost)
            .setCredentialsProvider(new DummyCredentialsProvider())
            .setHttpClient(fake);
    // Discovery on for a server list and off for a built-in one, set explicitly per scenario
    // through its hidden profile key.
    transferConfig
        .setConfigFile(discoveryProfile().toString())
        .setProfile(cfg.endpoints != null ? "discovery-on" : "discovery-off");
    int partSize = (int) number(k.get("part_size"));

    byte[][] downloaded = new byte[1][];
    // The scenario runs on its own daemon thread so that a hang is reported, not waited for.
    FutureTask<Throwable> run =
        new FutureTask<>(
            () -> {
              try {
                if (transfer.equals("upload")) {
                  upload(
                      transferConfig,
                      filePath,
                      (String) scenario.get("source"),
                      "parallel".equals(scenario.get("mode")),
                      partSize,
                      data);
                } else {
                  downloaded[0] =
                      download(transferConfig, filePath, (String) scenario.get("mode"), partSize);
                }
                return null;
              } catch (RuntimeException | IOException | Error e) {
                return e;
              }
            });
    Thread thread = new Thread(run, SCENARIO_THREAD_NAME);
    thread.setDaemon(true);
    thread.start();
    Throwable error;
    try {
      error = run.get(SCENARIO_TIMEOUT.toMillis(), TimeUnit.MILLISECONDS);
    } catch (TimeoutException e) {
      run.cancel(true);
      result.unexcused.add("the scenario did not finish within " + SCENARIO_TIMEOUT);
      return result;
    } catch (ExecutionException e) {
      throw new AssertionError(e.getCause());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new AssertionError(e);
    }

    Map<?, ?> expect = (Map<?, ?>) scenario.get("expect");
    String outcome = outcome(error);
    if (!outcome.equals(wantOutcome)) {
      result.mismatches.add("outcome = " + outcome + " (" + error + "), want " + wantOutcome);
    }
    List<?> endpointsUsed = (List<?>) expect.get("endpoints_used");
    if (!fake.endpointsTouched().equals(endpointsUsed)) {
      result.mismatches.add(
          "endpoints used = " + fake.endpointsTouched() + ", want " + endpointsUsed);
    }
    Map<String, Integer> counts = fake.counts();
    Object requests = expect.get("requests");
    if (requests != null) {
      Map<String, Integer> want = new TreeMap<>();
      for (Map.Entry<?, ?> e : ((Map<?, ?>) requests).entrySet()) {
        want.put((String) e.getKey(), (int) number(e.getValue()));
      }
      if (!counts.equals(want)) {
        result.mismatches.add("requests = " + counts + ", want " + want);
      }
    }
    Object requestOps = expect.get("request_ops");
    if (requestOps != null && !new ArrayList<>(counts.keySet()).equals(requestOps)) {
      result.mismatches.add("operations = " + counts.keySet() + ", want " + requestOps);
    }
    if (transfer.equals("upload")) {
      byte[] stored;
      try {
        stored = fake.storedFile();
      } catch (AssertionError e) {
        result.mismatches.add(e.getMessage());
        stored = null;
      }
      if (outcome.equals("OK") && (stored == null || !Arrays.equals(stored, data))) {
        result.unexcused.add(
            "the upload succeeded but stored "
                + (stored == null ? "nothing" : stored.length + " other bytes")
                + ", not the "
                + data.length
                + " uploaded");
      }
      if (!wantOutcome.equals("OK") && stored != null) {
        result.mismatches.add("a file was stored by an upload the contract says fails");
      }
    } else if (outcome.equals("OK") && !Arrays.equals(downloaded[0], data)) {
      result.unexcused.add(
          "the download succeeded but read "
              + (downloaded[0] == null ? "nothing" : downloaded[0].length + " other bytes")
              + ", not the "
              + data.length
              + " stored");
    }
    String credentials = fake.credentialViolation();
    if (credentials != null) {
      if (credentials.contains("presigned")) {
        result.unexcused.add(credentials);
      } else {
        result.mismatches.add(credentials);
      }
    }
    if (!fake.violations().isEmpty()) {
      result.unexcused.add("protocol violations: " + String.join("; ", fake.violations()));
    }
    if (counts.containsKey("probe") || counts.containsKey("scim")) {
      result.unexcused.add("probe or scim requests were sent");
    }
    return result;
  }

  /** Profiles that turn endpoint discovery on and off, written once per test instance. */
  private Path discoveryProfile() throws IOException {
    Path file = tempDir.resolve("discovery.databrickscfg");
    if (!Files.exists(file)) {
      Files.write(
          file,
          Arrays.asList(
              "[discovery-on]",
              "experimental_files_ext_enable_endpoints_api = true",
              "[discovery-off]",
              "experimental_files_ext_enable_endpoints_api = false"));
    }
    return file;
  }

  /**
   * Uploads through FilesExt's public overloads, one per contract source: the part size and the
   * multipart threshold are the contract's part size, on a fake clock.
   */
  private void upload(
      DatabricksConfig config,
      String filePath,
      String source,
      boolean parallel,
      int partSize,
      byte[] data)
      throws IOException {
    FilesExt files = new FilesExt(new ApiClient(config), config);
    files.tuning().timer = new FilesExtClientHarness.ConcurrentFakeTimer();
    files.tuning().minMultipartSize = partSize;
    FilesExt.UploadOptions options =
        FilesExt.UploadOptions.builder().partSize(partSize).useParallel(parallel).build();
    Path local = tempDir.resolve("source.bin");
    switch (source) {
      case "file":
        Files.write(local, data);
        files.upload(filePath, local, options);
        break;
      case "seekable":
        Files.write(local, data);
        try (SeekableByteChannel channel = Files.newByteChannel(local, StandardOpenOption.READ)) {
          files.upload(filePath, channel, options);
        }
        break;
      case "non-seekable":
        try (InputStream in = new ByteArrayInputStream(data)) {
          files.upload(filePath, in, options);
        }
        break;
      default:
        throw new AssertionError("unknown source " + source);
    }
  }

  /**
   * Downloads through FilesExt's public methods, one per contract mode: the part size and the
   * parallel threshold are the contract's part size, on a fake clock, into a new file.
   */
  private byte[] download(DatabricksConfig config, String filePath, String mode, int partSize)
      throws IOException {
    FilesExt files = new FilesExt(new ApiClient(config), config);
    files.tuning().timer = new FilesExtClientHarness.ConcurrentFakeTimer();
    files.tuning().downloadPartSize = partSize;
    files.tuning().downloadMinParallelSize = partSize;
    if (mode.equals("stream")) {
      DownloadResponse response = files.download(new DownloadRequest().setFilePath(filePath));
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      try (InputStream in = response.getContents()) {
        byte[] buf = new byte[8192];
        for (int n; (n = in.read(buf)) >= 0; ) {
          out.write(buf, 0, n);
        }
      }
      return out.toByteArray();
    }
    Path destination = Files.createTempDirectory(tempDir, "download").resolve("downloaded.bin");
    FilesExt.DownloadToOptions options =
        FilesExt.DownloadToOptions.builder().useParallel(mode.equals("parallel")).build();
    files.downloadTo(filePath, destination, options);
    return Files.readAllBytes(destination);
  }

  /**
   * Maps a failure to the contract's language-neutral outcome codes. A spent retry budget is a
   * {@link DatabricksException} with the extension's message and the last failure as its cause,
   * checked first as that cause would otherwise give its own code. A failure with no code of its
   * own is UNCLASSIFIED.
   */
  private static String outcome(Throwable error) {
    if (error == null) {
      return "OK";
    }
    if (isSpentBudget(error, "Exceeded max retry attempts (")) {
      return "RETRY_ATTEMPTS_EXHAUSTED";
    }
    if (isSpentBudget(error, "Timed out after ")) {
      return "RETRY_TIMEOUT";
    }
    if (hasCause(error, AlreadyExists.class) || hasCause(error, ResourceAlreadyExists.class)) {
      return "ALREADY_EXISTS";
    }
    if (hasCause(error, PermissionDenied.class)) {
      return "PERMISSION_DENIED";
    }
    if (hasCause(error, InternalError.class)) {
      return "INTERNAL";
    }
    if (hasCause(error, FilesExtFakeServer.FakeBrokenTransferException.class)) {
      return "TRANSFER_BROKEN";
    }
    if (hasCause(error, FilesExtFakeServer.FakeNetworkException.class)) {
      return "CONNECTION_FAILED";
    }
    return "UNCLASSIFIED";
  }

  private static boolean isSpentBudget(Throwable error, String messagePrefix) {
    return error.getClass() == DatabricksException.class
        && error.getMessage() != null
        && error.getMessage().startsWith(messagePrefix)
        && error.getCause() != null;
  }

  private static boolean hasCause(Throwable error, Class<? extends Throwable> type) {
    for (Throwable t = error; t != null; t = t.getCause()) {
      if (type.isInstance(t)) {
        return true;
      }
    }
    return false;
  }

  private static String expectedOutcome(Map<?, ?> scenario) {
    return (String) ((Map<?, ?>) scenario.get("expect")).get("outcome");
  }

  /** Returns {@code size} bytes that are the same on every run. */
  private static byte[] payload(int size) {
    byte[] data = new byte[size];
    new Random(0x66696c6573L).nextBytes(data);
    return data;
  }

  /**
   * Turns the contract's faults into fake faults. A fault is either one fault for every call, or
   * one per call in {@code calls}, the last standing for every later call.
   */
  private static Map<String, FilesExtFakeServer.FaultFunction> decodeFaults(
      Map<?, ?> raw, List<?> calls) {
    Map<String, FilesExtFakeServer.FaultFunction> faults = new HashMap<>();
    for (Map.Entry<?, ?> e : raw.entrySet()) {
      List<FilesExtFakeServer.Fault> decoded = new ArrayList<>();
      if (e.getValue() instanceof List) {
        for (Object f : (List<?>) e.getValue()) {
          decoded.add(decodeFault(f));
        }
      } else {
        decoded.add(decodeFault(e.getValue()));
      }
      faults.put(
          (String) e.getKey(),
          call -> {
            if (decoded.size() == 1) {
              return decoded.get(0);
            }
            int i = 0;
            while (i < calls.size() && number(calls.get(i)) < call) {
              i++;
            }
            return decoded.get(Math.min(i, decoded.size() - 1));
          });
    }
    return faults;
  }

  private static FilesExtFakeServer.Fault decodeFault(Object raw) {
    if (raw == null) {
      return null;
    }
    Map<?, ?> f = (Map<?, ?>) raw;
    if (f.get("status") != null) {
      return FilesExtFakeServer.Fault.status((int) number(f.get("status")));
    }
    if ("connection".equals(f.get("error"))) {
      return FilesExtFakeServer.Fault.connection();
    }
    if (f.get("break_after") != null) {
      return FilesExtFakeServer.Fault.breakAfter(number(f.get("break_after")));
    }
    throw new AssertionError("unknown fault " + f);
  }

  private static long number(Object value) {
    if (!(value instanceof Number)) {
      throw new AssertionError("expected a number, got " + value);
    }
    return ((Number) value).longValue();
  }

  /** The parsed transfer contract: its header and every scenario, in file order. */
  private static final class Contract {
    final Map<?, ?> constants;
    final Map<?, ?> sizes;
    final Map<?, ?> endpointLists;
    final List<Map<?, ?>> scenarios;

    private Contract(Map<?, ?> header, List<Map<?, ?>> scenarios) {
      this.constants = (Map<?, ?>) header.get("constants");
      this.sizes = (Map<?, ?>) header.get("sizes");
      this.endpointLists = (Map<?, ?>) header.get("endpoint_lists");
      this.scenarios = scenarios;
    }

    static Contract load() throws IOException {
      byte[] raw = resource(HEADER_FILE);
      // The contract is not published with the SDK, so the public build skips; under Bazel (which
      // sets TEST_SRCDIR) it is a test resource, and a missing one is an error.
      if (raw == null && System.getenv("TEST_SRCDIR") != null) {
        throw new AssertionError("the transfer contract is missing from the test resources");
      }
      Assumptions.assumeTrue(raw != null, "the transfer contract is not available");
      Map<?, ?> header = MAPPER.readValue(raw, Map.class);
      if (number(header.get("version")) != 1) {
        throw new AssertionError(HEADER_FILE + ": version " + header.get("version") + ", want 1");
      }
      List<Map<?, ?>> scenarios = new ArrayList<>();
      for (String file : SCENARIO_FILES) {
        byte[] lines = resource(file);
        if (lines == null) {
          throw new AssertionError("missing " + file);
        }
        int n = 0;
        for (String line : new String(lines, UTF_8).split("\n", -1)) {
          n++;
          if (line.isEmpty()) {
            continue;
          }
          try {
            scenarios.add(MAPPER.readValue(line, Map.class));
          } catch (IOException e) {
            throw new AssertionError(file + ":" + n + ": " + e.getMessage(), e);
          }
        }
      }
      return new Contract(header, scenarios);
    }

    /** The scenario IDs, which must be unique: the ratchet lists are keyed by them. */
    Set<String> ids() {
      Set<String> ids = new HashSet<>();
      for (Map<?, ?> s : scenarios) {
        if (!ids.add((String) s.get("id"))) {
          throw new AssertionError("scenario \"" + s.get("id") + "\" is in the contract twice");
        }
      }
      return ids;
    }
  }

  /**
   * Reads a tab-separated list keyed by scenario ID. Blank lines and lines starting with # are
   * ignored.
   */
  private static Map<String, List<String>> loadList(String file, int fields) throws IOException {
    byte[] raw = resource(file);
    if (raw == null) {
      throw new AssertionError("missing " + file);
    }
    Map<String, List<String>> list = new LinkedHashMap<>();
    String[] lines = new String(raw, UTF_8).split("\n", -1);
    for (int i = 0; i < lines.length; i++) {
      String line = lines[i];
      if (line.isEmpty() || line.startsWith("#")) {
        continue;
      }
      String[] parts = line.split("\t", -1);
      if (parts.length != fields) {
        throw new AssertionError(
            file + ":" + (i + 1) + ": " + parts.length + " tab-separated fields, want " + fields);
      }
      if (list.put(parts[0], Arrays.asList(parts).subList(1, parts.length)) != null) {
        throw new AssertionError(file + ":" + (i + 1) + ": \"" + parts[0] + "\" is listed twice");
      }
    }
    return list;
  }

  private static byte[] resource(String name) throws IOException {
    try (InputStream in = FilesExtContractTest.class.getResourceAsStream("filesext/" + name)) {
      if (in == null) {
        return null;
      }
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      byte[] buf = new byte[65536];
      for (int n; (n = in.read(buf)) >= 0; ) {
        out.write(buf, 0, n);
      }
      return out.toByteArray();
    }
  }
}

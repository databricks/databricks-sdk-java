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
import com.databricks.sdk.core.DummyCredentialsProvider;
import com.databricks.sdk.core.HeaderFactory;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.service.files.UploadRequest;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * FilesExt's upload API: the override, the FilesExt-only methods, their options and the off switch.
 */
public class FilesExtUploadApiTest {
  private static final String PATH = "/Volumes/catalog/schema/volume/file.bin";
  private static final byte[] TEN = "0123456789".getBytes(UTF_8);

  @TempDir Path tempDir;

  @Test
  void overriddenUpload_goesThroughTheExtension() {
    Rig rig = new Rig();
    rig.files.tuning().minMultipartSize = 4;

    rig.files.upload(
        new UploadRequest().setFilePath(PATH).setContents(new ByteArrayInputStream(TEN)));

    assertArrayEquals(TEN, rig.fake.storedFile());
    // A one-pass stream read ahead past the threshold goes multipart, to presigned URLs.
    assertEquals(Collections.singletonList("offload"), rig.fake.endpointsTouched());
    assertEquals(Collections.emptyList(), rig.fake.violations());
  }

  @Test
  void aHostSetOnlyWhenAuthenticating_isWhereTheUploadGoes() {
    // A credentials provider that supplies the host only when it is configured, as one that reads
    // the host from its runtime does.
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
    DatabricksConfig config =
        new DatabricksConfig()
            // No profile to read a host from.
            .setConfigFile(tempDir.resolve("no-databrickscfg").toString())
            .setCredentialsProvider(
                new DummyCredentialsProvider() {
                  @Override
                  public HeaderFactory configure(DatabricksConfig c) {
                    c.setHost("http://localhost");
                    return super.configure(c);
                  }
                })
            .setHttpClient(fake);
    FilesExt files = new FilesExt(new ApiClient(config), config);

    files.upload(PATH, new ByteArrayInputStream(TEN));

    assertArrayEquals(TEN, fake.storedFile());
    assertEquals(Collections.emptyList(), fake.violations());
  }

  @Test
  void aMultipartUpload_toAPathThatNeedsEscaping_isStored() {
    // Every multipart control call carries query params, which must keep the escaped path.
    Rig rig = new Rig();
    rig.files.tuning().minMultipartSize = 4;
    String path = "/Volumes/catalog/schema/volume/a b#c%dé.bin";
    rig.cfg.filePath = path;

    rig.files.upload(
        path, new ByteArrayInputStream(TEN), FilesExt.UploadOptions.builder().partSize(4).build());

    assertArrayEquals(TEN, rig.fake.storedFile());
    assertEquals(Collections.singletonList("offload"), rig.fake.endpointsTouched());
    assertEquals(Collections.emptyList(), rig.fake.violations());
  }

  @Test
  void eachFilesExtOnlyMethod_uploadsItsSource() throws IOException {
    Path file = Files.write(tempDir.resolve("source"), TEN);
    for (String source : new String[] {"stream", "path", "channel"}) {
      Rig rig = new Rig();
      FilesExt.UploadOptions options = FilesExt.UploadOptions.builder().useParallel(false).build();
      switch (source) {
        case "stream":
          rig.files.upload(PATH, new ByteArrayInputStream(TEN), options);
          break;
        case "path":
          rig.files.upload(PATH, file, options);
          break;
        default:
          try (SeekableByteChannel channel = Files.newByteChannel(file, StandardOpenOption.READ)) {
            channel.position(2);
            rig.files.upload(PATH, channel, options);
            assertTrue(channel.isOpen());
          }
      }
      byte[] want = source.equals("channel") ? "23456789".getBytes(UTF_8) : TEN;
      assertArrayEquals(want, rig.fake.storedFile(), source);
    }
  }

  static Stream<Arguments> configRetries() {
    // With retries on: one retry of initiate before commit while the workspace is left to walk to.
    // With retries off: initiate is sent once, and the upload still moves to the next endpoint.
    return Stream.of(
        Arguments.of("retries on", false, Arrays.asList(2, 1)),
        Arguments.of("retries off", true, Arrays.asList(1, 1)));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("configRetries")
  void eachExtensionAttemptIsOneRequest_andDisableRetriesSendsEachOnce(
      String name, boolean disableRetries, List<Integer> wantInitiatesAndSingleShots) {
    Rig rig = new Rig();
    rig.config.setDisableRetries(disableRetries);
    rig.files.tuning().minMultipartSize = 4;
    rig.cfg.faults.put(
        "offload.initiate", FilesExtFakeServer.always(FilesExtFakeServer.Fault.status(503)));

    rig.files.upload(
        PATH, new ByteArrayInputStream(TEN), FilesExt.UploadOptions.builder().partSize(4).build());

    assertEquals(
        wantInitiatesAndSingleShots,
        Arrays.asList(
            rig.fake.counts().get("offload.initiate"), rig.fake.counts().get("floor.single")));
    assertArrayEquals(TEN, rig.fake.storedFile());
  }

  static Stream<Arguments> parallelisms() {
    int mib = 1024 * 1024;
    return Stream.of(
        Arguments.of("default, 10 MiB parts", null, 10 * mib, 10),
        Arguments.of("default, 100 MiB parts", null, 100 * mib, 10),
        Arguments.of("default, 200 MiB parts", null, 200 * mib, 5),
        Arguments.of("default, 500 MiB parts", null, 500 * mib, 2),
        Arguments.of("default, 1 GiB parts", null, 1024 * mib, 1),
        Arguments.of("explicit 8, 1 GiB parts", 8, 1024 * mib, 8));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("parallelisms")
  void parallelism_capsTheDefaultAtOneGibOfPartsInFlight(
      String name, Integer explicit, int partSize, int want) {
    FilesExt.UploadOptions.Builder options = FilesExt.UploadOptions.builder();
    if (explicit != null) {
      options.parallelism(explicit);
    }

    assertEquals(Integer.valueOf(want), FilesExt.parallelism(options.build(), partSize));
  }

  @Test
  void offSwitchInTheProfile_turnsTheExtensionOffMethodByMethod() throws IOException {
    List<Request> puts = new ArrayList<>();
    FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    Path profiles =
        Files.write(
            tempDir.resolve("databrickscfg"),
            Arrays.asList(
                "[files]",
                "host = http://localhost",
                "token = dapi-test",
                "disable_experimental_files_api_client = true"));
    Path file = Files.write(tempDir.resolve("source"), TEN);

    for (String call : new String[] {"override", "stream", "channel"}) {
      FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
      DatabricksConfig config =
          new DatabricksConfig()
              .setConfigFile(profiles.toString())
              .setProfile("files")
              .setHttpClient(
                  request -> {
                    if (request.getMethod().equals("PUT")) {
                      puts.add(request);
                    }
                    return fake.execute(request);
                  });
      FilesExt files = new FilesExt(new ApiClient(config), config);
      AtomicBoolean closed = new AtomicBoolean();
      ByteArrayInputStream in =
          new ByteArrayInputStream(TEN) {
            @Override
            public void close() {
              closed.set(true);
            }
          };
      puts.clear();
      switch (call) {
        case "override":
          files.upload(new UploadRequest().setFilePath(PATH).setContents(in));
          break;
        case "stream":
          files.upload(PATH, in, FilesExt.UploadOptions.builder().overwrite(true).build());
          assertFalse(closed.get(), call);
          break;
        default:
          try (SeekableByteChannel channel = Files.newByteChannel(file, StandardOpenOption.READ)) {
            files.upload(PATH, channel);
            assertTrue(channel.isOpen(), call);
          }
      }

      // The generated single PUT: no declared length,
      // nothing else sent, and endpoint discovery never asked.
      assertTrue(config.getDisableExperimentalFilesApiClient());
      assertArrayEquals(TEN, fake.storedFile(), call);
      assertEquals(Collections.singletonMap("floor.single", 1), fake.counts(), call);
      assertNull(puts.get(0).getHeaders().get("Content-Length"), call);
      if (call.equals("stream")) {
        assertEquals("true", puts.get(0).getQuery().get("overwrite").get(0));
      }
    }

    // Only the local file upload throws.
    FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    DatabricksConfig config =
        new DatabricksConfig()
            .setConfigFile(profiles.toString())
            .setProfile("files")
            .setHttpClient(fake);
    FilesExt files = new FilesExt(new ApiClient(config), config);
    UnsupportedOperationException e =
        assertThrows(UnsupportedOperationException.class, () -> files.upload(PATH, file));
    assertEquals(
        "Experimental files API features are disabled, upload(String, Path, UploadOptions) is not"
            + " supported. Please use upload instead.",
        e.getMessage());
    assertEquals(Collections.emptyMap(), fake.counts());
  }

  static Stream<Arguments> whoClosesTheStream() {
    return Stream.of(
        Arguments.of("upload(UploadRequest), extension on, success", Arrays.asList(true, false)),
        Arguments.of("upload(UploadRequest), extension on, failure", Arrays.asList(true, true)),
        Arguments.of("upload(UploadRequest), off switch", Arrays.asList(true, false)),
        Arguments.of("upload(UploadRequest), without the extension", Arrays.asList(true, false)),
        Arguments.of("upload(String, InputStream), failure", Arrays.asList(false, true)));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("whoClosesTheStream")
  void theOverrideClosesItsContents_theStreamOverloadLeavesItsStreamOpen(
      String name, List<Boolean> wantClosedAndThrew) throws IOException {
    // The override keeps the generated upload's contract, under which the HTTP client closes the
    // contents; the FilesExt-only overloads leave the caller's stream to the caller.
    FilesExt files;
    if (name.contains("off switch")) {
      Path profiles =
          Files.write(
              tempDir.resolve("databrickscfg"),
              Arrays.asList(
                  "[files]",
                  "host = http://localhost",
                  "token = dapi-test",
                  "disable_experimental_files_api_client = true"));
      FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
      DatabricksConfig config =
          new DatabricksConfig()
              .setConfigFile(profiles.toString())
              .setProfile("files")
              .setHttpClient(fake);
      files = new FilesExt(new ApiClient(config), config);
    } else if (name.contains("without the extension")) {
      files =
          new FilesExt(
              new ApiClient(config(new FilesExtFakeServer(new FilesExtFakeServer.Config()))));
    } else {
      Rig rig = new Rig();
      if (name.contains("failure")) {
        rig.cfg.faults.put(
            "floor.single", FilesExtFakeServer.always(FilesExtFakeServer.Fault.status(400)));
      }
      files = rig.files;
    }
    AtomicBoolean closed = new AtomicBoolean();
    ByteArrayInputStream in =
        new ByteArrayInputStream(TEN) {
          @Override
          public void close() {
            closed.set(true);
          }
        };

    boolean threw = false;
    try {
      if (name.startsWith("upload(UploadRequest)")) {
        files.upload(new UploadRequest().setFilePath(PATH).setContents(in));
      } else {
        files.upload(PATH, in);
      }
    } catch (RuntimeException e) {
      threw = true;
    }

    assertEquals(wantClosedAndThrew, Arrays.asList(closed.get(), threw));
  }

  @Test
  void withoutTheExtension_theFilesExtOnlyMethodsUseTheGeneratedUpload() {
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
    DatabricksConfig config = config(fake);
    FilesExt files = new FilesExt(new ApiClient(config));

    files.upload(
        PATH,
        new ByteArrayInputStream(TEN),
        FilesExt.UploadOptions.builder().overwrite(true).build());

    assertArrayEquals(TEN, fake.storedFile());
    assertEquals(Collections.singletonMap("floor.single", 1), fake.counts());
  }

  @Test
  void withoutTheExtension_theCallersStreamStaysOpenAndOverwriteIsSent() {
    List<Request> puts = new ArrayList<>();
    FilesExtFakeServer fake = new FilesExtFakeServer(new FilesExtFakeServer.Config());
    DatabricksConfig config =
        config(
            request -> {
              if (request.getMethod().equals("PUT")) {
                puts.add(request);
              }
              return fake.execute(request);
            });
    FilesExt files = new FilesExt(new ApiClient(config));
    AtomicBoolean closed = new AtomicBoolean();
    ByteArrayInputStream in =
        new ByteArrayInputStream(TEN) {
          @Override
          public void close() {
            closed.set(true);
          }
        };

    files.upload(PATH, in, FilesExt.UploadOptions.builder().overwrite(false).build());

    assertFalse(closed.get());
    assertEquals("false", puts.get(0).getQuery().get("overwrite").get(0));
  }

  @Test
  void withTheExtension_overwriteIsSent() {
    List<Request> puts = new ArrayList<>();
    Rig rig =
        new Rig(
            fake ->
                request -> {
                  if (request.getMethod().equals("PUT")) {
                    puts.add(request);
                  }
                  return fake.execute(request);
                });

    rig.files.upload(
        PATH,
        new ByteArrayInputStream(TEN),
        FilesExt.UploadOptions.builder().overwrite(true).build());

    assertEquals("true", FilesExtFakeServer.query(puts.get(0).getUri()).get("overwrite"));
  }

  @Test
  void aChannelAtAPosition_uploadsMultipartFromThereAndStaysOpen() throws IOException {
    Rig rig = new Rig();
    rig.files.tuning().minMultipartSize = 4;
    Path file = Files.write(tempDir.resolve("source"), TEN);

    try (SeekableByteChannel channel = Files.newByteChannel(file, StandardOpenOption.READ)) {
      channel.position(1);
      rig.files.upload(PATH, channel, FilesExt.UploadOptions.builder().partSize(4).build());
      assertTrue(channel.isOpen());
    }

    assertArrayEquals("123456789".getBytes(UTF_8), rig.fake.storedFile());
    assertEquals(Integer.valueOf(3), rig.fake.counts().get("offload.part"));
  }

  @Test
  void options_validateThePartSizeAtBuild() {
    assertEquals(
        Integer.valueOf(1024 * 1024 * 1024),
        FilesExt.UploadOptions.builder().partSize(1024 * 1024 * 1024).build().getPartSize());
    assertThrows(
        IllegalArgumentException.class,
        () -> FilesExt.UploadOptions.builder().partSize(1024 * 1024 * 1024 + 1).build());
    assertThrows(
        IllegalArgumentException.class, () -> FilesExt.UploadOptions.builder().partSize(0).build());
  }

  @Test
  void options_rejectParallelismWithoutParallelPartsOrBelowOne() {
    assertThrows(
        IllegalArgumentException.class,
        () -> FilesExt.UploadOptions.builder().useParallel(false).parallelism(2).build());
    assertThrows(
        IllegalArgumentException.class,
        () -> FilesExt.UploadOptions.builder().parallelism(0).build());
    FilesExt.UploadOptions defaults = FilesExt.UploadOptions.builder().build();
    assertTrue(defaults.getUseParallel());
    assertNull(defaults.getParallelism());
    assertNull(defaults.getOverwrite());
  }

  private static DatabricksConfig config(HttpClient http) {
    return new DatabricksConfig()
        .setHost("http://localhost")
        .setCredentialsProvider(new DummyCredentialsProvider())
        .setHttpClient(http);
  }

  /** A FilesExt as new WorkspaceClient(config) builds it, over the {@link FilesExtFakeServer}. */
  private static final class Rig {
    final FilesExtFakeServer.Config cfg = new FilesExtFakeServer.Config();
    final FilesExtFakeServer fake = new FilesExtFakeServer(cfg);
    final DatabricksConfig config;
    final FilesExt files;

    Rig() {
      this(fake -> fake);
    }

    Rig(Function<HttpClient, HttpClient> wrap) {
      config = config(wrap.apply(fake));
      files = new FilesExt(new ApiClient(config), config);
      files.tuning().timer = new FilesExtClientHarness.ConcurrentFakeTimer();
    }
  }
}

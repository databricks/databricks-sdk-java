package com.databricks.sdk.mixin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Enumeration;
import java.util.Set;
import java.util.TreeSet;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

/**
 * Runs every test class of the Files transfer extension and its transfer contract test in the one
 * Bazel target {@code :files_ext_tests}. The Bazel JUnit runner runs a target's test class and that
 * class's static nested classes, and JUnit runs the tests a class inherits. Each nested class here
 * extends one test class, so a new test class needs a line here and no BUILD change.
 */
final class FilesExtTests {
  private static final Pattern TEST_CLASS =
      Pattern.compile("com/databricks/sdk/mixin/(FilesExt\\w*Test)\\.class");

  static final class Endpoints extends FilesExtEndpointsTest {}

  static final class Mixin extends FilesExtTest {}

  static final class Retry extends FilesExtRetryTest {}

  static final class ResponseRecorder extends FilesExtResponseRecorderTest {}

  static final class UploadData extends FilesExtUploadDataTest {}

  static final class UploadPlan extends FilesExtUploadPlanTest {}

  static final class UploadWalk extends FilesExtUploadWalkTest {}

  static final class EndpointClients extends FilesExtEndpointClientsTest {}

  static final class Presigned extends FilesExtPresignedTest {}

  static final class UploadApi extends FilesExtUploadApiTest {}

  static final class Download extends FilesExtDownloadTest {}

  static final class DownloadDestination extends FilesExtDownloadDestinationTest {}

  static final class DownloadClients extends FilesExtDownloadClientsTest {}

  static final class DownloadApi extends FilesExtDownloadApiTest {}

  static final class StorageProxy extends FilesExtStorageProxyTest {}

  static final class FilesApiV3 extends FilesExtFilesApiV3Test {}

  static final class ClientsFor extends FilesExtClientsForTest {}

  static final class DiscoverySwitch extends FilesExtDiscoverySwitchTest {}

  static final class Fuzz extends FilesExtFuzzTest {}

  static final class EndpointHealth extends FilesExtEndpointHealthTest {}

  static final class EndpointSkip extends FilesExtEndpointSkipTest {}

  static final class FakeServer extends FilesExtFakeServerTest {}

  static final class Transfer extends FilesExtTransferTest {}

  static final class Contract extends FilesExtContractTest {}

  /** A test class without a nested class here would compile into the target and never run. */
  @Test
  void everyTestClassOfTheTargetRuns() throws IOException, URISyntaxException {
    // Only Bazel (which sets TEST_SRCDIR) runs the test classes through this one; the public Maven
    // build runs each test class itself, from a directory rather than a jar.
    Assumptions.assumeTrue(System.getenv("TEST_SRCDIR") != null, "not run under Bazel");
    File jar =
        new File(FilesExtTests.class.getProtectionDomain().getCodeSource().getLocation().toURI());
    assertTrue(jar.isFile(), "not run from the target's jar: " + jar);
    Set<String> compiled = new TreeSet<>();
    try (JarFile file = new JarFile(jar)) {
      for (Enumeration<JarEntry> entries = file.entries(); entries.hasMoreElements(); ) {
        Matcher m = TEST_CLASS.matcher(entries.nextElement().getName());
        if (m.matches()) {
          compiled.add(m.group(1));
        }
      }
    }
    Set<String> run = new TreeSet<>();
    for (Class<?> nested : FilesExtTests.class.getDeclaredClasses()) {
      run.add(nested.getSuperclass().getSimpleName());
    }

    assertEquals(compiled, run);
  }
}

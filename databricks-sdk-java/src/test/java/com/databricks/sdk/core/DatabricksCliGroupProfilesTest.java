package com.databricks.sdk.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.databricks.sdk.core.oauth.Token;
import com.databricks.sdk.core.utils.Environment;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class DatabricksCliGroupProfilesTest {
  private static final String FIXTURES = "/testdata/cli-group-profiles/";
  private static final ObjectMapper MAPPER = new ObjectMapper();
  private static final String GUIDANCE =
      "databricks-cli authentication does not support group assumption with group_id set in code. "
          + "Configure the group with `databricks auth login --profile <name> --group-id <id>` "
          + "and select that profile instead.";

  @TempDir Path directory;
  private final Map<String, String> environment = new HashMap<>();

  @BeforeEach
  void installFakeCli() throws IOException {
    DatabricksCliCredentialsProvider.clearVersionCache();
    Path cli = directory.resolve("fake-cli");
    copyFixture("fake-cli.sh", cli);
    Files.setPosixFilePermissions(cli, PosixFilePermissions.fromString("rwx------"));
    Path configFile = directory.resolve("profiles.ini");
    copyFixture("profiles.ini", configFile);
    Files.write(
        directory.resolve("version.json"),
        "{\"Major\":0,\"Minor\":296,\"Patch\":0}".getBytes(StandardCharsets.UTF_8));
    environment.put("HOME", directory.toString());
    environment.put("CLI_TEST_DIR", directory.toString());
    environment.put("DATABRICKS_CONFIG_FILE", configFile.toString());
  }

  @ParameterizedTest
  @ValueSource(
      strings = {
        "group-a",
        "group-b",
        "ordinary",
        "initial-unconfigured",
        "initial-notfound",
        "refresh-error",
        "old-cli",
        "equal-env",
        "different-env",
        "ordinary-env",
        "empty-env",
        "env-auth",
        "automatic",
        "unnamed",
        "unknown-cli",
        "dev-cli",
        "initial-denied",
        "automatic-unconfigured"
      })
  void authenticatesSavedProfile(String name) throws Exception {
    JsonNode input = readFixture(name + "/input.json");
    if (input.has("version")) {
      Files.write(
          directory.resolve("version.json"),
          input.get("version").toString().getBytes(StandardCharsets.UTF_8));
    }
    if (input.has("initial_error")) {
      Files.write(
          directory.resolve("error"),
          input.get("initial_error").asText().getBytes(StandardCharsets.UTF_8));
    }
    if (input.has("environment")) {
      input
          .get("environment")
          .fields()
          .forEachRemaining(entry -> environment.put(entry.getKey(), entry.getValue().asText()));
    }
    DatabricksConfig config =
        resolve(newConfig(input.path("profile").isNull() ? null : input.get("profile").asText()));
    Map<String, Object> result = new HashMap<>();
    try {
      result.put("initial", config.authenticate());
      result.put("cached", config.authenticate());
      expireCachedToken(config);
      if (input.has("refresh_error")) {
        Files.write(
            directory.resolve("error"),
            input.get("refresh_error").asText().getBytes(StandardCharsets.UTF_8));
      }
      try {
        result.put("refreshed", config.authenticate());
      } catch (DatabricksException error) {
        result.put("refresh_error", rootCauseMessage(error));
      }
    } catch (DatabricksException error) {
      result.put("initial_error", rootCauseMessage(error));
    }
    result.put("group_id", config.getGroupId());
    result.put("args", Files.readAllLines(directory.resolve("args"), StandardCharsets.UTF_8));

    assertEquals(readFixture(name + "/expected.json"), MAPPER.valueToTree(result));
  }

  @ParameterizedTest
  @NullAndEmptySource
  @ValueSource(strings = {"databricks-cli", "custom"})
  void directCodeGroupRequiresCliLogin(String authType) {
    DatabricksConfig config =
        newConfig(null).setHost("https://shared.test").setAuthType(authType).setGroupId("group-a");

    DatabricksException error =
        assertThrows(
            DatabricksException.class,
            () -> new DatabricksCliCredentialsProvider().configure(config));

    assertEquals(GUIDANCE, error.getMessage());
    assertFalse(Files.exists(directory.resolve("args")));
  }

  static Stream<Arguments> codeOverrides() {
    return Stream.of("group-a", "group-b")
        .flatMap(
            group ->
                Stream.of(
                    Arguments.of(
                        group,
                        "automatic authenticate",
                        (Consumer<DatabricksConfig>) c -> c.setAuthType(null).authenticate(),
                        GUIDANCE),
                    Arguments.of(
                        group,
                        "authenticate",
                        (Consumer<DatabricksConfig>) c -> c.authenticate(),
                        GUIDANCE),
                    Arguments.of(
                        group,
                        "token source",
                        (Consumer<DatabricksConfig>) c -> c.getTokenSource().getToken(),
                        "Failed to get token source: databricks-cli: " + GUIDANCE)));
  }

  @ParameterizedTest(name = "{0}, {1}")
  @MethodSource("codeOverrides")
  void rejectsCodeOnlyWhenBuiltInCliAuthenticates(
      String group,
      String entryPoint,
      Consumer<DatabricksConfig> authenticate,
      String expectedError) {
    DatabricksConfig config = resolve(newConfig("group-a").setGroupId(group));
    resolve(config);

    DatabricksException error =
        assertThrows(DatabricksException.class, () -> authenticate.accept(config));

    assertEquals(expectedError, rootCauseMessage(error));
    assertFalse(Files.exists(directory.resolve("args")));
  }

  static Stream<Arguments> independentCredentials() {
    Supplier<HeaderFactory> success =
        () -> () -> Collections.singletonMap("Authorization", "independent");
    Supplier<HeaderFactory> failure =
        () -> {
          throw new DatabricksException("independent failure");
        };
    return Stream.of("custom", "databricks-cli")
        .flatMap(
            authType ->
                Stream.of(
                    Arguments.of(
                        authType,
                        success,
                        Collections.singletonMap(
                            "headers", Collections.singletonMap("Authorization", "independent"))),
                    Arguments.of(
                        authType,
                        failure,
                        Collections.singletonMap("error", "independent failure"))));
  }

  @ParameterizedTest(name = "{0}, case {index}")
  @MethodSource("independentCredentials")
  void independentCredentialsKeepCodeGroups(
      String authType, Supplier<HeaderFactory> behavior, Map<String, Object> expected) {
    DatabricksConfig config =
        newConfig("group-a")
            .setGroupId("group-b")
            .setCredentialsProvider(
                new CredentialsProvider() {
                  public String authType() {
                    return authType;
                  }

                  public HeaderFactory configure(DatabricksConfig ignored) {
                    return behavior.get();
                  }
                });
    resolve(config);
    Map<String, Object> result = new HashMap<>();
    try {
      result.put("headers", config.authenticate());
    } catch (DatabricksException error) {
      result.put("error", rootCauseMessage(error));
    }

    assertEquals(expected, result);
    assertEquals("group-b", config.getGroupId());
    assertFalse(Files.exists(directory.resolve("args")));
  }

  static Stream<Arguments> copies() {
    Map<String, Object> headers =
        Collections.singletonMap(
            "headers", Collections.singletonMap("Authorization", "Bearer group-a-initial"));
    Map<String, Object> error = Collections.singletonMap("error", GUIDANCE);
    return Stream.of(
        Arguments.of(
            "clone file", (UnaryOperator<DatabricksConfig>) DatabricksConfig::clone, headers),
        Arguments.of(
            "workspace file",
            (UnaryOperator<DatabricksConfig>) c -> c.newWithWorkspaceHost("https://derived.test"),
            headers),
        Arguments.of(
            "clone code",
            (UnaryOperator<DatabricksConfig>) c -> c.setGroupId("group-a").clone(),
            error),
        Arguments.of(
            "workspace code",
            (UnaryOperator<DatabricksConfig>)
                c -> c.setGroupId("group-a").newWithWorkspaceHost("https://derived.test"),
            error));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("copies")
  void copiesRetainGroupSource(
      String name, UnaryOperator<DatabricksConfig> copy, Map<String, Object> expected) {
    DatabricksConfig config = copy.apply(resolve(newConfig("group-a")));
    resolve(config);
    Map<String, Object> result = new HashMap<>();
    try {
      result.put("headers", config.authenticate());
    } catch (DatabricksException error) {
      result.put("error", rootCauseMessage(error));
    }

    assertEquals(expected, result);
  }

  @Test
  void reusesSuccessfullyResolvedProfile() {
    DatabricksConfig config = resolve(newConfig("group-a"));

    new ApiClient(config);

    resolve(config);
    assertEquals(
        Collections.singletonMap("Authorization", "Bearer group-a-initial"), config.authenticate());
    assertEquals("group-a", config.getGroupId());
  }

  @Test
  void failedResolutionCanRetrySavedGroup() {
    DatabricksConfig config = newConfig("group-a").setScopes(List.of("sql", "all-apis"));
    assertThrows(UnsupportedOperationException.class, () -> resolve(config));
    config.setScopes(Collections.emptyList());
    resolve(config);

    assertEquals(
        Collections.singletonMap("Authorization", "Bearer group-a-initial"), config.authenticate());
  }

  @ParameterizedTest
  @NullAndEmptySource
  void clearingCodeGroupRestoresFileGroup(String group) {
    DatabricksConfig config = resolve(newConfig("group-a").setGroupId("group-b"));
    config.setGroupId(group);
    resolve(config);

    assertEquals(
        Collections.singletonMap("Authorization", "Bearer group-a-initial"), config.authenticate());
    assertEquals("group-a", config.getGroupId());
  }

  @Test
  void lateEqualCodeGroupRejectsBeforeInitialCliUse() {
    DatabricksConfig config = resolve(newConfig("group-a"));
    config.setGroupId("group-a");

    DatabricksException error = assertThrows(DatabricksException.class, config::authenticate);

    assertEquals(GUIDANCE, rootCauseMessage(error));
    assertFalse(Files.exists(directory.resolve("args")));
  }

  @Test
  void explicitNonCliAuthOverridesSavedCliAuth() {
    DatabricksConfig config =
        resolve(newConfig("group-a").setAuthType("oauth-m2m").setGroupId("group-b"));

    assertEquals("group-b", config.getGroupId());
    assertEquals("oauth-m2m", config.getAuthType());
    assertFalse(Files.exists(directory.resolve("args")));
  }

  private DatabricksConfig newConfig(String profile) {
    return new DatabricksConfig()
        .setProfile(profile)
        .setDatabricksCliPath(directory.resolve("fake-cli").toString())
        .setDisableAsyncTokenRefresh(true)
        .setHttpClient(
            request -> {
              throw new IOException("offline");
            });
  }

  private DatabricksConfig resolve(DatabricksConfig config) {
    return config.resolve(
        new Environment(environment, Collections.emptyList(), System.getProperty("os.name")));
  }

  private static String rootCauseMessage(Throwable error) {
    while (error.getCause() != null) error = error.getCause();
    return error.getMessage();
  }

  private static void expireCachedToken(DatabricksConfig config) throws Exception {
    Token token = config.getTokenSource().getToken();
    Field expiry = Token.class.getDeclaredField("expiry");
    expiry.setAccessible(true);
    expiry.set(token, Instant.EPOCH);
  }

  private void copyFixture(String name, Path target) throws IOException {
    try (InputStream input = getClass().getResourceAsStream(FIXTURES + name)) {
      Files.copy(input, target, StandardCopyOption.REPLACE_EXISTING);
    }
  }

  private JsonNode readFixture(String name) throws IOException {
    try (InputStream input = getClass().getResourceAsStream(FIXTURES + name)) {
      return MAPPER.readTree(input);
    }
  }
}

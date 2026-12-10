package com.databricks.sdk.core.commons;

import static org.junit.jupiter.api.Assertions.*;

import com.databricks.sdk.core.DatabricksError;
import com.databricks.sdk.core.FixtureServer;
import com.databricks.sdk.core.error.ApiErrors;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import java.util.zip.GZIPOutputStream;
import org.apache.commons.io.IOUtils;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.Configurable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CommonsHttpClientTest {
  @Test
  public void itWorks() throws IOException {
    try (FixtureServer fixtures = new FixtureServer().with("GET", "/foo?x=y", "bar", 200)) {
      HttpClient httpClient = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
      Request in = new Request("GET", fixtures.getUrl() + "/foo").withQueryParam("x", "y");
      Response out = httpClient.execute(in);
      assertEquals("bar", out.getDebugBody().trim());
    }
  }

  // Test that requests with a string body are sent with no Transfer-Encoding header and with a
  // Content-Length header.
  @Test
  public void testStringBody() throws IOException {
    FixtureServer.FixtureMapping fixture =
        new FixtureServer.FixtureMapping.Builder()
            .validatePath("/foo")
            .validateMethod("POST")
            .validateHeadersPresent(
                Collections.singletonMap("Content-Length", Collections.singletonList("3")))
            .validateHeadersAbsent(Collections.singletonList("Transfer-Encoding"))
            .withResponse("quux", 200)
            .build();
    try (FixtureServer fixtures = new FixtureServer().with(fixture)) {
      HttpClient httpClient = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
      Request in = new Request("POST", fixtures.getUrl() + "/foo", "bar");
      Response out = httpClient.execute(in);
      assertEquals("quux", out.getDebugBody().trim());
    }
  }

  // Test that requests with an InputStream body are sent with a Transfer-Encoding header and
  // without a Content-Length header.
  @Test
  public void testInputStreamBody() throws IOException {
    FixtureServer.FixtureMapping fixture =
        new FixtureServer.FixtureMapping.Builder()
            .validatePath("/foo")
            .validateMethod("POST")
            .validateHeadersPresent(
                Collections.singletonMap("Transfer-Encoding", Collections.singletonList("chunked")))
            .validateHeadersAbsent(Collections.singletonList("Content-Length"))
            .withResponse("quux", 200)
            .build();
    try (FixtureServer fixtures = new FixtureServer().with(fixture)) {
      HttpClient httpClient = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
      Request in =
          new Request("POST", fixtures.getUrl() + "/foo", IOUtils.toInputStream("bar", "UTF-8"));
      Response out = httpClient.execute(in);
      assertEquals("quux", out.getDebugBody().trim());
    }
  }

  // Test that a request with an InputStream body and a Content-Length header is sent with that
  // length, the exact bytes and no Transfer-Encoding.
  @Test
  public void testInputStreamBodyWithContentLength() throws IOException {
    for (String name : Arrays.asList("Content-Length", "content-length")) {
      FixtureServer.FixtureMapping fixture =
          new FixtureServer.FixtureMapping.Builder()
              .validatePath("/foo")
              .validateMethod("PUT")
              .validateHeadersPresent(
                  Collections.singletonMap("Content-Length", Collections.singletonList("3")))
              .validateHeadersAbsent(Collections.singletonList("Transfer-Encoding"))
              .validateBody("bar")
              .withResponse("quux", 200)
              .build();
      try (FixtureServer fixtures = new FixtureServer().with(fixture)) {
        HttpClient httpClient = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
        Request in =
            new Request("PUT", fixtures.getUrl() + "/foo", IOUtils.toInputStream("bar", "UTF-8"))
                .withHeader(name, "3");
        Response out = httpClient.execute(in);
        assertEquals("quux", out.getDebugBody().trim(), name);
      }
    }
  }

  // Test that an InputStream body with a Content-Length that is not a length keeps the behaviour
  // from before lengths were honoured: HttpCore rejects a request that sets the header itself.
  @Test
  public void testInputStreamBodyWithAnInvalidContentLength() throws IOException {
    for (String value : Arrays.asList("three", "-1", null)) {
      try (FixtureServer fixtures = new FixtureServer().with("PUT", "/foo", "quux", 200)) {
        HttpClient httpClient = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
        Request in =
            new Request("PUT", fixtures.getUrl() + "/foo", IOUtils.toInputStream("bar", "UTF-8"))
                .withHeader("Content-Length", value);
        IOException e = assertThrows(IOException.class, () -> httpClient.execute(in), value);
        assertTrue(
            String.valueOf(e.getCause()).contains("Content-Length header already present"),
            value + ": " + e);
      }
    }
  }

  // Test that a String body with a Content-Length header keeps the behaviour from before lengths
  // were honoured: only a stream body takes its length from the header.
  @Test
  public void testStringBodyWithContentLength() throws IOException {
    try (FixtureServer fixtures = new FixtureServer().with("PUT", "/foo", "quux", 200)) {
      HttpClient httpClient = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
      Request in =
          new Request("PUT", fixtures.getUrl() + "/foo", "bar").withHeader("Content-Length", "3");
      IOException e = assertThrows(IOException.class, () -> httpClient.execute(in));
      assertTrue(
          String.valueOf(e.getCause()).contains("Content-Length header already present"),
          String.valueOf(e));
    }
  }

  @Test
  public void testNoRedirection() throws IOException {
    FixtureServer.FixtureMapping fixture =
        new FixtureServer.FixtureMapping.Builder()
            .validatePath("/redirect")
            .validateMethod("GET")
            .withRedirect("http://example.com", HttpURLConnection.HTTP_MOVED_TEMP)
            .build();

    try (FixtureServer fixtures = new FixtureServer().with(fixture)) {
      HttpClient httpClient = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
      Request in = new Request("GET", fixtures.getUrl() + "/redirect");
      in.setRedirectionBehavior(
          false); // If we don't set redirection behavior to false, we get 200 as it gets
      // redirected automatically.
      Response out = httpClient.execute(in);
      assertEquals(HttpURLConnection.HTTP_MOVED_TEMP, out.getStatusCode());
      assertTrue(out.getAllHeaders().containsKey("Location"));
      assertEquals("http://example.com", out.getHeaders("Location").get(0));
    }
  }

  @Test
  public void testCustomRequestConfig() throws Exception {
    RequestConfig requestConfig =
        RequestConfig.custom()
            .setConnectTimeout(10_000)
            .setSocketTimeout(900_000)
            .setConnectionRequestTimeout(300_000)
            .build();
    CommonsHttpClient httpClient =
        new CommonsHttpClient.Builder().withRequestConfig(requestConfig).build();

    // Verify that the custom RequestConfig is passed to the underlying Apache HttpClient.
    Field hcField = CommonsHttpClient.class.getDeclaredField("hc");
    hcField.setAccessible(true);
    Configurable internalClient = (Configurable) hcField.get(httpClient);
    assertSame(requestConfig, internalClient.getConfig());
  }

  @Test
  public void testRedirection() throws IOException {
    List<FixtureServer.FixtureMapping> fixtures =
        Arrays.asList(
            new FixtureServer.FixtureMapping.Builder()
                .validatePath("/redirect")
                .validateMethod("GET")
                .withRedirect(
                    "/login.html?error=private-link-validation-error",
                    HttpURLConnection.HTTP_MOVED_TEMP)
                .build(),
            new FixtureServer.FixtureMapping.Builder()
                .validatePath("/login.html?error=private-link-validation-error")
                .validateMethod("GET")
                .withResponse("login page", 200)
                .build());

    try (FixtureServer server = new FixtureServer().with(fixtures)) {
      HttpClient httpClient = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
      Request in = new Request("GET", server.getUrl() + "/redirect");
      Response out = httpClient.execute(in);
      assertEquals(
          server.getUrl() + "/login.html?error=private-link-validation-error",
          out.getUrl().toString());
    }
  }

  private static final byte[] PLAIN =
      "plain bytes, stored gzip-encoded".getBytes(StandardCharsets.UTF_8);
  private static final byte[] GZIPPED = gzip(PLAIN);
  // "é" is two bytes, C3 A9; the range bytes=0-6 ends between them.
  private static final byte[] JSON = "{\"a\":\"\u00e9\"}".getBytes(StandardCharsets.UTF_8);
  private static final byte[] ERROR =
      "{\"error_code\":\"NOT_FOUND\",\"message\":\"No such file\"}"
          .getBytes(StandardCharsets.UTF_8);

  private static byte[] gzip(byte[] plain) {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    try (GZIPOutputStream z = new GZIPOutputStream(out)) {
      z.write(plain);
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
    return out.toByteArray();
  }

  /** The bytes a body read into a String gives back. */
  private static byte[] asText(byte[] bytes) {
    return new String(bytes, StandardCharsets.UTF_8).getBytes(StandardCharsets.UTF_8);
  }

  private static String hex(byte[] bytes) {
    StringBuilder out = new StringBuilder();
    for (byte b : bytes) {
      out.append(String.format("%02x", b));
    }
    return out.toString();
  }

  /**
   * A server answering each path with fixed bytes and headers, a Range with 206, and recording the
   * Accept-Encoding it was sent.
   */
  private static final class StoredBytesServer implements AutoCloseable {
    final HttpServer server;
    final AtomicReference<String> acceptEncoding = new AtomicReference<>();

    StoredBytesServer() throws IOException {
      server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
      serve("/gzip", 200, "application/octet-stream", "gzip", GZIPPED);
      serve("/json", 200, "application/json", null, JSON);
      serve("/json-charset", 200, "application/json; charset=utf-8", null, JSON);
      serve("/no-type", 200, null, null, PLAIN);
      serve("/error-json", 404, "application/json", null, ERROR);
      serve("/error-gzip", 500, "application/json", "gzip", gzip(ERROR));
      server.createContext(
          "/redirect",
          exchange -> {
            exchange.getResponseHeaders().add("Location", "/gzip");
            exchange.sendResponseHeaders(HttpURLConnection.HTTP_MOVED_TEMP, -1);
            exchange.close();
          });
      server.createContext(
          "/slow",
          exchange -> {
            try {
              Thread.sleep(2_000);
            } catch (InterruptedException e) {
              Thread.currentThread().interrupt();
            }
            exchange.sendResponseHeaders(200, -1);
            exchange.close();
          });
      server.start();
    }

    private void serve(String path, int status, String type, String encoding, byte[] stored) {
      server.createContext(
          path,
          exchange -> {
            acceptEncoding.set(exchange.getRequestHeaders().getFirst("Accept-Encoding"));
            byte[] body = stored;
            int code = status;
            String range = exchange.getRequestHeaders().getFirst("Range");
            if (range != null) {
              String[] bounds = range.substring("bytes=".length()).split("-");
              body =
                  Arrays.copyOfRange(
                      stored, Integer.parseInt(bounds[0]), Integer.parseInt(bounds[1]) + 1);
              code = 206;
            }
            if (type != null) {
              exchange.getResponseHeaders().add("Content-Type", type);
            }
            if (encoding != null) {
              exchange.getResponseHeaders().add("Content-Encoding", encoding);
            }
            respond(exchange, code, body);
          });
    }

    private static void respond(HttpExchange exchange, int code, byte[] body) throws IOException {
      exchange.sendResponseHeaders(code, body.length);
      try (OutputStream out = exchange.getResponseBody()) {
        out.write(body);
      }
    }

    String url(String path) {
      return "http://127.0.0.1:" + server.getAddress().getPort() + path;
    }

    @Override
    public void close() {
      server.stop(0);
    }
  }

  /**
   * The status, whether the body was streamed, the body's bytes, its Content-Encoding and
   * Content-Length, and the Accept-Encoding the server saw; or the exception's class.
   */
  private static List<Object> outcome(HttpClient client, Request in, StoredBytesServer server) {
    server.acceptEncoding.set(null);
    Response out;
    try {
      out = client.execute(in);
    } catch (Exception e) {
      return Collections.singletonList(e.getClass().getSimpleName());
    }
    byte[] body;
    try (InputStream stream = out.getBody()) {
      body = stream == null ? new byte[0] : IOUtils.toByteArray(stream);
    } catch (IOException e) {
      return Collections.singletonList(e.getClass().getSimpleName());
    }
    return Arrays.asList(
        out.getStatusCode(),
        "\"<InputStream>\"".equals(out.getDebugBody()),
        hex(body),
        out.getFirstHeader("Content-Encoding"),
        out.getFirstHeader("Content-Length"),
        server.acceptEncoding.get());
  }

  static Stream<Arguments> responseBodies() {
    String gzipLength = String.valueOf(GZIPPED.length);
    byte[] gzipRange = Arrays.copyOfRange(GZIPPED, 2, 10);
    byte[] jsonRange = Arrays.copyOfRange(JSON, 0, 7);
    return Stream.of(
        Arguments.of(
            "raw: a gzip body is returned as stored, with its headers",
            true,
            "/gzip",
            null,
            null,
            Arrays.asList(200, true, hex(GZIPPED), "gzip", gzipLength, null)),
        Arguments.of(
            "raw: a range of a gzip body is returned as stored",
            true,
            "/gzip",
            "bytes=2-9",
            null,
            Arrays.asList(206, true, hex(gzipRange), "gzip", "8", null)),
        Arguments.of(
            "raw: a JSON range that splits a character is streamed as stored",
            true,
            "/json",
            "bytes=0-6",
            null,
            Arrays.asList(206, true, hex(jsonRange), null, "7", null)),
        Arguments.of(
            "raw: JSON with a charset is streamed",
            true,
            "/json-charset",
            null,
            null,
            Arrays.asList(200, true, hex(JSON), null, String.valueOf(JSON.length), null)),
        Arguments.of(
            "raw: a body without a Content-Type is streamed",
            true,
            "/no-type",
            null,
            null,
            Arrays.asList(200, true, hex(PLAIN), null, String.valueOf(PLAIN.length), null)),
        Arguments.of(
            "raw: an Accept-Encoding the caller sets is sent",
            true,
            "/gzip",
            null,
            "gzip",
            Arrays.asList(200, true, hex(GZIPPED), "gzip", gzipLength, "gzip")),
        Arguments.of(
            "raw: a JSON error is read as text",
            true,
            "/error-json",
            null,
            null,
            Arrays.asList(404, false, hex(ERROR), null, String.valueOf(ERROR.length), null)),
        Arguments.of(
            "raw: a gzip error is decompressed and read as text",
            true,
            "/error-gzip",
            null,
            null,
            Arrays.asList(500, false, hex(ERROR), null, null, null)),
        Arguments.of(
            "default: a gzip body is decompressed and its headers removed",
            false,
            "/gzip",
            null,
            null,
            Arrays.asList(200, true, hex(PLAIN), null, null, "gzip,deflate")),
        Arguments.of(
            "default: a JSON range is read as text",
            false,
            "/json",
            "bytes=0-6",
            null,
            Arrays.asList(206, false, hex(asText(jsonRange)), null, "7", "gzip,deflate")),
        Arguments.of(
            "default: a body without a Content-Type fails",
            false,
            "/no-type",
            null,
            null,
            Collections.singletonList("NullPointerException")));
  }

  // Each request asks for a non-JSON body, as a file download does.
  @ParameterizedTest(name = "{0}")
  @MethodSource("responseBodies")
  void rawResponseBody_returnsSuccessfulBodiesAsStored(
      String name, boolean raw, String path, String range, String acceptEncoding, List<Object> want)
      throws IOException {
    try (StoredBytesServer server = new StoredBytesServer()) {
      HttpClient client = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
      Request in =
          new Request("GET", server.url(path)).withHeader("Accept", "application/octet-stream");
      if (range != null) {
        in.withHeader("Range", range);
      }
      if (acceptEncoding != null) {
        in.withHeader("Accept-Encoding", acceptEncoding);
      }
      if (raw) {
        in.withRawResponseBody();
      }

      assertEquals(want, outcome(client, in, server));
    }
  }

  @Test
  void rawResponseBody_aGzipErrorIsParsedIntoItsCodeAndMessage() throws IOException {
    try (StoredBytesServer server = new StoredBytesServer()) {
      HttpClient client = new CommonsHttpClient.Builder().withTimeoutSeconds(30).build();
      Request in =
          new Request("GET", server.url("/error-gzip"))
              .withHeader("Accept", "application/octet-stream")
              .withRawResponseBody();

      DatabricksError error = ApiErrors.getDatabricksError(client.execute(in));

      assertEquals(
          Arrays.asList(500, "NOT_FOUND", "No such file"),
          Arrays.asList(error.getStatusCode(), error.getErrorCode(), error.getMessage()));
    }
  }

  static Stream<Arguments> rawRedirects() {
    return Stream.of(
        Arguments.of("redirects on by default are followed", null, true, 200),
        Arguments.of("redirects turned off on the request are not followed", false, true, 302),
        Arguments.of(
            "redirects turned off in the client's config are not followed", null, false, 302),
        Arguments.of(
            "the client's config wins over the request turning them on", true, false, 302));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource("rawRedirects")
  void rawResponseBody_keepsTheRedirectSettings(
      String name, Boolean onRequest, boolean inConfig, int wantStatus) throws IOException {
    try (StoredBytesServer server = new StoredBytesServer()) {
      HttpClient client =
          new CommonsHttpClient.Builder()
              .withRequestConfig(RequestConfig.custom().setRedirectsEnabled(inConfig).build())
              .build();
      Request in = new Request("GET", server.url("/redirect")).withRawResponseBody();
      if (onRequest != null) {
        in.setRedirectionBehavior(onRequest);
      }

      Response out = client.execute(in);
      if (out.getBody() != null) {
        out.getBody().close();
      }

      assertEquals(wantStatus, out.getStatusCode());
    }
  }

  @Test
  void rawResponseBody_keepsTheClientsTimeouts() throws IOException {
    try (StoredBytesServer server = new StoredBytesServer()) {
      HttpClient client =
          new CommonsHttpClient.Builder()
              .withRequestConfig(RequestConfig.custom().setSocketTimeout(200).build())
              .build();
      Request in = new Request("GET", server.url("/slow")).withRawResponseBody();

      assertThrows(SocketTimeoutException.class, () -> client.execute(in));
    }
  }
}

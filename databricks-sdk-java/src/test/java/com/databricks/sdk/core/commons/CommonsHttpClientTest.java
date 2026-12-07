package com.databricks.sdk.core.commons;

import static org.junit.jupiter.api.Assertions.*;

import com.databricks.sdk.core.FixtureServer;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.util.*;
import org.apache.commons.io.IOUtils;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.Configurable;
import org.junit.jupiter.api.Test;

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
}

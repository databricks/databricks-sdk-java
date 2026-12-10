package com.databricks.sdk.core.commons;

import static org.apache.http.entity.ContentType.APPLICATION_JSON;

import com.databricks.sdk.core.DatabricksConfig;
import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.ProxyConfig;
import com.databricks.sdk.core.http.HttpClient;
import com.databricks.sdk.core.http.Request;
import com.databricks.sdk.core.http.Response;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.core.utils.CustomCloseInputStream;
import com.databricks.sdk.core.utils.ProxyUtils;
import com.databricks.sdk.support.InternalApi;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.commons.io.IOUtils;
import org.apache.http.*;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.DeflateDecompressingEntity;
import org.apache.http.client.entity.GzipDecompressingEntity;
import org.apache.http.client.methods.*;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

@InternalApi
public class CommonsHttpClient implements HttpClient {
  /**
   * Builder for CommonsHttpClient. This class is used to construct instances of CommonsHttpClient
   * with configurable parameters for the underlying Apache HttpClient.
   */
  public static class Builder {
    private DatabricksConfig databricksConfig;
    private Integer timeoutSeconds;
    private RequestConfig requestConfig;
    private ProxyConfig proxyConfig;
    private SSLConnectionSocketFactory sslSocketFactory;
    private PoolingHttpClientConnectionManager connectionManager;
    private HttpRequestRetryHandler requestRetryHandler;

    /**
     * @param databricksConfig The DatabricksConfig to use for the HttpClient. If the
     *     DatabricksConfig has an httpTimeoutSeconds set, it will be used as the default timeout
     *     for the HttpClient.
     * @return This builder.
     */
    public Builder withDatabricksConfig(DatabricksConfig databricksConfig) {
      this.databricksConfig = databricksConfig;
      return this;
    }

    /**
     * @param timeoutSeconds The timeout in seconds to use for the HttpClient. This will override
     *     any timeout set in the DatabricksConfig. Sets all three Apache HttpClient timeouts
     *     (connect, socket, connection request) to the same value. For fine-grained control, use
     *     {@link #withRequestConfig(RequestConfig)} instead.
     * @return This builder.
     */
    public Builder withTimeoutSeconds(int timeoutSeconds) {
      this.timeoutSeconds = timeoutSeconds;
      return this;
    }

    /**
     * @param requestConfig The Apache {@link RequestConfig} to use for the HttpClient. When set,
     *     this takes precedence over {@link #withTimeoutSeconds(int)} and any timeout from {@link
     *     DatabricksConfig}.
     * @return This builder.
     */
    public Builder withRequestConfig(RequestConfig requestConfig) {
      this.requestConfig = requestConfig;
      return this;
    }

    /**
     * @param proxyConfig the proxy configuration to use for the HttpClient.
     * @return This builder.
     */
    public Builder withProxyConfig(ProxyConfig proxyConfig) {
      this.proxyConfig = proxyConfig;
      return this;
    }

    /**
     * @param sslSocketFactory the SSLConnectionSocketFactory to use for the HttpClient.
     * @return This builder.
     */
    public Builder withSslSocketFactory(SSLConnectionSocketFactory sslSocketFactory) {
      this.sslSocketFactory = sslSocketFactory;
      return this;
    }

    /**
     * @param connectionManager the PoolingHttpClientConnectionManager to use for the HttpClient.
     * @return This builder.
     */
    public Builder withConnectionManager(PoolingHttpClientConnectionManager connectionManager) {
      this.connectionManager = connectionManager;
      return this;
    }

    /**
     * @param requestRetryHandler the HttpRequestRetryHandler to use for the HttpClient.
     * @return This builder.
     *     <p><b>Note:</b> This API is experimental and may change or be removed in future releases
     *     without notice.
     */
    public Builder withRequestRetryHandler(HttpRequestRetryHandler requestRetryHandler) {
      this.requestRetryHandler = requestRetryHandler;
      return this;
    }

    /** Builds a new instance of CommonsHttpClient with the configured parameters. */
    public CommonsHttpClient build() {
      return new CommonsHttpClient(this);
    }
  }

  private static final Logger LOG = LoggerFactory.getLogger(CommonsHttpClient.class);
  private static final String CONTENT_LENGTH = "Content-Length";
  private final CloseableHttpClient hc;
  private final RequestConfig requestConfig;

  private CommonsHttpClient(Builder builder) {
    requestConfig =
        builder.requestConfig != null
            ? builder.requestConfig
            : makeDefaultRequestConfig(builder.databricksConfig, builder.timeoutSeconds);
    HttpClientBuilder httpClientBuilder =
        HttpClientBuilder.create().setDefaultRequestConfig(requestConfig);
    if (builder.proxyConfig != null) {
      ProxyUtils.setupProxy(builder.proxyConfig, httpClientBuilder);
    }
    if (builder.sslSocketFactory != null) {
      httpClientBuilder.setSSLSocketFactory(builder.sslSocketFactory);
    }
    if (builder.connectionManager != null) {
      httpClientBuilder.setConnectionManager(builder.connectionManager);
    } else {
      PoolingHttpClientConnectionManager connectionManager =
          new PoolingHttpClientConnectionManager();
      // Total number of connections allowed by the connection manager.
      connectionManager.setMaxTotal(100);
      // Maximum number of connections per route. In most cases, this means per Workspace.
      // DataPlane resources have a dedicated route and are not subject to this limit.
      connectionManager.setDefaultMaxPerRoute(20);
      httpClientBuilder.setConnectionManager(connectionManager);
    }
    if (builder.requestRetryHandler != null) {
      httpClientBuilder.setRetryHandler(builder.requestRetryHandler);
    }
    hc = httpClientBuilder.build();
  }

  private static RequestConfig makeDefaultRequestConfig(
      DatabricksConfig databricksConfig, Integer timeoutSecondsOverride) {
    int timeoutSeconds = 300;
    if (databricksConfig != null && databricksConfig.getHttpTimeoutSeconds() != null) {
      timeoutSeconds = databricksConfig.getHttpTimeoutSeconds();
    }
    if (timeoutSecondsOverride != null) {
      timeoutSeconds = timeoutSecondsOverride;
    }
    int timeout = timeoutSeconds * 1000;
    return RequestConfig.custom()
        .setConnectionRequestTimeout(timeout)
        .setConnectTimeout(timeout)
        .setSocketTimeout(timeout)
        .build();
  }

  @Override
  public Response execute(Request in) throws IOException {
    HttpUriRequest request = transformRequest(in);
    boolean handleRedirects = in.getRedirectionBehavior().orElse(true);
    if (!handleRedirects) {
      request.getParams().setParameter("http.protocol.handle-redirects", false);
    }
    if (in.isRawResponseBody()) {
      // Turning off decompression also stops the Accept-Encoding header being added. A request
      // with its own config no longer reads the redirect parameter above, so the config carries it.
      ((HttpRequestBase) request)
          .setConfig(
              RequestConfig.copy(requestConfig)
                  .setContentCompressionEnabled(false)
                  .setRedirectsEnabled(handleRedirects && requestConfig.isRedirectsEnabled())
                  .build());
    }
    boolean lengthFromEntity = in.isBodyStreaming() && declaredContentLength(in) >= 0;
    in.getHeaders()
        .forEach(
            (name, value) -> {
              // HttpCore sets it from the entity, and rejects a request that already has one.
              if (!(lengthFromEntity && CONTENT_LENGTH.equalsIgnoreCase(name))) {
                request.setHeader(name, value);
              }
            });
    HttpContext context = new BasicHttpContext();
    CloseableHttpResponse response = hc.execute(request, context);
    return computeResponse(in, context, response);
  }

  private URL getTargetUrl(HttpContext context) {
    try {
      HttpHost targetHost = (HttpHost) context.getAttribute("http.target_host");
      HttpRequest request = (HttpRequest) context.getAttribute("http.request");
      URI uri = new URI(request.getRequestLine().getUri());
      uri =
          new URI(
              targetHost.getSchemeName(),
              null,
              targetHost.getHostName(),
              targetHost.getPort(),
              uri.getPath(),
              uri.getQuery(),
              uri.getFragment());
      return uri.toURL();
    } catch (MalformedURLException | URISyntaxException e) {
      throw new DatabricksException("Unable to get target URL", e);
    }
  }

  private Response computeResponse(Request in, HttpContext context, CloseableHttpResponse response)
      throws IOException {
    HttpEntity entity = response.getEntity();
    StatusLine statusLine = response.getStatusLine();
    Map<String, List<String>> hs =
        Arrays.stream(response.getAllHeaders())
            .collect(
                Collectors.groupingBy(
                    NameValuePair::getName,
                    Collectors.mapping(NameValuePair::getValue, Collectors.toList())));
    URL url = getTargetUrl(context);
    if (entity == null) {
      response.close();
      return new Response(in, url, statusLine.getStatusCode(), statusLine.getReasonPhrase(), hs);
    }

    // The Databricks SDK is currently designed to treat all non-application/json responses as
    // InputStreams, leaving the caller to decide how to read and parse the response. The caller
    // is responsible for closing the InputStream to release the HTTP Connection.
    //
    // The client only streams responses when the caller has explicitly requested a non-JSON
    // response and the server has responded with a non-JSON Content-Type. The Databricks API
    // error response is either JSON or HTML and is safe to read fully into memory.
    //
    // A request for the raw body streams every successful response, whatever its Content-Type,
    // which may also be missing. Other statuses follow the rule above, decompressed as by default.
    int code = statusLine.getStatusCode();
    boolean successful = code >= 200 && code < 300;
    if (in.isRawResponseBody() && !successful) {
      entity = decodedBody(entity, hs);
    }
    boolean streamResponse =
        (in.isRawResponseBody() && successful)
            || (in.getHeaders().containsKey("Accept")
                && !APPLICATION_JSON.getMimeType().equals(in.getHeaders().get("Accept"))
                && !APPLICATION_JSON
                    .getMimeType()
                    .equals(response.getFirstHeader("Content-Type").getValue()));
    if (streamResponse) {
      CustomCloseInputStream inputStream =
          new CustomCloseInputStream(
              entity.getContent(),
              () -> {
                try {
                  response.close();
                } catch (Exception e) {
                  throw new DatabricksException("Unable to close connection", e);
                }
              });
      return new Response(
          in, url, statusLine.getStatusCode(), statusLine.getReasonPhrase(), hs, inputStream);
    }

    try (InputStream inputStream = entity.getContent()) {
      String body = IOUtils.toString(inputStream, StandardCharsets.UTF_8);
      return new Response(
          in, url, statusLine.getStatusCode(), statusLine.getReasonPhrase(), hs, body);
    } finally {
      response.close();
    }
  }

  /**
   * The body decompressed, as the client does by default, with the headers that describe the
   * compressed bytes removed. A request for the raw body turns decompression off for the whole
   * request, but only a successful body must stay as sent: an error body still goes to the error
   * parser, which reads text. An encoding the client can't decode is left as sent.
   */
  private static HttpEntity decodedBody(HttpEntity entity, Map<String, List<String>> headers) {
    Header encoding = entity.getContentEncoding();
    if (encoding == null || encoding.getValue() == null) {
      return entity;
    }
    HttpEntity decoded;
    switch (encoding.getValue().trim().toLowerCase(Locale.ROOT)) {
      case "gzip":
      case "x-gzip":
        decoded = new GzipDecompressingEntity(entity);
        break;
      case "deflate":
        decoded = new DeflateDecompressingEntity(entity);
        break;
      default:
        return entity;
    }
    headers
        .keySet()
        .removeIf(
            name ->
                name.equalsIgnoreCase("Content-Encoding")
                    || name.equalsIgnoreCase(CONTENT_LENGTH)
                    || name.equalsIgnoreCase("Content-MD5"));
    return decoded;
  }

  private HttpUriRequest transformRequest(Request in) {
    switch (in.getMethod()) {
      case Request.GET:
        return new HttpGet(in.getUri());
      case Request.HEAD:
        return new HttpHead(in.getUri());
      case Request.DELETE:
        return new HttpDelete(in.getUri());
      case Request.POST:
        return withEntity(new HttpPost(in.getUri()), in);
      case Request.PUT:
        return withEntity(new HttpPut(in.getUri()), in);
      case Request.PATCH:
        return withEntity(new HttpPatch(in.getUri()), in);
      default:
        throw new IllegalArgumentException("Unknown method: " + in.getMethod());
    }
  }

  /** The request's Content-Length header as a non-negative length, or -1 for none or a bad one. */
  private static long declaredContentLength(Request in) {
    for (Map.Entry<String, String> header : in.getHeaders().entrySet()) {
      if (CONTENT_LENGTH.equalsIgnoreCase(header.getKey())) {
        if (header.getValue() == null) {
          return -1;
        }
        try {
          long length = Long.parseLong(header.getValue().trim());
          return length >= 0 ? length : -1;
        } catch (NumberFormatException e) {
          return -1;
        }
      }
    }
    return -1;
  }

  private HttpRequestBase withEntity(HttpEntityEnclosingRequestBase request, Request in) {
    if (in.isBodyString()) {
      request.setEntity(new StringEntity(in.getBodyString(), StandardCharsets.UTF_8));
    } else if (in.isBodyStreaming()) {
      // Chunked unless the request declares its length.
      request.setEntity(new InputStreamEntity(in.getBodyStream(), declaredContentLength(in)));
    } else {
      LOG.warn(
          "withEntity called with a request with no body, so no request entity will be set. URI: {}",
          in.getUri());
    }
    return request;
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import java.util.Objects;

/**
 * Unity Catalog connection that points to the MCP server. On Create, provide `name` in the
 * schema-scoped form `connections/{catalog}.{schema}.{connection}`. On read, the service populates
 * the resolved connection metadata. If the connection is deleted, its reference remains visible so
 * you can identify the broken dependency.
 */
@Generated
public class McpServiceConfigSourceConnection {
  /**
   * Whether the referenced connection has been deleted. The MCP service keeps the reference so
   * callers can identify the broken dependency; tool invocation fails until the source connection
   * is updated.
   */
  @JsonProperty("is_deleted")
  private Boolean isDeleted;

  /**
   * Resource name of the Unity Catalog connection used to access the MCP server, in the form
   * `connections/{catalog}.{schema}.{connection}`.
   */
  @JsonProperty("name")
  private String name;

  /**
   * Read-only, non-secret connection options returned as a flat map. May include
   * `authorization_endpoint` (OAuth authorize URL), `token_endpoint` (token-exchange URL),
   * `oauth_scope` (space-separated scopes), `client_id` (OAuth client ID), and `oauth_provider`
   * (the OAuth provider) for the U2M authorize request. Enterprise-managed authorization (EMA) also
   * uses these keys: - `ema_enabled`: saved enablement, as the string `"true"` or `"false"`. -
   * `aud_tenant`: configured enterprise audience. - `idp_connection_id`: UUID of the identity
   * provider bound to a live backing connection. - `idp_connection_name`: current public name of
   * that IdP; omitted if the IdP is deleted or its name cannot be resolved, even when its UUID
   * remains. - `ema_supported`: `"true"` when a non-browse GetMcpService reports EMA as available;
   * omitted from other responses and when EMA is unavailable. Unset or inapplicable keys are
   * omitted. Configure EMA through the UC Connection API; these options are read-only on MCP
   * services.
   */
  @JsonProperty("options")
  private Map<String, String> options;

  public McpServiceConfigSourceConnection setIsDeleted(Boolean isDeleted) {
    this.isDeleted = isDeleted;
    return this;
  }

  public Boolean getIsDeleted() {
    return isDeleted;
  }

  public McpServiceConfigSourceConnection setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public McpServiceConfigSourceConnection setOptions(Map<String, String> options) {
    this.options = options;
    return this;
  }

  public Map<String, String> getOptions() {
    return options;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    McpServiceConfigSourceConnection that = (McpServiceConfigSourceConnection) o;
    return Objects.equals(isDeleted, that.isDeleted)
        && Objects.equals(name, that.name)
        && Objects.equals(options, that.options);
  }

  @Override
  public int hashCode() {
    return Objects.hash(isDeleted, name, options);
  }

  @Override
  public String toString() {
    return new ToStringer(McpServiceConfigSourceConnection.class)
        .add("isDeleted", isDeleted)
        .add("name", name)
        .add("options", options)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Configures a ServiceNow destination. Notifications are posted as records to the table at url
 * through the ServiceNow Table API. Databricks authenticates with an access token that it obtains
 * from oauth_token_url using the OAuth 2.0 client credentials grant.
 */
@Generated
public class ServiceNowConfig {
  /** [Input-Only] OAuth 2.0 client ID of the ServiceNow OAuth application. */
  @JsonProperty("oauth_client_id")
  private String oauthClientId;

  /** [Output-Only] Whether OAuth client ID is set. */
  @JsonProperty("oauth_client_id_set")
  private Boolean oauthClientIdSet;

  /** [Input-Only] OAuth 2.0 client secret of the ServiceNow OAuth application. */
  @JsonProperty("oauth_client_secret")
  private String oauthClientSecret;

  /** [Output-Only] Whether OAuth client secret is set. */
  @JsonProperty("oauth_client_secret_set")
  private Boolean oauthClientSecretSet;

  /**
   * [Input-Only] HTTPS token endpoint of the ServiceNow OAuth application. Must not contain
   * credentials.
   */
  @JsonProperty("oauth_token_url")
  private String oauthTokenUrl;

  /** [Output-Only] Whether OAuth token URL is set. */
  @JsonProperty("oauth_token_url_set")
  private Boolean oauthTokenUrlSet;

  /** Scope of the table at url. Unset means application-scoped. */
  @JsonProperty("table_scope")
  private ServiceNowTableScope tableScope;

  /**
   * [Input-Only] HTTPS Table API URL of the table that receives the records. Must not contain
   * credentials.
   */
  @JsonProperty("url")
  private String url;

  /** [Output-Only] Whether URL is set. */
  @JsonProperty("url_set")
  private Boolean urlSet;

  public ServiceNowConfig setOauthClientId(String oauthClientId) {
    this.oauthClientId = oauthClientId;
    return this;
  }

  public String getOauthClientId() {
    return oauthClientId;
  }

  public ServiceNowConfig setOauthClientIdSet(Boolean oauthClientIdSet) {
    this.oauthClientIdSet = oauthClientIdSet;
    return this;
  }

  public Boolean getOauthClientIdSet() {
    return oauthClientIdSet;
  }

  public ServiceNowConfig setOauthClientSecret(String oauthClientSecret) {
    this.oauthClientSecret = oauthClientSecret;
    return this;
  }

  public String getOauthClientSecret() {
    return oauthClientSecret;
  }

  public ServiceNowConfig setOauthClientSecretSet(Boolean oauthClientSecretSet) {
    this.oauthClientSecretSet = oauthClientSecretSet;
    return this;
  }

  public Boolean getOauthClientSecretSet() {
    return oauthClientSecretSet;
  }

  public ServiceNowConfig setOauthTokenUrl(String oauthTokenUrl) {
    this.oauthTokenUrl = oauthTokenUrl;
    return this;
  }

  public String getOauthTokenUrl() {
    return oauthTokenUrl;
  }

  public ServiceNowConfig setOauthTokenUrlSet(Boolean oauthTokenUrlSet) {
    this.oauthTokenUrlSet = oauthTokenUrlSet;
    return this;
  }

  public Boolean getOauthTokenUrlSet() {
    return oauthTokenUrlSet;
  }

  public ServiceNowConfig setTableScope(ServiceNowTableScope tableScope) {
    this.tableScope = tableScope;
    return this;
  }

  public ServiceNowTableScope getTableScope() {
    return tableScope;
  }

  public ServiceNowConfig setUrl(String url) {
    this.url = url;
    return this;
  }

  public String getUrl() {
    return url;
  }

  public ServiceNowConfig setUrlSet(Boolean urlSet) {
    this.urlSet = urlSet;
    return this;
  }

  public Boolean getUrlSet() {
    return urlSet;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceNowConfig that = (ServiceNowConfig) o;
    return Objects.equals(oauthClientId, that.oauthClientId)
        && Objects.equals(oauthClientIdSet, that.oauthClientIdSet)
        && Objects.equals(oauthClientSecret, that.oauthClientSecret)
        && Objects.equals(oauthClientSecretSet, that.oauthClientSecretSet)
        && Objects.equals(oauthTokenUrl, that.oauthTokenUrl)
        && Objects.equals(oauthTokenUrlSet, that.oauthTokenUrlSet)
        && Objects.equals(tableScope, that.tableScope)
        && Objects.equals(url, that.url)
        && Objects.equals(urlSet, that.urlSet);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        oauthClientId,
        oauthClientIdSet,
        oauthClientSecret,
        oauthClientSecretSet,
        oauthTokenUrl,
        oauthTokenUrlSet,
        tableScope,
        url,
        urlSet);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceNowConfig.class)
        .add("oauthClientId", oauthClientId)
        .add("oauthClientIdSet", oauthClientIdSet)
        .add("oauthClientSecret", oauthClientSecret)
        .add("oauthClientSecretSet", oauthClientSecretSet)
        .add("oauthTokenUrl", oauthTokenUrl)
        .add("oauthTokenUrlSet", oauthTokenUrlSet)
        .add("tableScope", tableScope)
        .add("url", url)
        .add("urlSet", urlSet)
        .toString();
  }
}

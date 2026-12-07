// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

@Generated
public class PublicTokenInfo {
  /** Output only. The autoscope state of this token. */
  @JsonProperty("autoscope_state")
  private com.databricks.sdk.service.iam.AutoscopeState autoscopeState;

  /** Output only. Scopes inferred from offline backfill processing. */
  @JsonProperty("backfill_scopes")
  private Collection<String> backfillScopes;

  /** Comment the token was created with, if applicable. */
  @JsonProperty("comment")
  private String comment;

  /** Server time (in epoch milliseconds) when the token was created. */
  @JsonProperty("creation_time")
  private Long creationTime;

  /**
   * Output only. Set only in the CreateToken response, where it echoes the request's
   * `disable_autoscoping` so a declarative client reads back exactly what it sent. ListTokens
   * leaves it unset and reports `autoscope_state` instead: a token created with scopes and
   * `disable_autoscoping` true is `AUTOSCOPE_STATE_USER_SELECTED`, so a value derived from the
   * state would contradict the input. To change it, use the `disable_autoscoping` request field of
   * UpdateToken; it is not accepted in `update_mask`.
   */
  @JsonProperty("disable_autoscoping")
  private Boolean disableAutoscoping;

  /**
   * Output only. Scopes the server enforces for this token. Equal to `scopes` unless autoscoping
   * has reduced the token's access, in which case `scopes` keeps what the user declared and this
   * field holds the reduced set.
   */
  @JsonProperty("effective_scopes")
  private Collection<String> effectiveScopes;

  /** Server time (in epoch milliseconds) when the token will expire, or -1 if not applicable. */
  @JsonProperty("expiry_time")
  private Long expiryTime;

  /** Output only. Inferred API path scopes collected for this token when autoscope is enabled. */
  @JsonProperty("inferred_scopes")
  private Collection<String> inferredScopes;

  /**
   * Scopes the user declared for the token, if applicable. Empty when autoscoping reduced the
   * token's access; `effective_scopes` holds the scopes the server enforces.
   */
  @JsonProperty("scopes")
  private Collection<String> scopes;

  /** The ID of this token. */
  @JsonProperty("token_id")
  private String tokenId;

  public PublicTokenInfo setAutoscopeState(
      com.databricks.sdk.service.iam.AutoscopeState autoscopeState) {
    this.autoscopeState = autoscopeState;
    return this;
  }

  public com.databricks.sdk.service.iam.AutoscopeState getAutoscopeState() {
    return autoscopeState;
  }

  public PublicTokenInfo setBackfillScopes(Collection<String> backfillScopes) {
    this.backfillScopes = backfillScopes;
    return this;
  }

  public Collection<String> getBackfillScopes() {
    return backfillScopes;
  }

  public PublicTokenInfo setComment(String comment) {
    this.comment = comment;
    return this;
  }

  public String getComment() {
    return comment;
  }

  public PublicTokenInfo setCreationTime(Long creationTime) {
    this.creationTime = creationTime;
    return this;
  }

  public Long getCreationTime() {
    return creationTime;
  }

  public PublicTokenInfo setDisableAutoscoping(Boolean disableAutoscoping) {
    this.disableAutoscoping = disableAutoscoping;
    return this;
  }

  public Boolean getDisableAutoscoping() {
    return disableAutoscoping;
  }

  public PublicTokenInfo setEffectiveScopes(Collection<String> effectiveScopes) {
    this.effectiveScopes = effectiveScopes;
    return this;
  }

  public Collection<String> getEffectiveScopes() {
    return effectiveScopes;
  }

  public PublicTokenInfo setExpiryTime(Long expiryTime) {
    this.expiryTime = expiryTime;
    return this;
  }

  public Long getExpiryTime() {
    return expiryTime;
  }

  public PublicTokenInfo setInferredScopes(Collection<String> inferredScopes) {
    this.inferredScopes = inferredScopes;
    return this;
  }

  public Collection<String> getInferredScopes() {
    return inferredScopes;
  }

  public PublicTokenInfo setScopes(Collection<String> scopes) {
    this.scopes = scopes;
    return this;
  }

  public Collection<String> getScopes() {
    return scopes;
  }

  public PublicTokenInfo setTokenId(String tokenId) {
    this.tokenId = tokenId;
    return this;
  }

  public String getTokenId() {
    return tokenId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    PublicTokenInfo that = (PublicTokenInfo) o;
    return Objects.equals(autoscopeState, that.autoscopeState)
        && Objects.equals(backfillScopes, that.backfillScopes)
        && Objects.equals(comment, that.comment)
        && Objects.equals(creationTime, that.creationTime)
        && Objects.equals(disableAutoscoping, that.disableAutoscoping)
        && Objects.equals(effectiveScopes, that.effectiveScopes)
        && Objects.equals(expiryTime, that.expiryTime)
        && Objects.equals(inferredScopes, that.inferredScopes)
        && Objects.equals(scopes, that.scopes)
        && Objects.equals(tokenId, that.tokenId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        autoscopeState,
        backfillScopes,
        comment,
        creationTime,
        disableAutoscoping,
        effectiveScopes,
        expiryTime,
        inferredScopes,
        scopes,
        tokenId);
  }

  @Override
  public String toString() {
    return new ToStringer(PublicTokenInfo.class)
        .add("autoscopeState", autoscopeState)
        .add("backfillScopes", backfillScopes)
        .add("comment", comment)
        .add("creationTime", creationTime)
        .add("disableAutoscoping", disableAutoscoping)
        .add("effectiveScopes", effectiveScopes)
        .add("expiryTime", expiryTime)
        .add("inferredScopes", inferredScopes)
        .add("scopes", scopes)
        .add("tokenId", tokenId)
        .toString();
  }
}

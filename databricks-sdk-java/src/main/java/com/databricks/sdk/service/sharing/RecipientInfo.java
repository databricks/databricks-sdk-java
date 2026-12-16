// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * A recipient is the party that a provider shares data with through Delta Sharing. A recipient with
 * the **DATABRICKS** authentication type is identified by the global metastore ID of its Unity
 * Catalog metastore (Databricks-to-Databricks sharing). A recipient with the **TOKEN**
 * authentication type receives an activation link to download a credential file with a bearer token
 * (open sharing). A recipient with the **OIDC_FEDERATION** authentication type authenticates with
 * short-lived OIDC tokens from its own identity provider, validated by the recipient's federation
 * policies (open sharing).
 */
@Generated
public class RecipientInfo {
  /**
   * A boolean status field showing whether the Recipient's activation URL has been exercised or
   * not.
   */
  @JsonProperty("activated")
  private Boolean activated;

  /**
   * Full activation url to retrieve the access token. It will be empty if the token is already
   * retrieved.
   */
  @JsonProperty("activation_url")
  private String activationUrl;

  /**
   * Authentication types the invitee may choose from when activating. Each value must be **TOKEN**
   * or **DATABRICKS**. Empty allows both. This field is only present when the
   * __authentication_type__ is **EMAIL**.
   */
  @JsonProperty("allowed_acceptance_types")
  private Collection<AuthenticationType> allowedAcceptanceTypes;

  /**
   * Optional allowlist of the data recipient's global metastore IDs permitted to accept the invite
   * with the DATABRICKS acceptance type. Each ID is of the form
   * __cloud__:__region__:__metastore-uuid__. Empty means any metastore is allowed. It has no effect
   * when __allowed_acceptance_types__ doesn't allow **DATABRICKS**. This field is only present when
   * the __authentication_type__ is **EMAIL**.
   */
  @JsonProperty("allowed_data_recipient_global_metastore_ids")
  private Collection<String> allowedDataRecipientGlobalMetastoreIds;

  /**
   * Authentication type that the recipient uses to access shared data. The type is set when the
   * recipient is created and cannot be changed afterwards.
   */
  @JsonProperty("authentication_type")
  private AuthenticationType authenticationType;

  /**
   * Cloud vendor of the recipient's Unity Catalog Metastore. This field is only present when the
   * __authentication_type__ is **DATABRICKS**.
   */
  @JsonProperty("cloud")
  private String cloud;

  /** Description about the recipient. */
  @JsonProperty("comment")
  private String comment;

  /** Time at which this recipient was created, in epoch milliseconds. */
  @JsonProperty("created_at")
  private Long createdAt;

  /** Username of recipient creator. */
  @JsonProperty("created_by")
  private String createdBy;

  /**
   * The global Unity Catalog metastore id provided by the data recipient. This field is only
   * present when the __authentication_type__ is **DATABRICKS**. The identifier is of format
   * __cloud__:__region__:__metastore-uuid__.
   */
  @JsonProperty("data_recipient_global_metastore_id")
  private String dataRecipientGlobalMetastoreId;

  /**
   * The invited email address. Required when the __authentication_type__ is **EMAIL**, and only
   * present for those recipients.
   */
  @JsonProperty("email")
  private String email;

  /** Expiration timestamp of the token, in epoch milliseconds. */
  @JsonProperty("expiration_time")
  private Long expirationTime;

  /** Unique identifier of the recipient. */
  @JsonProperty("id")
  private String id;

  /**
   * IP addresses from which a recipient with the **TOKEN** or **OIDC_FEDERATION** authentication
   * type can access shared data. For a **TOKEN** recipient, the list also restricts where the token
   * can be activated. Access is allowed from any IP address when the list is not set. On update,
   * the provided list replaces the existing one, and an empty list removes the restriction. The
   * list cannot be set when the __authentication_type__ is **DATABRICKS**.
   */
  @JsonProperty("ip_access_list")
  private IpAccessList ipAccessList;

  /**
   * Unique identifier of recipient's Unity Catalog Metastore. This field is only present when the
   * __authentication_type__ is **DATABRICKS**.
   */
  @JsonProperty("metastore_id")
  private String metastoreId;

  /** Name of Recipient. */
  @JsonProperty("name")
  private String name;

  /** Username of the recipient owner. When omitted on create, the caller becomes the owner. */
  @JsonProperty("owner")
  private String owner;

  /**
   * Recipient properties as map of string key-value pairs. When provided in update request, the
   * specified properties will override the existing properties. To add and remove properties, one
   * would need to perform a read-modify-write.
   */
  @JsonProperty("properties_kvpairs")
  private SecurablePropertiesKvPairs propertiesKvpairs;

  /**
   * Cloud region of the recipient's Unity Catalog Metastore. This field is only present when the
   * __authentication_type__ is **DATABRICKS**.
   */
  @JsonProperty("region")
  private String region;

  /**
   * The recipient-level SecureConnect setting. Share-level settings can override it. If unset at
   * creation and the metastore's `delta_sharing_secure_connect_enablement` is
   * `NEW_RECIPIENTS_ENABLED`, it is set to `ENABLED`; otherwise it stays unset, which means
   * disabled. Clean room recipients are created without it and follow the metastore's
   * `clean_room_secure_connect_enablement`; setting `ENABLED` later opts a clean room recipient in,
   * but `DISABLED` does not opt it out. Has no effect, and is returned unset, for accounts where
   * this setting is not supported.
   */
  @JsonProperty("secure_connect_enablement")
  private SecureConnectEnablementEnum secureConnectEnablement;

  /**
   * The one-time sharing code provided by the data recipient. This field is only present when the
   * __authentication_type__ is **DATABRICKS**.
   */
  @JsonProperty("sharing_code")
  private String sharingCode;

  /**
   * Bearer tokens issued to the recipient. This field is only present when the
   * __authentication_type__ is **TOKEN**.
   */
  @JsonProperty("tokens")
  private Collection<RecipientTokenInfo> tokens;

  /** Time at which the recipient was updated, in epoch milliseconds. */
  @JsonProperty("updated_at")
  private Long updatedAt;

  /** Username of recipient updater. */
  @JsonProperty("updated_by")
  private String updatedBy;

  public RecipientInfo setActivated(Boolean activated) {
    this.activated = activated;
    return this;
  }

  public Boolean getActivated() {
    return activated;
  }

  public RecipientInfo setActivationUrl(String activationUrl) {
    this.activationUrl = activationUrl;
    return this;
  }

  public String getActivationUrl() {
    return activationUrl;
  }

  public RecipientInfo setAllowedAcceptanceTypes(
      Collection<AuthenticationType> allowedAcceptanceTypes) {
    this.allowedAcceptanceTypes = allowedAcceptanceTypes;
    return this;
  }

  public Collection<AuthenticationType> getAllowedAcceptanceTypes() {
    return allowedAcceptanceTypes;
  }

  public RecipientInfo setAllowedDataRecipientGlobalMetastoreIds(
      Collection<String> allowedDataRecipientGlobalMetastoreIds) {
    this.allowedDataRecipientGlobalMetastoreIds = allowedDataRecipientGlobalMetastoreIds;
    return this;
  }

  public Collection<String> getAllowedDataRecipientGlobalMetastoreIds() {
    return allowedDataRecipientGlobalMetastoreIds;
  }

  public RecipientInfo setAuthenticationType(AuthenticationType authenticationType) {
    this.authenticationType = authenticationType;
    return this;
  }

  public AuthenticationType getAuthenticationType() {
    return authenticationType;
  }

  public RecipientInfo setCloud(String cloud) {
    this.cloud = cloud;
    return this;
  }

  public String getCloud() {
    return cloud;
  }

  public RecipientInfo setComment(String comment) {
    this.comment = comment;
    return this;
  }

  public String getComment() {
    return comment;
  }

  public RecipientInfo setCreatedAt(Long createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  public Long getCreatedAt() {
    return createdAt;
  }

  public RecipientInfo setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
    return this;
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public RecipientInfo setDataRecipientGlobalMetastoreId(String dataRecipientGlobalMetastoreId) {
    this.dataRecipientGlobalMetastoreId = dataRecipientGlobalMetastoreId;
    return this;
  }

  public String getDataRecipientGlobalMetastoreId() {
    return dataRecipientGlobalMetastoreId;
  }

  public RecipientInfo setEmail(String email) {
    this.email = email;
    return this;
  }

  public String getEmail() {
    return email;
  }

  public RecipientInfo setExpirationTime(Long expirationTime) {
    this.expirationTime = expirationTime;
    return this;
  }

  public Long getExpirationTime() {
    return expirationTime;
  }

  public RecipientInfo setId(String id) {
    this.id = id;
    return this;
  }

  public String getId() {
    return id;
  }

  public RecipientInfo setIpAccessList(IpAccessList ipAccessList) {
    this.ipAccessList = ipAccessList;
    return this;
  }

  public IpAccessList getIpAccessList() {
    return ipAccessList;
  }

  public RecipientInfo setMetastoreId(String metastoreId) {
    this.metastoreId = metastoreId;
    return this;
  }

  public String getMetastoreId() {
    return metastoreId;
  }

  public RecipientInfo setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public RecipientInfo setOwner(String owner) {
    this.owner = owner;
    return this;
  }

  public String getOwner() {
    return owner;
  }

  public RecipientInfo setPropertiesKvpairs(SecurablePropertiesKvPairs propertiesKvpairs) {
    this.propertiesKvpairs = propertiesKvpairs;
    return this;
  }

  public SecurablePropertiesKvPairs getPropertiesKvpairs() {
    return propertiesKvpairs;
  }

  public RecipientInfo setRegion(String region) {
    this.region = region;
    return this;
  }

  public String getRegion() {
    return region;
  }

  public RecipientInfo setSecureConnectEnablement(
      SecureConnectEnablementEnum secureConnectEnablement) {
    this.secureConnectEnablement = secureConnectEnablement;
    return this;
  }

  public SecureConnectEnablementEnum getSecureConnectEnablement() {
    return secureConnectEnablement;
  }

  public RecipientInfo setSharingCode(String sharingCode) {
    this.sharingCode = sharingCode;
    return this;
  }

  public String getSharingCode() {
    return sharingCode;
  }

  public RecipientInfo setTokens(Collection<RecipientTokenInfo> tokens) {
    this.tokens = tokens;
    return this;
  }

  public Collection<RecipientTokenInfo> getTokens() {
    return tokens;
  }

  public RecipientInfo setUpdatedAt(Long updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  public Long getUpdatedAt() {
    return updatedAt;
  }

  public RecipientInfo setUpdatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
    return this;
  }

  public String getUpdatedBy() {
    return updatedBy;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RecipientInfo that = (RecipientInfo) o;
    return Objects.equals(activated, that.activated)
        && Objects.equals(activationUrl, that.activationUrl)
        && Objects.equals(allowedAcceptanceTypes, that.allowedAcceptanceTypes)
        && Objects.equals(
            allowedDataRecipientGlobalMetastoreIds, that.allowedDataRecipientGlobalMetastoreIds)
        && Objects.equals(authenticationType, that.authenticationType)
        && Objects.equals(cloud, that.cloud)
        && Objects.equals(comment, that.comment)
        && Objects.equals(createdAt, that.createdAt)
        && Objects.equals(createdBy, that.createdBy)
        && Objects.equals(dataRecipientGlobalMetastoreId, that.dataRecipientGlobalMetastoreId)
        && Objects.equals(email, that.email)
        && Objects.equals(expirationTime, that.expirationTime)
        && Objects.equals(id, that.id)
        && Objects.equals(ipAccessList, that.ipAccessList)
        && Objects.equals(metastoreId, that.metastoreId)
        && Objects.equals(name, that.name)
        && Objects.equals(owner, that.owner)
        && Objects.equals(propertiesKvpairs, that.propertiesKvpairs)
        && Objects.equals(region, that.region)
        && Objects.equals(secureConnectEnablement, that.secureConnectEnablement)
        && Objects.equals(sharingCode, that.sharingCode)
        && Objects.equals(tokens, that.tokens)
        && Objects.equals(updatedAt, that.updatedAt)
        && Objects.equals(updatedBy, that.updatedBy);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        activated,
        activationUrl,
        allowedAcceptanceTypes,
        allowedDataRecipientGlobalMetastoreIds,
        authenticationType,
        cloud,
        comment,
        createdAt,
        createdBy,
        dataRecipientGlobalMetastoreId,
        email,
        expirationTime,
        id,
        ipAccessList,
        metastoreId,
        name,
        owner,
        propertiesKvpairs,
        region,
        secureConnectEnablement,
        sharingCode,
        tokens,
        updatedAt,
        updatedBy);
  }

  @Override
  public String toString() {
    return new ToStringer(RecipientInfo.class)
        .add("activated", activated)
        .add("activationUrl", activationUrl)
        .add("allowedAcceptanceTypes", allowedAcceptanceTypes)
        .add("allowedDataRecipientGlobalMetastoreIds", allowedDataRecipientGlobalMetastoreIds)
        .add("authenticationType", authenticationType)
        .add("cloud", cloud)
        .add("comment", comment)
        .add("createdAt", createdAt)
        .add("createdBy", createdBy)
        .add("dataRecipientGlobalMetastoreId", dataRecipientGlobalMetastoreId)
        .add("email", email)
        .add("expirationTime", expirationTime)
        .add("id", id)
        .add("ipAccessList", ipAccessList)
        .add("metastoreId", metastoreId)
        .add("name", name)
        .add("owner", owner)
        .add("propertiesKvpairs", propertiesKvpairs)
        .add("region", region)
        .add("secureConnectEnablement", secureConnectEnablement)
        .add("sharingCode", sharingCode)
        .add("tokens", tokens)
        .add("updatedAt", updatedAt)
        .add("updatedBy", updatedBy)
        .toString();
  }
}

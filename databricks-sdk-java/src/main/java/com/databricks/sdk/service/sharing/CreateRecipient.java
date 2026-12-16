// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

@Generated
public class CreateRecipient {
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

  /** Description about the recipient. */
  @JsonProperty("comment")
  private String comment;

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

  public CreateRecipient setAllowedAcceptanceTypes(
      Collection<AuthenticationType> allowedAcceptanceTypes) {
    this.allowedAcceptanceTypes = allowedAcceptanceTypes;
    return this;
  }

  public Collection<AuthenticationType> getAllowedAcceptanceTypes() {
    return allowedAcceptanceTypes;
  }

  public CreateRecipient setAllowedDataRecipientGlobalMetastoreIds(
      Collection<String> allowedDataRecipientGlobalMetastoreIds) {
    this.allowedDataRecipientGlobalMetastoreIds = allowedDataRecipientGlobalMetastoreIds;
    return this;
  }

  public Collection<String> getAllowedDataRecipientGlobalMetastoreIds() {
    return allowedDataRecipientGlobalMetastoreIds;
  }

  public CreateRecipient setAuthenticationType(AuthenticationType authenticationType) {
    this.authenticationType = authenticationType;
    return this;
  }

  public AuthenticationType getAuthenticationType() {
    return authenticationType;
  }

  public CreateRecipient setComment(String comment) {
    this.comment = comment;
    return this;
  }

  public String getComment() {
    return comment;
  }

  public CreateRecipient setDataRecipientGlobalMetastoreId(String dataRecipientGlobalMetastoreId) {
    this.dataRecipientGlobalMetastoreId = dataRecipientGlobalMetastoreId;
    return this;
  }

  public String getDataRecipientGlobalMetastoreId() {
    return dataRecipientGlobalMetastoreId;
  }

  public CreateRecipient setEmail(String email) {
    this.email = email;
    return this;
  }

  public String getEmail() {
    return email;
  }

  public CreateRecipient setExpirationTime(Long expirationTime) {
    this.expirationTime = expirationTime;
    return this;
  }

  public Long getExpirationTime() {
    return expirationTime;
  }

  public CreateRecipient setId(String id) {
    this.id = id;
    return this;
  }

  public String getId() {
    return id;
  }

  public CreateRecipient setIpAccessList(IpAccessList ipAccessList) {
    this.ipAccessList = ipAccessList;
    return this;
  }

  public IpAccessList getIpAccessList() {
    return ipAccessList;
  }

  public CreateRecipient setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public CreateRecipient setOwner(String owner) {
    this.owner = owner;
    return this;
  }

  public String getOwner() {
    return owner;
  }

  public CreateRecipient setPropertiesKvpairs(SecurablePropertiesKvPairs propertiesKvpairs) {
    this.propertiesKvpairs = propertiesKvpairs;
    return this;
  }

  public SecurablePropertiesKvPairs getPropertiesKvpairs() {
    return propertiesKvpairs;
  }

  public CreateRecipient setSecureConnectEnablement(
      SecureConnectEnablementEnum secureConnectEnablement) {
    this.secureConnectEnablement = secureConnectEnablement;
    return this;
  }

  public SecureConnectEnablementEnum getSecureConnectEnablement() {
    return secureConnectEnablement;
  }

  public CreateRecipient setSharingCode(String sharingCode) {
    this.sharingCode = sharingCode;
    return this;
  }

  public String getSharingCode() {
    return sharingCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CreateRecipient that = (CreateRecipient) o;
    return Objects.equals(allowedAcceptanceTypes, that.allowedAcceptanceTypes)
        && Objects.equals(
            allowedDataRecipientGlobalMetastoreIds, that.allowedDataRecipientGlobalMetastoreIds)
        && Objects.equals(authenticationType, that.authenticationType)
        && Objects.equals(comment, that.comment)
        && Objects.equals(dataRecipientGlobalMetastoreId, that.dataRecipientGlobalMetastoreId)
        && Objects.equals(email, that.email)
        && Objects.equals(expirationTime, that.expirationTime)
        && Objects.equals(id, that.id)
        && Objects.equals(ipAccessList, that.ipAccessList)
        && Objects.equals(name, that.name)
        && Objects.equals(owner, that.owner)
        && Objects.equals(propertiesKvpairs, that.propertiesKvpairs)
        && Objects.equals(secureConnectEnablement, that.secureConnectEnablement)
        && Objects.equals(sharingCode, that.sharingCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        allowedAcceptanceTypes,
        allowedDataRecipientGlobalMetastoreIds,
        authenticationType,
        comment,
        dataRecipientGlobalMetastoreId,
        email,
        expirationTime,
        id,
        ipAccessList,
        name,
        owner,
        propertiesKvpairs,
        secureConnectEnablement,
        sharingCode);
  }

  @Override
  public String toString() {
    return new ToStringer(CreateRecipient.class)
        .add("allowedAcceptanceTypes", allowedAcceptanceTypes)
        .add("allowedDataRecipientGlobalMetastoreIds", allowedDataRecipientGlobalMetastoreIds)
        .add("authenticationType", authenticationType)
        .add("comment", comment)
        .add("dataRecipientGlobalMetastoreId", dataRecipientGlobalMetastoreId)
        .add("email", email)
        .add("expirationTime", expirationTime)
        .add("id", id)
        .add("ipAccessList", ipAccessList)
        .add("name", name)
        .add("owner", owner)
        .add("propertiesKvpairs", propertiesKvpairs)
        .add("secureConnectEnablement", secureConnectEnablement)
        .add("sharingCode", sharingCode)
        .toString();
  }
}

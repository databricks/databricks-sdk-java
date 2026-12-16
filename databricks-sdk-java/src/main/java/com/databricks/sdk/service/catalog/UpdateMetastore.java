// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class UpdateMetastore {
  /**
   * Whether clean room recipients on the metastore use SecureConnect. Applies to existing and new
   * clean rooms. A clean room recipient set to `ENABLED` uses SecureConnect regardless of this
   * setting, but setting it to `DISABLED` does not opt it out. Share-level settings can override
   * it. Unset behaves as `DISABLED`. Returned unset for accounts where this setting is not
   * supported. On those accounts, requests that set `ENABLED` can be rejected; otherwise the
   * setting is ignored.
   */
  @JsonProperty("clean_room_secure_connect_enablement")
  private CleanRoomSecureConnectEnablementEnum cleanRoomSecureConnectEnablement;

  /**
   * The organization name of a Delta Sharing entity, to be used in Databricks-to-Databricks Delta
   * Sharing as the official name.
   */
  @JsonProperty("delta_sharing_organization_name")
  private String deltaSharingOrganizationName;

  /** The lifetime of delta sharing recipient token in seconds. */
  @JsonProperty("delta_sharing_recipient_token_lifetime_in_seconds")
  private Long deltaSharingRecipientTokenLifetimeInSeconds;

  /** The scope of Delta Sharing enabled for the metastore. */
  @JsonProperty("delta_sharing_scope")
  private DeltaSharingScopeEnum deltaSharingScope;

  /**
   * The default SecureConnect setting applied to new Delta Sharing recipients, except clean room
   * recipients, created on the metastore. Changing it does not affect existing recipients. Unset
   * behaves as `PER_RECIPIENT_ENABLEMENT`. Returned unset for accounts where this setting is not
   * supported. On those accounts, requests that set `NEW_RECIPIENTS_ENABLED` can be rejected;
   * otherwise the setting is ignored.
   */
  @JsonProperty("delta_sharing_secure_connect_enablement")
  private DeltaSharingSecureConnectEnablementEnum deltaSharingSecureConnectEnablement;

  /** Whether to allow non-DBR clients to directly access entities under the metastore. */
  @JsonProperty("external_access_enabled")
  private Boolean externalAccessEnabled;

  /** Unique ID of the metastore. */
  @JsonIgnore private String id;

  /** New name for the metastore. */
  @JsonProperty("new_name")
  private String newName;

  /** The owner of the metastore. */
  @JsonProperty("owner")
  private String owner;

  /** Privilege model version of the metastore, of the form `major.minor` (e.g., `1.0`). */
  @JsonProperty("privilege_model_version")
  private String privilegeModelVersion;

  /** UUID of storage credential to access the metastore storage_root. */
  @JsonProperty("storage_root_credential_id")
  private String storageRootCredentialId;

  public UpdateMetastore setCleanRoomSecureConnectEnablement(
      CleanRoomSecureConnectEnablementEnum cleanRoomSecureConnectEnablement) {
    this.cleanRoomSecureConnectEnablement = cleanRoomSecureConnectEnablement;
    return this;
  }

  public CleanRoomSecureConnectEnablementEnum getCleanRoomSecureConnectEnablement() {
    return cleanRoomSecureConnectEnablement;
  }

  public UpdateMetastore setDeltaSharingOrganizationName(String deltaSharingOrganizationName) {
    this.deltaSharingOrganizationName = deltaSharingOrganizationName;
    return this;
  }

  public String getDeltaSharingOrganizationName() {
    return deltaSharingOrganizationName;
  }

  public UpdateMetastore setDeltaSharingRecipientTokenLifetimeInSeconds(
      Long deltaSharingRecipientTokenLifetimeInSeconds) {
    this.deltaSharingRecipientTokenLifetimeInSeconds = deltaSharingRecipientTokenLifetimeInSeconds;
    return this;
  }

  public Long getDeltaSharingRecipientTokenLifetimeInSeconds() {
    return deltaSharingRecipientTokenLifetimeInSeconds;
  }

  public UpdateMetastore setDeltaSharingScope(DeltaSharingScopeEnum deltaSharingScope) {
    this.deltaSharingScope = deltaSharingScope;
    return this;
  }

  public DeltaSharingScopeEnum getDeltaSharingScope() {
    return deltaSharingScope;
  }

  public UpdateMetastore setDeltaSharingSecureConnectEnablement(
      DeltaSharingSecureConnectEnablementEnum deltaSharingSecureConnectEnablement) {
    this.deltaSharingSecureConnectEnablement = deltaSharingSecureConnectEnablement;
    return this;
  }

  public DeltaSharingSecureConnectEnablementEnum getDeltaSharingSecureConnectEnablement() {
    return deltaSharingSecureConnectEnablement;
  }

  public UpdateMetastore setExternalAccessEnabled(Boolean externalAccessEnabled) {
    this.externalAccessEnabled = externalAccessEnabled;
    return this;
  }

  public Boolean getExternalAccessEnabled() {
    return externalAccessEnabled;
  }

  public UpdateMetastore setId(String id) {
    this.id = id;
    return this;
  }

  public String getId() {
    return id;
  }

  public UpdateMetastore setNewName(String newName) {
    this.newName = newName;
    return this;
  }

  public String getNewName() {
    return newName;
  }

  public UpdateMetastore setOwner(String owner) {
    this.owner = owner;
    return this;
  }

  public String getOwner() {
    return owner;
  }

  public UpdateMetastore setPrivilegeModelVersion(String privilegeModelVersion) {
    this.privilegeModelVersion = privilegeModelVersion;
    return this;
  }

  public String getPrivilegeModelVersion() {
    return privilegeModelVersion;
  }

  public UpdateMetastore setStorageRootCredentialId(String storageRootCredentialId) {
    this.storageRootCredentialId = storageRootCredentialId;
    return this;
  }

  public String getStorageRootCredentialId() {
    return storageRootCredentialId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UpdateMetastore that = (UpdateMetastore) o;
    return Objects.equals(cleanRoomSecureConnectEnablement, that.cleanRoomSecureConnectEnablement)
        && Objects.equals(deltaSharingOrganizationName, that.deltaSharingOrganizationName)
        && Objects.equals(
            deltaSharingRecipientTokenLifetimeInSeconds,
            that.deltaSharingRecipientTokenLifetimeInSeconds)
        && Objects.equals(deltaSharingScope, that.deltaSharingScope)
        && Objects.equals(
            deltaSharingSecureConnectEnablement, that.deltaSharingSecureConnectEnablement)
        && Objects.equals(externalAccessEnabled, that.externalAccessEnabled)
        && Objects.equals(id, that.id)
        && Objects.equals(newName, that.newName)
        && Objects.equals(owner, that.owner)
        && Objects.equals(privilegeModelVersion, that.privilegeModelVersion)
        && Objects.equals(storageRootCredentialId, that.storageRootCredentialId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        cleanRoomSecureConnectEnablement,
        deltaSharingOrganizationName,
        deltaSharingRecipientTokenLifetimeInSeconds,
        deltaSharingScope,
        deltaSharingSecureConnectEnablement,
        externalAccessEnabled,
        id,
        newName,
        owner,
        privilegeModelVersion,
        storageRootCredentialId);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdateMetastore.class)
        .add("cleanRoomSecureConnectEnablement", cleanRoomSecureConnectEnablement)
        .add("deltaSharingOrganizationName", deltaSharingOrganizationName)
        .add(
            "deltaSharingRecipientTokenLifetimeInSeconds",
            deltaSharingRecipientTokenLifetimeInSeconds)
        .add("deltaSharingScope", deltaSharingScope)
        .add("deltaSharingSecureConnectEnablement", deltaSharingSecureConnectEnablement)
        .add("externalAccessEnabled", externalAccessEnabled)
        .add("id", id)
        .add("newName", newName)
        .add("owner", owner)
        .add("privilegeModelVersion", privilegeModelVersion)
        .add("storageRootCredentialId", storageRootCredentialId)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.knowledge;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Objects;

/**
 * A reference or provenance link from a page to an asset. Links are immutable; to change the
 * target, delete and re-create the link.
 */
@Generated
public class AssetLink {
  /**
   * Target identifier within `asset_scope_id`. Required on create. The accepted format depends on
   * `asset_type`; see the identifier rules on each AssetType. For Databricks assets, pass the bare
   * identifier rather than a resource name such as `pages/{page_id}` or `queries/{query_id}`.
   * External assets use the full URL. Create and Get return table FQNs, app UUIDs, query UUIDs, and
   * native Genie space IDs.
   */
  @JsonProperty("asset_id")
  private String assetId;

  /**
   * Containing scope of the asset. Required on create for every asset type: - UC table: metastore
   * UUID. - Workspace asset: decimal workspace ID string. - Account page or external URL: the
   * calling account UUID. Pass the bare ID, without a resource-name prefix. Query and Genie links,
   * dashboard UUID inputs, and app-name inputs require this scope to match the caller's workspace.
   */
  @JsonProperty("asset_scope_id")
  private String assetScopeId;

  /**
   * Kind of asset this link points to. Required on create; `ASSET_TYPE_UNSPECIFIED` is not a valid
   * target type.
   */
  @JsonProperty("asset_type")
  private AssetType assetType;

  /** Server-assigned creation time, formatted as an RFC 3339 timestamp in JSON. */
  @JsonProperty("create_time")
  private Timestamp createTime;

  /**
   * Resource name of the link. Server-assigned on create, immutable thereafter. Format:
   * `pages/{page_id}/asset-link-categories/{category}/asset-links/{link_id}`, where `category` is
   * `SOURCE` or `RELATED_ASSETS` and `link_id` is a server-generated UUID. Omit on create; use the
   * returned name for Get/Delete.
   */
  @JsonProperty("name")
  private String name;

  public AssetLink setAssetId(String assetId) {
    this.assetId = assetId;
    return this;
  }

  public String getAssetId() {
    return assetId;
  }

  public AssetLink setAssetScopeId(String assetScopeId) {
    this.assetScopeId = assetScopeId;
    return this;
  }

  public String getAssetScopeId() {
    return assetScopeId;
  }

  public AssetLink setAssetType(AssetType assetType) {
    this.assetType = assetType;
    return this;
  }

  public AssetType getAssetType() {
    return assetType;
  }

  public AssetLink setCreateTime(Timestamp createTime) {
    this.createTime = createTime;
    return this;
  }

  public Timestamp getCreateTime() {
    return createTime;
  }

  public AssetLink setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AssetLink that = (AssetLink) o;
    return Objects.equals(assetId, that.assetId)
        && Objects.equals(assetScopeId, that.assetScopeId)
        && Objects.equals(assetType, that.assetType)
        && Objects.equals(createTime, that.createTime)
        && Objects.equals(name, that.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(assetId, assetScopeId, assetType, createTime, name);
  }

  @Override
  public String toString() {
    return new ToStringer(AssetLink.class)
        .add("assetId", assetId)
        .add("assetScopeId", assetScopeId)
        .add("assetType", assetType)
        .add("createTime", createTime)
        .add("name", name)
        .toString();
  }
}

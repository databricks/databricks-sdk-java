// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.knowledge;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class CreateAssetLinkRequest {
  /**
   * The link to create. `asset_type`, `asset_scope_id`, and `asset_id` are required. The server
   * assigns `name` and `create_time`; the path supplies the page and category. A duplicate target
   * in that category returns the existing link.
   */
  @JsonProperty("asset_link")
  private AssetLink assetLink;

  /**
   * Category collection on the page in which to create the link. Format:
   * `pages/{page_id}/asset-link-categories/{category}`, where `{category}` is a `LinkCategory`
   * value (`SOURCE` or `RELATED_ASSETS`).
   */
  @JsonIgnore private String parent;

  public CreateAssetLinkRequest setAssetLink(AssetLink assetLink) {
    this.assetLink = assetLink;
    return this;
  }

  public AssetLink getAssetLink() {
    return assetLink;
  }

  public CreateAssetLinkRequest setParent(String parent) {
    this.parent = parent;
    return this;
  }

  public String getParent() {
    return parent;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CreateAssetLinkRequest that = (CreateAssetLinkRequest) o;
    return Objects.equals(assetLink, that.assetLink) && Objects.equals(parent, that.parent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(assetLink, parent);
  }

  @Override
  public String toString() {
    return new ToStringer(CreateAssetLinkRequest.class)
        .add("assetLink", assetLink)
        .add("parent", parent)
        .toString();
  }
}

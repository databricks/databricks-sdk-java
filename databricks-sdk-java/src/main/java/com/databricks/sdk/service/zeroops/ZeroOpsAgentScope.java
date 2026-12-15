// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * Defines which assets are monitored by a ZeroOps Agent. An asset is selected when it matches any
 * inclusion selector and no exclusion selector. The agent can monitor only eligible assets
 * accessible to its execution identity.
 *
 * <p>All selectors are limited to assets in the agent's workspace or its attached Unity Catalog
 * metastore.
 */
@Generated
public class ZeroOpsAgentScope {
  /** Assets to exclude by ID, even if an inclusion rule matches. */
  @JsonProperty("exclude")
  private Collection<ExcludeAssetSelector> exclude;

  /**
   * Rules that select assets to monitor. An asset can match any rule in this list; an empty list
   * selects no assets.
   */
  @JsonProperty("include")
  private Collection<IncludeAssetSelector> include;

  public ZeroOpsAgentScope setExclude(Collection<ExcludeAssetSelector> exclude) {
    this.exclude = exclude;
    return this;
  }

  public Collection<ExcludeAssetSelector> getExclude() {
    return exclude;
  }

  public ZeroOpsAgentScope setInclude(Collection<IncludeAssetSelector> include) {
    this.include = include;
    return this;
  }

  public Collection<IncludeAssetSelector> getInclude() {
    return include;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ZeroOpsAgentScope that = (ZeroOpsAgentScope) o;
    return Objects.equals(exclude, that.exclude) && Objects.equals(include, that.include);
  }

  @Override
  public int hashCode() {
    return Objects.hash(exclude, include);
  }

  @Override
  public String toString() {
    return new ToStringer(ZeroOpsAgentScope.class)
        .add("exclude", exclude)
        .add("include", include)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** One cloud region the share is distributed to. */
@Generated
public class ShareGlobalDistributionRegion {
  /** Cloud of the region, for example "aws". */
  @JsonProperty("cloud")
  private String cloud;

  /** Cloud region, for example "us-west-2". */
  @JsonProperty("region")
  private String region;

  public ShareGlobalDistributionRegion setCloud(String cloud) {
    this.cloud = cloud;
    return this;
  }

  public String getCloud() {
    return cloud;
  }

  public ShareGlobalDistributionRegion setRegion(String region) {
    this.region = region;
    return this;
  }

  public String getRegion() {
    return region;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ShareGlobalDistributionRegion that = (ShareGlobalDistributionRegion) o;
    return Objects.equals(cloud, that.cloud) && Objects.equals(region, that.region);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cloud, region);
  }

  @Override
  public String toString() {
    return new ToStringer(ShareGlobalDistributionRegion.class)
        .add("cloud", cloud)
        .add("region", region)
        .toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** A rule identifying assets whose health ZeroOps should maintain. */
@Generated
public class IncludeAssetSelector {
  /**
   * Selects assets that the agent's execution identity can access (for example, assets on which the
   * identity has the `CAN_VIEW` permission level, or all assets if the execution identity has admin
   * privileges). Supports one all-accessible selector per scope list.
   */
  @JsonProperty("all_accessible")
  private AllAccessibleSelector allAccessible;

  /**
   * ID of a job to monitor. Supports up to 100 job selectors per scope list. Use other selectors,
   * such as `tag`, to monitor more jobs.
   */
  @JsonProperty("job_id")
  private String jobId;

  /** Selects assets owned by the specified identity. Supports one owner selector per scope list. */
  @JsonProperty("owner")
  private OwnerSelector owner;

  /** Selects assets running as this identity. Supports up to 10 run-as selectors per scope list. */
  @JsonProperty("run_as")
  private RunAsSelector runAs;

  /**
   * Fully qualified name of a Unity Catalog schema whose tables the agent monitors, in the format
   * `catalog.schema`. Supports up to 500 schema selectors per scope list.
   *
   * <p>Newly added schemas must be accessible to the caller and have Data Quality Monitoring (DQM)
   * enabled. This API does not enable DQM. Without DQM, ZeroOps cannot detect data quality issues
   * in the schema.
   */
  @JsonProperty("schema")
  private String schema;

  /** Selects assets carrying this tag. Supports up to 10 tag selectors per scope list. */
  @JsonProperty("tag")
  private TagSelector tag;

  public IncludeAssetSelector setAllAccessible(AllAccessibleSelector allAccessible) {
    this.allAccessible = allAccessible;
    return this;
  }

  public AllAccessibleSelector getAllAccessible() {
    return allAccessible;
  }

  public IncludeAssetSelector setJobId(String jobId) {
    this.jobId = jobId;
    return this;
  }

  public String getJobId() {
    return jobId;
  }

  public IncludeAssetSelector setOwner(OwnerSelector owner) {
    this.owner = owner;
    return this;
  }

  public OwnerSelector getOwner() {
    return owner;
  }

  public IncludeAssetSelector setRunAs(RunAsSelector runAs) {
    this.runAs = runAs;
    return this;
  }

  public RunAsSelector getRunAs() {
    return runAs;
  }

  public IncludeAssetSelector setSchema(String schema) {
    this.schema = schema;
    return this;
  }

  public String getSchema() {
    return schema;
  }

  public IncludeAssetSelector setTag(TagSelector tag) {
    this.tag = tag;
    return this;
  }

  public TagSelector getTag() {
    return tag;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    IncludeAssetSelector that = (IncludeAssetSelector) o;
    return Objects.equals(allAccessible, that.allAccessible)
        && Objects.equals(jobId, that.jobId)
        && Objects.equals(owner, that.owner)
        && Objects.equals(runAs, that.runAs)
        && Objects.equals(schema, that.schema)
        && Objects.equals(tag, that.tag);
  }

  @Override
  public int hashCode() {
    return Objects.hash(allAccessible, jobId, owner, runAs, schema, tag);
  }

  @Override
  public String toString() {
    return new ToStringer(IncludeAssetSelector.class)
        .add("allAccessible", allAccessible)
        .add("jobId", jobId)
        .add("owner", owner)
        .add("runAs", runAs)
        .add("schema", schema)
        .add("tag", tag)
        .toString();
  }
}

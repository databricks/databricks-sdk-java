// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Read-only runtime status of a datasource, with the status of each job and pipeline that runs it.
 */
@Generated
public class DatasourceStatus {
  /**
   * Status of the datasource's ingestion job. It can be a `SYSTEM_MANAGED` Job. In that case, the
   * datasource's creator and the identity it runs as (`effective_run_as_principal`) have view-only
   * access, and the default Jobs list doesn't show it. Lakewatch can replace this Job, so its
   * `job_id` can change.
   */
  @JsonProperty("ingestion_job")
  private ResourceStatus ingestionJob;

  /**
   * Recorded status of the pipeline that runs the datasource, set once that pipeline exists.
   * `pipeline_id` identifies it, and `lifecycle_state` and `run_state` report its state.
   * `run_state` can be the state of the Job run that starts the pipeline, so it can be `FAILED` for
   * a run that failed before any pipeline update started.
   */
  @JsonProperty("ingestion_pipeline")
  private ResourceStatus ingestionPipeline;

  public DatasourceStatus setIngestionJob(ResourceStatus ingestionJob) {
    this.ingestionJob = ingestionJob;
    return this;
  }

  public ResourceStatus getIngestionJob() {
    return ingestionJob;
  }

  public DatasourceStatus setIngestionPipeline(ResourceStatus ingestionPipeline) {
    this.ingestionPipeline = ingestionPipeline;
    return this;
  }

  public ResourceStatus getIngestionPipeline() {
    return ingestionPipeline;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    DatasourceStatus that = (DatasourceStatus) o;
    return Objects.equals(ingestionJob, that.ingestionJob)
        && Objects.equals(ingestionPipeline, that.ingestionPipeline);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ingestionJob, ingestionPipeline);
  }

  @Override
  public String toString() {
    return new ToStringer(DatasourceStatus.class)
        .add("ingestionJob", ingestionJob)
        .add("ingestionPipeline", ingestionPipeline)
        .toString();
  }
}

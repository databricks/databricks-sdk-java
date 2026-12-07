// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * The issue detection run after the cancellation request. A run that had already ended is returned
 * unchanged.
 */
@Generated
public class CancelIssueDetectionRunResponse {
  /** The run, which reaches CANCELED once its agent's session ends, unless it had already ended. */
  @JsonProperty("issue_detection_run")
  private IssueDetectionRun issueDetectionRun;

  public CancelIssueDetectionRunResponse setIssueDetectionRun(IssueDetectionRun issueDetectionRun) {
    this.issueDetectionRun = issueDetectionRun;
    return this;
  }

  public IssueDetectionRun getIssueDetectionRun() {
    return issueDetectionRun;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CancelIssueDetectionRunResponse that = (CancelIssueDetectionRunResponse) o;
    return Objects.equals(issueDetectionRun, that.issueDetectionRun);
  }

  @Override
  public int hashCode() {
    return Objects.hash(issueDetectionRun);
  }

  @Override
  public String toString() {
    return new ToStringer(CancelIssueDetectionRunResponse.class)
        .add("issueDetectionRun", issueDetectionRun)
        .toString();
  }
}

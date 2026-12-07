// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * The issue detection run that the request started, or that an earlier request with the same
 * `idempotency_token` started.
 */
@Generated
public class DetectIssuesResponse {
  /** The run DetectIssues started. */
  @JsonProperty("issue_detection_run")
  private IssueDetectionRun issueDetectionRun;

  public DetectIssuesResponse setIssueDetectionRun(IssueDetectionRun issueDetectionRun) {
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
    DetectIssuesResponse that = (DetectIssuesResponse) o;
    return Objects.equals(issueDetectionRun, that.issueDetectionRun);
  }

  @Override
  public int hashCode() {
    return Objects.hash(issueDetectionRun);
  }

  @Override
  public String toString() {
    return new ToStringer(DetectIssuesResponse.class)
        .add("issueDetectionRun", issueDetectionRun)
        .toString();
  }
}

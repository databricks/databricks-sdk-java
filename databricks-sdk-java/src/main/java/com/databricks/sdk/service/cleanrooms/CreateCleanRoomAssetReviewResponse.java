// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.cleanrooms;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

@Generated
public class CreateCleanRoomAssetReviewResponse {
  /**
   * The state combines all JAR analysis reviews. Any rejection makes the state REJECTED; otherwise,
   * the state is APPROVED if all collaborators have approved, or PENDING if approvals are missing.
   */
  @JsonProperty("jar_analysis_review_state")
  private CleanRoomJarAnalysisReviewJarAnalysisReviewState jarAnalysisReviewState;

  /** The list contains each collaborator's latest review for the JAR analysis version. */
  @JsonProperty("jar_analysis_reviews")
  private Collection<CleanRoomJarAnalysisReview> jarAnalysisReviews;

  /**
   * The state combines all notebook reviews. Any rejection makes the state REJECTED; otherwise, the
   * state is APPROVED if all collaborators have approved, or PENDING if approvals are missing.
   */
  @JsonProperty("notebook_review_state")
  private CleanRoomNotebookReviewNotebookReviewState notebookReviewState;

  /** The list contains each collaborator's latest review for the notebook version. */
  @JsonProperty("notebook_reviews")
  private Collection<CleanRoomNotebookReview> notebookReviews;

  public CreateCleanRoomAssetReviewResponse setJarAnalysisReviewState(
      CleanRoomJarAnalysisReviewJarAnalysisReviewState jarAnalysisReviewState) {
    this.jarAnalysisReviewState = jarAnalysisReviewState;
    return this;
  }

  public CleanRoomJarAnalysisReviewJarAnalysisReviewState getJarAnalysisReviewState() {
    return jarAnalysisReviewState;
  }

  public CreateCleanRoomAssetReviewResponse setJarAnalysisReviews(
      Collection<CleanRoomJarAnalysisReview> jarAnalysisReviews) {
    this.jarAnalysisReviews = jarAnalysisReviews;
    return this;
  }

  public Collection<CleanRoomJarAnalysisReview> getJarAnalysisReviews() {
    return jarAnalysisReviews;
  }

  public CreateCleanRoomAssetReviewResponse setNotebookReviewState(
      CleanRoomNotebookReviewNotebookReviewState notebookReviewState) {
    this.notebookReviewState = notebookReviewState;
    return this;
  }

  public CleanRoomNotebookReviewNotebookReviewState getNotebookReviewState() {
    return notebookReviewState;
  }

  public CreateCleanRoomAssetReviewResponse setNotebookReviews(
      Collection<CleanRoomNotebookReview> notebookReviews) {
    this.notebookReviews = notebookReviews;
    return this;
  }

  public Collection<CleanRoomNotebookReview> getNotebookReviews() {
    return notebookReviews;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CreateCleanRoomAssetReviewResponse that = (CreateCleanRoomAssetReviewResponse) o;
    return Objects.equals(jarAnalysisReviewState, that.jarAnalysisReviewState)
        && Objects.equals(jarAnalysisReviews, that.jarAnalysisReviews)
        && Objects.equals(notebookReviewState, that.notebookReviewState)
        && Objects.equals(notebookReviews, that.notebookReviews);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        jarAnalysisReviewState, jarAnalysisReviews, notebookReviewState, notebookReviews);
  }

  @Override
  public String toString() {
    return new ToStringer(CreateCleanRoomAssetReviewResponse.class)
        .add("jarAnalysisReviewState", jarAnalysisReviewState)
        .add("jarAnalysisReviews", jarAnalysisReviews)
        .add("notebookReviewState", notebookReviewState)
        .add("notebookReviews", notebookReviews)
        .toString();
  }
}

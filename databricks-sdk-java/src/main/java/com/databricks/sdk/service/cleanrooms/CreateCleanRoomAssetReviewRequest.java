// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.cleanrooms;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class CreateCleanRoomAssetReviewRequest {
  /** Reviews support NOTEBOOK_FILE and JAR_ANALYSIS assets. */
  @JsonIgnore private CleanRoomAssetAssetType assetType;

  /** The name identifies the clean room containing the asset. */
  @JsonIgnore private String cleanRoomName;

  /** The review applies to a JAR_ANALYSIS asset. */
  @JsonProperty("jar_analysis_review")
  private JarAnalysisVersionReview jarAnalysisReview;

  /**
   * The name identifies the asset within the clean room. For notebooks, this is the notebook file
   * name.
   */
  @JsonIgnore private String name;

  /**
   * The review applies to a NOTEBOOK_FILE asset. Exactly one of notebook_review and
   * jar_analysis_review must be set.
   */
  @JsonProperty("notebook_review")
  private NotebookVersionReview notebookReview;

  public CreateCleanRoomAssetReviewRequest setAssetType(CleanRoomAssetAssetType assetType) {
    this.assetType = assetType;
    return this;
  }

  public CleanRoomAssetAssetType getAssetType() {
    return assetType;
  }

  public CreateCleanRoomAssetReviewRequest setCleanRoomName(String cleanRoomName) {
    this.cleanRoomName = cleanRoomName;
    return this;
  }

  public String getCleanRoomName() {
    return cleanRoomName;
  }

  public CreateCleanRoomAssetReviewRequest setJarAnalysisReview(
      JarAnalysisVersionReview jarAnalysisReview) {
    this.jarAnalysisReview = jarAnalysisReview;
    return this;
  }

  public JarAnalysisVersionReview getJarAnalysisReview() {
    return jarAnalysisReview;
  }

  public CreateCleanRoomAssetReviewRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public CreateCleanRoomAssetReviewRequest setNotebookReview(NotebookVersionReview notebookReview) {
    this.notebookReview = notebookReview;
    return this;
  }

  public NotebookVersionReview getNotebookReview() {
    return notebookReview;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CreateCleanRoomAssetReviewRequest that = (CreateCleanRoomAssetReviewRequest) o;
    return Objects.equals(assetType, that.assetType)
        && Objects.equals(cleanRoomName, that.cleanRoomName)
        && Objects.equals(jarAnalysisReview, that.jarAnalysisReview)
        && Objects.equals(name, that.name)
        && Objects.equals(notebookReview, that.notebookReview);
  }

  @Override
  public int hashCode() {
    return Objects.hash(assetType, cleanRoomName, jarAnalysisReview, name, notebookReview);
  }

  @Override
  public String toString() {
    return new ToStringer(CreateCleanRoomAssetReviewRequest.class)
        .add("assetType", assetType)
        .add("cleanRoomName", cleanRoomName)
        .add("jarAnalysisReview", jarAnalysisReview)
        .add("name", name)
        .add("notebookReview", notebookReview)
        .toString();
  }
}

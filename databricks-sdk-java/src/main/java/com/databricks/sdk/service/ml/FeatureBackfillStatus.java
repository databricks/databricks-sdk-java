// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Backfill status of one requested feature. */
@Generated
public class FeatureBackfillStatus {
  /**
   * Status of each output date range. The statuses cover each requested range plus one window after
   * its end, or only the requested ranges when range_mode is OUTPUT_RANGE. Adjacent ranges with the
   * same state and phase are merged. Failed ranges appear while the backfill is still running and
   * turn SUCCEEDED if a retry succeeds; empty for column-selection features and for a feature
   * deleted after the backfill was submitted.
   */
  @JsonProperty("date_statuses")
  private Collection<BackfillDateRangeStatus> dateStatuses;

  /** Full name of the feature. */
  @JsonProperty("feature_full_name")
  private String featureFullName;

  public FeatureBackfillStatus setDateStatuses(Collection<BackfillDateRangeStatus> dateStatuses) {
    this.dateStatuses = dateStatuses;
    return this;
  }

  public Collection<BackfillDateRangeStatus> getDateStatuses() {
    return dateStatuses;
  }

  public FeatureBackfillStatus setFeatureFullName(String featureFullName) {
    this.featureFullName = featureFullName;
    return this;
  }

  public String getFeatureFullName() {
    return featureFullName;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    FeatureBackfillStatus that = (FeatureBackfillStatus) o;
    return Objects.equals(dateStatuses, that.dateStatuses)
        && Objects.equals(featureFullName, that.featureFullName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dateStatuses, featureFullName);
  }

  @Override
  public String toString() {
    return new ToStringer(FeatureBackfillStatus.class)
        .add("dateStatuses", dateStatuses)
        .add("featureFullName", featureFullName)
        .toString();
  }
}

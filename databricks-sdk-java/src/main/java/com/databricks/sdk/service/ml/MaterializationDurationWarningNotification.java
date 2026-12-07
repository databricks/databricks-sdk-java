// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Duration;
import java.util.Collection;
import java.util.Objects;

/** Who to notify when a materialization run takes longer than `threshold`. */
@Generated
public class MaterializationDurationWarningNotification {
  /**
   * IDs of the notification destinations (for example Slack, Microsoft Teams, PagerDuty, or a
   * generic webhook) to notify.
   */
  @JsonProperty("destination_ids")
  private Collection<String> destinationIds;

  /** Email addresses to notify. */
  @JsonProperty("email_addresses")
  private Collection<String> emailAddresses;

  /**
   * How long a run can take before the notification is sent, in whole seconds and greater than
   * zero.
   */
  @JsonProperty("threshold")
  private Duration threshold;

  public MaterializationDurationWarningNotification setDestinationIds(
      Collection<String> destinationIds) {
    this.destinationIds = destinationIds;
    return this;
  }

  public Collection<String> getDestinationIds() {
    return destinationIds;
  }

  public MaterializationDurationWarningNotification setEmailAddresses(
      Collection<String> emailAddresses) {
    this.emailAddresses = emailAddresses;
    return this;
  }

  public Collection<String> getEmailAddresses() {
    return emailAddresses;
  }

  public MaterializationDurationWarningNotification setThreshold(Duration threshold) {
    this.threshold = threshold;
    return this;
  }

  public Duration getThreshold() {
    return threshold;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    MaterializationDurationWarningNotification that =
        (MaterializationDurationWarningNotification) o;
    return Objects.equals(destinationIds, that.destinationIds)
        && Objects.equals(emailAddresses, that.emailAddresses)
        && Objects.equals(threshold, that.threshold);
  }

  @Override
  public int hashCode() {
    return Objects.hash(destinationIds, emailAddresses, threshold);
  }

  @Override
  public String toString() {
    return new ToStringer(MaterializationDurationWarningNotification.class)
        .add("destinationIds", destinationIds)
        .add("emailAddresses", emailAddresses)
        .add("threshold", threshold)
        .toString();
  }
}

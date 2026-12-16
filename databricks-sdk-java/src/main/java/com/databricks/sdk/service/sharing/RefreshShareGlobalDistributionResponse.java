// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.sharing;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Acknowledges submission of an asynchronous Global Distribution refresh. */
@Generated
public class RefreshShareGlobalDistributionResponse {
  /**
   * Whether the refresh was accepted. The refresh runs asynchronously in the background; this
   * response carries no per-region or per-table result.
   */
  @JsonProperty("accepted")
  private Boolean accepted;

  public RefreshShareGlobalDistributionResponse setAccepted(Boolean accepted) {
    this.accepted = accepted;
    return this;
  }

  public Boolean getAccepted() {
    return accepted;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RefreshShareGlobalDistributionResponse that = (RefreshShareGlobalDistributionResponse) o;
    return Objects.equals(accepted, that.accepted);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accepted);
  }

  @Override
  public String toString() {
    return new ToStringer(RefreshShareGlobalDistributionResponse.class)
        .add("accepted", accepted)
        .toString();
  }
}

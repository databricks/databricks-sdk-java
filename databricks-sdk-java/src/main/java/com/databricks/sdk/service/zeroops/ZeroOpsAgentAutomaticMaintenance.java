// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.zeroops;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** Controls which maintenance actions the agent may take automatically. */
@Generated
public class ZeroOpsAgentAutomaticMaintenance {
  /**
   * Controls which maintenance actions the agent may take automatically. This field must be
   * explicitly set.
   *
   * <p>Automatic maintenance is coming soon. `BASIC_RETRY_ONLY` will not trigger retries yet.
   */
  @JsonProperty("mode")
  private ZeroOpsAgentAutomaticMaintenanceMode mode;

  public ZeroOpsAgentAutomaticMaintenance setMode(ZeroOpsAgentAutomaticMaintenanceMode mode) {
    this.mode = mode;
    return this;
  }

  public ZeroOpsAgentAutomaticMaintenanceMode getMode() {
    return mode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ZeroOpsAgentAutomaticMaintenance that = (ZeroOpsAgentAutomaticMaintenance) o;
    return Objects.equals(mode, that.mode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mode);
  }

  @Override
  public String toString() {
    return new ToStringer(ZeroOpsAgentAutomaticMaintenance.class).add("mode", mode).toString();
  }
}

// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.ml;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * How the online table is tuned for the reads it will serve. Only supported for streaming
 * materializations.
 */
@Generated
public class OnlineStoreConfigServingOptimizations {
  /**
   * Adds a covering index so SecondaryKeys Features can read all of an entity's rows from the index
   * alone. The index holds every Feature value, so Postgres's index limits apply: at most 32 key
   * and value columns in total, and Features with ARRAY, MAP, STRUCT, APPROX_COUNT_DISTINCT or
   * APPROX_PERCENTILE values cannot be materialized to a table with this optimization.
   */
  @JsonProperty("secondary_key_index")
  private Boolean secondaryKeyIndex;

  public OnlineStoreConfigServingOptimizations setSecondaryKeyIndex(Boolean secondaryKeyIndex) {
    this.secondaryKeyIndex = secondaryKeyIndex;
    return this;
  }

  public Boolean getSecondaryKeyIndex() {
    return secondaryKeyIndex;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    OnlineStoreConfigServingOptimizations that = (OnlineStoreConfigServingOptimizations) o;
    return Objects.equals(secondaryKeyIndex, that.secondaryKeyIndex);
  }

  @Override
  public int hashCode() {
    return Objects.hash(secondaryKeyIndex);
  }

  @Override
  public String toString() {
    return new ToStringer(OnlineStoreConfigServingOptimizations.class)
        .add("secondaryKeyIndex", secondaryKeyIndex)
        .toString();
  }
}

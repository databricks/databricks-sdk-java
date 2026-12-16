// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;

/** Action to be executed for repairing a broken destination table. */
@Generated
public enum RepairAction {
  RECONCILE_COMPLETE_SNAPSHOT,
  RECONCILE_COMPLETE_SNAPSHOT_AND_REPOSITION_CURSOR,
  REPOSITION_CURSOR,
}

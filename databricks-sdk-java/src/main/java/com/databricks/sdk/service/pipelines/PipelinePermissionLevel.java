// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.pipelines;

import com.databricks.sdk.support.Generated;

/** Permission level. `CAN_EDIT` is supported only for pipelines stored in folders. */
@Generated
public enum PipelinePermissionLevel {
  CAN_EDIT,
  CAN_MANAGE,
  CAN_RUN,
  CAN_VIEW,
  IS_OWNER,
}

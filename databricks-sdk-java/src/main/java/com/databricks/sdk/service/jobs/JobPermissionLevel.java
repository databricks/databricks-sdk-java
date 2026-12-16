// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.jobs;

import com.databricks.sdk.support.Generated;

/**
 * Permission level. `CAN_EDIT` is supported only for jobs stored in folders. The Submit Run API
 * does not support `CAN_EDIT`.
 */
@Generated
public enum JobPermissionLevel {
  CAN_EDIT,
  CAN_MANAGE,
  CAN_MANAGE_RUN,
  CAN_VIEW,
  IS_OWNER,
}

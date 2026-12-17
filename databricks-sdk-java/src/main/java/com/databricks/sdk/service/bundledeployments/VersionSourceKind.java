// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.bundledeployments;

import com.databricks.sdk.support.Generated;

/** The kind of client that created a version. */
@Generated
public enum VersionSourceKind {
  VERSION_SOURCE_KIND_AUTO_DEPLOY,
  VERSION_SOURCE_KIND_CI_CD,
  VERSION_SOURCE_KIND_CLI_INTERACTIVE,
  VERSION_SOURCE_KIND_WORKSPACE_UI,
  VERSION_SOURCE_KIND_ZERO_OPS,
}

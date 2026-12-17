// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.bundledeployments;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/** What created a version, as the client reports it. */
@Generated
public class VersionSource {
  /**
   * The auto-deploy attempt that created the version, in the format
   * `webhook-triggers/{trigger_id}/attempts/{attempt_id}`, where both IDs are lowercase UUIDs.
   * Requires `kind` to be `VERSION_SOURCE_KIND_AUTO_DEPLOY`.
   */
  @JsonProperty("auto_deploy_attempt")
  private String autoDeployAttempt;

  /** The kind of client that created the version. */
  @JsonProperty("kind")
  private VersionSourceKind kind;

  public VersionSource setAutoDeployAttempt(String autoDeployAttempt) {
    this.autoDeployAttempt = autoDeployAttempt;
    return this;
  }

  public String getAutoDeployAttempt() {
    return autoDeployAttempt;
  }

  public VersionSource setKind(VersionSourceKind kind) {
    this.kind = kind;
    return this;
  }

  public VersionSourceKind getKind() {
    return kind;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    VersionSource that = (VersionSource) o;
    return Objects.equals(autoDeployAttempt, that.autoDeployAttempt)
        && Objects.equals(kind, that.kind);
  }

  @Override
  public int hashCode() {
    return Objects.hash(autoDeployAttempt, kind);
  }

  @Override
  public String toString() {
    return new ToStringer(VersionSource.class)
        .add("autoDeployAttempt", autoDeployAttempt)
        .add("kind", kind)
        .toString();
  }
}

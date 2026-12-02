// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.settings;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Asana rule that an Asana destination runs for each notification. The rule must have an incoming
 * web request trigger. Retries can run the rule again, so its actions should handle repeated
 * notifications.
 */
@Generated
public class AsanaRuleTriggerTarget {
  /**
   * Numeric ID of an existing task that the rule runs against. Asana requires one even when the
   * rule's actions don't use it.
   */
  @JsonProperty("anchor_task_gid")
  private String anchorTaskGid;

  /** Numeric ID of the rule's incoming web request trigger. */
  @JsonProperty("rule_trigger_gid")
  private String ruleTriggerGid;

  public AsanaRuleTriggerTarget setAnchorTaskGid(String anchorTaskGid) {
    this.anchorTaskGid = anchorTaskGid;
    return this;
  }

  public String getAnchorTaskGid() {
    return anchorTaskGid;
  }

  public AsanaRuleTriggerTarget setRuleTriggerGid(String ruleTriggerGid) {
    this.ruleTriggerGid = ruleTriggerGid;
    return this;
  }

  public String getRuleTriggerGid() {
    return ruleTriggerGid;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AsanaRuleTriggerTarget that = (AsanaRuleTriggerTarget) o;
    return Objects.equals(anchorTaskGid, that.anchorTaskGid)
        && Objects.equals(ruleTriggerGid, that.ruleTriggerGid);
  }

  @Override
  public int hashCode() {
    return Objects.hash(anchorTaskGid, ruleTriggerGid);
  }

  @Override
  public String toString() {
    return new ToStringer(AsanaRuleTriggerTarget.class)
        .add("anchorTaskGid", anchorTaskGid)
        .add("ruleTriggerGid", ruleTriggerGid)
        .toString();
  }
}

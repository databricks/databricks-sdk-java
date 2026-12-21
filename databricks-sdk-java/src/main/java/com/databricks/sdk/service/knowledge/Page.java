// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.knowledge;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Collection;
import java.util.Objects;

/**
 * A knowledge page: a domain-scoped governance document describing a concept or term in the
 * account.
 */
@Generated
public class Page {
  /**
   * Page body as Markdown text. An update replaces the entire body when `body` is selected by
   * `update_mask`.
   */
  @JsonProperty("body")
  private String body;

  /** Server-assigned creation time, formatted as an RFC 3339 timestamp in JSON. */
  @JsonProperty("create_time")
  private Timestamp createTime;

  /**
   * Short description of the page. An update replaces the description when `description` is
   * selected by `update_mask`.
   */
  @JsonProperty("description")
  private String description;

  /**
   * Human-readable title, 1 to 200 characters. Required on create and when selected by
   * `update_mask`. Published titles must be unique within the domain.
   */
  @JsonProperty("display_name")
  private String displayName;

  /**
   * Resource name of the domain this page belongs to; format `domains/{domain_id}`. Required on
   * create and when selected by `update_mask`. Use the full resource name rather than a bare domain
   * ID.
   */
  @JsonProperty("domain")
  private String domain;

  /**
   * Resource name in the form `pages/{page_id}`, where `page_id` is a server-generated UUID. Omit
   * on create; required to identify the page on update. Get and Delete also address pages by this
   * full resource name.
   */
  @JsonProperty("name")
  private String name;

  /**
   * Decimal principal ID strings for the page's single owner: a user, group, or service principal.
   * Use principal IDs rather than email addresses or service-principal application UUIDs. On
   * create, an omitted or empty list defaults to the caller; at most one ID may be supplied. An
   * update selecting `owner_ids` in `update_mask` must supply exactly one ID to replace the owner.
   */
  @JsonProperty("owner_ids")
  private Collection<String> ownerIds;

  /**
   * Lifecycle state. Omitting it on create defaults to `DRAFT`. Set `PUBLISHED` to publish or
   * `DRAFT` to unpublish. An update selecting `state` in `update_mask` must explicitly supply
   * `DRAFT` or `PUBLISHED`.
   */
  @JsonProperty("state")
  private State state;

  /**
   * Alternate names or abbreviations. Accepts at most 50 entries, each 1 to 200 characters. Values
   * are trimmed, deduplicated, and sorted. An update replaces the entire list when `synonyms` is
   * selected by `update_mask`; an empty list clears it.
   */
  @JsonProperty("synonyms")
  private Collection<String> synonyms;

  /** Server-assigned last-update time, formatted as an RFC 3339 timestamp in JSON. */
  @JsonProperty("update_time")
  private Timestamp updateTime;

  public Page setBody(String body) {
    this.body = body;
    return this;
  }

  public String getBody() {
    return body;
  }

  public Page setCreateTime(Timestamp createTime) {
    this.createTime = createTime;
    return this;
  }

  public Timestamp getCreateTime() {
    return createTime;
  }

  public Page setDescription(String description) {
    this.description = description;
    return this;
  }

  public String getDescription() {
    return description;
  }

  public Page setDisplayName(String displayName) {
    this.displayName = displayName;
    return this;
  }

  public String getDisplayName() {
    return displayName;
  }

  public Page setDomain(String domain) {
    this.domain = domain;
    return this;
  }

  public String getDomain() {
    return domain;
  }

  public Page setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public Page setOwnerIds(Collection<String> ownerIds) {
    this.ownerIds = ownerIds;
    return this;
  }

  public Collection<String> getOwnerIds() {
    return ownerIds;
  }

  public Page setState(State state) {
    this.state = state;
    return this;
  }

  public State getState() {
    return state;
  }

  public Page setSynonyms(Collection<String> synonyms) {
    this.synonyms = synonyms;
    return this;
  }

  public Collection<String> getSynonyms() {
    return synonyms;
  }

  public Page setUpdateTime(Timestamp updateTime) {
    this.updateTime = updateTime;
    return this;
  }

  public Timestamp getUpdateTime() {
    return updateTime;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Page that = (Page) o;
    return Objects.equals(body, that.body)
        && Objects.equals(createTime, that.createTime)
        && Objects.equals(description, that.description)
        && Objects.equals(displayName, that.displayName)
        && Objects.equals(domain, that.domain)
        && Objects.equals(name, that.name)
        && Objects.equals(ownerIds, that.ownerIds)
        && Objects.equals(state, that.state)
        && Objects.equals(synonyms, that.synonyms)
        && Objects.equals(updateTime, that.updateTime);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        body,
        createTime,
        description,
        displayName,
        domain,
        name,
        ownerIds,
        state,
        synonyms,
        updateTime);
  }

  @Override
  public String toString() {
    return new ToStringer(Page.class)
        .add("body", body)
        .add("createTime", createTime)
        .add("description", description)
        .add("displayName", displayName)
        .add("domain", domain)
        .add("name", name)
        .add("ownerIds", ownerIds)
        .add("state", state)
        .add("synonyms", synonyms)
        .add("updateTime", updateTime)
        .toString();
  }
}

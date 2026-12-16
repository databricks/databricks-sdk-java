// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * A rule in the Content Library. List omits `template`, `revision` and `release_notes`, while
 * GetContentLibraryRule always returns `template` and `revision`.
 */
@Generated
public class ContentLibraryRule {
  /** The immutable UUID identifies the authored rule. */
  @JsonProperty("content_resource_id")
  private String contentResourceId;

  /** Name shown in the library. */
  @JsonProperty("display_name")
  private String displayName;

  /**
   * MITRE ATT&CK tactics. An independent flattened list, not paired with technique IDs; use
   * `template.mitre` for the authored groupings.
   */
  @JsonProperty("mitre_tactics")
  private Collection<String> mitreTactics;

  /**
   * MITRE ATT&CK technique IDs, such as `T1078`. They are flattened independently of
   * `mitre_tactics`.
   */
  @JsonProperty("mitre_technique_ids")
  private Collection<String> mitreTechniqueIds;

  /**
   * Published MITRE ATT&CK technique names. The list is flattened independently from the authored
   * mappings and is not paired by position with `mitre_technique_ids`. Names can be present without
   * IDs. Empty when the publisher indexed no technique names.
   */
  @JsonProperty("mitre_techniques")
  private Collection<String> mitreTechniques;

  /** Resource name. Format: `content-library/rules/{content_resource_id}`. */
  @JsonProperty("name")
  private String name;

  /** Parser IDs the rule uses. Flat union of the parser IDs in `template.table_parameters`. */
  @JsonProperty("parser_ids")
  private Collection<String> parserIds;

  /**
   * Release notes for `revision`, when the publisher wrote them. Set by GetContentLibraryRule; List
   * omits it.
   */
  @JsonProperty("release_notes")
  private String releaseNotes;

  /**
   * The rule's authored name in the Content Library. A rule created from it may have a different
   * name.
   */
  @JsonProperty("resource")
  private String resource;

  /**
   * The rule's own revision in the Content Library. It goes up only when this rule's published
   * content changes. Set by GetContentLibraryRule; List omits it.
   */
  @JsonProperty("revision")
  private Long revision;

  /**
   * How the rule runs: on a schedule or on a stream. List includes this field but omits
   * `template.streaming`.
   */
  @JsonProperty("rule_type")
  private ContentLibraryRuleRuleType ruleType;

  /** Free-form severity label. Unset when no severity is provided. */
  @JsonProperty("severity")
  private String severity;

  /** Template for creating a rule. List omits it; GetContentLibraryRule always returns it. */
  @JsonProperty("template")
  private ContentLibraryRuleTemplate template;

  public ContentLibraryRule setContentResourceId(String contentResourceId) {
    this.contentResourceId = contentResourceId;
    return this;
  }

  public String getContentResourceId() {
    return contentResourceId;
  }

  public ContentLibraryRule setDisplayName(String displayName) {
    this.displayName = displayName;
    return this;
  }

  public String getDisplayName() {
    return displayName;
  }

  public ContentLibraryRule setMitreTactics(Collection<String> mitreTactics) {
    this.mitreTactics = mitreTactics;
    return this;
  }

  public Collection<String> getMitreTactics() {
    return mitreTactics;
  }

  public ContentLibraryRule setMitreTechniqueIds(Collection<String> mitreTechniqueIds) {
    this.mitreTechniqueIds = mitreTechniqueIds;
    return this;
  }

  public Collection<String> getMitreTechniqueIds() {
    return mitreTechniqueIds;
  }

  public ContentLibraryRule setMitreTechniques(Collection<String> mitreTechniques) {
    this.mitreTechniques = mitreTechniques;
    return this;
  }

  public Collection<String> getMitreTechniques() {
    return mitreTechniques;
  }

  public ContentLibraryRule setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public ContentLibraryRule setParserIds(Collection<String> parserIds) {
    this.parserIds = parserIds;
    return this;
  }

  public Collection<String> getParserIds() {
    return parserIds;
  }

  public ContentLibraryRule setReleaseNotes(String releaseNotes) {
    this.releaseNotes = releaseNotes;
    return this;
  }

  public String getReleaseNotes() {
    return releaseNotes;
  }

  public ContentLibraryRule setResource(String resource) {
    this.resource = resource;
    return this;
  }

  public String getResource() {
    return resource;
  }

  public ContentLibraryRule setRevision(Long revision) {
    this.revision = revision;
    return this;
  }

  public Long getRevision() {
    return revision;
  }

  public ContentLibraryRule setRuleType(ContentLibraryRuleRuleType ruleType) {
    this.ruleType = ruleType;
    return this;
  }

  public ContentLibraryRuleRuleType getRuleType() {
    return ruleType;
  }

  public ContentLibraryRule setSeverity(String severity) {
    this.severity = severity;
    return this;
  }

  public String getSeverity() {
    return severity;
  }

  public ContentLibraryRule setTemplate(ContentLibraryRuleTemplate template) {
    this.template = template;
    return this;
  }

  public ContentLibraryRuleTemplate getTemplate() {
    return template;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ContentLibraryRule that = (ContentLibraryRule) o;
    return Objects.equals(contentResourceId, that.contentResourceId)
        && Objects.equals(displayName, that.displayName)
        && Objects.equals(mitreTactics, that.mitreTactics)
        && Objects.equals(mitreTechniqueIds, that.mitreTechniqueIds)
        && Objects.equals(mitreTechniques, that.mitreTechniques)
        && Objects.equals(name, that.name)
        && Objects.equals(parserIds, that.parserIds)
        && Objects.equals(releaseNotes, that.releaseNotes)
        && Objects.equals(resource, that.resource)
        && Objects.equals(revision, that.revision)
        && Objects.equals(ruleType, that.ruleType)
        && Objects.equals(severity, that.severity)
        && Objects.equals(template, that.template);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        contentResourceId,
        displayName,
        mitreTactics,
        mitreTechniqueIds,
        mitreTechniques,
        name,
        parserIds,
        releaseNotes,
        resource,
        revision,
        ruleType,
        severity,
        template);
  }

  @Override
  public String toString() {
    return new ToStringer(ContentLibraryRule.class)
        .add("contentResourceId", contentResourceId)
        .add("displayName", displayName)
        .add("mitreTactics", mitreTactics)
        .add("mitreTechniqueIds", mitreTechniqueIds)
        .add("mitreTechniques", mitreTechniques)
        .add("name", name)
        .add("parserIds", parserIds)
        .add("releaseNotes", releaseNotes)
        .add("resource", resource)
        .add("revision", revision)
        .add("ruleType", ruleType)
        .add("severity", severity)
        .add("template", template)
        .toString();
  }
}

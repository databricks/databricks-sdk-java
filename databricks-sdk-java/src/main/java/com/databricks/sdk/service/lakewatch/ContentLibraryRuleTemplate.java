// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.lakewatch;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;

/**
 * Fields for creating a rule from a Content Library rule. The rule name and severity are in
 * `ContentLibraryRule.resource` and `ContentLibraryRule.severity`, respectively. Queries may
 * contain `{{table.<name>}}` placeholders.
 */
@Generated
public class ContentLibraryRuleTemplate {
  /** Free-form key/value annotations carried from the authored rule. */
  @JsonProperty("annotations")
  private Map<String, String> annotations;

  /** Scheduled detection (also known as batch detection) input. */
  @JsonProperty("batch")
  private RuleInputBatch batch;

  /**
   * Default Unity Catalog catalog of the authored rule. When unset, a client can supply it when
   * creating a rule.
   */
  @JsonProperty("catalog_name")
  private String catalogName;

  /** Free-form rule category. */
  @JsonProperty("category")
  private String category;

  /** Signal deduplication mode. */
  @JsonProperty("deduplication")
  private RuleDeduplication deduplication;

  /** Time window for deduplication, such as `1h`, `24h`, `7d`, or `automatic`. */
  @JsonProperty("deduplication_time_window")
  private String deduplicationTimeWindow;

  /** Free-form description. */
  @JsonProperty("description")
  private String description;

  /** Signal quality for this rule. */
  @JsonProperty("fidelity")
  private RuleFidelity fidelity;

  /**
   * Up to 64 MITRE ATT&CK mappings, as authored. Each mapping groups a tactic with its technique
   * and sub-technique, which the flattened `mitre_tactics` and `mitre_technique_ids` lists on
   * `ContentLibraryRule` do not keep.
   */
  @JsonProperty("mitre")
  private Collection<RuleMitreMapping> mitre;

  /** Long-form description of what this rule detects. */
  @JsonProperty("objective")
  private String objective;

  /** What to record in each signal. */
  @JsonProperty("output")
  private RuleOutput output;

  /**
   * Ordered reference URLs carried from the authored rule metadata: at most three, of up to 512
   * characters each.
   */
  @JsonProperty("references")
  private Collection<String> references;

  /**
   * Long-form operational guidance carried from the authored rule metadata, of up to 4096
   * characters. Supports Markdown; analysts and the investigation agent follow it when triaging
   * this rule's alerts.
   */
  @JsonProperty("runbook")
  private String runbook;

  /**
   * When the rule executes. Set for scheduled rules. A streaming rule carries only `enabled`, and
   * an omitted schedule means enabled.
   */
  @JsonProperty("schedule")
  private RuleSchedule schedule;

  /**
   * Default Unity Catalog schema of the authored rule. When unset, a client can supply it when
   * creating a rule.
   */
  @JsonProperty("schema_name")
  private String schemaName;

  /** Native streaming rule input: one source table filtered by one stateless row predicate. */
  @JsonProperty("streaming")
  private RuleInputStreaming streaming;

  /**
   * If set, the authored rule ships muted: its signals do not open new alerts until the given time.
   * A far-future time marks a signal-only or experimental rule. To keep a created rule muted, a
   * client must send this value to CreateRule.
   */
  @JsonProperty("suppress_until_time")
  private Timestamp suppressUntilTime;

  /** Batch-SQL table parameters this rule declares, keyed by placeholder name. */
  @JsonProperty("table_parameters")
  private Map<String, ContentLibraryTableParameter> tableParameters;

  /**
   * Time-range configuration for scheduled detections. If unset, the execution time range is
   * extended by a fixed `15m` lookback.
   */
  @JsonProperty("timerange")
  private RuleTimeRange timerange;

  public ContentLibraryRuleTemplate setAnnotations(Map<String, String> annotations) {
    this.annotations = annotations;
    return this;
  }

  public Map<String, String> getAnnotations() {
    return annotations;
  }

  public ContentLibraryRuleTemplate setBatch(RuleInputBatch batch) {
    this.batch = batch;
    return this;
  }

  public RuleInputBatch getBatch() {
    return batch;
  }

  public ContentLibraryRuleTemplate setCatalogName(String catalogName) {
    this.catalogName = catalogName;
    return this;
  }

  public String getCatalogName() {
    return catalogName;
  }

  public ContentLibraryRuleTemplate setCategory(String category) {
    this.category = category;
    return this;
  }

  public String getCategory() {
    return category;
  }

  public ContentLibraryRuleTemplate setDeduplication(RuleDeduplication deduplication) {
    this.deduplication = deduplication;
    return this;
  }

  public RuleDeduplication getDeduplication() {
    return deduplication;
  }

  public ContentLibraryRuleTemplate setDeduplicationTimeWindow(String deduplicationTimeWindow) {
    this.deduplicationTimeWindow = deduplicationTimeWindow;
    return this;
  }

  public String getDeduplicationTimeWindow() {
    return deduplicationTimeWindow;
  }

  public ContentLibraryRuleTemplate setDescription(String description) {
    this.description = description;
    return this;
  }

  public String getDescription() {
    return description;
  }

  public ContentLibraryRuleTemplate setFidelity(RuleFidelity fidelity) {
    this.fidelity = fidelity;
    return this;
  }

  public RuleFidelity getFidelity() {
    return fidelity;
  }

  public ContentLibraryRuleTemplate setMitre(Collection<RuleMitreMapping> mitre) {
    this.mitre = mitre;
    return this;
  }

  public Collection<RuleMitreMapping> getMitre() {
    return mitre;
  }

  public ContentLibraryRuleTemplate setObjective(String objective) {
    this.objective = objective;
    return this;
  }

  public String getObjective() {
    return objective;
  }

  public ContentLibraryRuleTemplate setOutput(RuleOutput output) {
    this.output = output;
    return this;
  }

  public RuleOutput getOutput() {
    return output;
  }

  public ContentLibraryRuleTemplate setReferences(Collection<String> references) {
    this.references = references;
    return this;
  }

  public Collection<String> getReferences() {
    return references;
  }

  public ContentLibraryRuleTemplate setRunbook(String runbook) {
    this.runbook = runbook;
    return this;
  }

  public String getRunbook() {
    return runbook;
  }

  public ContentLibraryRuleTemplate setSchedule(RuleSchedule schedule) {
    this.schedule = schedule;
    return this;
  }

  public RuleSchedule getSchedule() {
    return schedule;
  }

  public ContentLibraryRuleTemplate setSchemaName(String schemaName) {
    this.schemaName = schemaName;
    return this;
  }

  public String getSchemaName() {
    return schemaName;
  }

  public ContentLibraryRuleTemplate setStreaming(RuleInputStreaming streaming) {
    this.streaming = streaming;
    return this;
  }

  public RuleInputStreaming getStreaming() {
    return streaming;
  }

  public ContentLibraryRuleTemplate setSuppressUntilTime(Timestamp suppressUntilTime) {
    this.suppressUntilTime = suppressUntilTime;
    return this;
  }

  public Timestamp getSuppressUntilTime() {
    return suppressUntilTime;
  }

  public ContentLibraryRuleTemplate setTableParameters(
      Map<String, ContentLibraryTableParameter> tableParameters) {
    this.tableParameters = tableParameters;
    return this;
  }

  public Map<String, ContentLibraryTableParameter> getTableParameters() {
    return tableParameters;
  }

  public ContentLibraryRuleTemplate setTimerange(RuleTimeRange timerange) {
    this.timerange = timerange;
    return this;
  }

  public RuleTimeRange getTimerange() {
    return timerange;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ContentLibraryRuleTemplate that = (ContentLibraryRuleTemplate) o;
    return Objects.equals(annotations, that.annotations)
        && Objects.equals(batch, that.batch)
        && Objects.equals(catalogName, that.catalogName)
        && Objects.equals(category, that.category)
        && Objects.equals(deduplication, that.deduplication)
        && Objects.equals(deduplicationTimeWindow, that.deduplicationTimeWindow)
        && Objects.equals(description, that.description)
        && Objects.equals(fidelity, that.fidelity)
        && Objects.equals(mitre, that.mitre)
        && Objects.equals(objective, that.objective)
        && Objects.equals(output, that.output)
        && Objects.equals(references, that.references)
        && Objects.equals(runbook, that.runbook)
        && Objects.equals(schedule, that.schedule)
        && Objects.equals(schemaName, that.schemaName)
        && Objects.equals(streaming, that.streaming)
        && Objects.equals(suppressUntilTime, that.suppressUntilTime)
        && Objects.equals(tableParameters, that.tableParameters)
        && Objects.equals(timerange, that.timerange);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        annotations,
        batch,
        catalogName,
        category,
        deduplication,
        deduplicationTimeWindow,
        description,
        fidelity,
        mitre,
        objective,
        output,
        references,
        runbook,
        schedule,
        schemaName,
        streaming,
        suppressUntilTime,
        tableParameters,
        timerange);
  }

  @Override
  public String toString() {
    return new ToStringer(ContentLibraryRuleTemplate.class)
        .add("annotations", annotations)
        .add("batch", batch)
        .add("catalogName", catalogName)
        .add("category", category)
        .add("deduplication", deduplication)
        .add("deduplicationTimeWindow", deduplicationTimeWindow)
        .add("description", description)
        .add("fidelity", fidelity)
        .add("mitre", mitre)
        .add("objective", objective)
        .add("output", output)
        .add("references", references)
        .add("runbook", runbook)
        .add("schedule", schedule)
        .add("schemaName", schemaName)
        .add("streaming", streaming)
        .add("suppressUntilTime", suppressUntilTime)
        .add("tableParameters", tableParameters)
        .add("timerange", timerange)
        .toString();
  }
}

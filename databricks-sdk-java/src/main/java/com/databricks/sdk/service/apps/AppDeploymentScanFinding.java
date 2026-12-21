// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.apps;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * A single security scan finding for an app deployment. Findings are produced when a deployment's
 * source code is scanned, and their triage `status` is preserved across re-scans of the same
 * deployment.
 */
@Generated
public class AppDeploymentScanFinding {
  /**
   * Other IDs of the same vulnerability (for example, the GHSA for a CVE). Set only for dependency
   * findings.
   */
  @JsonProperty("aliases")
  private Collection<String> aliases;

  /** The category of the finding. Unset when the category is not recognized. */
  @JsonProperty("category")
  private ScanFindingCategory category;

  /** The CVSS base score, from 0 to 10. Set only for dependency findings with a known score. */
  @JsonProperty("cvss_score")
  private Double cvssScore;

  /**
   * The CVSS base vector the score was computed from, for example
   * `CVSS:3.1/AV:N/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`. Set only for dependency findings.
   */
  @JsonProperty("cvss_vector")
  private String cvssVector;

  /** The app-relative path of the file the finding was reported in. */
  @JsonProperty("file_path")
  private String filePath;

  /**
   * The stable ID of the finding (the last segment of `name`). Code and secret IDs are derived from
   * the rule, file and line; dependency IDs use the rule, lockfile and full versioned package URL.
   * A dependency version change creates a new finding and does not carry over triage.
   */
  @JsonProperty("finding_id")
  private String findingId;

  /**
   * The first version that fixes the vulnerability, when one is known. Set only for dependency
   * findings.
   */
  @JsonProperty("fixed_version")
  private String fixedVersion;

  /** The version of the package the app locks. Set only for dependency findings. */
  @JsonProperty("installed_version")
  private String installedVersion;

  /** The line number the finding was reported at. */
  @JsonProperty("line")
  private Long line;

  /** A human-readable description of the finding. */
  @JsonProperty("message")
  private String message;

  /**
   * The resource name of the finding, in the form
   * `apps/{app}/deployments/{deployment}/scanFindings/{finding_id}`.
   */
  @JsonProperty("name")
  private String name;

  /** The package URL of the vulnerable package. Set only for dependency findings. */
  @JsonProperty("purl")
  private String purl;

  /** The scanner rule that produced the finding. */
  @JsonProperty("rule_id")
  private String ruleId;

  /**
   * Deprecated: use `category`. Set to `SCAN_FINDING_SCANNER_TYPE_SEMGREP` only for code-analysis
   * findings; unset for other categories.
   */
  @JsonProperty("scanner_type")
  private ScanFindingScannerType scannerType;

  /**
   * The severity reported by the scanner. Unset when the scanner did not report a recognized
   * severity.
   */
  @JsonProperty("severity")
  private ScanFindingSeverity severity;

  /**
   * The triage status of the finding. This is the only client-writable field; set it to resolve or
   * ignore a finding.
   */
  @JsonProperty("status")
  private ScanFindingStatus status;

  /**
   * Whether the app's source code suppresses this finding inline, for example with a `# noscan` or
   * `# nosemgrep` comment. When suppressed findings are reported for the workspace, they're listed
   * with this set so that the suppression is visible, and their `status` can still be updated like
   * any other finding. Otherwise they aren't listed.
   */
  @JsonProperty("suppressed_in_source")
  private Boolean suppressedInSource;

  public AppDeploymentScanFinding setAliases(Collection<String> aliases) {
    this.aliases = aliases;
    return this;
  }

  public Collection<String> getAliases() {
    return aliases;
  }

  public AppDeploymentScanFinding setCategory(ScanFindingCategory category) {
    this.category = category;
    return this;
  }

  public ScanFindingCategory getCategory() {
    return category;
  }

  public AppDeploymentScanFinding setCvssScore(Double cvssScore) {
    this.cvssScore = cvssScore;
    return this;
  }

  public Double getCvssScore() {
    return cvssScore;
  }

  public AppDeploymentScanFinding setCvssVector(String cvssVector) {
    this.cvssVector = cvssVector;
    return this;
  }

  public String getCvssVector() {
    return cvssVector;
  }

  public AppDeploymentScanFinding setFilePath(String filePath) {
    this.filePath = filePath;
    return this;
  }

  public String getFilePath() {
    return filePath;
  }

  public AppDeploymentScanFinding setFindingId(String findingId) {
    this.findingId = findingId;
    return this;
  }

  public String getFindingId() {
    return findingId;
  }

  public AppDeploymentScanFinding setFixedVersion(String fixedVersion) {
    this.fixedVersion = fixedVersion;
    return this;
  }

  public String getFixedVersion() {
    return fixedVersion;
  }

  public AppDeploymentScanFinding setInstalledVersion(String installedVersion) {
    this.installedVersion = installedVersion;
    return this;
  }

  public String getInstalledVersion() {
    return installedVersion;
  }

  public AppDeploymentScanFinding setLine(Long line) {
    this.line = line;
    return this;
  }

  public Long getLine() {
    return line;
  }

  public AppDeploymentScanFinding setMessage(String message) {
    this.message = message;
    return this;
  }

  public String getMessage() {
    return message;
  }

  public AppDeploymentScanFinding setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public AppDeploymentScanFinding setPurl(String purl) {
    this.purl = purl;
    return this;
  }

  public String getPurl() {
    return purl;
  }

  public AppDeploymentScanFinding setRuleId(String ruleId) {
    this.ruleId = ruleId;
    return this;
  }

  public String getRuleId() {
    return ruleId;
  }

  public AppDeploymentScanFinding setScannerType(ScanFindingScannerType scannerType) {
    this.scannerType = scannerType;
    return this;
  }

  public ScanFindingScannerType getScannerType() {
    return scannerType;
  }

  public AppDeploymentScanFinding setSeverity(ScanFindingSeverity severity) {
    this.severity = severity;
    return this;
  }

  public ScanFindingSeverity getSeverity() {
    return severity;
  }

  public AppDeploymentScanFinding setStatus(ScanFindingStatus status) {
    this.status = status;
    return this;
  }

  public ScanFindingStatus getStatus() {
    return status;
  }

  public AppDeploymentScanFinding setSuppressedInSource(Boolean suppressedInSource) {
    this.suppressedInSource = suppressedInSource;
    return this;
  }

  public Boolean getSuppressedInSource() {
    return suppressedInSource;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    AppDeploymentScanFinding that = (AppDeploymentScanFinding) o;
    return Objects.equals(aliases, that.aliases)
        && Objects.equals(category, that.category)
        && Objects.equals(cvssScore, that.cvssScore)
        && Objects.equals(cvssVector, that.cvssVector)
        && Objects.equals(filePath, that.filePath)
        && Objects.equals(findingId, that.findingId)
        && Objects.equals(fixedVersion, that.fixedVersion)
        && Objects.equals(installedVersion, that.installedVersion)
        && Objects.equals(line, that.line)
        && Objects.equals(message, that.message)
        && Objects.equals(name, that.name)
        && Objects.equals(purl, that.purl)
        && Objects.equals(ruleId, that.ruleId)
        && Objects.equals(scannerType, that.scannerType)
        && Objects.equals(severity, that.severity)
        && Objects.equals(status, that.status)
        && Objects.equals(suppressedInSource, that.suppressedInSource);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        aliases,
        category,
        cvssScore,
        cvssVector,
        filePath,
        findingId,
        fixedVersion,
        installedVersion,
        line,
        message,
        name,
        purl,
        ruleId,
        scannerType,
        severity,
        status,
        suppressedInSource);
  }

  @Override
  public String toString() {
    return new ToStringer(AppDeploymentScanFinding.class)
        .add("aliases", aliases)
        .add("category", category)
        .add("cvssScore", cvssScore)
        .add("cvssVector", cvssVector)
        .add("filePath", filePath)
        .add("findingId", findingId)
        .add("fixedVersion", fixedVersion)
        .add("installedVersion", installedVersion)
        .add("line", line)
        .add("message", message)
        .add("name", name)
        .add("purl", purl)
        .add("ruleId", ruleId)
        .add("scannerType", scannerType)
        .add("severity", severity)
        .add("status", status)
        .add("suppressedInSource", suppressedInSource)
        .toString();
  }
}

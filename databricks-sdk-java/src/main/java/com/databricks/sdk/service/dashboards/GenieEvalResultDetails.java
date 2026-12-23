// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.dashboards;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/** Details of an evaluation result. */
@Generated
public class GenieEvalResultDetails {
  /**
   * Genie's response. In chat mode, it contains a SQL entry with the generated statement and its
   * result and/or a TEXT entry with Genie's text answer. In Agent mode and Flash, it contains a
   * TEXT entry with Genie's final answer, or the SQL entry when there is no text answer. It is
   * empty when Genie produced no response.
   */
  @JsonProperty("actual_response")
  private Collection<GenieEvalResponse> actualResponse;

  /**
   * Assessment of Genie's response against the expected answer: GOOD, BAD, or NEEDS_REVIEW when a
   * person should review it. Only meaningful once the status is DONE.
   */
  @JsonProperty("assessment")
  private GenieEvalAssessment assessment;

  /**
   * Reasons Genie's response may be incorrect.
   *
   * <p>Deterministic values (compared against the ground truth result): - EMPTY_RESULT: Genie's
   * generated SQL results were empty for this benchmark question. - RESULT_MISSING_ROWS: Genie's
   * generated SQL response is missing rows from the provided ground truth SQL. - RESULT_EXTRA_ROWS:
   * Genie's generated SQL response has more rows than the provided ground truth SQL. -
   * RESULT_MISSING_COLUMNS: Genie's generated SQL response is missing columns from the provided
   * ground truth SQL. - RESULT_EXTRA_COLUMNS: Genie's generated SQL response has more columns than
   * the provided ground truth SQL. - SINGLE_CELL_DIFFERENCE: Single value result was produced but
   * differs from ground truth result. - EMPTY_GOOD_SQL: The benchmark SQL returned an empty result.
   * - COLUMN_TYPE_DIFFERENCE: The values between the results match but the column type is
   * different.
   *
   * <p>LLM judge ratings explain the factors driving BAD results: -
   * LLM_JUDGE_MISSING_OR_INCORRECT_FILTER: Genie's generated SQL is missing a WHERE clause
   * condition or has incorrect filter logic that excludes/includes wrong data. -
   * LLM_JUDGE_INCOMPLETE_OR_PARTIAL_OUTPUT: Genie's generated SQL returns only some of the
   * requested data or columns, missing parts of what the ground truth SQL returns. -
   * LLM_JUDGE_MISINTERPRETATION_OF_USER_REQUEST: Genie's generated SQL fundamentally misunderstands
   * what the user is asking for, addressing the wrong question or goal. -
   * LLM_JUDGE_INSTRUCTION_COMPLIANCE_OR_MISSING_BUSINESS_LOGIC: Genie's generated SQL fails to
   * apply specified instructions or business logic that should be followed. -
   * LLM_JUDGE_INCORRECT_METRIC_CALCULATION: Genie's generated SQL uses incorrect logic or makes
   * wrong assumptions when calculating metrics. - LLM_JUDGE_INCORRECT_TABLE_OR_FIELD_USAGE: Genie's
   * generated SQL references wrong tables, columns, or uses fields that don't match the ground
   * truth SQL's intent. - LLM_JUDGE_INCORRECT_FUNCTION_USAGE: Genie's generated SQL uses SQL
   * functions incorrectly or inappropriately (wrong parameters, wrong function for the task, etc.).
   * - LLM_JUDGE_MISSING_OR_INCORRECT_JOIN: Genie's generated SQL is missing necessary joins between
   * tables or has incorrect join conditions/types that produce wrong results. -
   * LLM_JUDGE_MISSING_OR_INCORRECT_AGGREGATION: Genie's generated SQL is missing GROUP BY clauses
   * or has incorrect grouping that doesn't match the requested aggregation level. -
   * LLM_JUDGE_FORMATTING_ERROR: Genie's generated SQL output has incorrect formatting, ordering
   * (ORDER BY), or presentation issues that don't match expectations. - LLM_JUDGE_OTHER: LLM judge
   * identified an error that doesn't fall into other categories.
   *
   * <p>Deprecated LLM judge values (kept for backward compatibility, do not use): -
   * LLM_JUDGE_MISSING_JOIN (deprecated) - LLM_JUDGE_WRONG_FILTER (deprecated) -
   * LLM_JUDGE_WRONG_AGGREGATION (deprecated) - LLM_JUDGE_WRONG_COLUMNS (deprecated) -
   * LLM_JUDGE_SYNTAX_ERROR (deprecated) - LLM_JUDGE_SEMANTIC_ERROR (deprecated)
   */
  @JsonProperty("assessment_reasons")
  private Collection<ScoreReason> assessmentReasons;

  /** The ID of the benchmark question that was evaluated. */
  @JsonProperty("benchmark_question_id")
  private String benchmarkQuestionId;

  /**
   * The conversation Genie answered the question in, for reading the full response: list its
   * messages in chat mode, or its conversation items in Agent mode and Flash.
   */
  @JsonProperty("conversation_id")
  private String conversationId;

  /**
   * Status of this result, not of the whole run. Once DONE, the response and automatic assessment
   * are complete. In chat mode, LLM judge reasons can still be added shortly after, and a user can
   * change the assessment manually.
   */
  @JsonProperty("eval_run_status")
  private EvaluationStatusType evalRunStatus;

  /**
   * The benchmark's guidance for assessing a response, such as what a correct answer contains. Not
   * set when the benchmark has no evaluation note.
   */
  @JsonProperty("evaluation_note")
  private String evaluationNote;

  /**
   * The benchmark's expected answer: one SQL entry with the benchmark SQL and its result. Empty
   * when the benchmark has no SQL answer.
   */
  @JsonProperty("expected_response")
  private Collection<GenieEvalResponse> expectedResponse;

  /**
   * The LLM judge's explanation of its verdict. In Agent mode and Flash the verdict sets the
   * assessment. In chat mode it is advisory and does not change the assessment, and it can be added
   * shortly after the result is DONE. A manual assessment does not change it.
   */
  @JsonProperty("llm_judge_reasoning")
  private String llmJudgeReasoning;

  /**
   * Whether a user set the assessment manually. A manual assessment replaces the automatic one and
   * clears `assessment_reasons`.
   */
  @JsonProperty("manual_assessment")
  private Boolean manualAssessment;

  /** The unique identifier for the evaluation result. */
  @JsonProperty("result_id")
  private String resultId;

  /** The ID of the space the evaluation result belongs to. */
  @JsonProperty("space_id")
  private String spaceId;

  public GenieEvalResultDetails setActualResponse(Collection<GenieEvalResponse> actualResponse) {
    this.actualResponse = actualResponse;
    return this;
  }

  public Collection<GenieEvalResponse> getActualResponse() {
    return actualResponse;
  }

  public GenieEvalResultDetails setAssessment(GenieEvalAssessment assessment) {
    this.assessment = assessment;
    return this;
  }

  public GenieEvalAssessment getAssessment() {
    return assessment;
  }

  public GenieEvalResultDetails setAssessmentReasons(Collection<ScoreReason> assessmentReasons) {
    this.assessmentReasons = assessmentReasons;
    return this;
  }

  public Collection<ScoreReason> getAssessmentReasons() {
    return assessmentReasons;
  }

  public GenieEvalResultDetails setBenchmarkQuestionId(String benchmarkQuestionId) {
    this.benchmarkQuestionId = benchmarkQuestionId;
    return this;
  }

  public String getBenchmarkQuestionId() {
    return benchmarkQuestionId;
  }

  public GenieEvalResultDetails setConversationId(String conversationId) {
    this.conversationId = conversationId;
    return this;
  }

  public String getConversationId() {
    return conversationId;
  }

  public GenieEvalResultDetails setEvalRunStatus(EvaluationStatusType evalRunStatus) {
    this.evalRunStatus = evalRunStatus;
    return this;
  }

  public EvaluationStatusType getEvalRunStatus() {
    return evalRunStatus;
  }

  public GenieEvalResultDetails setEvaluationNote(String evaluationNote) {
    this.evaluationNote = evaluationNote;
    return this;
  }

  public String getEvaluationNote() {
    return evaluationNote;
  }

  public GenieEvalResultDetails setExpectedResponse(
      Collection<GenieEvalResponse> expectedResponse) {
    this.expectedResponse = expectedResponse;
    return this;
  }

  public Collection<GenieEvalResponse> getExpectedResponse() {
    return expectedResponse;
  }

  public GenieEvalResultDetails setLlmJudgeReasoning(String llmJudgeReasoning) {
    this.llmJudgeReasoning = llmJudgeReasoning;
    return this;
  }

  public String getLlmJudgeReasoning() {
    return llmJudgeReasoning;
  }

  public GenieEvalResultDetails setManualAssessment(Boolean manualAssessment) {
    this.manualAssessment = manualAssessment;
    return this;
  }

  public Boolean getManualAssessment() {
    return manualAssessment;
  }

  public GenieEvalResultDetails setResultId(String resultId) {
    this.resultId = resultId;
    return this;
  }

  public String getResultId() {
    return resultId;
  }

  public GenieEvalResultDetails setSpaceId(String spaceId) {
    this.spaceId = spaceId;
    return this;
  }

  public String getSpaceId() {
    return spaceId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    GenieEvalResultDetails that = (GenieEvalResultDetails) o;
    return Objects.equals(actualResponse, that.actualResponse)
        && Objects.equals(assessment, that.assessment)
        && Objects.equals(assessmentReasons, that.assessmentReasons)
        && Objects.equals(benchmarkQuestionId, that.benchmarkQuestionId)
        && Objects.equals(conversationId, that.conversationId)
        && Objects.equals(evalRunStatus, that.evalRunStatus)
        && Objects.equals(evaluationNote, that.evaluationNote)
        && Objects.equals(expectedResponse, that.expectedResponse)
        && Objects.equals(llmJudgeReasoning, that.llmJudgeReasoning)
        && Objects.equals(manualAssessment, that.manualAssessment)
        && Objects.equals(resultId, that.resultId)
        && Objects.equals(spaceId, that.spaceId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        actualResponse,
        assessment,
        assessmentReasons,
        benchmarkQuestionId,
        conversationId,
        evalRunStatus,
        evaluationNote,
        expectedResponse,
        llmJudgeReasoning,
        manualAssessment,
        resultId,
        spaceId);
  }

  @Override
  public String toString() {
    return new ToStringer(GenieEvalResultDetails.class)
        .add("actualResponse", actualResponse)
        .add("assessment", assessment)
        .add("assessmentReasons", assessmentReasons)
        .add("benchmarkQuestionId", benchmarkQuestionId)
        .add("conversationId", conversationId)
        .add("evalRunStatus", evalRunStatus)
        .add("evaluationNote", evaluationNote)
        .add("expectedResponse", expectedResponse)
        .add("llmJudgeReasoning", llmJudgeReasoning)
        .add("manualAssessment", manualAssessment)
        .add("resultId", resultId)
        .add("spaceId", spaceId)
        .toString();
  }
}

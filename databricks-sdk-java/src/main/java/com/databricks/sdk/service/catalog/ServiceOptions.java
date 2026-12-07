// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.catalog;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collection;
import java.util.Objects;

/**
 * LINT.IfChange(service_policy_limits) Configuration of a service policy, which evaluates requests
 * to and responses from model services, model provider services, and MCP services. Exactly one of
 * `builtin`, `custom`, or `external` is required.
 */
@Generated
public class ServiceOptions {
  /** A Databricks-provided policy. */
  @JsonProperty("builtin")
  private ServiceOptionsBuiltin builtin;

  /**
   * Conversation history made available to the policy evaluator. Supported only for policies on
   * model services and model provider services, and requires the PRE_CALL phase unless the policy
   * is external. Not supported for sensitive-data or HALLUCINATION policies.
   *
   * <p>How the window applies depends on the policy: - LLM judges (built-in and custom) evaluate
   * the windowed conversation in PRE_CALL. In POST_CALL they evaluate only the response. - External
   * policies receive the model request trimmed to the window, in both phases. - SQL and Python
   * functions receive the windowed conversation in `event.context.conversation`, in both phases.
   * The rest of `event` is not trimmed.
   *
   * <p>If unset, the entire conversation is made available, the same as an empty window.
   */
  @JsonProperty("conversation_window")
  private ServiceOptionsConversationWindow conversationWindow;

  /** A user-defined policy, such as a Unity Catalog function or an LLM judge with your prompt. */
  @JsonProperty("custom")
  private ServiceOptionsCustom custom;

  /** A policy evaluated by a partner or another external provider. */
  @JsonProperty("external")
  private ServiceOptionsExternal external;

  /** Whether policy outcomes are enforced or only recorded. */
  @JsonProperty("mode")
  private ServiceOptionsMode mode;

  /**
   * Invocation phases in which the policy runs. Required for every policy except SQL and Python
   * function policies, which always run in both PRE_CALL and POST_CALL and distinguish them with
   * `event.type`; for those, leave it unset or specify both.
   */
  @JsonProperty("phases")
  private Collection<ServiceOptionsExecutionPhase> phases;

  /**
   * Order in which policies that apply to the same invocation run, from 1 to 100. Lower ranks run
   * first on the request and last on the response. If unset, the policy runs after all ranked
   * policies on the request and before them on the response.
   */
  @JsonProperty("rank")
  private Long rank;

  /**
   * How POST_CALL policies are evaluated on streamed responses. If unset, responses use full
   * response evaluation (FULLY_BUFFERED) and do not stream. Applies when the policy and request
   * support streaming evaluation. Not supported for policies on MCP services.
   */
  @JsonProperty("stream_mode")
  private ServiceOptionsStreamMode streamMode;

  public ServiceOptions setBuiltin(ServiceOptionsBuiltin builtin) {
    this.builtin = builtin;
    return this;
  }

  public ServiceOptionsBuiltin getBuiltin() {
    return builtin;
  }

  public ServiceOptions setConversationWindow(ServiceOptionsConversationWindow conversationWindow) {
    this.conversationWindow = conversationWindow;
    return this;
  }

  public ServiceOptionsConversationWindow getConversationWindow() {
    return conversationWindow;
  }

  public ServiceOptions setCustom(ServiceOptionsCustom custom) {
    this.custom = custom;
    return this;
  }

  public ServiceOptionsCustom getCustom() {
    return custom;
  }

  public ServiceOptions setExternal(ServiceOptionsExternal external) {
    this.external = external;
    return this;
  }

  public ServiceOptionsExternal getExternal() {
    return external;
  }

  public ServiceOptions setMode(ServiceOptionsMode mode) {
    this.mode = mode;
    return this;
  }

  public ServiceOptionsMode getMode() {
    return mode;
  }

  public ServiceOptions setPhases(Collection<ServiceOptionsExecutionPhase> phases) {
    this.phases = phases;
    return this;
  }

  public Collection<ServiceOptionsExecutionPhase> getPhases() {
    return phases;
  }

  public ServiceOptions setRank(Long rank) {
    this.rank = rank;
    return this;
  }

  public Long getRank() {
    return rank;
  }

  public ServiceOptions setStreamMode(ServiceOptionsStreamMode streamMode) {
    this.streamMode = streamMode;
    return this;
  }

  public ServiceOptionsStreamMode getStreamMode() {
    return streamMode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ServiceOptions that = (ServiceOptions) o;
    return Objects.equals(builtin, that.builtin)
        && Objects.equals(conversationWindow, that.conversationWindow)
        && Objects.equals(custom, that.custom)
        && Objects.equals(external, that.external)
        && Objects.equals(mode, that.mode)
        && Objects.equals(phases, that.phases)
        && Objects.equals(rank, that.rank)
        && Objects.equals(streamMode, that.streamMode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        builtin, conversationWindow, custom, external, mode, phases, rank, streamMode);
  }

  @Override
  public String toString() {
    return new ToStringer(ServiceOptions.class)
        .add("builtin", builtin)
        .add("conversationWindow", conversationWindow)
        .add("custom", custom)
        .add("external", external)
        .add("mode", mode)
        .add("phases", phases)
        .add("rank", rank)
        .add("streamMode", streamMode)
        .toString();
  }
}

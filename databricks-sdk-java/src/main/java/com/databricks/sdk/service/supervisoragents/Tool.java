// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.supervisoragents;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class Tool {
  /** */
  @JsonProperty("app")
  private App app;

  /** A description of what the tool does. It is shown to users of the Supervisor Agent. */
  @JsonProperty("description")
  private String description;

  /** */
  @JsonProperty("genie_space")
  private GenieSpace genieSpace;

  /** Deprecated: Use tool_id instead. */
  @JsonProperty("id")
  private String id;

  /** */
  @JsonProperty("knowledge_assistant")
  private KnowledgeAssistant knowledgeAssistant;

  /**
   * The resource name of the Tool. Format: supervisor-agents/{supervisor_agent_id}/tools/{tool_id}
   * The server builds the name from the parent agent and the tool ID.
   */
  @JsonProperty("name")
  private String name;

  /** The ID of the tool. It is the last segment of `name`. */
  @JsonProperty("tool_id")
  private String toolId;

  /**
   * The type of tool to attach. It must match the spec field that is set in the same request:
   * "genie_space", "knowledge_assistant", "uc_function", "uc_connection", "app", or "volume".
   */
  @JsonProperty("tool_type")
  private String toolType;

  /** */
  @JsonProperty("uc_connection")
  private UcConnection ucConnection;

  /** */
  @JsonProperty("uc_function")
  private UcFunction ucFunction;

  /** */
  @JsonProperty("volume")
  private Volume volume;

  public Tool setApp(App app) {
    this.app = app;
    return this;
  }

  public App getApp() {
    return app;
  }

  public Tool setDescription(String description) {
    this.description = description;
    return this;
  }

  public String getDescription() {
    return description;
  }

  public Tool setGenieSpace(GenieSpace genieSpace) {
    this.genieSpace = genieSpace;
    return this;
  }

  public GenieSpace getGenieSpace() {
    return genieSpace;
  }

  public Tool setId(String id) {
    this.id = id;
    return this;
  }

  public String getId() {
    return id;
  }

  public Tool setKnowledgeAssistant(KnowledgeAssistant knowledgeAssistant) {
    this.knowledgeAssistant = knowledgeAssistant;
    return this;
  }

  public KnowledgeAssistant getKnowledgeAssistant() {
    return knowledgeAssistant;
  }

  public Tool setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public Tool setToolId(String toolId) {
    this.toolId = toolId;
    return this;
  }

  public String getToolId() {
    return toolId;
  }

  public Tool setToolType(String toolType) {
    this.toolType = toolType;
    return this;
  }

  public String getToolType() {
    return toolType;
  }

  public Tool setUcConnection(UcConnection ucConnection) {
    this.ucConnection = ucConnection;
    return this;
  }

  public UcConnection getUcConnection() {
    return ucConnection;
  }

  public Tool setUcFunction(UcFunction ucFunction) {
    this.ucFunction = ucFunction;
    return this;
  }

  public UcFunction getUcFunction() {
    return ucFunction;
  }

  public Tool setVolume(Volume volume) {
    this.volume = volume;
    return this;
  }

  public Volume getVolume() {
    return volume;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Tool that = (Tool) o;
    return Objects.equals(app, that.app)
        && Objects.equals(description, that.description)
        && Objects.equals(genieSpace, that.genieSpace)
        && Objects.equals(id, that.id)
        && Objects.equals(knowledgeAssistant, that.knowledgeAssistant)
        && Objects.equals(name, that.name)
        && Objects.equals(toolId, that.toolId)
        && Objects.equals(toolType, that.toolType)
        && Objects.equals(ucConnection, that.ucConnection)
        && Objects.equals(ucFunction, that.ucFunction)
        && Objects.equals(volume, that.volume);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        app,
        description,
        genieSpace,
        id,
        knowledgeAssistant,
        name,
        toolId,
        toolType,
        ucConnection,
        ucFunction,
        volume);
  }

  @Override
  public String toString() {
    return new ToStringer(Tool.class)
        .add("app", app)
        .add("description", description)
        .add("genieSpace", genieSpace)
        .add("id", id)
        .add("knowledgeAssistant", knowledgeAssistant)
        .add("name", name)
        .add("toolId", toolId)
        .add("toolType", toolType)
        .add("ucConnection", ucConnection)
        .add("ucFunction", ucFunction)
        .add("volume", volume)
        .toString();
  }
}

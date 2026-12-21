// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.knowledge;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.FieldMask;
import java.util.Objects;

@Generated
public class UpdatePageRequest {
  /**
   * Resource name in the form `pages/{page_id}`, where `page_id` is a server-generated UUID. Omit
   * on create; required to identify the page on update. Get and Delete also address pages by this
   * full resource name.
   */
  @JsonIgnore private String name;

  /**
   * The page to update. `name` is required in the form `pages/{page_id}`. Only fields selected by
   * `update_mask` are written.
   */
  @JsonProperty("page")
  private Page page;

  /**
   * Nonempty set of Page fields to update. Supported paths are `domain`, `display_name`, `body`,
   * `synonyms`, `description`, `state`, and `owner_ids`, without a `page.` prefix. Wildcards and
   * server-assigned fields are not supported. In REST requests, pass a comma-separated query
   * parameter, for example `update_mask=display_name,body`. There is no implicit update of all
   * fields.
   */
  @JsonIgnore
  @QueryParam("update_mask")
  private FieldMask updateMask;

  public UpdatePageRequest setName(String name) {
    this.name = name;
    return this;
  }

  public String getName() {
    return name;
  }

  public UpdatePageRequest setPage(Page page) {
    this.page = page;
    return this;
  }

  public Page getPage() {
    return page;
  }

  public UpdatePageRequest setUpdateMask(FieldMask updateMask) {
    this.updateMask = updateMask;
    return this;
  }

  public FieldMask getUpdateMask() {
    return updateMask;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    UpdatePageRequest that = (UpdatePageRequest) o;
    return Objects.equals(name, that.name)
        && Objects.equals(page, that.page)
        && Objects.equals(updateMask, that.updateMask);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, page, updateMask);
  }

  @Override
  public String toString() {
    return new ToStringer(UpdatePageRequest.class)
        .add("name", name)
        .add("page", page)
        .add("updateMask", updateMask)
        .toString();
  }
}

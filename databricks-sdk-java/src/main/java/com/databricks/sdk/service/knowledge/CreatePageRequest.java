// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.knowledge;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

@Generated
public class CreatePageRequest {
  /**
   * The page to create. `domain` and `display_name` are required; the server assigns `name`,
   * `create_time`, and `update_time`. Other fields follow the defaults and format requirements
   * documented on Page.
   */
  @JsonProperty("page")
  private Page page;

  /**
   * Optional UUIDv4 scoped to the account and caller. Retries return the current page without
   * applying retry payload changes. Every retry must pass request validation and current create
   * permissions, plus view permission on the returned page. Deletion releases the token; later
   * retries may create a new page.
   */
  @JsonIgnore
  @QueryParam("request_id")
  private String requestId;

  public CreatePageRequest setPage(Page page) {
    this.page = page;
    return this;
  }

  public Page getPage() {
    return page;
  }

  public CreatePageRequest setRequestId(String requestId) {
    this.requestId = requestId;
    return this;
  }

  public String getRequestId() {
    return requestId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CreatePageRequest that = (CreatePageRequest) o;
    return Objects.equals(page, that.page) && Objects.equals(requestId, that.requestId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(page, requestId);
  }

  @Override
  public String toString() {
    return new ToStringer(CreatePageRequest.class)
        .add("page", page)
        .add("requestId", requestId)
        .toString();
  }
}

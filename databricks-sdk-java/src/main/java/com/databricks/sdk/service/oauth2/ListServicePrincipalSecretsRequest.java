// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.oauth2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.QueryParam;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Objects;

@Generated
public class ListServicePrincipalSecretsRequest {
  /**
   * The maximum number of entries in one page of an account-wide (`-`) listing. On the account
   * endpoint, it counts secrets: omitted or zero selects the default of 100, and values above 1000
   * are reduced to 1000. On the workspace endpoint, it counts service principals scanned: omitted
   * or zero selects the default of 25, and values above 100 are reduced to 100. A negative value is
   * rejected with INVALID_PARAMETER_VALUE on both endpoints. A page may hold fewer secrets than
   * this, even none, while more pages remain. A single service principal's listing ignores it.
   */
  @JsonIgnore
  @QueryParam("page_size")
  private Long pageSize;

  /**
   * An opaque page token which was the `next_page_token` in the response of the previous request to
   * list the secrets for this service principal. Provide this token to retrieve the next page of
   * secret entries. When providing a `page_token`, all other parameters provided to the request
   * must match the previous request. To list all of the secrets for a service principal, it is
   * necessary to continue requesting pages of entries until the response contains no
   * `next_page_token`. Note that the number of entries returned must not be used to determine when
   * the listing is complete. Pagination applies only when `service_principal` is `-`. A request for
   * a single service principal rejects a page token. On the workspace endpoint, a page may hold no
   * secrets while `next_page_token` is set, because the page scans service principals and a
   * principal the caller may not list contributes nothing.
   */
  @JsonIgnore
  @QueryParam("page_token")
  private String pageToken;

  /**
   * The service principal ID. On the account endpoint, `-` lists the secrets of every service
   * principal in the account; that form is account-admin only and returns each secret with
   * service_principal_id set to its owner. On the workspace endpoint, `-` lists the secrets of the
   * service principals in the workspace that the caller may list secrets for, one page at a time,
   * and also sets service_principal_id on each secret. The caller must be a user, not the system.
   * Where the workspace listing is not enabled, the workspace endpoint rejects `-`. The workspace
   * form of `-` is in development; the per-principal form is GA.
   */
  @JsonIgnore private String servicePrincipalId;

  public ListServicePrincipalSecretsRequest setPageSize(Long pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  public Long getPageSize() {
    return pageSize;
  }

  public ListServicePrincipalSecretsRequest setPageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  public String getPageToken() {
    return pageToken;
  }

  public ListServicePrincipalSecretsRequest setServicePrincipalId(String servicePrincipalId) {
    this.servicePrincipalId = servicePrincipalId;
    return this;
  }

  public String getServicePrincipalId() {
    return servicePrincipalId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ListServicePrincipalSecretsRequest that = (ListServicePrincipalSecretsRequest) o;
    return Objects.equals(pageSize, that.pageSize)
        && Objects.equals(pageToken, that.pageToken)
        && Objects.equals(servicePrincipalId, that.servicePrincipalId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pageSize, pageToken, servicePrincipalId);
  }

  @Override
  public String toString() {
    return new ToStringer(ListServicePrincipalSecretsRequest.class)
        .add("pageSize", pageSize)
        .add("pageToken", pageToken)
        .add("servicePrincipalId", servicePrincipalId)
        .toString();
  }
}

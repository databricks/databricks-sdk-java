// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.knowledge;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * Create and manage knowledge pages — business terms and concepts organized by domain and linked to
 * tables, dashboards, notebooks, and other assets so users can discover trusted, governed
 * definitions.
 */
@Generated
public class KnowledgeAPI {
  private static final Logger LOG = LoggerFactory.getLogger(KnowledgeAPI.class);

  private final KnowledgeService impl;

  /** Regular-use constructor */
  public KnowledgeAPI(ApiClient apiClient) {
    impl = new KnowledgeImpl(apiClient);
  }

  /** Constructor for mocks */
  public KnowledgeAPI(KnowledgeService mock) {
    impl = mock;
  }

  /**
   * Create an asset link on a page. For REST, send AssetLink fields directly as the JSON request
   * body; the parent path supplies the page and category. An existing target with the same asset
   * type, scope, and resolved asset ID in that page/category returns the original link and creation
   * time.
   */
  public AssetLink createAssetLink(CreateAssetLinkRequest request) {
    return impl.createAssetLink(request);
  }

  /**
   * Create a knowledge page. Optional `request_id` makes retries idempotent while the page exists;
   * without it, retries can create duplicate drafts. For REST, send Page fields as the JSON body
   * and `request_id` as a query parameter. When page permissions are enforced, creating a published
   * page or assigning another owner requires Page Manager or Domain Admin permissions on the
   * domain, including inherited grants. Creating your own draft requires neither grant.
   *
   * <p>Errors: `INVALID_PARAMETER_VALUE` (missing `page`/`domain` or field validation), `NOT_FOUND`
   * (the referenced `domain` does not exist), `ALREADY_EXISTS` (a published page with the same
   * `domain` and `display_name` already exists), `PERMISSION_DENIED` (insufficient permissions),
   * `RESOURCE_EXHAUSTED` (rate limited), `INTERNAL_ERROR` (unexpected failure).
   */
  public Page createPage(CreatePageRequest request) {
    return impl.createPage(request);
  }

  public void deleteAssetLink(String name) {
    deleteAssetLink(new DeleteAssetLinkRequest().setName(name));
  }

  /**
   * Delete an asset link by its full resource name. Returns NOT_FOUND if the link does not exist,
   * including when it has already been deleted.
   */
  public void deleteAssetLink(DeleteAssetLinkRequest request) {
    impl.deleteAssetLink(request);
  }

  public void deletePage(String name) {
    deletePage(new DeletePageRequest().setName(name));
  }

  /**
   * Delete a knowledge page by resource name.
   *
   * <p>Returns `NOT_FOUND` if no page with the given `name` exists.
   */
  public void deletePage(DeletePageRequest request) {
    impl.deletePage(request);
  }

  public AssetLink getAssetLink(String name) {
    return getAssetLink(new GetAssetLinkRequest().setName(name));
  }

  /**
   * Get an asset link by its full resource name. Table links return the table's current FQN and
   * require access to that table. Query and Genie links return native UUIDs and require access in
   * the caller's workspace. Returns NOT_FOUND if the link is missing or its target identifier
   * cannot be resolved.
   */
  public AssetLink getAssetLink(GetAssetLinkRequest request) {
    return impl.getAssetLink(request);
  }

  public Page getPage(String name) {
    return getPage(new GetPageRequest().setName(name));
  }

  /**
   * Get a knowledge page by resource name.
   *
   * <p>Returns `NOT_FOUND` if no page with the given `name` exists.
   */
  public Page getPage(GetPageRequest request) {
    return impl.getPage(request);
  }

  /**
   * List visible knowledge pages in the account, optionally narrowed by `domain` and `state`. With
   * a domain filter, the caller must administer that domain, including through inherited grants.
   * Without a domain filter, including when filtering only by state, account-wide Manage Discover
   * or Account Admin permission is required. List returns page metadata.
   */
  public Iterable<Page> listPages(ListPagesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::listPages,
        ListPagesResponse::getPages,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Update an existing knowledge page. For REST, send Page fields directly as the JSON body and
   * supply `update_mask` as a query parameter. The resource `name` identifies the page; omitted
   * mask fields retain their stored values.
   *
   * <p>Errors: `INVALID_PARAMETER_VALUE` (field validation or a nonexistent target domain),
   * `NOT_FOUND` (the page does not exist), `ALREADY_EXISTS` (a rename or domain change would
   * collide with another published page), `PERMISSION_DENIED` (insufficient permissions),
   * `RESOURCE_EXHAUSTED`, `ABORTED`, `INTERNAL_ERROR`.
   */
  public Page updatePage(UpdatePageRequest request) {
    return impl.updatePage(request);
  }

  public KnowledgeService impl() {
    return impl;
  }
}

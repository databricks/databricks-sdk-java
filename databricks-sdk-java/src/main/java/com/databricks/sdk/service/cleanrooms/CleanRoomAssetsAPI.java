// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.cleanrooms;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * Clean room assets are data and code objects — Tables, volumes, and notebooks that are shared with
 * the clean room.
 */
@Generated
public class CleanRoomAssetsAPI {
  private static final Logger LOG = LoggerFactory.getLogger(CleanRoomAssetsAPI.class);

  private final CleanRoomAssetsService impl;

  /** Regular-use constructor */
  public CleanRoomAssetsAPI(ApiClient apiClient) {
    impl = new CleanRoomAssetsImpl(apiClient);
  }

  /** Constructor for mocks */
  public CleanRoomAssetsAPI(CleanRoomAssetsService mock) {
    impl = mock;
  }

  /**
   * Create a clean room asset —share an asset like a notebook or table into the clean room. For
   * each UC asset that is added through this method, the clean room owner must also have enough
   * privilege on the asset to consume it. The privilege must be maintained indefinitely for the
   * clean room to be able to access the asset. Typically, you should use a group as the clean room
   * owner.
   */
  public CleanRoomAsset create(CreateCleanRoomAssetRequest request) {
    return impl.create(request);
  }

  /**
   * Submit a review of the latest asset version on behalf of the caller's collaborator. The caller
   * must have the MODIFY CLEAN ROOM privilege. The review etag must match the latest version;
   * reviews of earlier versions are rejected.
   */
  public CreateCleanRoomAssetReviewResponse createCleanRoomAssetReview(
      CreateCleanRoomAssetReviewRequest request) {
    return impl.createCleanRoomAssetReview(request);
  }

  public void delete(String cleanRoomName, CleanRoomAssetAssetType assetType, String name) {
    delete(
        new DeleteCleanRoomAssetRequest()
            .setCleanRoomName(cleanRoomName)
            .setAssetType(assetType)
            .setName(name));
  }

  /** Delete a clean room asset - unshare/remove the asset from the clean room */
  public void delete(DeleteCleanRoomAssetRequest request) {
    impl.delete(request);
  }

  public CleanRoomAsset get(String cleanRoomName, CleanRoomAssetAssetType assetType, String name) {
    return get(
        new GetCleanRoomAssetRequest()
            .setCleanRoomName(cleanRoomName)
            .setAssetType(assetType)
            .setName(name));
  }

  /** Get the details of a clean room asset by its type and full name. */
  public CleanRoomAsset get(GetCleanRoomAssetRequest request) {
    return impl.get(request);
  }

  public Iterable<CleanRoomAsset> list(String cleanRoomName) {
    return list(new ListCleanRoomAssetsRequest().setCleanRoomName(cleanRoomName));
  }

  /**
   * List the assets in a clean room. Listed assets do not include their asset-type specific
   * details, such as table columns or notebook content; use the get method to retrieve them.
   */
  public Iterable<CleanRoomAsset> list(ListCleanRoomAssetsRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::list,
        ListCleanRoomAssetsResponse::getAssets,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Update a clean room asset. For example, updating the content of a notebook; changing the shared
   * partitions of a table; etc.
   */
  public CleanRoomAsset update(UpdateCleanRoomAssetRequest request) {
    return impl.update(request);
  }

  public CleanRoomAssetsService impl() {
    return impl;
  }
}

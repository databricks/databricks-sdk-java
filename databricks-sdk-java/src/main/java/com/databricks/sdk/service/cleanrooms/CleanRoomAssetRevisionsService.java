// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.cleanrooms;

import com.databricks.sdk.support.Generated;

/**
 * Clean Room Asset Revisions denote new versions of uploaded assets (e.g. notebooks) in the clean
 * room.
 *
 * <p>This is the high-level interface, that contains generated methods.
 *
 * <p>Evolving: this interface is under development. Method signatures may change.
 */
@Generated
public interface CleanRoomAssetRevisionsService {
  /**
   * Retrieve an asset as it was stored at the revision identified by the etag. The request returns
   * NOT_FOUND if the asset or etag does not exist.
   */
  CleanRoomAsset get(GetCleanRoomAssetRevisionRequest getCleanRoomAssetRevisionRequest);

  /**
   * List the stored versions of an asset, ordered from newest to oldest. Each notebook version is
   * identified by its etag, which can be used to retrieve that revision.
   */
  ListCleanRoomAssetRevisionsResponse list(
      ListCleanRoomAssetRevisionsRequest listCleanRoomAssetRevisionsRequest);
}

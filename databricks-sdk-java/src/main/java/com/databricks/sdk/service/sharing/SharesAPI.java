// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.sharing;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * A share is a container instantiated with :method:shares/create. Once created you can iteratively
 * register a collection of existing data assets defined within the metastore using
 * :method:shares/update. You can register data assets under their original name, qualified by their
 * original schema, or provide alternate exposed names.
 */
@Generated
public class SharesAPI extends SharesExtAPI {
  private static final Logger LOG = LoggerFactory.getLogger(SharesAPI.class);

  /** Regular-use constructor */
  public SharesAPI(ApiClient apiClient) {
    super(apiClient);
  }

  /** Constructor for mocks */
  public SharesAPI(SharesService mock) {
    super(mock);
  }

  /**
   * Creates a new share for data objects. Data objects can be added after creation with **update**.
   * The caller must be a metastore admin or have the **CREATE_SHARE** privilege on the metastore.
   */
  public ShareInfo create(CreateShare request) {
    return impl.create(request);
  }

  public void delete(String name) {
    delete(new DeleteShareRequest().setName(name));
  }

  /** Deletes a data object share from the metastore. The caller must be an owner of the share. */
  public void delete(DeleteShareRequest request) {
    impl.delete(request);
  }

  public ShareInfo get(String name) {
    return get(new GetShareRequest().setName(name));
  }

  /**
   * Gets a data object share from the metastore. The caller must have the USE_SHARE privilege on
   * the metastore or be the owner of the share.
   */
  public ShareInfo get(GetShareRequest request) {
    return impl.get(request);
  }

  public ListAssetGlobalDistributionStatusesResponse listAssetGlobalDistributionStatuses(
      String shareName, String cloud, String region) {
    return listAssetGlobalDistributionStatuses(
        new ListAssetGlobalDistributionStatusesRequest()
            .setShareName(shareName)
            .setCloud(cloud)
            .setRegion(region));
  }

  /**
   * Lists the global distribution status of every asset in a share for one region. Requires the
   * same privileges as GetShare.
   */
  public ListAssetGlobalDistributionStatusesResponse listAssetGlobalDistributionStatuses(
      ListAssetGlobalDistributionStatusesRequest request) {
    return impl.listAssetGlobalDistributionStatuses(request);
  }

  public ListShareGlobalDistributionRegionsResponse listShareGlobalDistributionRegions(
      String shareName) {
    return listShareGlobalDistributionRegions(
        new ListShareGlobalDistributionRegionsRequest().setShareName(shareName));
  }

  /** Lists the regions a share is distributed to. Requires the same privileges as GetShare. */
  public ListShareGlobalDistributionRegionsResponse listShareGlobalDistributionRegions(
      ListShareGlobalDistributionRegionsRequest request) {
    return impl.listShareGlobalDistributionRegions(request);
  }

  /**
   * Gets an array of data object shares from the metastore. If the caller has the USE_SHARE
   * privilege on the metastore, all shares are returned. Otherwise, only shares owned by the caller
   * are returned. There is no guarantee of a specific ordering of the elements in the array.
   */
  public Iterable<ShareInfo> listShares(SharesListRequest request) {

    if (request.getMaxResults() == null) {
      request.setMaxResults(0L);
    }
    return Paginator.newTokenPagination(
        request,
        impl::listShares,
        ListSharesResponse::getShares,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Starts an on-demand Global Distribution refresh for a share. Returns once the refresh is
   * accepted, without waiting for it to finish.
   */
  public RefreshShareGlobalDistributionResponse refreshGlobalDistribution(
      RefreshShareGlobalDistributionRequest request) {
    return impl.refreshGlobalDistribution(request);
  }

  public GetSharePermissionsResponse sharePermissions(String name) {
    return sharePermissions(new SharePermissionsRequest().setName(name));
  }

  /**
   * Gets the permissions for a data share from the metastore. The caller must have the USE_SHARE
   * privilege on the metastore or be the owner of the share.
   */
  public GetSharePermissionsResponse sharePermissions(SharePermissionsRequest request) {
    return impl.sharePermissions(request);
  }

  /**
   * Updates the share with the changes and data objects in the request. The caller must be the
   * owner of the share or a metastore admin.
   *
   * <p>When the caller is a metastore admin, only the __owner__ field can be updated.
   *
   * <p>In the case the share name is changed, **updateShare** requires that the caller is the owner
   * of the share and has the CREATE_SHARE privilege.
   *
   * <p>If there are notebook files in the share, the __storage_root__ field cannot be updated.
   *
   * <p>For each table that is added through this method, the share owner must also have **SELECT**
   * privilege on the table. This privilege must be maintained indefinitely for recipients to be
   * able to access the table. Typically, you should use a group as the share owner.
   *
   * <p>Table removals through **update** do not require additional privileges.
   */
  public ShareInfo update(UpdateShare request) {
    return impl.update(request);
  }

  /**
   * Updates the permissions for a data share in the metastore. The caller must have both the
   * USE_SHARE and SET_SHARE_PERMISSION privileges on the metastore, or be the owner of the share.
   *
   * <p>For new recipient grants, the user must also be the owner of the recipients. recipient
   * revocations do not require additional privileges.
   */
  public UpdateSharePermissionsResponse updatePermissions(UpdateSharePermissions request) {
    return impl.updatePermissions(request);
  }

  public SharesService impl() {
    return impl;
  }
}

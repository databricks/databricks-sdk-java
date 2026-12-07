// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.cleanrooms;

import com.databricks.sdk.core.ApiClient;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.Paginator;

/**
 * Clean room auto-approval rules automatically create an approval on your behalf when an asset
 * (e.g. notebook) meeting specific criteria is shared in a clean room.
 */
@Generated
public class CleanRoomAutoApprovalRulesAPI {
  private static final Logger LOG = LoggerFactory.getLogger(CleanRoomAutoApprovalRulesAPI.class);

  private final CleanRoomAutoApprovalRulesService impl;

  /** Regular-use constructor */
  public CleanRoomAutoApprovalRulesAPI(ApiClient apiClient) {
    impl = new CleanRoomAutoApprovalRulesImpl(apiClient);
  }

  /** Constructor for mocks */
  public CleanRoomAutoApprovalRulesAPI(CleanRoomAutoApprovalRulesService mock) {
    impl = mock;
  }

  /**
   * Create an auto-approval rule owned by the caller's collaborator. The caller must own the clean
   * room or have the MANAGE privilege. Auto-approval rules are not supported in packaged clean
   * rooms.
   */
  public CleanRoomAutoApprovalRule create(CreateCleanRoomAutoApprovalRuleRequest request) {
    return impl.create(request);
  }

  public void delete(String cleanRoomName, String ruleId) {
    delete(
        new DeleteCleanRoomAutoApprovalRuleRequest()
            .setCleanRoomName(cleanRoomName)
            .setRuleId(ruleId));
  }

  /**
   * Delete an auto-approval rule owned by the caller's collaborator. The caller must own the clean
   * room or have the MANAGE privilege.
   */
  public void delete(DeleteCleanRoomAutoApprovalRuleRequest request) {
    impl.delete(request);
  }

  public CleanRoomAutoApprovalRule get(String cleanRoomName, String ruleId) {
    return get(
        new GetCleanRoomAutoApprovalRuleRequest()
            .setCleanRoomName(cleanRoomName)
            .setRuleId(ruleId));
  }

  /** Get a auto-approval rule by rule ID */
  public CleanRoomAutoApprovalRule get(GetCleanRoomAutoApprovalRuleRequest request) {
    return impl.get(request);
  }

  public Iterable<CleanRoomAutoApprovalRule> list(String cleanRoomName) {
    return list(new ListCleanRoomAutoApprovalRulesRequest().setCleanRoomName(cleanRoomName));
  }

  /**
   * List the auto-approval rules owned by the caller's collaborator in the clean room, newest
   * first. Rules owned by other collaborators are not returned.
   */
  public Iterable<CleanRoomAutoApprovalRule> list(ListCleanRoomAutoApprovalRulesRequest request) {
    return Paginator.newTokenPagination(
        request,
        impl::list,
        ListCleanRoomAutoApprovalRulesResponse::getRules,
        response -> {
          String token = response.getNextPageToken();
          if (token == null || token.isEmpty()) {
            return null;
          }
          return request.setPageToken(token);
        });
  }

  /**
   * Auto-approval rules are currently immutable. This method returns NOT_IMPLEMENTED. To change a
   * rule, delete it and create a new rule.
   */
  public CleanRoomAutoApprovalRule update(UpdateCleanRoomAutoApprovalRuleRequest request) {
    return impl.update(request);
  }

  public CleanRoomAutoApprovalRulesService impl() {
    return impl;
  }
}

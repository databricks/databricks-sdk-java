// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.
package com.databricks.sdk.service.cleanrooms;

import com.databricks.sdk.support.Generated;

/**
 * Clean room auto-approval rules automatically create an approval on your behalf when an asset
 * (e.g. notebook) meeting specific criteria is shared in a clean room.
 *
 * <p>This is the high-level interface, that contains generated methods.
 *
 * <p>Evolving: this interface is under development. Method signatures may change.
 */
@Generated
public interface CleanRoomAutoApprovalRulesService {
  /**
   * Create an auto-approval rule owned by the caller's collaborator. The caller must own the clean
   * room or have the MANAGE privilege. Auto-approval rules are not supported in packaged clean
   * rooms.
   */
  CleanRoomAutoApprovalRule create(
      CreateCleanRoomAutoApprovalRuleRequest createCleanRoomAutoApprovalRuleRequest);

  /**
   * Delete an auto-approval rule owned by the caller's collaborator. The caller must own the clean
   * room or have the MANAGE privilege.
   */
  void delete(DeleteCleanRoomAutoApprovalRuleRequest deleteCleanRoomAutoApprovalRuleRequest);

  /** Get a auto-approval rule by rule ID */
  CleanRoomAutoApprovalRule get(
      GetCleanRoomAutoApprovalRuleRequest getCleanRoomAutoApprovalRuleRequest);

  /**
   * List the auto-approval rules owned by the caller's collaborator in the clean room, newest
   * first. Rules owned by other collaborators are not returned.
   */
  ListCleanRoomAutoApprovalRulesResponse list(
      ListCleanRoomAutoApprovalRulesRequest listCleanRoomAutoApprovalRulesRequest);

  /**
   * Auto-approval rules are currently immutable. This method returns NOT_IMPLEMENTED. To change a
   * rule, delete it and create a new rule.
   */
  CleanRoomAutoApprovalRule update(
      UpdateCleanRoomAutoApprovalRuleRequest updateCleanRoomAutoApprovalRuleRequest);
}

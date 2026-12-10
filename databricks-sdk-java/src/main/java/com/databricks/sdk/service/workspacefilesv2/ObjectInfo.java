// Code generated from OpenAPI specs by Databricks SDK Generator. DO NOT EDIT.

package com.databricks.sdk.service.workspacefilesv2;

import com.databricks.sdk.support.Generated;
import com.databricks.sdk.support.ToStringer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.protobuf.Timestamp;
import java.util.Objects;

/** An object in a workspace directory, as returned by ListObjects. */
@Generated
public class ObjectInfo {
  /** Time the object was created. */
  @JsonProperty("create_time")
  private Timestamp createTime;

  /** Additional metadata about the directory. Only set for objects of type `DIRECTORY`. */
  @JsonProperty("directory_info")
  private ObjectInfoDirectoryInfo directoryInfo;

  /** Unique identifier of the object. */
  @JsonProperty("object_id")
  private Long objectId;

  /** The type of the object. */
  @JsonProperty("object_type")
  private ObjectType objectType;

  /**
   * Absolute path of the object, for example `/Users/user@example.com/project/notebook`. Starts
   * with `/Workspace` when `parent` does.
   */
  @JsonProperty("path")
  private String path;

  /** Time the object was last changed, including a content change, rename, or move. */
  @JsonProperty("update_time")
  private Timestamp updateTime;

  public ObjectInfo setCreateTime(Timestamp createTime) {
    this.createTime = createTime;
    return this;
  }

  public Timestamp getCreateTime() {
    return createTime;
  }

  public ObjectInfo setDirectoryInfo(ObjectInfoDirectoryInfo directoryInfo) {
    this.directoryInfo = directoryInfo;
    return this;
  }

  public ObjectInfoDirectoryInfo getDirectoryInfo() {
    return directoryInfo;
  }

  public ObjectInfo setObjectId(Long objectId) {
    this.objectId = objectId;
    return this;
  }

  public Long getObjectId() {
    return objectId;
  }

  public ObjectInfo setObjectType(ObjectType objectType) {
    this.objectType = objectType;
    return this;
  }

  public ObjectType getObjectType() {
    return objectType;
  }

  public ObjectInfo setPath(String path) {
    this.path = path;
    return this;
  }

  public String getPath() {
    return path;
  }

  public ObjectInfo setUpdateTime(Timestamp updateTime) {
    this.updateTime = updateTime;
    return this;
  }

  public Timestamp getUpdateTime() {
    return updateTime;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ObjectInfo that = (ObjectInfo) o;
    return Objects.equals(createTime, that.createTime)
        && Objects.equals(directoryInfo, that.directoryInfo)
        && Objects.equals(objectId, that.objectId)
        && Objects.equals(objectType, that.objectType)
        && Objects.equals(path, that.path)
        && Objects.equals(updateTime, that.updateTime);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createTime, directoryInfo, objectId, objectType, path, updateTime);
  }

  @Override
  public String toString() {
    return new ToStringer(ObjectInfo.class)
        .add("createTime", createTime)
        .add("directoryInfo", directoryInfo)
        .add("objectId", objectId)
        .add("objectType", objectType)
        .add("path", path)
        .add("updateTime", updateTime)
        .toString();
  }
}

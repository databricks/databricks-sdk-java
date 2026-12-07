package com.databricks.sdk.mixin;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * How an upload is sent to one endpoint, and the policy that picks it. The policy's defaults are
 * internal tunables.
 *
 * <p>A multipart upload opens a session with parts of {@link #partSize} bytes on up to {@link
 * #parallelism} threads, and asks for their presigned URLs {@link #batchSize} at a time. Otherwise
 * the whole file goes in one PUT.
 */
final class FilesExtUploadPlan {
  private static final int MIB = 1024 * 1024;

  /** The part size for data of unknown size. */
  static final int DEFAULT_PART_SIZE = 10 * MIB;

  /**
   * The part sizes the policy picks from: the smallest giving at most {@link #TARGET_PART_COUNT}
   * parts. A part is held in one byte array, which can't reach 2 GiB, so the largest part is 1 GiB.
   */
  static final List<Integer> PART_SIZE_OPTIONS =
      Collections.unmodifiableList(
          Arrays.asList(10 * MIB, 20 * MIB, 50 * MIB, 100 * MIB, 200 * MIB, 500 * MIB, 1024 * MIB));

  /** The largest part, picked or given; see {@link #PART_SIZE_OPTIONS}. */
  static final int MAX_PART_SIZE = 1024 * MIB;

  /** Data smaller than this goes in a single shot. A one-pass stream is read this far ahead. */
  static final int MIN_MULTIPART_SIZE = 50 * MIB;

  /** How many presigned part URLs to ask for at a time when the size is unknown. */
  static final int DEFAULT_BATCH_SIZE = 1;

  static final int DEFAULT_PARALLELISM = 10;

  /** The most bytes of parts the default parallelism holds at once; see {@code FilesExt}. */
  static final long MAX_DEFAULT_BYTES_IN_FLIGHT = 1024L * MIB;

  static final int TARGET_PART_COUNT = 100;

  /** What an endpoint client can take, as the planning sees it. */
  interface UploadCapabilities {
    boolean supportsMultipart();

    boolean supportsSingleShot();

    /** The largest single-request upload, or null for no limit. */
    Long maxSingleShotSizeOrNull();

    /** The largest part, or null for no limit. */
    Long maxPartSizeOrNull();
  }

  /** The part size and presigned-URL batch size for data of a given size. */
  static final class PartSizing {
    final int partSize;
    final int batchSize;

    PartSizing(int partSize, int batchSize) {
      this.partSize = partSize;
      this.batchSize = batchSize;
    }
  }

  final boolean multipart;
  final int partSize;
  final int parallelism;
  final int batchSize;

  FilesExtUploadPlan(boolean multipart, int partSize, int parallelism, int batchSize) {
    this.multipart = multipart;
    this.partSize = partSize;
    this.parallelism = parallelism;
    this.batchSize = batchSize;
  }

  /**
   * The part size: the one given, or the smallest option that gives at most {@link
   * #TARGET_PART_COUNT} parts (the largest if none does), or {@link #DEFAULT_PART_SIZE} for data of
   * unknown size. The batch size is the square root of the part count, rounded up, or {@link
   * #DEFAULT_BATCH_SIZE} for data of unknown size.
   *
   * @throws IllegalArgumentException if the given part size is not positive or exceeds {@link
   *     #MAX_PART_SIZE}
   */
  static PartSizing partSizing(Long sizeOrNull, Integer partSizeOrNull) {
    int partSize;
    if (partSizeOrNull != null) {
      if (partSizeOrNull <= 0) {
        throw new IllegalArgumentException("Part size " + partSizeOrNull + " must be positive.");
      }
      if (partSizeOrNull > MAX_PART_SIZE) {
        throw new IllegalArgumentException(
            "Part size "
                + partSizeOrNull
                + " exceeds maximum allowed size "
                + MAX_PART_SIZE
                + " bytes.");
      }
      partSize = partSizeOrNull;
    } else if (sizeOrNull != null) {
      partSize = MAX_PART_SIZE;
      for (int option : PART_SIZE_OPTIONS) {
        if (partCount(sizeOrNull, option) <= TARGET_PART_COUNT) {
          partSize = option;
          break;
        }
      }
    } else {
      partSize = DEFAULT_PART_SIZE;
    }
    int batchSize =
        sizeOrNull == null
            ? DEFAULT_BATCH_SIZE
            : (int) Math.ceil(Math.sqrt((double) partCount(sizeOrNull, partSize)));
    return new PartSizing(partSize, batchSize);
  }

  static long partCount(long size, int partSize) {
    return (size + partSize - 1) / partSize;
  }

  /**
   * The plan for this data on this client, or null if the client can't take it: a single shot on a
   * client without one, or data of known size over the client's single-request limit.
   *
   * <p>A single shot below {@code minMultipartSize}, for empty data (a multipart upload needs a
   * part), or when the client has no multipart; the part size capped at the client's. Data of
   * unknown size goes multipart, so a one-pass stream is read ahead first: a short one then knows
   * its size.
   */
  static FilesExtUploadPlan plan(
      Long sizeOrNull,
      UploadCapabilities client,
      boolean useParallel,
      Integer parallelismOrNull,
      int partSize,
      int batchSize,
      int minMultipartSize) {
    boolean small = sizeOrNull != null && sizeOrNull < Math.max(minMultipartSize, 1);
    if (small || !client.supportsMultipart()) {
      Long limit = client.maxSingleShotSizeOrNull();
      if (!client.supportsSingleShot()
          || (limit != null && sizeOrNull != null && sizeOrNull > limit)) {
        return null;
      }
      return new FilesExtUploadPlan(false, partSize, 1, 1);
    }
    Long maxPartSize = client.maxPartSizeOrNull();
    if (maxPartSize != null && maxPartSize < partSize) {
      partSize = maxPartSize.intValue();
    }
    if (useParallel) {
      return new FilesExtUploadPlan(
          true,
          partSize,
          parallelismOrNull == null || parallelismOrNull == 0 ? 1 : parallelismOrNull,
          1);
    }
    return new FilesExtUploadPlan(true, partSize, 1, batchSize);
  }
}

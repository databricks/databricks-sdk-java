package com.databricks.sdk.mixin;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.mixin.FilesExtUploadPlan.PartSizing;
import com.databricks.sdk.mixin.FilesExtUploadPlan.UploadCapabilities;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/** The upload planning and part-size policy. */
public class FilesExtUploadPlanTest {
  private static final long MIB = 1024 * 1024;
  private static final long GIB = 1024 * MIB;

  @ParameterizedTest(name = "{0}")
  @CsvSource({
    // name, size, min multipart size, single shot, multipart, max part, max single shot,
    // parallel, then the plan (multipart, part size, parallelism) or "none"
    "small, 5, 10, true, true, , , false, false/4/1",
    "small without single shot, 5, 10, false, true, , , false, none",
    "at the threshold, 10, 10, true, true, , , false, true/4/1",
    "empty, 0, 0, true, true, , , true, false/4/1",
    "no multipart, 100, 10, true, false, , , true, false/4/1",
    "sequential, 100, 10, true, true, , , false, true/4/1",
    "parallel, 100, 10, true, true, , , true, true/4/3",
    "capped part size, 100, 10, true, true, 2, , true, true/2/3",
    "single shot at limit, 100, 10, true, false, , 100, false, false/4/1",
    "single shot over limit, 100, 10, true, false, , 99, false, none"
  })
  void plan(
      String name,
      long size,
      int minMultipartSize,
      boolean singleShot,
      boolean multipart,
      Long maxPartSize,
      Long maxSingleShotSize,
      boolean parallel,
      String expected) {
    FilesExtUploadPlan plan =
        FilesExtUploadPlan.plan(
            size,
            client(singleShot, multipart, maxPartSize, maxSingleShotSize),
            parallel,
            3,
            4,
            1,
            minMultipartSize);

    assertEquals(
        expected,
        plan == null ? "none" : plan.multipart + "/" + plan.partSize + "/" + plan.parallelism);
  }

  @Test
  void plan_sendsAOnePassStreamOfUnknownSizeMultipart() throws IOException {
    FilesExtUploadData data = FilesExtUploadData.fromStream(new ByteArrayInputStream(new byte[5]));
    UploadCapabilities client = client(true, true, null, null);

    assertTrue(FilesExtUploadPlan.plan(data.sizeOrNull(), client, false, 3, 4, 1, 10).multipart);
    data.readAhead(10);
    assertFalse(FilesExtUploadPlan.plan(data.sizeOrNull(), client, false, 3, 4, 1, 10).multipart);
  }

  @Test
  void plan_unknownSizeWithASingleShotLimit_staysMultipart() {
    UploadCapabilities client = client(true, true, null, 100L);

    assertTrue(FilesExtUploadPlan.plan(null, client, false, 3, 4, 1, 10).multipart);
  }

  @Test
  void plan_sequentialUsesTheBatchSize_parallelAsksForOneUrlAtATime() {
    UploadCapabilities client = client(true, true, null, null);

    assertEquals(5, FilesExtUploadPlan.plan(100L, client, false, 3, 4, 5, 10).batchSize);
    assertEquals(1, FilesExtUploadPlan.plan(100L, client, true, 3, 4, 5, 10).batchSize);
  }

  @Test
  void plan_parallelismZeroOrUnset_isOne() {
    UploadCapabilities client = client(true, true, null, null);

    assertEquals(1, FilesExtUploadPlan.plan(100L, client, true, 0, 4, 1, 10).parallelism);
    assertEquals(1, FilesExtUploadPlan.plan(100L, client, true, null, 4, 1, 10).parallelism);
  }

  @ParameterizedTest(name = "{0} bytes -> {1} byte parts, batch {2}")
  @CsvSource({
    // At most 100 parts with the smallest option; the batch is ceil(sqrt(parts)).
    "1, 10485760, 1",
    "1048576000, 10485760, 10",
    "1048576001, 20971520, 8",
    "107374182400, 1073741824, 10",
    // Over 100 GiB, Java stays at its 1 GiB maximum: a 1 TiB file is 1,024 parts.
    "1099511627776, 1073741824, 32",
    "0, 10485760, 0"
  })
  void partSizing_picksTheSmallestOptionWithAtMost100Parts(long size, int partSize, int batch) {
    PartSizing sizing = FilesExtUploadPlan.partSizing(size, null);

    assertEquals(partSize, sizing.partSize);
    assertEquals(batch, sizing.batchSize);
  }

  @Test
  void partSizing_aTebibyte_plans1024PartsOf1GiB() {
    PartSizing sizing = FilesExtUploadPlan.partSizing(1024 * GIB, null);

    assertEquals(GIB, sizing.partSize);
    assertEquals(1024, FilesExtUploadPlan.partCount(1024 * GIB, sizing.partSize));
  }

  @Test
  void partSizing_unknownSize_usesTheDefaults() {
    PartSizing sizing = FilesExtUploadPlan.partSizing(null, null);

    assertEquals(10 * MIB, sizing.partSize);
    assertEquals(1, sizing.batchSize);
  }

  @Test
  void partSizing_aGivenPartSize_isUsedAsIs() {
    PartSizing sizing = FilesExtUploadPlan.partSizing(1000L, 7);

    assertEquals(7, sizing.partSize);
    assertEquals(12, sizing.batchSize);
    assertEquals(GIB, FilesExtUploadPlan.partSizing(null, (int) GIB).partSize);
  }

  @ParameterizedTest
  @ValueSource(ints = {1073741825, Integer.MAX_VALUE, 0, -1})
  void partSizing_rejectsAPartSizeOver1GiBOrNotPositive(int partSize) {
    assertThrows(
        IllegalArgumentException.class, () -> FilesExtUploadPlan.partSizing(100L, partSize));
  }

  @Test
  void partSizeOptions_endAtTheMaximum() {
    assertEquals(
        FilesExtUploadPlan.MAX_PART_SIZE,
        (int)
            FilesExtUploadPlan.PART_SIZE_OPTIONS.get(
                FilesExtUploadPlan.PART_SIZE_OPTIONS.size() - 1));
  }

  private static UploadCapabilities client(
      boolean singleShot, boolean multipart, Long maxPartSize, Long maxSingleShotSize) {
    return new UploadCapabilities() {
      @Override
      public boolean supportsMultipart() {
        return multipart;
      }

      @Override
      public boolean supportsSingleShot() {
        return singleShot;
      }

      @Override
      public Long maxSingleShotSizeOrNull() {
        return maxSingleShotSize;
      }

      @Override
      public Long maxPartSizeOrNull() {
        return maxPartSize;
      }
    };
  }
}

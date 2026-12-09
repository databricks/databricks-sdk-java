package com.databricks.sdk.mixin;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.PosixFilePermission;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** The download destination. */
public class FilesExtDownloadDestinationTest {
  @TempDir Path tempDir;

  private static byte[] bytes(String s) {
    return s.getBytes(UTF_8);
  }

  private List<String> names() throws IOException {
    try (Stream<Path> files = Files.list(tempDir)) {
      return files.map(p -> p.getFileName().toString()).sorted().collect(Collectors.toList());
    }
  }

  @Test
  void aNewDestination_isWrittenToATempFileNextToIt_andMovedIntoPlace() throws IOException {
    Path destination = tempDir.resolve("out.bin");
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, 6L);
    Path temp = target.tempOrNull();
    assertNotNull(temp);
    assertEquals(tempDir, temp.getParent());
    assertTrue(temp.getFileName().toString().matches("\\.download-[0-9a-f]{16}"));
    assertEquals(6, Files.size(temp));

    // Ranges at any offset, in any order.
    target.writeAt(4, bytes("ef"), 2);
    target.writeAt(0, bytes("ab"), 2);
    target.writeAt(2, bytes("cdXX"), 2);
    assertFalse(Files.exists(destination));
    target.finish();

    assertArrayEquals(bytes("abcdef"), Files.readAllBytes(destination));
    assertEquals(Arrays.asList("out.bin"), names());
  }

  @Test
  void anEmptyDownload_toANewDestination_createsAnEmptyFile() throws IOException {
    Path destination = tempDir.resolve("out.bin");
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, null);

    target.finish();

    assertEquals(0, Files.size(destination));
    assertEquals(Arrays.asList("out.bin"), names());
  }

  @Test
  void theTempFile_getsThePermissionsOfANewFile() throws IOException {
    assumeTrue(tempDir.getFileSystem().supportedFileAttributeViews().contains("posix"));
    Set<PosixFilePermission> newFile =
        Files.getPosixFilePermissions(Files.createFile(tempDir.resolve("reference")));
    Path destination = tempDir.resolve("out.bin");
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, 3L);

    target.finish();

    assertEquals(newFile, Files.getPosixFilePermissions(destination));
    assertEquals(3, Files.size(destination));
  }

  @Test
  void discard_removesTheTempFile() throws IOException {
    FilesExtDownloadDestination target =
        FilesExtDownloadDestination.create(tempDir.resolve("out.bin"), null);
    target.writeAt(0, bytes("ab"), 2);

    target.discard();

    assertEquals(Arrays.asList(), names());
  }

  @Test
  void aDirectory_fails_andLeavesNothingBehind() throws IOException {
    Path destination = Files.createDirectory(tempDir.resolve("downloads"));
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, 3L);

    assertThrows(IOException.class, target::finish);
    target.discard();

    assertEquals(Arrays.asList("downloads"), names());
    try (Stream<Path> inside = Files.list(destination)) {
      assertEquals(0, inside.count());
    }
  }

  @Test
  void aDirectoryCreatedDuringTheDownload_isNotReplaced() throws IOException {
    Path destination = tempDir.resolve("out.bin");
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, null);
    target.writeAt(0, bytes("ab"), 2);
    Files.createDirectory(destination);

    assertThrows(IOException.class, target::finish);
    target.discard();

    assertTrue(Files.isDirectory(destination));
    assertEquals(Arrays.asList("out.bin"), names());
  }

  @Test
  void anExistingFile_isWrittenInPlace() throws IOException {
    Path destination = Files.write(tempDir.resolve("out.bin"), bytes("old content"));
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, null);
    assertNull(target.tempOrNull());

    target.writeAt(0, bytes("ab"), 2);
    target.writeAt(2, bytes("cd"), 2);
    target.finish();

    assertArrayEquals(bytes("abcd"), Files.readAllBytes(destination));
    assertEquals(Arrays.asList("out.bin"), names());
  }

  @Test
  void anExistingFile_takesRangesAtAnyOffset_atItsNewSize() throws IOException {
    Path destination = Files.write(tempDir.resolve("out.bin"), bytes("old content"));
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, 4L);

    target.writeAt(2, bytes("cd"), 2);
    target.writeAt(0, bytes("ab"), 2);
    target.finish();

    assertArrayEquals(bytes("abcd"), Files.readAllBytes(destination));
  }

  @Test
  void anExistingFile_isLeftAsItWas_withoutAnyData() throws IOException {
    Path destination = Files.write(tempDir.resolve("out.bin"), bytes("old content"));
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, 4L);

    target.discard();

    assertArrayEquals(bytes("old content"), Files.readAllBytes(destination));
  }

  @Test
  void anExistingFile_isEmptied_byAnEmptyDownload() throws IOException {
    Path destination = Files.write(tempDir.resolve("out.bin"), bytes("old content"));
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, null);

    target.finish();

    assertEquals(0, Files.size(destination));
  }

  @Test
  void aSymlink_isWrittenThrough() throws IOException {
    Path real = Files.write(tempDir.resolve("real.bin"), bytes("old"));
    Path link = Files.createSymbolicLink(tempDir.resolve("link.bin"), real);
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(link, null);

    target.writeAt(0, bytes("new"), 3);
    target.finish();

    assertTrue(Files.isSymbolicLink(link));
    assertArrayEquals(bytes("new"), Files.readAllBytes(real));
  }

  @Test
  void aBrokenSymlink_createsItsTarget() throws IOException {
    Path real = tempDir.resolve("real.bin");
    Path link = Files.createSymbolicLink(tempDir.resolve("link.bin"), real);
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(link, null);

    target.writeAt(0, bytes("new"), 3);
    target.finish();

    assertTrue(Files.isSymbolicLink(link));
    assertArrayEquals(bytes("new"), Files.readAllBytes(real));
  }

  @Test
  void aDevice_isWrittenInOrder() throws IOException {
    Path devNull = Paths.get("/dev/null");
    assumeTrue(Files.exists(devNull));
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(devNull, null);

    target.writeAt(0, bytes("ab"), 2);
    target.writeAt(2, bytes("cd"), 2);
    assertThrows(IOException.class, () -> target.writeAt(0, bytes("ab"), 2));
    target.finish();
  }

  @Test
  void takesRanges_forANewOrRegularFile() throws IOException {
    Path existing = Files.write(tempDir.resolve("existing.bin"), bytes("x"));

    assertTrue(FilesExtDownloadDestination.takesRanges(tempDir.resolve("new.bin")));
    assertTrue(FilesExtDownloadDestination.takesRanges(existing));
    assertTrue(
        FilesExtDownloadDestination.takesRanges(
            Files.createSymbolicLink(tempDir.resolve("link.bin"), existing)));
  }

  @Test
  void takesNoRanges_forAPipeOrADevice() throws IOException, InterruptedException {
    Path devNull = Paths.get("/dev/null");
    assumeTrue(Files.exists(devNull));
    assertFalse(FilesExtDownloadDestination.takesRanges(devNull));
    Path pipe = tempDir.resolve("pipe");
    Process mkfifo = new ProcessBuilder("mkfifo", pipe.toString()).start();
    assumeTrue(mkfifo.waitFor() == 0);

    assertFalse(FilesExtDownloadDestination.takesRanges(pipe));
  }

  @Test
  void anInterruptedWriter_doesNotCloseTheFile() throws IOException {
    Path destination = tempDir.resolve("out.bin");
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, 4L);
    target.writeAt(0, bytes("ab"), 2);
    Thread.currentThread().interrupt();
    try {
      target.writeAt(2, bytes("cd"), 2);
    } finally {
      assertTrue(Thread.interrupted());
    }
    target.finish();

    assertArrayEquals(bytes("abcd"), Files.readAllBytes(destination));
  }

  @Test
  void aBrokenSymlink_takesRangesAtAnyOffset_atTheKnownSize() throws IOException {
    Path real = tempDir.resolve("real.bin");
    Path link = Files.createSymbolicLink(tempDir.resolve("link.bin"), real);
    assertTrue(FilesExtDownloadDestination.takesRanges(link));
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(link, 4L);

    target.writeAt(2, bytes("cd"), 2);
    target.writeAt(0, bytes("ab"), 2);
    target.finish();

    assertTrue(Files.isSymbolicLink(link));
    assertArrayEquals(bytes("abcd"), Files.readAllBytes(real));
  }

  @Test
  void anExistingWriteOnlyFile_takesNoRanges_andIsOverwrittenInOrder() throws IOException {
    assumeTrue(tempDir.getFileSystem().supportedFileAttributeViews().contains("posix"));
    Path destination = Files.write(tempDir.resolve("out.bin"), bytes("old content"));
    Files.setPosixFilePermissions(destination, EnumSet.of(PosixFilePermission.OWNER_WRITE));
    assumeTrue(!Files.isReadable(destination), "running as a user that reads any file");
    assertFalse(FilesExtDownloadDestination.takesRanges(destination));
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, null);

    target.writeAt(0, bytes("ab"), 2);
    target.writeAt(2, bytes("cd"), 2);
    target.finish();

    Files.setPosixFilePermissions(
        destination, EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE));
    assertArrayEquals(bytes("abcd"), Files.readAllBytes(destination));
  }

  @Test
  void anExistingFile_keepsItsModeAndHardLinks() throws IOException {
    assumeTrue(tempDir.getFileSystem().supportedFileAttributeViews().contains("posix"));
    Path destination = Files.write(tempDir.resolve("out.bin"), bytes("old"));
    Path hardLink = Files.createLink(tempDir.resolve("hard.bin"), destination);
    Set<PosixFilePermission> mode =
        EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE);
    Files.setPosixFilePermissions(destination, mode);
    FilesExtDownloadDestination target = FilesExtDownloadDestination.create(destination, 3L);

    target.writeAt(0, bytes("new"), 3);
    target.finish();

    assertEquals(mode, Files.getPosixFilePermissions(destination));
    assertArrayEquals(bytes("new"), Files.readAllBytes(hardLink));
  }
}

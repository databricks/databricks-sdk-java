package com.databricks.sdk.mixin;

import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.SecureRandom;

/**
 * Where {@code downloadTo} writes.
 *
 * <p>A new destination gets a temp file next to it, moved into place once the download finishes, so
 * a failed download leaves nothing behind. An existing one is written in place, as opening it for
 * writing would: through a symlink, keeping its permissions, owner and links, and into a pipe or a
 * device.
 *
 * <p>Writes go through {@link RandomAccessFile} or a {@link FileOutputStream}, which an interrupt
 * of the writing thread does not close, unlike a {@code FileChannel}.
 */
final class FilesExtDownloadDestination implements FilesExtDownload.RangeSink {
  private static final Logger LOG = LoggerFactory.getLogger(FilesExtDownloadDestination.class);

  static final String TEMP_PREFIX = ".download-";

  private static final SecureRandom RANDOM = new SecureRandom();

  private final Path destination;
  private final Path tempOrNull;
  private final Long sizeOrNull;
  private final Object lock = new Object();
  private RandomAccessFile file;
  private OutputStream stream;
  private long position;

  private FilesExtDownloadDestination(Path destination, Path tempOrNull, Long sizeOrNull) {
    this.destination = destination;
    this.tempOrNull = tempOrNull;
    this.sizeOrNull = sizeOrNull;
  }

  /**
   * For a known size, the file is given that length first, so that ranges can be written at any
   * offset.
   */
  static FilesExtDownloadDestination create(Path destination, Long sizeOrNull) throws IOException {
    // Not following links, so that a broken symlink is written through rather than replaced.
    if (Files.exists(destination, LinkOption.NOFOLLOW_LINKS)) {
      return new FilesExtDownloadDestination(destination, null, sizeOrNull);
    }
    Path directory = destination.toAbsolutePath().getParent();
    if (directory == null) {
      throw new NoSuchFileException(destination.toString(), null, "has no parent directory");
    }
    Path temp;
    while (true) {
      temp = directory.resolve(TEMP_PREFIX + randomHex());
      try {
        // Mode 0666 less the process umask, as a file the user creates gets.
        Files.createFile(temp);
        break;
      } catch (FileAlreadyExistsException e) {
        // Taken: try another name.
      }
    }
    if (sizeOrNull != null) {
      try (RandomAccessFile f = new RandomAccessFile(temp.toFile(), "rw")) {
        f.setLength(sizeOrNull);
      } catch (IOException | RuntimeException e) {
        try {
          Files.deleteIfExists(temp);
        } catch (IOException cleanup) {
          e.addSuppressed(cleanup);
        }
        throw e;
      }
    }
    return new FilesExtDownloadDestination(destination, temp, null);
  }

  private static String randomHex() {
    return String.format("%016x", RANDOM.nextLong());
  }

  /**
   * Whether ranges can be written at any offset: a new file, or a regular one after following
   * symlinks. A file that can only be written, not read, is written in order, as seeking writes
   * need both.
   */
  static boolean takesRanges(Path destination) throws IOException {
    try {
      return Files.readAttributes(destination, BasicFileAttributes.class).isRegularFile()
          && Files.isReadable(destination);
    } catch (NoSuchFileException e) {
      return true;
    }
  }

  /** The temp file the download is written to, or null for an existing destination. */
  Path tempOrNull() {
    return tempOrNull;
  }

  @Override
  public void writeAt(long offset, byte[] data, int length) throws IOException {
    synchronized (lock) {
      if (file == null && stream == null) {
        open();
      }
      if (stream != null) {
        // Only ranges seek, and a destination that is not a regular file gets no ranges.
        if (offset != position) {
          throw new IOException(destination + " can only be written in order");
        }
        stream.write(data, 0, length);
      } else {
        if (offset != position) {
          file.seek(offset);
        }
        file.write(data, 0, length);
      }
      position = offset + length;
    }
  }

  /** Opened on the first byte, so a download that fails before any data leaves a file as it was. */
  private void open() throws IOException {
    if (tempOrNull != null) {
      file = new RandomAccessFile(tempOrNull.toFile(), "rw");
      return;
    }
    if (!takesRanges(destination)) {
      // A pipe, a device, or a file only writable: in order, as opening it for writing would.
      stream = new FileOutputStream(destination.toFile());
      return;
    }
    // Following a broken symlink creates its target, as opening it for writing would.
    file = new RandomAccessFile(destination.toFile(), "rw");
    // Emptied first, as opening it for writing would.
    file.setLength(0);
    if (sizeOrNull != null) {
      file.setLength(sizeOrNull);
    }
  }

  private void closeFile() throws IOException {
    try {
      if (file != null) {
        file.close();
      }
      if (stream != null) {
        stream.close();
      }
    } finally {
      file = null;
      stream = null;
    }
  }

  /** Closes the file, and moves a temp file into place. */
  void finish() throws IOException {
    synchronized (lock) {
      if (file == null && stream == null && tempOrNull == null) {
        // An empty download still empties an existing file.
        open();
      }
      closeFile();
    }
    if (tempOrNull != null) {
      // An atomic rename: it fails for a directory, and replaces a file atomically.
      // The temp file is next to the destination, so only a mount point there can refuse it.
      Files.move(tempOrNull, destination, StandardCopyOption.ATOMIC_MOVE);
    }
  }

  /**
   * After a failure: a temp file is removed, and an existing destination keeps what was written.
   * Never throws, so that the transfer's own failure surfaces.
   */
  void discard() {
    synchronized (lock) {
      try {
        closeFile();
      } catch (IOException e) {
        LOG.debug("Closing {} failed: {}", destination, e.toString());
      }
    }
    if (tempOrNull != null) {
      try {
        Files.deleteIfExists(tempOrNull);
      } catch (IOException e) {
        LOG.warn("Removing the temp file {} failed: {}", tempOrNull, e.toString());
      }
    }
  }
}

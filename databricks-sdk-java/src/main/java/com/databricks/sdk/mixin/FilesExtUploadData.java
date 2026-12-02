package com.databricks.sdk.mixin;

import com.databricks.sdk.mixin.FilesExtRetry.SourceReadFailed;
import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;

/**
 * The bytes being uploaded, and whether they can be sent again from the start. They come from a
 * file, a seekable channel (uploaded from its position when given), or a one-pass stream.
 *
 * <p>A one-pass stream keeps every byte read until the upload is committed, so the next endpoint
 * can be sent the same bytes. A multipart upload limits that to the first part.
 *
 * <p>A failure to read the source is a {@link SourceReadFailed}, so the retry rules do not take it
 * for a dropped connection. Every method is thread-safe; the body stream {@link #whole} returns is
 * read by one request at a time.
 *
 * <p>A file or channel is read with the thread's interrupt status cleared and then restored: an
 * interrupted read closes a {@link FileChannel} for every thread, which would close the caller's
 * channel or fail every later read. An interrupt that still lands mid-read reopens a file this
 * opened; the caller's channel can't be reopened, so that read fails.
 */
final class FilesExtUploadData implements AutoCloseable {
  /** One part of a multipart upload: its number, from 1, and its bytes. */
  static final class Part {
    final int number;
    final byte[] data;

    Part(int number, byte[] data) {
      this.number = number;
      this.data = data;
    }
  }

  /** The first buffer of a one-pass read, grown as bytes arrive. */
  private static final int STREAM_CHUNK = 1024 * 1024;

  /** The largest Java array, and so the most a one-pass stream can keep for a replay. */
  private static final int MAX_KEPT_BYTES = Integer.MAX_VALUE - 8;

  private final Path pathOrNull;
  private SeekableByteChannel channelOrNull;
  private final InputStream streamOrNull;
  private final boolean ownsChannel;

  /** The channel position the data starts at; a file starts at 0. */
  private final long start;

  /** Rewindable sources only: the channel position of the next byte to hand out. */
  private long channelOffset;

  private Long sizeOrNull;
  private int partNumber;

  // One-pass streams only: the bytes kept for a replay (replay[0, replayLength)), the offset of
  // their first byte, the offset of the next byte to hand out, whether bytes read from now on are
  // kept, whether the stream ended, and whether bytes were handed out without being kept.
  private byte[] replay = new byte[0];
  private int replayLength;
  private long replayStart;
  private long position;
  private boolean retaining = true;
  private boolean eof;
  private boolean lost;
  private long streamBytesRead;

  private FilesExtUploadData(
      Path pathOrNull,
      SeekableByteChannel channelOrNull,
      InputStream streamOrNull,
      long start,
      Long sizeOrNull) {
    this.pathOrNull = pathOrNull;
    this.channelOrNull = channelOrNull;
    this.streamOrNull = streamOrNull;
    this.ownsChannel = pathOrNull != null;
    this.start = start;
    this.channelOffset = start;
    this.sizeOrNull = sizeOrNull;
  }

  /** The file at {@code path}; opened on the first read, closed by {@link #close}. */
  static FilesExtUploadData fromFile(Path path) throws IOException {
    return new FilesExtUploadData(path, null, null, 0, Files.size(path));
  }

  /** The channel's bytes from its position. The caller keeps the channel open and closes it. */
  static FilesExtUploadData fromChannel(SeekableByteChannel channel) throws IOException {
    long start = channel.position();
    return new FilesExtUploadData(null, channel, null, start, Math.max(0, channel.size() - start));
  }

  /** A one-pass stream, whose size is known once it ends. The caller closes the stream. */
  static FilesExtUploadData fromStream(InputStream stream) {
    return new FilesExtUploadData(null, null, stream, 0, null);
  }

  /** The size in bytes, or null while a one-pass stream has not ended. */
  synchronized Long sizeOrNull() {
    return sizeOrNull;
  }

  private boolean rewindable() {
    return streamOrNull == null;
  }

  /** What runs on the channel, positioned by the caller. */
  private interface ChannelRead<T> {
    T run(SeekableByteChannel channel) throws IOException;
  }

  /**
   * Runs {@code read} on the source channel with the interrupt status cleared, then restores it. A
   * file this opened that an interrupt closed anyway is reopened, once. Any I/O failure is a {@link
   * SourceReadFailed}.
   */
  private <T> T withoutInterrupt(ChannelRead<T> read) throws IOException {
    boolean interrupted = Thread.interrupted();
    try {
      for (int attempt = 0; ; attempt++) {
        try {
          if (channelOrNull == null) {
            channelOrNull = FileChannel.open(pathOrNull, StandardOpenOption.READ);
          }
          return read.run(channelOrNull);
        } catch (ClosedByInterruptException e) {
          // Clear the interrupt for the reopened read; it is restored below.
          Thread.interrupted();
          interrupted = true;
          if (!ownsChannel || attempt > 0) {
            throw new SourceReadFailed(e);
          }
          channelOrNull = null;
        }
      }
    } catch (SourceReadFailed e) {
      throw e;
    } catch (IOException e) {
      throw new SourceReadFailed(e);
    } finally {
      if (interrupted) {
        Thread.currentThread().interrupt();
      }
    }
  }

  /** Reads into b[off, off + len) from {@code offset} until full or the end: the count, or -1. */
  private static int fill(SeekableByteChannel channel, long offset, byte[] b, int off, int len)
      throws IOException {
    channel.position(offset);
    ByteBuffer buffer = ByteBuffer.wrap(b, off, len);
    while (buffer.hasRemaining()) {
      int read = channel.read(buffer);
      if (read < 0) {
        break;
      }
      if (read == 0) {
        // Only a non-blocking channel reads nothing with space left; waiting would spin.
        throw new IOException(
            "The channel returned no bytes: a non-blocking channel can't be uploaded");
      }
    }
    int read = buffer.position() - off;
    return read == 0 && len > 0 ? -1 : read;
  }

  /** Reads n bytes from a rewindable source, or fewer only at its end. */
  private byte[] readChannel(int n) throws IOException {
    byte[] out =
        withoutInterrupt(
            channel -> {
              // Never more than is left, so a short tail doesn't allocate a whole part.
              long left = Math.max(0, channel.size() - channelOffset);
              byte[] data = new byte[(int) Math.min(n, left)];
              int read = Math.max(0, fill(channel, channelOffset, data, 0, data.length));
              return read == data.length ? data : Arrays.copyOf(data, read);
            });
    channelOffset += out.length;
    return out;
  }

  /**
   * Reads n bytes from the one-pass stream, or fewer only at its end: a stream may return less than
   * asked before it ends. The buffer grows as bytes arrive, so a short stream doesn't allocate n.
   */
  private byte[] readStream(int n) throws IOException {
    byte[] data = new byte[Math.min(n, STREAM_CHUNK)];
    int read = 0;
    try {
      while (read < n) {
        if (read == data.length) {
          data = Arrays.copyOf(data, (int) Math.min(n, 2L * data.length));
        }
        int more = streamOrNull.read(data, read, data.length - read);
        if (more < 0) {
          eof = true;
          break;
        }
        read += more;
      }
    } catch (IOException e) {
      if (read > 0) {
        // The bytes read before the failure are gone from the stream, so it can't start over.
        lost = true;
      }
      throw new SourceReadFailed(e);
    }
    streamBytesRead += read;
    if (eof) {
      sizeOrNull = streamBytesRead;
    }
    return read == data.length ? data : Arrays.copyOf(data, read);
  }

  private void keep(byte[] more) {
    long needed = (long) replayLength + more.length;
    if (needed > MAX_KEPT_BYTES) {
      // Uploads keep at most one part (1 GiB) or the single-shot threshold before commit.
      throw new IllegalStateException(
          "A one-pass upload kept more than " + MAX_KEPT_BYTES + " bytes");
    }
    if (needed > replay.length) {
      replay =
          Arrays.copyOf(
              replay, (int) Math.max(needed, Math.min(MAX_KEPT_BYTES, 2L * replay.length)));
    }
    System.arraycopy(more, 0, replay, replayLength, more.length);
    replayLength += more.length;
  }

  /**
   * Reads up to n bytes of a one-pass stream ahead and keeps them for {@link #read}, so a shorter
   * stream learns its size. A file or channel knows its size already.
   */
  synchronized void readAhead(int n) throws IOException {
    if (rewindable()) {
      return;
    }
    long available = replayStart + replayLength - position;
    if (available < n && !eof) {
      keep(readStream((int) (n - available)));
    }
  }

  /** The next n bytes, or fewer only at the end. */
  synchronized byte[] read(int n) throws IOException {
    if (rewindable()) {
      return readChannel(n);
    }
    // Past the kept bytes once bytes are handed out without being kept, after commit.
    int from = (int) Math.min(position - replayStart, replayLength);
    byte[] out = Arrays.copyOfRange(replay, from, from + Math.min(n, replayLength - from));
    if (out.length < n && !eof) {
      byte[] more = readStream(n - out.length);
      if (retaining) {
        keep(more);
      } else if (more.length > 0) {
        lost = true;
      }
      if (out.length == 0) {
        out = more;
      } else {
        byte[] joined = Arrays.copyOf(out, out.length + more.length);
        System.arraycopy(more, 0, joined, out.length, more.length);
        out = joined;
      }
    }
    position += out.length;
    return out;
  }

  /** The next part, or null at the end. */
  synchronized Part nextPart(int size) throws IOException {
    byte[] data = read(size);
    if (data.length == 0) {
      return null;
    }
    partNumber++;
    return new Part(partNumber, data);
  }

  /**
   * The data for a single-shot PUT, from the start. The caller may close the stream; that leaves
   * the source open. A failure to read the source is a {@link SourceReadFailed}.
   */
  synchronized InputStream whole() throws IOException {
    if (rewindable()) {
      return new ChannelBody();
    }
    if (eof && replayStart == 0 && !lost) {
      // Nothing writes to these kept bytes again: the stream has ended.
      return new ByteArrayInputStream(replay, 0, replayLength);
    }
    // The rest is streamed and can't be read again.
    lost = true;
    int from = (int) Math.min(position - replayStart, replayLength);
    return new SequenceInputStream(
        new ByteArrayInputStream(Arrays.copyOfRange(replay, from, replayLength)),
        new SourceStream(streamOrNull));
  }

  /** How many bytes of a one-pass stream are kept for a replay. */
  synchronized int keptBytes() {
    return replayLength;
  }

  synchronized boolean canSendAgain() {
    return rewindable() || (replayStart == 0 && !lost);
  }

  /** Starts over from the first byte, if {@link #canSendAgain}, and from part 1. */
  synchronized void restart() {
    partNumber = 0;
    if (rewindable()) {
      channelOffset = start;
    } else if (canSendAgain()) {
      position = 0;
    }
  }

  /** Called at commit: nothing will be sent again from the start. */
  synchronized void dropReplayBuffer() {
    if (rewindable()) {
      return;
    }
    int from = (int) Math.min(position - replayStart, replayLength);
    replay = Arrays.copyOfRange(replay, from, replayLength);
    replayLength -= from;
    replayStart = position;
    retaining = false;
  }

  /** Closes the file this opened; a channel or stream the caller passed stays open. */
  @Override
  public synchronized void close() throws IOException {
    if (ownsChannel && channelOrNull != null) {
      channelOrNull.close();
      channelOrNull = null;
    }
  }

  /**
   * A file or channel from the start, as a request body, read as {@link #readChannel} reads.
   * Closing it leaves the source open.
   */
  private final class ChannelBody extends InputStream {
    private long offset = start;

    @Override
    public int read() throws IOException {
      byte[] one = new byte[1];
      int n = read(one, 0, 1);
      return n < 0 ? -1 : one[0] & 0xff;
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
      if (len == 0) {
        return 0;
      }
      synchronized (FilesExtUploadData.this) {
        int read = withoutInterrupt(channel -> fill(channel, offset, b, off, len));
        if (read > 0) {
          offset += read;
        }
        return read;
      }
    }
  }

  /**
   * The source as a request body: a read failure is a {@link SourceReadFailed}, and closing it
   * leaves the source open, as the upload owns neither the user's stream nor a file it reopens.
   */
  private static final class SourceStream extends FilterInputStream {
    SourceStream(InputStream in) {
      super(in);
    }

    @Override
    public int read() throws IOException {
      try {
        return super.read();
      } catch (IOException e) {
        throw e instanceof SourceReadFailed ? e : new SourceReadFailed(e);
      }
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
      try {
        return super.read(b, off, len);
      } catch (IOException e) {
        throw e instanceof SourceReadFailed ? e : new SourceReadFailed(e);
      }
    }

    @Override
    public void close() {}
  }
}

package com.databricks.sdk.mixin;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.databricks.sdk.mixin.FilesExtRetry.SourceReadFailed;
import com.databricks.sdk.mixin.FilesExtUploadData.Part;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.nio.channels.FileChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

/** The upload data of each source kind. */
public class FilesExtUploadDataTest {
  private static final byte[] CONTENT = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

  @TempDir Path tempDir;

  private final List<AutoCloseable> opened = new ArrayList<>();

  @AfterEach
  void closeOpened() throws Exception {
    for (AutoCloseable c : opened) {
      c.close();
    }
  }

  @ParameterizedTest
  @CsvSource({
    "file, 0", "file, 3", "file, 4", "file, 10",
    "channel, 0", "channel, 3", "channel, 4", "channel, 10",
    "one-pass, 0", "one-pass, 3", "one-pass, 4", "one-pass, 10",
    "short-reads, 0", "short-reads, 3", "short-reads, 4", "short-reads, 10"
  })
  void partsCoverTheDataInOrder(String source, int length) throws IOException {
    byte[] content = Arrays.copyOf(CONTENT, length);
    FilesExtUploadData data = data(source, content);

    List<Part> parts = allParts(data, 4);

    for (int i = 0; i < parts.size(); i++) {
      assertEquals(i + 1, parts.get(i).number);
      if (i < parts.size() - 1) {
        assertEquals(4, parts.get(i).data.length);
      }
    }
    assertArrayEquals(content, join(parts));
    assertEquals(Long.valueOf(length), data.sizeOrNull());
  }

  @ParameterizedTest
  @ValueSource(strings = {"file", "channel", "one-pass", "short-reads"})
  void sizeIsKnownUpFrontOnlyWhenRewindable(String source) throws IOException {
    FilesExtUploadData data = data(source, CONTENT);

    assertEquals(rewindable(source) ? Long.valueOf(CONTENT.length) : null, data.sizeOrNull());
  }

  @ParameterizedTest
  @CsvSource({
    "file, 5, ", "file, 10, ", "file, 11, ",
    "channel, 5, ", "channel, 10, ", "channel, 11, ",
    "one-pass, 5, ", "one-pass, 10, ", "one-pass, 11, 10",
    "short-reads, 5, ", "short-reads, 10, ", "short-reads, 11, 10"
  })
  void readAheadLearnsTheSizeOfAShortStreamWithoutConsuming(String source, int ahead, Long size)
      throws IOException {
    FilesExtUploadData data = data(source, CONTENT);

    data.readAhead(ahead);

    assertEquals(rewindable(source) ? Long.valueOf(CONTENT.length) : size, data.sizeOrNull());
    assertParts(allParts(data, 4), new int[] {1, 2, 3}, 0, 4, 8, 10);
  }

  @ParameterizedTest
  @ValueSource(strings = {"one-pass", "short-reads"})
  void readAheadOfAnEmptyStreamLearnsSizeZero(String source) throws IOException {
    FilesExtUploadData data = data(source, new byte[0]);

    data.readAhead(4);

    assertEquals(Long.valueOf(0), data.sizeOrNull());
    assertNull(data.nextPart(4));
  }

  @ParameterizedTest
  @ValueSource(strings = {"file", "channel", "one-pass", "short-reads"})
  void restartsFromTheStartBeforeCommit(String source) throws IOException {
    FilesExtUploadData data = data(source, CONTENT);
    assertArrayEquals(Arrays.copyOf(CONTENT, 4), data.nextPart(4).data);

    assertTrue(data.canSendAgain());
    data.restart();

    assertParts(allParts(data, 4), new int[] {1, 2, 3}, 0, 4, 8, 10);
  }

  @ParameterizedTest
  @ValueSource(strings = {"file", "channel", "one-pass", "short-reads"})
  void afterCommit_continuesAndOnlyRewindableDataCanBeSentAgain(String source) throws IOException {
    FilesExtUploadData data = data(source, CONTENT);
    data.nextPart(4);

    data.dropReplayBuffer();

    assertParts(allParts(data, 4), new int[] {2, 3}, 4, 8, 10);
    assertEquals(rewindable(source), data.canSendAgain());
  }

  @ParameterizedTest
  @ValueSource(strings = {"one-pass", "short-reads"})
  void onePassData_keepsNoBytesAfterCommit(String source) throws IOException {
    FilesExtUploadData data = data(source, new byte[1000]);
    data.nextPart(100);

    data.dropReplayBuffer();
    allParts(data, 100);

    assertEquals(0, data.keptBytes());
    assertFalse(data.canSendAgain());
    // Nothing kept: what was read after commit is not replayed.
    data.restart();
    assertNull(data.nextPart(100));
  }

  @ParameterizedTest
  @ValueSource(strings = {"one-pass", "short-reads"})
  void onePassData_committedBeforeAnyRead_cannotBeSentAgainOnceRead(String source)
      throws IOException {
    FilesExtUploadData data = data(source, CONTENT);
    data.dropReplayBuffer();

    data.nextPart(4);

    // The bytes handed out were not kept, though the replay still starts at the first byte.
    assertFalse(data.canSendAgain());
  }

  @ParameterizedTest
  @CsvSource({
    "file, 0", "file, 4", "file, 11",
    "channel, 0", "channel, 4", "channel, 11",
    "one-pass, 0", "one-pass, 4", "one-pass, 11",
    "short-reads, 0", "short-reads, 4", "short-reads, 11"
  })
  void wholeIsTheDataFromTheStart(String source, int ahead) throws IOException {
    FilesExtUploadData data = data(source, CONTENT);
    data.readAhead(ahead);

    assertArrayEquals(CONTENT, readToEnd(data.whole()));
    // A one-pass stream read whole ahead is sent from memory; otherwise its rest is streamed once.
    assertEquals(rewindable(source) || ahead > CONTENT.length, data.canSendAgain());
  }

  @ParameterizedTest
  @ValueSource(strings = {"file", "channel", "one-pass", "short-reads"})
  void wholeAfterAPartIsTheDataFromTheStart(String source) throws IOException {
    FilesExtUploadData data = data(source, CONTENT);
    data.nextPart(4);
    data.restart();

    assertArrayEquals(CONTENT, readToEnd(data.whole()));
  }

  @ParameterizedTest
  @ValueSource(strings = {"file", "channel"})
  void wholeOfARewindableSource_canBeSentAgain(String source) throws IOException {
    FilesExtUploadData data = data(source, CONTENT);
    readToEnd(data.whole());

    assertTrue(data.canSendAgain());
    assertArrayEquals(CONTENT, readToEnd(data.whole()));
  }

  @ParameterizedTest
  @ValueSource(strings = {"file", "channel", "one-pass", "short-reads"})
  void handsEachPartToOneThread(String source) throws Exception {
    byte[] content = new byte[10_000];
    new Random(7).nextBytes(content);
    FilesExtUploadData data = data(source, content);
    List<Part> parts = Collections.synchronizedList(new ArrayList<>());
    List<Throwable> errors = Collections.synchronizedList(new ArrayList<>());
    List<Thread> threads = new ArrayList<>();
    for (int i = 0; i < 8; i++) {
      threads.add(
          new Thread(
              () -> {
                try {
                  for (Part p = data.nextPart(7); p != null; p = data.nextPart(7)) {
                    parts.add(p);
                  }
                } catch (Throwable t) {
                  errors.add(t);
                }
              }));
    }
    for (Thread t : threads) {
      t.start();
    }
    for (Thread t : threads) {
      t.join();
    }

    assertEquals(Collections.emptyList(), errors);
    List<Part> sorted = new ArrayList<>(parts);
    sorted.sort(Comparator.comparingInt(p -> p.number));
    for (int i = 0; i < sorted.size(); i++) {
      assertEquals(i + 1, sorted.get(i).number);
    }
    assertArrayEquals(content, join(sorted));
  }

  @Test
  void channel_isUploadedFromItsPosition() throws IOException {
    SeekableByteChannel channel = channel(CONTENT);
    channel.position(3);
    FilesExtUploadData data = FilesExtUploadData.fromChannel(channel);

    assertEquals(Long.valueOf(7), data.sizeOrNull());
    assertArrayEquals(Arrays.copyOfRange(CONTENT, 3, 10), readToEnd(data.whole()));
    data.restart();
    assertArrayEquals(Arrays.copyOfRange(CONTENT, 3, 7), data.nextPart(4).data);
  }

  @Test
  void closesOnlyTheFileItOpened() throws IOException {
    Path path = Files.write(tempDir.resolve("source"), CONTENT);
    FilesExtUploadData fromFile = FilesExtUploadData.fromFile(path);
    fromFile.nextPart(4);
    SeekableByteChannel channel = channel(CONTENT);
    FilesExtUploadData fromChannel = FilesExtUploadData.fromChannel(channel);
    ClosingStream stream = new ClosingStream(new ByteArrayInputStream(CONTENT));
    FilesExtUploadData fromStream = FilesExtUploadData.fromStream(stream);
    readToEnd(fromChannel.whole());
    readToEnd(fromStream.whole());

    fromFile.close();
    fromChannel.close();
    fromStream.close();

    // The file is reopened, from the start, if read again.
    fromFile.restart();
    assertArrayEquals(Arrays.copyOf(CONTENT, 4), fromFile.nextPart(4).data);
    fromFile.close();
    assertTrue(channel.isOpen());
    assertFalse(stream.closed);
  }

  @Test
  void closingWhole_leavesTheSourceOpen() throws IOException {
    SeekableByteChannel channel = channel(CONTENT);
    FilesExtUploadData data = FilesExtUploadData.fromChannel(channel);

    data.whole().close();

    assertTrue(channel.isOpen());
  }

  @ParameterizedTest
  @ValueSource(strings = {"read", "whole"})
  void aFailingSource_failsWithSourceReadFailed(String how) {
    IOException disk = new IOException("disk");
    InputStream failing =
        new InputStream() {
          @Override
          public int read() throws IOException {
            throw disk;
          }

          @Override
          public int read(byte[] b, int off, int len) throws IOException {
            throw disk;
          }
        };
    FilesExtUploadData data = FilesExtUploadData.fromStream(failing);

    SourceReadFailed e =
        assertThrows(
            SourceReadFailed.class,
            () -> {
              if (how.equals("read")) {
                data.nextPart(4);
              } else {
                readToEnd(data.whole());
              }
            });
    assertSame(disk, e.getCause());
  }

  static List<Arguments> aStreamFailingPartway() {
    return Arrays.asList(
        Arguments.of("failing on its first read, reading a part", 0, "part", true),
        Arguments.of("failing after 3 bytes, reading a part", 3, "part", false),
        Arguments.of("failing after 3 bytes, reading ahead", 3, "ahead", false));
  }

  @ParameterizedTest(name = "{0}")
  @MethodSource
  void aStreamFailingPartway(
      String name, int bytesBeforeFailure, String how, boolean canSendAgain) {
    FilesExtUploadData data =
        FilesExtUploadData.fromStream(failingAfter(bytesBeforeFailure, new IOException("disk")));

    assertThrows(
        SourceReadFailed.class,
        () -> {
          if (how.equals("part")) {
            data.nextPart(CONTENT.length);
          } else {
            data.readAhead(CONTENT.length);
          }
        });
    assertEquals(canSendAgain, data.canSendAgain());
  }

  /** A stream that returns {@code n} bytes of CONTENT, one read each, then throws {@code e}. */
  private static InputStream failingAfter(int n, IOException e) {
    return new InputStream() {
      private int served;

      @Override
      public int read() throws IOException {
        if (served >= n) {
          throw e;
        }
        return CONTENT[served++] & 0xff;
      }

      @Override
      public int read(byte[] b, int off, int len) throws IOException {
        if (served >= n) {
          throw e;
        }
        b[off] = CONTENT[served++];
        return 1;
      }
    };
  }

  @ParameterizedTest
  @ValueSource(strings = {"file", "channel"})
  void readWhileInterrupted_leavesTheChannelOpenAndKeepsTheInterrupt(String source)
      throws IOException {
    FilesExtUploadData data = data(source, CONTENT);
    Thread.currentThread().interrupt();
    try {
      // An interrupted FileChannel read would close the channel for good.
      assertArrayEquals(Arrays.copyOf(CONTENT, 4), data.nextPart(4).data);
      assertArrayEquals(CONTENT, readToEnd(data.whole()));
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
    assertArrayEquals(Arrays.copyOfRange(CONTENT, 4, 8), data.nextPart(4).data);
  }

  @Test
  void theCallersChannelClosedByAnInterrupt_failsWithSourceReadFailedAndKeepsTheInterrupt()
      throws IOException {
    SeekableByteChannel interrupted = new InterruptedChannel(channel(CONTENT));
    FilesExtUploadData data = FilesExtUploadData.fromChannel(interrupted);
    try {
      SourceReadFailed e = assertThrows(SourceReadFailed.class, () -> data.nextPart(4));

      assertTrue(e.getCause() instanceof ClosedByInterruptException);
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
  }

  @Test
  void aChannelReadingNothing_failsWithSourceReadFailedInsteadOfSpinning() throws IOException {
    FilesExtUploadData data =
        FilesExtUploadData.fromChannel(new NonBlockingChannel(channel(CONTENT)));

    SourceReadFailed e = assertThrows(SourceReadFailed.class, () -> data.nextPart(4));

    assertTrue(e.getCause().getMessage().contains("non-blocking"), e.getCause().getMessage());
  }

  @Test
  void closingWhole_leavesTheUsersStreamOpen() throws IOException {
    ClosingStream stream = new ClosingStream(new ByteArrayInputStream(CONTENT));
    FilesExtUploadData data = FilesExtUploadData.fromStream(stream);

    data.whole().close();

    assertFalse(stream.closed);
  }

  @ParameterizedTest
  @ValueSource(strings = {"one-pass", "short-reads"})
  void whole_ofAStreamNotReadAheadInFull_cannotBeSentAgainOnceReturned(String source)
      throws IOException {
    FilesExtUploadData data = data(source, CONTENT);

    data.whole();

    // Before the body is read: a retry must not resend it.
    assertFalse(data.canSendAgain());
  }

  @Test
  void aStreamFailingOnReadAhead_failsWithSourceReadFailed() {
    FilesExtUploadData data = FilesExtUploadData.fromStream(new FailingStream());

    assertThrows(SourceReadFailed.class, () -> data.readAhead(4));
  }

  @Test
  void aOnePassStreamOver2GiB_isReadToTheEndAfterCommit() throws IOException {
    long size = 3L * 1024 * 1024 * 1024 + 5;
    FilesExtUploadData data = FilesExtUploadData.fromStream(new Zeros(size));
    int partSize = 64 * 1024 * 1024;
    data.nextPart(partSize);
    data.dropReplayBuffer();

    long total = partSize;
    int parts = 1;
    for (Part p = data.nextPart(partSize); p != null; p = data.nextPart(partSize)) {
      total += p.data.length;
      parts = p.number;
    }

    assertEquals(size, total);
    assertEquals(Long.valueOf(size), data.sizeOrNull());
    assertEquals(49, parts);
    assertEquals(0, data.keptBytes());
  }

  @Test
  void aMissingFile_failsWithSourceReadFailedOnRead() throws IOException {
    Path path = Files.write(tempDir.resolve("gone"), CONTENT);
    FilesExtUploadData data = FilesExtUploadData.fromFile(path);
    Files.delete(path);

    assertThrows(SourceReadFailed.class, () -> data.nextPart(4));
  }

  private FilesExtUploadData data(String source, byte[] content) throws IOException {
    FilesExtUploadData data;
    switch (source) {
      case "file":
        data = FilesExtUploadData.fromFile(Files.write(tempDir.resolve("source"), content));
        break;
      case "channel":
        data = FilesExtUploadData.fromChannel(channel(content));
        break;
      case "one-pass":
        data = FilesExtUploadData.fromStream(new ByteArrayInputStream(content));
        break;
      case "short-reads":
        data = FilesExtUploadData.fromStream(new ShortReads(content, 3));
        break;
      default:
        throw new AssertionError(source);
    }
    opened.add(data);
    return data;
  }

  private SeekableByteChannel channel(byte[] content) throws IOException {
    Path path = Files.write(Files.createTempFile(tempDir, "channel", ".bin"), content);
    FileChannel channel = FileChannel.open(path, StandardOpenOption.READ);
    opened.add(channel);
    return channel;
  }

  private static boolean rewindable(String source) {
    return source.equals("file") || source.equals("channel");
  }

  private static List<Part> allParts(FilesExtUploadData data, int size) throws IOException {
    List<Part> parts = new ArrayList<>();
    for (Part p = data.nextPart(size); p != null; p = data.nextPart(size)) {
      parts.add(p);
    }
    return parts;
  }

  /** Asserts the parts' numbers and that part i holds CONTENT[bounds[i], bounds[i + 1]). */
  private static void assertParts(List<Part> parts, int[] numbers, int... bounds) {
    assertEquals(numbers.length, parts.size());
    for (int i = 0; i < numbers.length; i++) {
      assertEquals(numbers[i], parts.get(i).number);
      assertArrayEquals(Arrays.copyOfRange(CONTENT, bounds[i], bounds[i + 1]), parts.get(i).data);
    }
  }

  private static byte[] join(List<Part> parts) {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    for (Part p : parts) {
      out.write(p.data, 0, p.data.length);
    }
    return out.toByteArray();
  }

  /** As an HTTP client sends a body: reads until the end, a few bytes at a time. */
  private static byte[] readToEnd(InputStream in) throws IOException {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    byte[] chunk = new byte[4];
    for (int n = in.read(chunk); n >= 0; n = in.read(chunk)) {
      out.write(chunk, 0, n);
    }
    return out.toByteArray();
  }

  /** A pipe-like stream that returns fewer bytes than asked for before it ends. */
  private static final class ShortReads extends FilterInputStream {
    private final int most;

    ShortReads(byte[] content, int most) {
      super(new ByteArrayInputStream(content));
      this.most = most;
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
      return super.read(b, off, Math.min(len, most));
    }
  }

  /** A stream that fails every read. */
  private static final class FailingStream extends InputStream {
    @Override
    public int read() throws IOException {
      throw new IOException("disk");
    }
  }

  /** A one-pass stream of {@code size} zero bytes, generated as read. */
  private static final class Zeros extends InputStream {
    private long left;

    Zeros(long size) {
      left = size;
    }

    @Override
    public int read() {
      return left-- > 0 ? 0 : -1;
    }

    @Override
    public int read(byte[] b, int off, int len) {
      if (left <= 0) {
        return -1;
      }
      int n = (int) Math.min(len, left);
      Arrays.fill(b, off, off + n, (byte) 0);
      left -= n;
      return n;
    }
  }

  /** A channel whose reads fail as an interrupted FileChannel read does: closed by it. */
  private static final class InterruptedChannel extends ReadOverride {
    InterruptedChannel(SeekableByteChannel delegate) {
      super(delegate);
    }

    @Override
    public int read(ByteBuffer dst) throws IOException {
      Thread.currentThread().interrupt();
      throw new ClosedByInterruptException();
    }
  }

  /** A channel that reads nothing, as a non-blocking channel with no bytes ready does. */
  private static final class NonBlockingChannel extends ReadOverride {
    NonBlockingChannel(SeekableByteChannel delegate) {
      super(delegate);
    }

    @Override
    public int read(ByteBuffer dst) {
      return 0;
    }
  }

  /** A channel over another, whose subclass decides what a read does. */
  private abstract static class ReadOverride implements SeekableByteChannel {
    private final SeekableByteChannel delegate;

    ReadOverride(SeekableByteChannel delegate) {
      this.delegate = delegate;
    }

    @Override
    public int write(ByteBuffer src) {
      throw new UnsupportedOperationException();
    }

    @Override
    public long position() throws IOException {
      return delegate.position();
    }

    @Override
    public SeekableByteChannel position(long newPosition) throws IOException {
      delegate.position(newPosition);
      return this;
    }

    @Override
    public long size() throws IOException {
      return delegate.size();
    }

    @Override
    public SeekableByteChannel truncate(long size) {
      throw new UnsupportedOperationException();
    }

    @Override
    public boolean isOpen() {
      return delegate.isOpen();
    }

    @Override
    public void close() throws IOException {
      delegate.close();
    }
  }

  private static final class ClosingStream extends FilterInputStream {
    boolean closed;

    ClosingStream(InputStream in) {
      super(in);
    }

    @Override
    public void close() throws IOException {
      closed = true;
      super.close();
    }
  }
}

package com.databricks.sdk.mixin;

import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.mixin.FilesExtRetry.Budget;
import com.databricks.sdk.mixin.FilesExtRetry.Cancelled;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.EndpointClient;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.UncheckedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.conn.ConnectTimeoutException;

/**
 * Downloads over the endpoint walk: a byte range read from one endpoint that resumes after a break,
 * the walking stream {@code download} returns, and the ranges {@code downloadTo} writes in
 * parallel.
 *
 * <p>A resumed read sends {@code Range} from where it broke off and {@code If-Unmodified-Since}, so
 * that a file changed in between fails rather than being spliced from two versions. Without a
 * {@code Last-Modified} to send there is no resume.
 */
final class FilesExtDownload {
  private FilesExtDownload() {}

  private static final Logger LOG = LoggerFactory.getLogger(FilesExtDownload.class);

  /** A download walks on its first failure before commit: its first byte is the commit point. */
  static final int RETRIES_BEFORE_COMMIT = 0;

  /** The buffer each range of a download to a file is read through. */
  static final int READ_BUFFER_SIZE = 64 * 1024;

  /** A byte range of a file. */
  static final class ByteRange {
    final long start;

    /** Inclusive; null for the end of the file. */
    final Long endOrNull;

    ByteRange(long start, Long endOrNull) {
      this.start = start;
      this.endOrNull = endOrNull;
    }

    boolean isWholeFile() {
      return start == 0 && endOrNull == null;
    }

    /** The value of the {@code Range} header. */
    String header() {
      return "bytes=" + start + "-" + (endOrNull == null ? "" : endOrNull.toString());
    }

    @Override
    public String toString() {
      return header();
    }
  }

  /** One open response to a GET of a byte range. */
  static final class RangeResponse {
    final Long contentLengthOrNull;
    final String contentTypeOrNull;
    final String lastModifiedOrNull;
    final InputStream body;

    RangeResponse(
        Long contentLengthOrNull,
        String contentTypeOrNull,
        String lastModifiedOrNull,
        InputStream body) {
      this.contentLengthOrNull = contentLengthOrNull;
      this.contentTypeOrNull = contentTypeOrNull;
      this.lastModifiedOrNull = lastModifiedOrNull;
      this.body = body;
    }

    void close() {
      try {
        body.close();
      } catch (IOException | RuntimeException e) {
        LOG.debug("Closing a download response failed: {}", e.toString());
      }
    }
  }

  /**
   * Opens one byte range on one endpoint, retried by its client: the response, or a walk or raise
   * failure.
   */
  interface RangeOpener {
    Result<RangeResponse> open(
        ByteRange requested,
        String ifUnmodifiedSinceOrNull,
        Long expectedLengthOrNull,
        TransferStatus status);
  }

  /** An endpoint client that serves downloads. */
  interface DownloadClient extends EndpointClient {
    /** Opens a resilient read of the range, or returns why it could not. */
    Result<ResilientDownload> getFileRange(
        String path, ByteRange range, String ifUnmodifiedSinceOrNull, TransferStatus status);
  }

  /**
   * One byte range from one endpoint, open once {@link #open} returns it. Resumes after a break
   * with {@code Range} from the current offset and {@code If-Unmodified-Since}: the caller's value,
   * or else the first response's {@code Last-Modified}.
   */
  static final class ResilientDownload {
    private final RangeOpener opener;
    private final Budget resumeBudget;
    private final TransferStatus status;
    private final ByteRange range;
    private String ifUnmodifiedSinceOrNull;
    private long offset;
    private Long totalOrNull;
    private RangeResponse response;
    private int resumes;
    private int resumesWithoutProgress;
    private Long contentLengthOrNull;
    private String contentTypeOrNull;
    private String lastModifiedOrNull;

    private ResilientDownload(
        RangeOpener opener,
        Budget resumeBudget,
        TransferStatus status,
        ByteRange range,
        String ifUnmodifiedSinceOrNull) {
      this.opener = opener;
      this.resumeBudget = resumeBudget;
      this.status = status;
      this.range = range;
      this.ifUnmodifiedSinceOrNull = ifUnmodifiedSinceOrNull;
      this.offset = range.start;
    }

    /** Opens the range: the open download, or the failure of its first request. */
    static Result<ResilientDownload> open(
        RangeOpener opener,
        Budget resumeBudget,
        TransferStatus status,
        ByteRange range,
        String ifUnmodifiedSinceOrNull) {
      ResilientDownload download =
          new ResilientDownload(opener, resumeBudget, status, range, ifUnmodifiedSinceOrNull);
      Failure failure = download.openAt(range.start);
      if (failure != null) {
        return Result.failed(failure);
      }
      RangeResponse first = download.response;
      download.contentLengthOrNull = first.contentLengthOrNull;
      download.contentTypeOrNull = first.contentTypeOrNull;
      download.lastModifiedOrNull = first.lastModifiedOrNull;
      if (download.ifUnmodifiedSinceOrNull == null) {
        download.ifUnmodifiedSinceOrNull = first.lastModifiedOrNull;
      }
      if (range.endOrNull == null && first.contentLengthOrNull != null) {
        download.totalOrNull = range.start + first.contentLengthOrNull;
      }
      return Result.of(download);
    }

    /** The first response's Content-Length, or null. */
    Long contentLengthOrNull() {
      return contentLengthOrNull;
    }

    String contentTypeOrNull() {
      return contentTypeOrNull;
    }

    String lastModifiedOrNull() {
      return lastModifiedOrNull;
    }

    private Long expectedLength(ByteRange requested) {
      if (requested.endOrNull != null) {
        return requested.endOrNull - requested.start + 1;
      }
      return totalOrNull == null ? null : totalOrNull - requested.start;
    }

    private Failure openAt(long at) {
      ByteRange requested = new ByteRange(at, range.endOrNull);
      Result<RangeResponse> result =
          opener.open(requested, ifUnmodifiedSinceOrNull, expectedLength(requested), status);
      if (result.failed()) {
        return result.failure;
      }
      response = result.value;
      return null;
    }

    private boolean mayResume() {
      if (!(status.committed() || status.isLastEndpoint)) {
        return false;
      }
      if (resumeBudget.maxAttempts != null && resumes >= resumeBudget.maxAttempts) {
        return false;
      }
      return resumeBudget.maxRetriesWithoutProgress == null
          || resumesWithoutProgress < resumeBudget.maxRetriesWithoutProgress;
    }

    /** The offset just past the last byte this download expects, or null if unknown. */
    private Long endOrNull() {
      return range.endOrNull != null ? Long.valueOf(range.endOrNull + 1) : totalOrNull;
    }

    /**
     * Reads the next bytes into {@code buffer}: how many, -1 at the end of the range, or the
     * failure that ends this download on this endpoint.
     */
    Result<Integer> read(byte[] buffer, int off, int len) {
      while (true) {
        if (status.cancelled()) {
          return Result.failed(new Failure(new Cancelled(), Decision.WALK));
        }
        if (Thread.currentThread().isInterrupted()) {
          // Only the caller's thread is ever interrupted: it is stopping the transfer.
          throw new DatabricksException(
              "Current thread was interrupted", new InterruptedException());
        }
        int n;
        try {
          n = response.body.read(buffer, off, len);
        } catch (IOException e) {
          if (Thread.currentThread().isInterrupted()) {
            // The caller is stopping the transfer: no resume, as the API client would not retry.
            throw new DatabricksException("Current thread was interrupted", e);
          }
          Failure failure = resumeAfter(e);
          if (failure != null) {
            return Result.failed(failure);
          }
          continue;
        } catch (RuntimeException e) {
          LOG.warn("Unexpected error while reading a download: {}", e.toString(), e);
          return Result.failed(new Failure(e, Decision.WALK));
        }
        Long end = endOrNull();
        if (n < 0) {
          if (end == null || offset >= end) {
            return Result.of(-1);
          }
          // A body cut short without an error is a break too.
          Failure failure =
              resumeAfter(new IOException("The download ended at byte " + offset + " of " + end));
          if (failure != null) {
            return Result.failed(failure);
          }
          continue;
        }
        if (n == 0) {
          continue;
        }
        if (end != null && offset + n > end) {
          // Bytes past the end would overwrite the next range of a parallel download.
          return Result.failed(
              new Failure(
                  FilesExtRetry.unwrap(new IOException("The download went past byte " + end)),
                  Decision.WALK));
        }
        offset += n;
        resumesWithoutProgress = 0;
        return Result.of(n);
      }
    }

    /**
     * Reopens at the current offset after a break, or returns the break as a walk failure. A failed
     * reopen surfaces the break, as the caller saw it, with the reopen's decision.
     */
    private Failure resumeAfter(IOException broken) {
      RuntimeException error = FilesExtRetry.unwrap(broken);
      if (!mayResume()) {
        LOG.debug("Download resume budget exceeded");
        // A break is a passing fault, so its failure is retryable: it does not count against the
        // endpoint.
        return new Failure(error, Decision.WALK, true);
      }
      if (ifUnmodifiedSinceOrNull == null) {
        // Without it, a file changed in between would be spliced from two versions.
        LOG.debug("Not resuming the download: no Last-Modified to guard it with");
        return new Failure(error, Decision.WALK, true);
      }
      resumes++;
      resumesWithoutProgress++;
      close();
      LOG.debug("Resuming the download from offset {}", offset);
      Failure reopen = openAt(offset);
      return reopen == null ? null : new Failure(error, reopen.decision, true);
    }

    void close() {
      if (response != null) {
        response.close();
      }
    }
  }

  /**
   * The endpoint walk of {@code download}, driven by the caller's reads. The first endpoint is
   * opened by the constructor, so the metadata is known when {@code download} returns. Once data
   * was read, the transfer stays on its endpoint; before that, a failure that walks opens the next
   * endpoint from byte 0, guarded by the first endpoint's {@code Last-Modified}.
   *
   * <p>A failure surfaces from {@code read} as an {@link IOException}, or an {@link
   * InterruptedIOException} if the reading thread was interrupted, whose cause is the error that
   * ended the download.
   */
  static final class WalkingDownloadStream extends InputStream {
    private final List<? extends DownloadClient> clients;
    private final String path;
    private int index = -1;
    private TransferStatus status;
    private ResilientDownload download;
    private boolean closed;
    private String lastModifiedOrNull;
    private final Long contentLengthOrNull;
    private final String contentTypeOrNull;
    private final byte[] one = new byte[1];
    private final FilesExtRetry.OnTransferDone<DownloadClient> onDone;
    private final List<DownloadClient> walkedPast = new ArrayList<>();
    private boolean doneReported;

    /** Opens the first endpoint that answers, or throws the failure that ends the walk. */
    WalkingDownloadStream(List<? extends DownloadClient> clients, String path) {
      this(clients, path, (walkedPast, tried) -> {});
    }

    /** As above, reporting a success to {@code onDone} once its first byte is read. */
    WalkingDownloadStream(
        List<? extends DownloadClient> clients,
        String path,
        FilesExtRetry.OnTransferDone<DownloadClient> onDone) {
      if (clients.isEmpty()) {
        throw new IllegalArgumentException("No endpoint can take this transfer");
      }
      this.clients = clients;
      this.path = path;
      this.onDone = onDone;
      openNextEndpoint();
      this.contentLengthOrNull = download.contentLengthOrNull();
      this.contentTypeOrNull = download.contentTypeOrNull();
      this.lastModifiedOrNull = download.lastModifiedOrNull();
    }

    Long contentLengthOrNull() {
      return contentLengthOrNull;
    }

    String contentTypeOrNull() {
      return contentTypeOrNull;
    }

    String lastModifiedOrNull() {
      return lastModifiedOrNull;
    }

    private boolean hasNextEndpoint() {
      return index + 1 < clients.size();
    }

    private void openNextEndpoint() {
      while (true) {
        index++;
        status = new TransferStatus(!hasNextEndpoint(), RETRIES_BEFORE_COMMIT);
        DownloadClient client = clients.get(index);
        // Once the first endpoint's metadata was returned, a changed file must fail, not be served
        // under it.
        Result<ResilientDownload> opened =
            client.getFileRange(path, new ByteRange(0, null), lastModifiedOrNull, status);
        if (!opened.failed()) {
          download = opened.value;
          return;
        }
        walkOrThrow(opened.failure);
        if (FilesExtRetry.countsAgainstEndpoint(opened.failure)) {
          walkedPast.add(client);
        }
      }
    }

    private void reportDone() {
      if (!doneReported) {
        doneReported = true;
        onDone.done(walkedPast, new ArrayList<>(clients.subList(0, index + 1)));
      }
    }

    private void walkOrThrow(Failure failure) {
      // Once metadata without a Last-Modified was returned, the next endpoint could serve another
      // version under it.
      boolean pinned = download == null || lastModifiedOrNull != null;
      if (!pinned || !FilesExtRetry.mayWalk(failure, status, hasNextEndpoint(), () -> true)) {
        // The failure ends the download: no later read may resume it.
        close();
        throw failure.error;
      }
      LOG.info(
          "{} failed before any data was received, trying the next endpoint: {}",
          clients.get(index).name(),
          failure.error.toString());
    }

    @Override
    public int read() throws IOException {
      int n = read(one, 0, 1);
      return n < 0 ? -1 : one[0] & 0xff;
    }

    @Override
    public int read(byte[] buffer, int off, int len) throws IOException {
      if (closed) {
        throw new IOException("The download stream is closed");
      }
      if (off < 0 || len < 0 || len > buffer.length - off) {
        throw new IndexOutOfBoundsException();
      }
      if (len == 0) {
        return 0;
      }
      try {
        while (true) {
          Result<Integer> read = download.read(buffer, off, len);
          if (!read.failed()) {
            if (read.value > 0) {
              status.commit();
            }
            // The first byte commits; an empty file is done without one.
            reportDone();
            return read.value;
          }
          walkOrThrow(read.failure);
          if (FilesExtRetry.countsAgainstEndpoint(read.failure)) {
            walkedPast.add(clients.get(index));
          }
          download.close();
          openNextEndpoint();
        }
      } catch (RuntimeException e) {
        throw readFailure(e);
      }
    }

    /**
     * The error that ended the download, as the exception an {@link InputStream}'s caller expects:
     * an {@link InterruptedIOException} if the reading thread was interrupted, with its interrupt
     * status kept, otherwise an {@link IOException}. Its cause is the error. A read or connect
     * timeout is an {@link InterruptedIOException} too, but no interruption: it is an {@link
     * IOException}, and the thread is left as it was.
     */
    private static IOException readFailure(RuntimeException error) {
      Throwable cause = error.getCause();
      boolean timeout =
          cause instanceof SocketTimeoutException || cause instanceof ConnectTimeoutException;
      if (Thread.currentThread().isInterrupted()
          || cause instanceof InterruptedException
          || (cause instanceof InterruptedIOException && !timeout)) {
        Thread.currentThread().interrupt();
        InterruptedIOException interrupted = new InterruptedIOException(error.getMessage());
        interrupted.initCause(error);
        return interrupted;
      }
      return new IOException(error.getMessage(), error);
    }

    @Override
    public void close() {
      if (download != null) {
        download.close();
      }
      closed = true;
    }
  }

  /** Where {@link #downloadRanges} writes: at any offset, from any of the transfer's threads. */
  interface RangeSink {
    void writeAt(long offset, byte[] data, int length) throws IOException;
  }

  /** The ranges of {@code partSize} bytes that cover a file of {@code size} bytes. */
  static List<ByteRange> splitIntoRanges(long size, long partSize) {
    if (partSize <= 0) {
      throw new IllegalArgumentException("The part size must be positive: " + partSize);
    }
    List<ByteRange> ranges = new ArrayList<>();
    for (long start = 0; start < size; start += Math.min(partSize, size - start)) {
      // start < size, so the end cannot overflow.
      ranges.add(new ByteRange(start, start + Math.min(partSize, size - start) - 1));
    }
    return ranges;
  }

  /** A range to download: from its start, or the rest of one already open at an offset. */
  private static final class RangeWork {
    final ByteRange range;
    final ResilientDownload openOrNull;
    final long offset;

    RangeWork(ByteRange range, ResilientDownload openOrNull, long offset) {
      this.range = range;
      this.openOrNull = openOrNull;
      this.offset = offset;
    }
  }

  /**
   * Downloads every range from one endpoint into the sink, on up to {@code parallelism} threads,
   * and marks the status committed on the first bytes. A failure to write locally raises, as an
   * {@link UncheckedIOException} of the original error: no endpoint would fix it.
   *
   * <p>The first range's first bytes are read on the calling thread, before any other range starts,
   * so the download is committed before a failing range could walk it: the ranges run truly in
   * parallel, so nothing else orders them. The rest of the first range continues from where that
   * read stopped.
   */
  static Failure downloadRanges(
      DownloadClient client,
      TransferStatus status,
      String path,
      List<ByteRange> ranges,
      String lastModifiedOrNull,
      RangeSink sink,
      int parallelism) {
    if (ranges.isEmpty()) {
      return null;
    }
    if (Thread.currentThread().isInterrupted()) {
      // No range starts after an interrupt, as no part of an upload does.
      throw new DatabricksException("Current thread was interrupted", new InterruptedException());
    }
    if (lastModifiedOrNull == null && ranges.size() > 1) {
      // As for a resume: without it, a file changed between ranges would be spliced from two
      // versions.
      return new Failure(
          FilesExtRetry.unwrap(
              new IOException("Not downloading in ranges: no Last-Modified to guard them with")),
          Decision.WALK);
    }
    ByteRange first = ranges.get(0);
    Result<ResilientDownload> opened;
    try {
      opened = client.getFileRange(path, first, lastModifiedOrNull, status);
    } catch (RuntimeException e) {
      return unexpected(e);
    }
    if (opened.failed()) {
      return opened.failure;
    }
    ResilientDownload download = opened.value;
    try {
      byte[] buffer = new byte[READ_BUFFER_SIZE];
      Result<Integer> read;
      try {
        read = download.read(buffer, 0, buffer.length);
      } catch (RuntimeException e) {
        return unexpected(e);
      }
      if (read.failed()) {
        return read.failure;
      }
      List<RangeWork> work = new ArrayList<>();
      if (read.value >= 0) {
        status.commit();
        try {
          sink.writeAt(first.start, buffer, read.value);
        } catch (IOException e) {
          return new Failure(new UncheckedIOException(e), Decision.RAISE);
        }
        work.add(new RangeWork(first, download, first.start + read.value));
      }
      for (ByteRange range : ranges.subList(1, ranges.size())) {
        work.add(new RangeWork(range, null, range.start));
      }
      Iterator<RangeWork> next = work.iterator();
      return FilesExtUploadWalk.runInParallel(
          Math.max(1, Math.min(parallelism, work.size())),
          () -> next.hasNext() ? next.next() : null,
          (item, rangeStatus) ->
              downloadRange(client, rangeStatus, path, item, lastModifiedOrNull, sink),
          status);
    } finally {
      // Closed again if its remainder ran; closed here if it never got to.
      download.close();
    }
  }

  /**
   * An unexpected error on the calling thread walks, as it would in a worker of the parallel
   * runner; a stopping caller's interrupt still throws.
   */
  private static Failure unexpected(RuntimeException e) {
    if (Thread.currentThread().isInterrupted()) {
      throw e;
    }
    LOG.warn("Unexpected error in a download: {}", e.toString(), e);
    return new Failure(FilesExtRetry.unwrap(e), Decision.WALK);
  }

  private static Failure downloadRange(
      DownloadClient client,
      TransferStatus status,
      String path,
      RangeWork item,
      String lastModifiedOrNull,
      RangeSink sink) {
    ResilientDownload download = item.openOrNull;
    if (download == null) {
      Result<ResilientDownload> opened =
          client.getFileRange(path, item.range, lastModifiedOrNull, status);
      if (opened.failed()) {
        return opened.failure;
      }
      download = opened.value;
    }
    try {
      byte[] buffer = new byte[READ_BUFFER_SIZE];
      long offset = item.offset;
      while (true) {
        Result<Integer> read = download.read(buffer, 0, buffer.length);
        if (read.failed()) {
          return read.failure;
        }
        if (read.value < 0) {
          return null;
        }
        status.commit();
        try {
          sink.writeAt(offset, buffer, read.value);
        } catch (IOException e) {
          return new Failure(new UncheckedIOException(e), Decision.RAISE);
        }
        offset += read.value;
      }
    } finally {
      download.close();
    }
  }
}

package com.databricks.sdk.mixin;

import com.databricks.sdk.core.DatabricksException;
import com.databricks.sdk.core.logging.Logger;
import com.databricks.sdk.core.logging.LoggerFactory;
import com.databricks.sdk.mixin.FilesExtRetry.Decision;
import com.databricks.sdk.mixin.FilesExtRetry.EndpointClient;
import com.databricks.sdk.mixin.FilesExtRetry.Failure;
import com.databricks.sdk.mixin.FilesExtRetry.Result;
import com.databricks.sdk.mixin.FilesExtRetry.TransferStatus;
import com.databricks.sdk.mixin.FilesExtUploadData.Part;
import com.databricks.sdk.mixin.FilesExtUploadPlan.UploadCapabilities;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

/**
 * An upload over the endpoint walk: a plan per endpoint client, then a single shot or a multipart
 * upload on each in turn until one succeeds.
 *
 * <p>A parallel upload runs on its own bounded pool of daemon threads, shut down before the call
 * returns, so a call leaves no thread behind. An interrupt of the calling thread cancels the
 * transfer without interrupting the workers: an interrupted read closes a file channel, which may
 * be the caller's. Once they finish, it fails as the classic API client does.
 */
final class FilesExtUploadWalk {
  private FilesExtUploadWalk() {}

  private static final Logger LOG = LoggerFactory.getLogger(FilesExtUploadWalk.class);

  /** The prefix of the names of the parallel transfer threads. */
  static final String TRANSFER_THREAD_NAME = "databricks-files-ext-transfer-";

  /**
   * The workspace, the usual fallback for uploads, takes single-shot uploads only, so a transient
   * failure before commit is retried once before the upload moves there.
   */
  static final int RETRIES_BEFORE_COMMIT = 1;

  /** An upload session on one endpoint. */
  interface MultipartSession {
    /** Uploads one part: its ETag, or the failure. */
    Result<String> putPart(int number, byte[] data, TransferStatus status);

    /** Completes the upload: null, or the failure. */
    Failure complete(Map<Integer, String> etags, TransferStatus status);

    /** Sent once, never retried; a failure is only logged. */
    void abort();
  }

  /** An endpoint client that takes uploads. */
  interface UploadClient extends EndpointClient, UploadCapabilities {
    /** Uploads the whole data in one request: null, or the failure. */
    Failure putFile(
        String path, Boolean overwriteOrNull, FilesExtUploadData data, TransferStatus status);

    /** Opens a multipart upload session, asking for part URLs {@code batchSize} at a time. */
    Result<MultipartSession> initiateUpload(
        String path, Boolean overwriteOrNull, TransferStatus status, int batchSize);
  }

  /** The next item of a parallel transfer, or null at the end. */
  interface NextItem<T> {
    T next() throws IOException;
  }

  /** The work on one item: null, or its failure. */
  interface Work<T> {
    Failure run(T item, TransferStatus status);
  }

  /**
   * Uploads the data to the first client that takes it, walking to the next before commit, and
   * closes the data.
   *
   * @throws IllegalArgumentException if only single-request clients are left and the data is over
   *     their limit
   */
  static void upload(
      List<? extends UploadClient> clients,
      FilesExtUploadData data,
      String path,
      Boolean overwriteOrNull,
      int partSize,
      int batchSize,
      boolean useParallel,
      Integer parallelismOrNull,
      int minMultipartSize)
      throws IOException {
    upload(
        () -> new Order(clients, clients.size(), clients.size(), () -> clients, (p, t) -> {}),
        data,
        path,
        overwriteOrNull,
        partSize,
        batchSize,
        useParallel,
        parallelismOrNull,
        minMultipartSize);
  }

  /** The plans of the clients that can take the data, and those over their single-shot limit. */
  private static final class Plans {
    final Map<UploadClient, FilesExtUploadPlan> plans = new LinkedHashMap<>();
    final List<String> tooLarge = new ArrayList<>();

    boolean anyMultipart() {
      for (FilesExtUploadPlan plan : plans.values()) {
        if (plan.multipart) {
          return true;
        }
      }
      return false;
    }
  }

  private static Plans plan(
      List<? extends UploadClient> clients,
      FilesExtUploadData data,
      int partSize,
      int batchSize,
      boolean useParallel,
      Integer parallelismOrNull,
      int minMultipartSize) {
    Plans result = new Plans();
    for (UploadClient client : clients) {
      FilesExtUploadPlan plan =
          FilesExtUploadPlan.plan(
              data.sizeOrNull(),
              client,
              useParallel,
              parallelismOrNull,
              partSize,
              batchSize,
              minMultipartSize);
      if (plan != null) {
        result.plans.put(client, plan);
      } else if (client.maxSingleShotSizeOrNull() != null) {
        result.tooLarge.add(client.name());
      }
    }
    return result;
  }

  /**
   * The clients an upload walks, decided once the size of its data is known: those left once the
   * endpoints that keep failing are skipped, and, built only if needed, the clients of every
   * endpoint, with the callback a success is reported to.
   */
  static final class Order {
    final List<? extends UploadClient> ordered;
    final int orderedEndpoints;
    final int everyEndpoints;
    final Supplier<List<? extends UploadClient>> every;
    final FilesExtRetry.OnTransferDone<UploadClient> onDone;

    Order(
        List<? extends UploadClient> ordered,
        int orderedEndpoints,
        int everyEndpoints,
        Supplier<List<? extends UploadClient>> every,
        FilesExtRetry.OnTransferDone<UploadClient> onDone) {
      this.ordered = ordered;
      this.orderedEndpoints = orderedEndpoints;
      this.everyEndpoints = everyEndpoints;
      this.every = every;
      this.onDone = onDone;
    }
  }

  /**
   * As above, over the clients {@code orderer} gives once the data's size is known. Skipping saves
   * a failed attempt, so it must not fail an upload only a skipped endpoint can take: one of known
   * size over every single-shot limit left, or one of unknown size, which a single shot can't send
   * again. Such an upload is planned over every endpoint instead.
   */
  static void upload(
      Supplier<Order> orderer,
      FilesExtUploadData data,
      String path,
      Boolean overwriteOrNull,
      int partSize,
      int batchSize,
      boolean useParallel,
      Integer parallelismOrNull,
      int minMultipartSize)
      throws IOException {
    try (FilesExtUploadData owned = data) {
      if (data.sizeOrNull() == null) {
        // A one-pass stream's size is only known once read: a short one is sent in a single shot.
        data.readAhead(minMultipartSize);
      }
      // Ordered once the size is known, so that a failed read-ahead holds no probe.
      Order order = orderer.get();
      Plans plans =
          plan(
              order.ordered,
              data,
              partSize,
              batchSize,
              useParallel,
              parallelismOrNull,
              minMultipartSize);
      boolean cannotTake =
          data.sizeOrNull() != null ? plans.plans.isEmpty() : !plans.anyMultipart();
      if (cannotTake && order.orderedEndpoints < order.everyEndpoints) {
        plans =
            plan(
                order.every.get(),
                data,
                partSize,
                batchSize,
                useParallel,
                parallelismOrNull,
                minMultipartSize);
      }
      if (plans.plans.isEmpty() && !plans.tooLarge.isEmpty()) {
        throw new IllegalArgumentException(
            "No endpoint can take this upload of "
                + data.sizeOrNull()
                + " bytes: "
                + String.join(", ", plans.tooLarge)
                + " takes a single request of at most 5 GiB, and no endpoint for multipart uploads"
                + " is available");
      }
      Map<UploadClient, FilesExtUploadPlan> chosen = plans.plans;
      FilesExtRetry.walkEndpoints(
          new ArrayList<>(chosen.keySet()),
          (client, status) ->
              uploadTo(client, status, chosen.get(client), path, overwriteOrNull, data),
          data::canSendAgain,
          data::restart,
          RETRIES_BEFORE_COMMIT,
          order.onDone);
    }
  }

  /**
   * Uploads the data to one endpoint with its plan. Marks the status committed on the first
   * acknowledgment, and aborts the upload session once on any failure or exception. Never retries:
   * the client does.
   */
  static Failure uploadTo(
      UploadClient client,
      TransferStatus status,
      FilesExtUploadPlan plan,
      String path,
      Boolean overwriteOrNull,
      FilesExtUploadData data) {
    if (!plan.multipart) {
      Failure failure = client.putFile(path, overwriteOrNull, data, status);
      if (failure == null) {
        status.commit();
      }
      return failure;
    }
    Result<MultipartSession> session =
        client.initiateUpload(path, overwriteOrNull, status, plan.batchSize);
    if (session.failed()) {
      return session.failure;
    }
    Failure failure;
    try {
      failure = multipartUpload(session.value, data, plan, status);
    } catch (RuntimeException | Error e) {
      session.value.abort();
      throw e;
    }
    if (failure != null) {
      session.value.abort();
    }
    return failure;
  }

  static Failure multipartUpload(
      MultipartSession session,
      FilesExtUploadData data,
      FilesExtUploadPlan plan,
      TransferStatus status) {
    throwIfInterrupted();
    Part first = nextPart(data, plan.partSize);
    if (first == null) {
      // plan() sends empty data in a single shot.
      throw new IllegalStateException("A multipart upload was planned for empty data");
    }
    // The first part goes alone: its ETag is the commit point.
    Result<String> etag = session.putPart(first.number, first.data, status);
    if (etag.failed()) {
      return etag.failure;
    }
    status.commit();
    data.dropReplayBuffer();
    Map<Integer, String> etags = new TreeMap<>();
    etags.put(first.number, etag.value);
    Long size = data.sizeOrNull();
    int threads =
        size == null
            ? plan.parallelism
            : (int)
                Math.max(
                    1,
                    Math.min(
                        plan.parallelism, FilesExtUploadPlan.partCount(size, plan.partSize) - 1));
    Failure failure =
        runInParallel(
            threads,
            () -> data.nextPart(plan.partSize),
            (part, partStatus) -> {
              Result<String> partEtag = session.putPart(part.number, part.data, partStatus);
              if (partEtag.failed()) {
                return partEtag.failure;
              }
              synchronized (etags) {
                etags.put(part.number, partEtag.value);
              }
              return null;
            },
            status);
    if (failure != null) {
      return failure;
    }
    return session.complete(etags, status);
  }

  private static Part nextPart(FilesExtUploadData data, int size) {
    try {
      return data.nextPart(size);
    } catch (IOException e) {
      throw FilesExtRetry.unwrap(e);
    }
  }

  /**
   * Runs {@code work} on up to {@code parallelism} threads until {@code next} returns null. {@code
   * next} is called under a lock. The first failure cancels the status, so no new item starts, and
   * is returned once every running item has finished. An exception from either becomes a walk
   * failure.
   *
   * <p>With more than one thread, the threads are this call's own, and are gone when it returns. If
   * the calling thread is interrupted, the transfer is cancelled, the call waits for the running
   * items to finish, and throws {@code DatabricksException("Current thread was interrupted")} with
   * the interrupt status set.
   */
  static <T> Failure runInParallel(
      int parallelism, NextItem<T> next, Work<T> work, TransferStatus status) {
    Object lock = new Object();
    List<Failure> failures = new ArrayList<>();
    Runnable worker =
        () -> {
          while (true) {
            // On the calling thread, an interrupt between successful parts stops the transfer too.
            throwIfInterrupted();
            T item;
            try {
              synchronized (lock) {
                if (status.cancelled()) {
                  return;
                }
                item = next.next();
              }
            } catch (Exception e) {
              rethrowIfInterrupted(e);
              fail(lock, failures, new Failure(FilesExtRetry.unwrap(e), Decision.WALK), status);
              return;
            }
            if (item == null) {
              return;
            }
            Failure failure;
            try {
              failure = work.run(item, status);
            } catch (Exception e) {
              rethrowIfInterrupted(e);
              LOG.warn("Unexpected error in a parallel transfer: {}", e.toString(), e);
              failure = new Failure(FilesExtRetry.unwrap(e), Decision.WALK);
            }
            if (failure != null) {
              fail(lock, failures, failure, status);
              return;
            }
          }
        };
    if (parallelism <= 1) {
      worker.run();
    } else {
      // An interrupt already pending starts no thread: no part starts after an interrupt.
      throwIfInterrupted();
      runOnOwnThreads(parallelism, worker, status);
    }
    synchronized (lock) {
      return failures.isEmpty() ? null : failures.get(0);
    }
  }

  /**
   * On the calling thread (parallelism 1), an interrupt fails the transfer as the retry loop threw
   * it, rather than walking: the caller asked to stop, so no other endpoint is tried. The workers
   * of a parallel transfer are never interrupted.
   */
  private static void throwIfInterrupted() {
    if (Thread.currentThread().isInterrupted()) {
      throw new DatabricksException("Current thread was interrupted", new InterruptedException());
    }
  }

  private static void rethrowIfInterrupted(Exception e) {
    if (Thread.currentThread().isInterrupted()) {
      throw e instanceof RuntimeException
          ? (RuntimeException) e
          : new DatabricksException("Current thread was interrupted", e);
    }
  }

  private static void fail(
      Object lock, List<Failure> failures, Failure failure, TransferStatus status) {
    synchronized (lock) {
      if (failures.isEmpty()) {
        failures.add(failure);
      } else if (!(failure.error instanceof FilesExtRetry.Cancelled)) {
        // The first failure decides; the others are only logged.
        LOG.info("Another part of the transfer failed too: {}", failure.error.toString());
      }
      status.cancel();
    }
  }

  private static void runOnOwnThreads(int threads, Runnable worker, TransferStatus status) {
    ExecutorService pool = Executors.newFixedThreadPool(threads, new TransferThreads());
    boolean interrupted = false;
    Throwable thrown = null;
    try {
      List<Future<?>> running = new ArrayList<>();
      try {
        for (int i = 0; i < threads; i++) {
          running.add(pool.submit(worker));
        }
      } catch (RuntimeException | Error e) {
        // The threads already started stop at their next item.
        status.cancel();
        throw e;
      }
      for (Future<?> future : running) {
        while (true) {
          try {
            future.get();
            break;
          } catch (InterruptedException e) {
            // Stop starting items; the running ones finish, so no worker is interrupted.
            interrupted = true;
            status.cancel();
          } catch (ExecutionException e) {
            // Only an Error escapes the worker, which turns exceptions into failures.
            if (thrown == null) {
              thrown = e.getCause();
            }
            status.cancel();
            break;
          }
        }
      }
    } finally {
      pool.shutdown();
      while (true) {
        try {
          if (pool.awaitTermination(1, TimeUnit.MINUTES)) {
            break;
          }
        } catch (InterruptedException e) {
          interrupted = true;
          status.cancel();
        }
      }
    }
    // An interrupt that came once every part had finished still stops the transfer.
    interrupted |= Thread.interrupted();
    if (thrown instanceof Error) {
      if (interrupted) {
        Thread.currentThread().interrupt();
      }
      throw (Error) thrown;
    }
    if (interrupted) {
      Thread.currentThread().interrupt();
      throw new DatabricksException("Current thread was interrupted", new InterruptedException());
    }
    if (thrown != null) {
      throw new DatabricksException(thrown.getMessage(), thrown);
    }
  }

  /** Daemon threads, so a transfer never keeps the JVM alive, named for thread dumps. */
  private static final class TransferThreads implements ThreadFactory {
    private static final AtomicInteger COUNT = new AtomicInteger();

    @Override
    public Thread newThread(Runnable r) {
      Thread thread = new Thread(r, TRANSFER_THREAD_NAME + COUNT.incrementAndGet());
      thread.setDaemon(true);
      return thread;
    }
  }
}

package edu.os2.plagiarismchecker.concurrency;

import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.SubmissionPair;
import edu.os2.plagiarismchecker.model.WorkerStatus;
import edu.os2.plagiarismchecker.orchestration.ProgressListener;

/**
 * Phase 2 worker: repeatedly takes the next pair from the shared {@link PairQueue}, compares it,
 * writes the protected matrix/suspicious list, and reports progress.
 *
 * <p>OWNER: Andrew. Runs off the EDT. Always counts down the latch in {@code finally} so the
 * orchestrator can never hang, even if a comparison or a GUI callback fails.</p>
 */
public final class ComparisonWorker implements Runnable {

    /** Functional view of Sama's PairComparator, so tests can supply a fake comparison. */
    @FunctionalInterface
    public interface PairComparison {
        SimilarityResult compare(SubmissionPair pair, double thresholdPercent);
    }

    private final int workerId;
    private final PairQueue pairQueue;
    private final PairComparison comparator;
    private final SimilarityMatrix matrix;
    private final SuspiciousPairRegistry registry;
    private final WorkerStatusTracker statusTracker;
    private final double thresholdPercent;
    private final ProgressListener listener;
    private final CountDownLatch doneLatch;
    private final AtomicInteger comparedCounter;
    private final int totalPairs;
    private final long stepDelayMillis;

    public ComparisonWorker(int workerId,
                            PairQueue pairQueue,
                            PairComparison comparator,
                            SimilarityMatrix matrix,
                            SuspiciousPairRegistry registry,
                            WorkerStatusTracker statusTracker,
                            double thresholdPercent,
                            ProgressListener listener,
                            CountDownLatch doneLatch,
                            AtomicInteger comparedCounter,
                            int totalPairs,
                            long stepDelayMillis) {
        this.workerId = workerId;
        this.pairQueue = pairQueue;
        this.comparator = comparator;
        this.matrix = matrix;
        this.registry = registry;
        this.statusTracker = statusTracker;
        this.thresholdPercent = thresholdPercent;
        this.listener = listener;
        this.doneLatch = doneLatch;
        this.comparedCounter = comparedCounter;
        this.totalPairs = totalPairs;
        this.stepDelayMillis = Math.max(0L, stepDelayMillis);
    }

    /** Drain the queue, comparing every pair exactly once. */
    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Optional<SubmissionPair> next = pairQueue.pollNext();
                if (next.isEmpty()) {
                    break;
                }

                SubmissionPair pair = next.get();
                String activity = describe(null, pair);
                long startedNanos = System.nanoTime();
                statusTracker.update(workerId, activity, 0L);
                notifyStatus(activity, 0L);

                try {
                    SimilarityResult result = comparator.compare(pair, thresholdPercent);

                    // Both cells are written: the matrix is symmetric and the GUI colors
                    // whichever cell is rendered first.
                    matrix.set(pair.leftIndex(), pair.rightIndex(), result.similarityPercent());
                    matrix.set(pair.rightIndex(), pair.leftIndex(), result.similarityPercent());
                    registry.recordIfSuspicious(result);

                    long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startedNanos);
                    statusTracker.update(workerId, activity, elapsedMillis);
                    notifyStatus(activity, elapsedMillis);

                    int compared = comparedCounter.incrementAndGet();
                    listener.onPairCompared(result, compared, totalPairs);
                    pauseBetweenPairs();
                } catch (RuntimeException e) {
                    reportError(e);
                    break;
                }
            }
        } catch (RuntimeException e) {
            reportError(e);
        } finally {
            statusTracker.update(workerId, "Finished", 0L);
            notifyStatus("Finished", 0L);
            doneLatch.countDown();
        }
    }

    /** Human-readable activity, e.g. "Comparing Team 3 vs Team 7". */
    static String describe(SimilarityResult result, SubmissionPair pair) {
        return "Comparing " + pair.left().name() + " vs " + pair.right().name();
    }

    /** Optional delay so real-time GUI updates are visible during a demo. */
    private void pauseBetweenPairs() {
        if (stepDelayMillis == 0L) {
            return;
        }
        try {
            Thread.sleep(stepDelayMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Never let a broken GUI callback kill a worker or prevent the latch countdown. */
    private void notifyStatus(String activity, long elapsedMillis) {
        try {
            listener.onWorkerStatusChanged(new WorkerStatus(workerId, activity, elapsedMillis));
        } catch (RuntimeException ignored) {
            // GUI problems are reported separately if they are fatal; a status refresh is not.
        }
    }

    private void reportError(Throwable cause) {
        try {
            listener.onError("comparison", cause);
        } catch (RuntimeException ignored) {
            // Avoid masking the original failure with a secondary GUI failure.
        }
    }
}

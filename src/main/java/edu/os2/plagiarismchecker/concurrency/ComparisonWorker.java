package edu.os2.plagiarismchecker.concurrency;

import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.SubmissionPair;
import edu.os2.plagiarismchecker.model.WorkerStatus;
import edu.os2.plagiarismchecker.orchestration.ProgressListener;

public final class ComparisonWorker implements Runnable {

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

    @Override
    public void run() {
        long cumulativeMicros = 0L;
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Optional<SubmissionPair> next = pairQueue.pollNext();
                if (next.isEmpty()) {
                    break;
                }

                SubmissionPair pair = next.get();
                String activity = describe(null, pair);
                long startedNanos = System.nanoTime();
                statusTracker.update(workerId, activity, cumulativeMicros);
                notifyStatus(activity, cumulativeMicros);

                try {
                    SimilarityResult result = comparator.compare(pair, thresholdPercent);

                    matrix.set(pair.leftIndex(), pair.rightIndex(), result.similarityPercent());
                    matrix.set(pair.rightIndex(), pair.leftIndex(), result.similarityPercent());
                    registry.recordIfSuspicious(result);

                    long elapsedMicros = TimeUnit.NANOSECONDS.toMicros(System.nanoTime() - startedNanos);
                    cumulativeMicros += elapsedMicros;
                    statusTracker.update(workerId, activity, cumulativeMicros);
                    notifyStatus(activity, cumulativeMicros);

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
            statusTracker.update(workerId, "Finished", cumulativeMicros);
            notifyStatus("Finished", cumulativeMicros);
            doneLatch.countDown();
        }
    }

    static String describe(SimilarityResult result, SubmissionPair pair) {
        return "Comparing " + pair.left().name() + " vs " + pair.right().name();
    }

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

    private void notifyStatus(String activity, long elapsedMicros) {
        try {
            listener.onWorkerStatusChanged(new WorkerStatus(workerId, activity, elapsedMicros));
        } catch (RuntimeException ignored) {

        }
    }

    private void reportError(Throwable cause) {
        try {
            listener.onError("comparison", cause);
        } catch (RuntimeException ignored) {

        }
    }
}

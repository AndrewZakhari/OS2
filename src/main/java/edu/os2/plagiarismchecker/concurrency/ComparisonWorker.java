package edu.os2.plagiarismchecker.concurrency;

import java.util.concurrent.CountDownLatch;

import edu.os2.plagiarismchecker.comparison.PairComparator;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.SubmissionPair;
import edu.os2.plagiarismchecker.orchestration.ProgressListener;

/**
 * Phase 2 worker: repeatedly takes the next pair from the shared {@link PairQueue}, compares it,
 * writes the protected matrix/suspicious list, and reports progress.
 *
 * <p>OWNER: Andrew. Runs off the EDT. Must count down the latch in a finally block so the
 * orchestrator can never hang.</p>
 */
public final class ComparisonWorker implements Runnable {

    private final int workerId;
    private final PairQueue pairQueue;
    private final PairComparator comparator;
    private final SimilarityMatrix matrix;
    private final SuspiciousPairRegistry registry;
    private final WorkerStatusTracker statusTracker;
    private final double thresholdPercent;
    private final ProgressListener listener;
    private final CountDownLatch doneLatch;

    public ComparisonWorker(int workerId,
                            PairQueue pairQueue,
                            PairComparator comparator,
                            SimilarityMatrix matrix,
                            SuspiciousPairRegistry registry,
                            WorkerStatusTracker statusTracker,
                            double thresholdPercent,
                            ProgressListener listener,
                            CountDownLatch doneLatch) {
        this.workerId = workerId;
        this.pairQueue = pairQueue;
        this.comparator = comparator;
        this.matrix = matrix;
        this.registry = registry;
        this.statusTracker = statusTracker;
        this.thresholdPercent = thresholdPercent;
        this.listener = listener;
        this.doneLatch = doneLatch;
    }

    /**
     * TODO(Andrew): loop while pairs remain; update worker status ("Comparing A vs B"), poll a
     * pair, compare it, write matrix (both symmetric cells) and suspicious registry, and emit
     * onPairCompared. Always countDown() in finally and report errors via listener.onError.
     */
    @Override
    public void run() {
        throw new UnsupportedOperationException("TODO(Andrew): implement ComparisonWorker.run()");
    }

    /** Helper for the status text. TODO(Andrew): format e.g. "Comparing Team 3 vs Team 7". */
    static String describe(SimilarityResult result, SubmissionPair pair) {
        throw new UnsupportedOperationException("TODO(Andrew): implement ComparisonWorker.describe()");
    }
}

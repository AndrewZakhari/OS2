package edu.os2.plagiarismchecker.orchestration;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import edu.os2.plagiarismchecker.comparison.PairComparator;
import edu.os2.plagiarismchecker.config.AppConfig;
import edu.os2.plagiarismchecker.concurrency.ComparisonWorker;
import edu.os2.plagiarismchecker.concurrency.PairQueue;
import edu.os2.plagiarismchecker.concurrency.SimilarityMatrix;
import edu.os2.plagiarismchecker.concurrency.SuspiciousPairRegistry;
import edu.os2.plagiarismchecker.concurrency.WorkerStatusTracker;
import edu.os2.plagiarismchecker.exception.PlagiarismCheckerException;
import edu.os2.plagiarismchecker.model.CheckReport;
import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.Submission;
import edu.os2.plagiarismchecker.model.SubmissionPair;
import edu.os2.plagiarismchecker.preparation.SubmissionLoader;
import edu.os2.plagiarismchecker.preparation.SubmissionPreparer;

/**
 * Orchestrates the two phases of the OS assignment and owns all thread coordination.
 *
 * <p>OWNER: Andrew. Never call this from the EDT — Nada runs it on a background thread.</p>
 *
 * <p>The small functional interfaces below are seams for tests: the public constructor wires the
 * real (concrete) collaborators, while a package-private constructor lets tests supply fakes
 * without changing any other developer's code.</p>
 */
public final class PlagiarismCheckService {

    @FunctionalInterface
    interface SubmissionSource {
        List<Submission> load(Path root) throws PlagiarismCheckerException;
    }

    @FunctionalInterface
    interface Preparation {
        PreparedSubmission prepare(Submission submission);
    }

    @FunctionalInterface
    interface Comparison {
        SimilarityResult compare(SubmissionPair pair, double thresholdPercent);
    }

    private final AppConfig config;
    private final SubmissionSource source;
    private final Preparation preparation;
    private final PairGenerator pairGenerator;
    private final Comparison comparison;

    /** Production constructor: wires Ameer's and Sama's concrete collaborators. */
    public PlagiarismCheckService(AppConfig config,
                                  SubmissionLoader submissionLoader,
                                  SubmissionPreparer submissionPreparer,
                                  PairGenerator pairGenerator,
                                  PairComparator pairComparator) {
        this(config,
             submissionLoader::load,
             submissionPreparer::prepare,
             pairGenerator,
             pairComparator::compare);
    }

    /** Test seam — package-private, intentionally not part of the public API. */
    PlagiarismCheckService(AppConfig config,
                           SubmissionSource source,
                           Preparation preparation,
                           PairGenerator pairGenerator,
                           Comparison comparison) {
        this.config = Objects.requireNonNull(config, "config");
        this.source = Objects.requireNonNull(source, "source");
        this.preparation = Objects.requireNonNull(preparation, "preparation");
        this.pairGenerator = Objects.requireNonNull(pairGenerator, "pairGenerator");
        this.comparison = Objects.requireNonNull(comparison, "comparison");
    }

    /**
     * Run the full check and return a final report.
     *
     * <p>Phase 1 prepares every submission on a pool of {@code config.threadCount()} threads and
     * waits for a {@link CountDownLatch} to reach zero before Phase 2 starts — this is the hard
     * barrier required by the PDF. Phase 2 fills a {@link PairQueue}, closes it, starts one
     * {@link ComparisonWorker} per thread and waits for all of them. Every worker writes to the
     * protected {@link SimilarityMatrix} and {@link SuspiciousPairRegistry} and reports progress
     * to the listener.</p>
     *
     * @param listener GUI callback (must marshal to the EDT itself)
     * @return final report with matrix snapshot, sorted suspicious pairs and timings
     * @throws PlagiarismCheckerException on discovery/preparation failure or interruption
     */
    public CheckReport run(ProgressListener listener) throws PlagiarismCheckerException {
        Objects.requireNonNull(listener, "listener");
        long startedNanos = System.nanoTime();

        List<Submission> submissions;
        try {
            submissions = source.load(config.submissionDirectory());
        } catch (PlagiarismCheckerException e) {
            reportError(listener, "discovery", e);
            throw e;
        }
        if (submissions == null) {
            PlagiarismCheckerException e = new PlagiarismCheckerException("Submission source returned null");
            reportError(listener, "discovery", e);
            throw e;
        }

        for (int i = 0; i < submissions.size(); i++) {
            listener.onSubmissionDiscovered(submissions.get(i).name(), i);
        }

        int workerCount = config.threadCount();
        int total = submissions.size();
        ExecutorService pool = Executors.newFixedThreadPool(workerCount);
        try {
            // ---------------- PHASE 1: preparation ----------------
            PreparedSubmission[] prepared = new PreparedSubmission[total];
            AtomicInteger preparedCounter = new AtomicInteger();
            AtomicReference<Throwable> preparationFailure = new AtomicReference<>();
            CountDownLatch preparationLatch = new CountDownLatch(total);

            for (int i = 0; i < total; i++) {
                final int index = i;
                final Submission submission = submissions.get(i);
                pool.execute(() -> {
                    try {
                        prepared[index] = preparation.prepare(submission);
                        int done = preparedCounter.incrementAndGet();
                        listener.onSubmissionPrepared(submission.name(), done, total);
                    } catch (RuntimeException e) {
                        preparationFailure.compareAndSet(null, e);
                    } finally {
                        preparationLatch.countDown();
                    }
                });
            }

            await(preparationLatch, "preparation", listener);
            Throwable failure = preparationFailure.get();
            if (failure != null) {
                PlagiarismCheckerException e =
                        new PlagiarismCheckerException("Preparation failed", failure);
                reportError(listener, "preparation", e);
                throw e;
            }
            listener.onPreparationFinished(total);

            // ---------------- PHASE 2: comparison ----------------
            List<SubmissionPair> pairs;
            try {
                pairs = pairGenerator.generate(Arrays.asList(prepared));
            } catch (RuntimeException e) {
                PlagiarismCheckerException failure2 =
                        new PlagiarismCheckerException("Could not generate submission pairs", e);
                reportError(listener, "pair-generation", failure2);
                throw failure2;
            }

            int totalPairs = pairs.size();
            PairQueue queue = new PairQueue();
            queue.addAll(pairs);
            queue.closeForSubmissions();

            SimilarityMatrix matrix = new SimilarityMatrix(total);
            SuspiciousPairRegistry registry = new SuspiciousPairRegistry();
            WorkerStatusTracker statusTracker = new WorkerStatusTracker(workerCount);
            AtomicInteger comparedCounter = new AtomicInteger();
            CountDownLatch comparisonLatch = new CountDownLatch(workerCount);

            for (int workerId = 1; workerId <= workerCount; workerId++) {
                pool.execute(new ComparisonWorker(
                        workerId, queue, comparison::compare, matrix, registry,
                        statusTracker, config.similarityThreshold(), listener, comparisonLatch,
                        comparedCounter, totalPairs, config.stepDelayMillis()));
            }

            await(comparisonLatch, "comparison", listener);

            long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startedNanos);
            CheckReport report = new CheckReport(
                    matrix.snapshot(),
                    registry.snapshotSortedBySimilarity(),
                    elapsedMillis,
                    comparedCounter.get(),
                    totalPairs);
            listener.onFinished(report);
            return report;
        } finally {
            pool.shutdownNow();
        }
    }

    private static void await(CountDownLatch latch, String phase, ProgressListener listener)
            throws PlagiarismCheckerException {
        try {
            latch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            PlagiarismCheckerException failure =
                    new PlagiarismCheckerException(phase + " was interrupted", e);
            reportError(listener, phase, failure);
            throw failure;
        }
    }

    private static void reportError(ProgressListener listener, String phase, Throwable cause) {
        try {
            listener.onError(phase, cause);
        } catch (RuntimeException ignored) {
            // A broken error callback must not mask the original failure.
        }
    }
}

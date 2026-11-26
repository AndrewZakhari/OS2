package edu.os2.plagiarismchecker.orchestration;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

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
import edu.os2.plagiarismchecker.model.Submission;
import edu.os2.plagiarismchecker.model.SubmissionPair;
import edu.os2.plagiarismchecker.preparation.SubmissionLoader;
import edu.os2.plagiarismchecker.preparation.SubmissionPreparer;

/**
 * Orchestrates the two phases of the OS assignment and owns all thread coordination.
 *
 * <p>OWNER: Andrew. Never call this from the EDT — Nada runs it on a background thread.</p>
 */
public final class PlagiarismCheckService {

    private final AppConfig config;
    private final SubmissionLoader submissionLoader;
    private final SubmissionPreparer submissionPreparer;
    private final PairGenerator pairGenerator;
    private final PairComparator pairComparator;

    public PlagiarismCheckService(AppConfig config,
                                  SubmissionLoader submissionLoader,
                                  SubmissionPreparer submissionPreparer,
                                  PairGenerator pairGenerator,
                                  PairComparator pairComparator) {
        this.config = config;
        this.submissionLoader = submissionLoader;
        this.submissionPreparer = submissionPreparer;
        this.pairGenerator = pairGenerator;
        this.pairComparator = pairComparator;
    }

    /**
     * Run the full check and return a final report.
     *
     * <p>TODO(Andrew): implement the two-phase design:</p>
     * <ol>
     *   <li>main thread: {@code submissionLoader.load(config.submissionDirectory())}, notify
     *       {@code onSubmissionDiscovered};</li>
     *   <li>create a fixed thread pool of {@code config.threadCount()} workers;</li>
     *   <li>PHASE 1: submit preparation tasks, wait for ALL to finish (CountDownLatch/invokeAll)
     *       — comparison must not begin early; emit onSubmissionPrepared + status updates;</li>
     *   <li>PHASE 2: build the pair list, fill and close a {@link PairQueue}, create the protected
     *       {@link SimilarityMatrix}, {@link SuspiciousPairRegistry}, {@link WorkerStatusTracker},
     *       start {@link ComparisonWorker}s with a done latch, and wait for all;</li>
     *   <li>measure with System.nanoTime(), assemble {@link CheckReport}, notify onFinished,
     *       route exceptions to onError, and shut the executor down in finally.</li>
     * </ol>
     *
     * @param listener GUI callback (must be thread-safe / EDT-aware)
     * @return final report
     * @throws PlagiarismCheckerException on unrecoverable discovery/configuration failures
     */
    public CheckReport run(ProgressListener listener) throws PlagiarismCheckerException {
        throw new UnsupportedOperationException("TODO(Andrew): implement PlagiarismCheckService.run()");
    }
}

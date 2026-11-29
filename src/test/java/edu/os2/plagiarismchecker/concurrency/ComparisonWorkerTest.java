package edu.os2.plagiarismchecker.concurrency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.SubmissionPair;
import edu.os2.plagiarismchecker.orchestration.RecordingProgressListener;

/** OWNER: Andrew. */
class ComparisonWorkerTest {

    private static SubmissionPair pair() {
        PreparedSubmission left = new PreparedSubmission("Team 3", List.of("a"));
        PreparedSubmission right = new PreparedSubmission("Team 7", List.of("b"));
        return new SubmissionPair(left, right, 0, 1);
    }

    private static PairQueue queueWith(SubmissionPair pair) {
        PairQueue queue = new PairQueue();
        queue.addAll(List.of(pair));
        queue.closeForSubmissions();
        return queue;
    }

    @Test
    void comparesPairWritesSymmetricMatrixAndCountsDown() {
        RecordingProgressListener listener = new RecordingProgressListener();
        SimilarityMatrix matrix = new SimilarityMatrix(2);
        SuspiciousPairRegistry registry = new SuspiciousPairRegistry();
        WorkerStatusTracker statuses = new WorkerStatusTracker(1);
        CountDownLatch latch = new CountDownLatch(1);
        AtomicInteger counter = new AtomicInteger();

        new ComparisonWorker(1, queueWith(pair()),
                (p, threshold) -> new SimilarityResult(p.leftIndex(), p.rightIndex(), 85.0, true),
                matrix, registry, statuses, 70.0, listener, latch, counter, 1, 0).run();

        assertEquals(0L, latch.getCount());
        assertEquals(85.0, matrix.get(0, 1));
        assertEquals(85.0, matrix.get(1, 0));
        assertEquals(1, registry.snapshotSortedBySimilarity().size());
        assertEquals(1, counter.get());
        assertEquals(1, listener.results().size());
        assertTrue(listener.statuses().stream()
                .anyMatch(status -> status.activity().equals("Comparing Team 3 vs Team 7")));
        assertEquals("Finished", statuses.snapshot().get(0).activity());
    }

    @Test
    void reportsComparisonFailuresAndStillCountsDown() {
        RecordingProgressListener listener = new RecordingProgressListener();
        CountDownLatch latch = new CountDownLatch(1);
        AtomicInteger counter = new AtomicInteger();

        new ComparisonWorker(2, queueWith(pair()),
                (p, threshold) -> { throw new IllegalStateException("boom"); },
                new SimilarityMatrix(2), new SuspiciousPairRegistry(),
                new WorkerStatusTracker(1), 70.0, listener, latch, counter, 1, 0).run();

        assertEquals(0L, latch.getCount());
        assertEquals(0, counter.get());
        assertEquals(1, listener.errors().size());
        assertTrue(listener.events().contains("error:comparison"));
    }

    @Test
    void brokenStatusAndErrorCallbacksDoNotStopTheWorker() {
        RecordingProgressListener listener = new RecordingProgressListener();
        listener.setFailOnStatus(true);
        listener.setFailOnError(true);
        CountDownLatch latch = new CountDownLatch(1);
        AtomicInteger counter = new AtomicInteger();

        new ComparisonWorker(1, queueWith(pair()),
                (p, threshold) -> new SimilarityResult(0, 1, 90.0, true),
                new SimilarityMatrix(2), new SuspiciousPairRegistry(),
                new WorkerStatusTracker(1), 70.0, listener, latch, counter, 1, 1L).run();

        assertEquals(0L, latch.getCount());
        assertEquals(1, counter.get());
    }

    @Test
    void describesActivityWithTeamNames() {
        assertEquals("Comparing Team 3 vs Team 7", ComparisonWorker.describe(null, pair()));
    }
}

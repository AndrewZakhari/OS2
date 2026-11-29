package edu.os2.plagiarismchecker.orchestration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import edu.os2.plagiarismchecker.config.AppConfig;
import edu.os2.plagiarismchecker.exception.PlagiarismCheckerException;
import edu.os2.plagiarismchecker.model.CheckReport;
import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.Submission;
import edu.os2.plagiarismchecker.model.SubmissionPair;

/** OWNER: Andrew. Uses the package-private test seam — no other developer's code is touched. */
class PlagiarismCheckServiceTest {

    @TempDir
    Path tempDir;

    private AppConfig config(int threads) {
        return new AppConfig(tempDir, 70.0, threads, 0L);
    }

    private static List<Submission> submissions(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> new Submission("Team" + i, tempDirForTest(), List.of(), "source" + i))
                .toList();
    }

    private static Path tempDirForTest() {
        return Path.of(".");
    }

    private static PlagiarismCheckService.SubmissionSource sourceOf(List<Submission> submissions) {
        return root -> submissions;
    }

    private static PlagiarismCheckService.Preparation prepareAll() {
        return submission -> new PreparedSubmission(submission.name(), List.of(submission.name()));
    }

    private static PlagiarismCheckService.Comparison compareByIndex() {
        return (pair, threshold) -> {
            double percent = (pair.leftIndex() == 0 && pair.rightIndex() == 1) ? 90.0 : 10.0;
            return new SimilarityResult(pair.leftIndex(), pair.rightIndex(), percent,
                    percent >= threshold);
        };
    }

    @Test
    void runsBothPhasesInOrderAndProducesReport() throws Exception {
        RecordingProgressListener listener = new RecordingProgressListener();
        PlagiarismCheckService service = new PlagiarismCheckService(
                config(2), sourceOf(submissions(3)), prepareAll(), new PairGenerator(), compareByIndex());

        CheckReport report = service.run(listener);

        List<String> events = listener.events();
        assertEquals(3, listener.countEvent("discovered:"));
        assertEquals(3, listener.countEvent("prepared:"));
        assertTrue(events.contains("preparationFinished"));
        assertTrue(events.contains("finished"));
        assertTrue(listener.errors().isEmpty());

        int lastPrepared = lastIndexStartingWith(events, "prepared:");
        int barrier = events.indexOf("preparationFinished");
        int firstComparison = events.indexOf("pairCompared");
        assertTrue(lastPrepared < barrier, "comparison barrier must follow all preparation");
        assertTrue(barrier < firstComparison, "comparison must not start before the barrier");

        assertEquals(3, report.totalPairs());
        assertEquals(3, report.comparedPairs());
        assertEquals(3, listener.results().size());
        assertEquals(1, report.suspiciousPairs().size());
        assertEquals(90.0, report.suspiciousPairs().get(0).similarityPercent());
        assertEquals(90.0, report.similarityMatrix()[0][1]);
        assertEquals(90.0, report.similarityMatrix()[1][0]);
        assertTrue(report.totalExecutionMillis() >= 0L);
    }

    @Test
    void multipleWorkersCompareEveryPairExactlyOnce() throws Exception {
        RecordingProgressListener listener = new RecordingProgressListener();
        PlagiarismCheckService service = new PlagiarismCheckService(
                config(4), sourceOf(submissions(6)), prepareAll(), new PairGenerator(), compareByIndex());

        CheckReport report = service.run(listener);

        assertEquals(15, report.totalPairs());
        assertEquals(15, report.comparedPairs());
        assertEquals(15, listener.results().size());
        assertTrue(listener.errors().isEmpty());
    }

    @Test
    void preparationFailureStopsBeforeComparison() {
        RecordingProgressListener listener = new RecordingProgressListener();
        PlagiarismCheckService service = new PlagiarismCheckService(config(2),
                sourceOf(submissions(3)),
                submission -> { throw new IllegalStateException("bad source"); },
                new PairGenerator(), compareByIndex());

        assertThrows(PlagiarismCheckerException.class, () -> service.run(listener));
        assertTrue(!listener.events().contains("preparationFinished"));
        assertEquals(0, listener.countEvent("pairCompared"));
        assertEquals(1, listener.errors().size());
    }

    @Test
    void discoveryFailureIsReported() {
        RecordingProgressListener listener = new RecordingProgressListener();
        PlagiarismCheckService.SubmissionSource failing = root -> {
            throw new PlagiarismCheckerException("cannot read directory");
        };
        PlagiarismCheckService service = new PlagiarismCheckService(
                config(1), failing, prepareAll(), new PairGenerator(), compareByIndex());

        assertThrows(PlagiarismCheckerException.class, () -> service.run(listener));
        assertEquals(1, listener.errors().size());
        assertTrue(listener.events().contains("error:discovery"));
    }

    @Test
    void nullSubmissionListIsReportedAsDiscoveryFailure() {
        RecordingProgressListener listener = new RecordingProgressListener();
        PlagiarismCheckService service = new PlagiarismCheckService(
                config(1), root -> null, prepareAll(), new PairGenerator(), compareByIndex());

        assertThrows(PlagiarismCheckerException.class, () -> service.run(listener));
        assertEquals(1, listener.errors().size());
    }

    @Test
    void failingErrorCallbackDoesNotMaskOriginalFailure() {
        RecordingProgressListener listener = new RecordingProgressListener();
        listener.setFailOnError(true);
        PlagiarismCheckService.SubmissionSource failing = root -> {
            throw new PlagiarismCheckerException("cannot read directory");
        };
        PlagiarismCheckService service = new PlagiarismCheckService(
                config(1), failing, prepareAll(), new PairGenerator(), compareByIndex());

        assertThrows(PlagiarismCheckerException.class, () -> service.run(listener));
    }

    private static int lastIndexStartingWith(List<String> events, String prefix) {
        for (int i = events.size() - 1; i >= 0; i--) {
            if (events.get(i).startsWith(prefix)) {
                return i;
            }
        }
        return -1;
    }
}

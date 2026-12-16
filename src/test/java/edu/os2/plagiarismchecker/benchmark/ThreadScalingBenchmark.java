package edu.os2.plagiarismchecker.benchmark;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import edu.os2.plagiarismchecker.comparison.NgramGenerator;
import edu.os2.plagiarismchecker.comparison.PairComparator;
import edu.os2.plagiarismchecker.comparison.SimilarityCalculator;
import edu.os2.plagiarismchecker.config.AppConfig;
import edu.os2.plagiarismchecker.model.CheckReport;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.WorkerStatus;
import edu.os2.plagiarismchecker.orchestration.PairGenerator;
import edu.os2.plagiarismchecker.orchestration.PlagiarismCheckService;
import edu.os2.plagiarismchecker.orchestration.ProgressListener;
import edu.os2.plagiarismchecker.preparation.IdentifierReplacer;
import edu.os2.plagiarismchecker.preparation.SourceNormalizer;
import edu.os2.plagiarismchecker.preparation.SubmissionLoader;
import edu.os2.plagiarismchecker.preparation.SubmissionPreparer;
import edu.os2.plagiarismchecker.preparation.Tokenizer;

/**
 * Small command-line benchmark for comparing 1 thread vs many threads.
 *
 * <p>OWNER: Andrew. This class is intentionally not named {@code *Test}, so Maven Surefire does
 * not run it during {@code mvn verify}.</p>
 *
 * <p>Usage:</p>
 * <pre>
 *   ThreadScalingBenchmark [directory] [repeats] [stepDelayMillis] [threads...]
 * </pre>
 *
 * <p>Example: {@code ThreadScalingBenchmark src/test/resources/testdata/large/submissions 2 0 1,2,4,8,16}.
 * Set {@code stepDelayMillis} to 1-2 to exaggerate the GUI's real-time updates; leave it at 0 to
 * measure pure computation.</p>
 */
public final class ThreadScalingBenchmark {

    private static final String DEFAULT_DIRECTORY = "src/test/resources/testdata/large/submissions";
    private static final double THRESHOLD = 70.0;

    private ThreadScalingBenchmark() {
        // utility class
    }

    public static void main(String[] args) throws Exception {
        Path directory = Path.of(args.length > 0 ? args[0] : DEFAULT_DIRECTORY);
        int repeats = args.length > 1 ? Integer.parseInt(args[1]) : 2;
        long stepDelayMillis = args.length > 2 ? Long.parseLong(args[2]) : 0L;
        int[] threadCounts = args.length > 3
                ? parseThreadCounts(args[3])
                : new int[] {1, 2, 4, 8, 16};

        int available = AppConfig.defaultThreadCount();
        System.out.printf("Submissions: %s%n", directory);
        System.out.printf("Available processors: %d%n", available);
        System.out.printf("Step delay per pair: %d ms%n", stepDelayMillis);
        System.out.println("Warming up...");
        runOnce(directory, 2, 0L);

        System.out.println();
        System.out.printf("%-8s %-8s %-12s %-12s %-14s%n",
                "threads", "pairs", "suspicious", "best ms", "pairs/sec");
        for (int threads : threadCounts) {
            if (threads < 1 || threads > available) {
                System.out.printf("%-8d skipped (available processors: %d)%n", threads, available);
                continue;
            }
            long bestMillis = Long.MAX_VALUE;
            CheckReport report = null;
            for (int repeat = 0; repeat < repeats; repeat++) {
                long started = System.nanoTime();
                report = runOnce(directory, threads, stepDelayMillis);
                long elapsed = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - started);
                bestMillis = Math.min(bestMillis, elapsed);
            }
            int pairs = report.totalPairs();
            double throughput = pairs * 1000.0 / Math.max(1L, bestMillis);
            System.out.printf("%-8d %-8d %-12d %-12d %,14.0f%n",
                    threads, pairs, report.suspiciousPairs().size(), bestMillis, throughput);
        }
    }

    private static CheckReport runOnce(Path directory, int threads, long stepDelayMillis)
            throws Exception {
        AppConfig config = new AppConfig(directory, THRESHOLD, threads, stepDelayMillis);
        PlagiarismCheckService service = new PlagiarismCheckService(
                config,
                new SubmissionLoader(),
                new SubmissionPreparer(
                        new SourceNormalizer(), new IdentifierReplacer(), new Tokenizer()),
                new PairGenerator(),
                new PairComparator(new NgramGenerator(), new SimilarityCalculator()));
        return service.run(new NoOpListener());
    }

    private static int[] parseThreadCounts(String text) {
        return Arrays.stream(text.split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .mapToInt(Integer::parseInt)
                .toArray();
    }

    /** Discards all progress events so callback cost does not affect the timing. */
    private static final class NoOpListener implements ProgressListener {
        @Override public void onSubmissionDiscovered(String name, int index) { }
        @Override public void onSubmissionPrepared(String name, int done, int total) { }
        @Override public void onPreparationFinished(int total) { }
        @Override public void onPairCompared(SimilarityResult result, int done, int total) { }
        @Override public void onWorkerStatusChanged(WorkerStatus status) { }
        @Override public void onFinished(CheckReport report) { }
        @Override public void onError(String phase, Throwable cause) {
            System.out.println("ERROR in " + phase + ": " + cause);
        }
    }
}

package edu.os2.plagiarismchecker.gui;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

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

public class GuiController implements ProgressListener {

    private static final long TABLE_REFRESH_INTERVAL_MILLIS = 100L;
    private static final long STATUS_REFRESH_INTERVAL_MILLIS = 50L;

    private final MainFrame frame;

    private final List<String> submissionNames = new ArrayList<>();

    private final List<SimilarityResult> suspiciousPairs =
            new ArrayList<>();

    private final Map<Integer, WorkerStatus> workerStatuses =
            new HashMap<>();

    private long startTimeMillis;
    private long lastTableRefreshMillis;
    private long lastStatusRefreshMillis;

    public GuiController(MainFrame frame) {
        this.frame = frame;

        frame.inputPanel().setStartAction(this::startCheck);
    }

    private void startCheck() {

        Path directory = frame.inputPanel().getDirectory();
        double threshold = frame.inputPanel().getThreshold();
        int threadCount = frame.inputPanel().getThreadCount();

        if (directory == null) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Please select a submissions directory.",
                    "Missing Directory",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (threshold < 0 || threshold > 100) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Similarity threshold must be between 0 and 100.",
                    "Invalid Threshold",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int maxThreads = AppConfig.defaultThreadCount();
        if (threadCount < 1 || threadCount > maxThreads) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Worker threads must be between 1 and " + maxThreads + ".",
                    "Invalid Thread Count",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        submissionNames.clear();
        suspiciousPairs.clear();
        workerStatuses.clear();

        frame.matrixPanel().setMatrix(
                new double[0][0],
                List.of()
        );

        frame.suspiciousPairsPanel().setResults(
                List.of()
        );

        frame.threadStatusPanel().setStatuses(
                List.of()
        );

        frame.progressPanel().setProgress(0, 0);
        frame.progressPanel().setElapsedMillis(0);
        frame.progressPanel().setPhase("Starting");

        frame.inputPanel().setRunning(true);

        startTimeMillis = System.currentTimeMillis();
        lastTableRefreshMillis = startTimeMillis;
        lastStatusRefreshMillis = startTimeMillis;

        Thread backgroundThread = new Thread(() -> {

            try {
                AppConfig baseConfig = AppConfig.load();

                AppConfig selectedConfig = new AppConfig(
                        directory,
                        threshold,
                        threadCount,
                        baseConfig.stepDelayMillis()
                );

                PlagiarismCheckService service =
                        buildService(selectedConfig);

                service.run(this);

            } catch (Exception exception) {

                onError("Startup", exception);

            } finally {

                onEdt(() -> frame.inputPanel().setRunning(false));
            }

        }, "plagiarism-check-runner");

        backgroundThread.start();
    }

    private PlagiarismCheckService buildService(AppConfig config) {

        SourceNormalizer normalizer = new SourceNormalizer();

        IdentifierReplacer identifierReplacer =
                new IdentifierReplacer();

        Tokenizer tokenizer = new Tokenizer();

        SubmissionPreparer submissionPreparer =
                new SubmissionPreparer(
                        normalizer,
                        identifierReplacer,
                        tokenizer
                );

        NgramGenerator ngramGenerator =
                new NgramGenerator();

        SimilarityCalculator similarityCalculator =
                new SimilarityCalculator();

        PairComparator pairComparator =
                new PairComparator(
                        ngramGenerator,
                        similarityCalculator
                );

        SubmissionLoader submissionLoader =
                new SubmissionLoader();

        PairGenerator pairGenerator =
                new PairGenerator();

        return new PlagiarismCheckService(
                config,
                submissionLoader,
                submissionPreparer,
                pairGenerator,
                pairComparator
        );
    }

    @Override
    public void onSubmissionDiscovered(String name, int index) {

        onEdt(() -> {

            while (submissionNames.size() <= index) {
                submissionNames.add("");
            }

            submissionNames.set(index, name);
        });
    }

    @Override
    public void onSubmissionPrepared(
            String name,
            int preparedCount,
            int total
    ) {

        onEdt(() -> {

            frame.progressPanel().setPhase("Preparing Submissions");

            frame.progressPanel().setProgress(
                    preparedCount,
                    total
            );

            updateElapsedTime();
        });
    }

    @Override
    public void onPreparationFinished(int total) {

        onEdt(() -> {

            frame.matrixPanel().setMatrix(
                    new double[total][total],
                    submissionNames
            );

            frame.progressPanel().setPhase("Comparing Submissions");

            int totalPairs = PairGenerator.pairCount(total);

            frame.progressPanel().setProgress(
                    0,
                    totalPairs
            );

            updateElapsedTime();
        });
    }

    @Override
    public void onPairCompared(
            SimilarityResult result,
            int comparedCount,
            int totalPairs
    ) {

        onEdt(() -> {

            frame.matrixPanel().setCell(
                    result.leftIndex(),
                    result.rightIndex(),
                    result.similarityPercent(),
                    result.suspicious()
            );

            if (result.suspicious()) {

                suspiciousPairs.add(result);

                long now = System.currentTimeMillis();
                if (now - lastTableRefreshMillis >= TABLE_REFRESH_INTERVAL_MILLIS) {
                    refreshSuspiciousTable();
                    lastTableRefreshMillis = now;
                }
            }

            frame.progressPanel().setPhase("Comparing Submissions");

            frame.progressPanel().setProgress(
                    comparedCount,
                    totalPairs
            );

            updateElapsedTime();
        });
    }

    @Override
    public void onWorkerStatusChanged(WorkerStatus status) {

        onEdt(() -> {

            workerStatuses.put(
                    status.workerId(),
                    status
            );

            long now = System.currentTimeMillis();
            if (now - lastStatusRefreshMillis >= STATUS_REFRESH_INTERVAL_MILLIS) {
                List<WorkerStatus> statuses =
                        new ArrayList<>(workerStatuses.values());

                statuses.sort(
                        Comparator.comparingInt(WorkerStatus::workerId)
                );

                frame.threadStatusPanel().setStatuses(statuses);
                lastStatusRefreshMillis = now;
            }
        });
    }

    @Override
    public void onFinished(CheckReport report) {

        onEdt(() -> {

            frame.progressPanel().setPhase("Completed");

            frame.progressPanel().setProgress(
                    report.comparedPairs(),
                    report.totalPairs()
            );

            long totalWallMillis = System.currentTimeMillis() - startTimeMillis;

            frame.progressPanel().setElapsedMillis(totalWallMillis);

            suspiciousPairs.clear();
            suspiciousPairs.addAll(report.suspiciousPairs());
            refreshSuspiciousTable();

            List<WorkerStatus> finalStatuses =
                    new ArrayList<>(workerStatuses.values());

            finalStatuses.sort(
                    Comparator.comparingInt(WorkerStatus::workerId)
            );

            frame.threadStatusPanel().setStatuses(finalStatuses);

            frame.inputPanel().setRunning(false);

            JOptionPane.showMessageDialog(
                    frame,
                    "Plagiarism check completed successfully!\n"
                            + "Compared pairs: "
                            + report.comparedPairs()
                            + " / "
                            + report.totalPairs()
                            + "\nSuspicious pairs: "
                            + report.suspiciousPairs().size()
                            + "\nExecution time: "
                            + String.format(
                                    "%.2f seconds",
                                    totalWallMillis / 1000.0
                            )
                            + "\nChecker time: "
                            + String.format(
                                    "%.2f seconds",
                                    report.totalExecutionMillis() / 1000.0
                            ),
                    "Completed",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    }

    @Override
    public void onError(String phase, Throwable cause) {

        onEdt(() -> {

            frame.progressPanel().setPhase("Error: " + phase);

            frame.inputPanel().setRunning(false);

            String message = cause == null
                    ? "An unknown error occurred."
                    : cause.getMessage();

            if (message == null || message.isBlank()) {
                message = cause == null
                        ? "An unknown error occurred."
                        : cause.toString();
            }

            JOptionPane.showMessageDialog(
                    frame,
                    "An error occurred during "
                            + phase
                            + ":\n"
                            + message,
                    "Plagiarism Checker Error",
                    JOptionPane.ERROR_MESSAGE
            );
        });
    }

    private void updateElapsedTime() {

        long elapsed = System.currentTimeMillis() - startTimeMillis;

        frame.progressPanel().setElapsedMillis(elapsed);
    }

    private void refreshSuspiciousTable() {

        suspiciousPairs.sort(
                Comparator.comparingDouble(
                        SimilarityResult::similarityPercent
                ).reversed()
        );

        frame.suspiciousPairsPanel().setResults(
                new ArrayList<>(suspiciousPairs)
        );
    }

    private void onEdt(Runnable task) {

        if (SwingUtilities.isEventDispatchThread()) {
            task.run();
        } else {
            SwingUtilities.invokeLater(task);
        }
    }
}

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

    private final MainFrame frame;

    // Submission names in the same order as their matrix indexes.
    private final List<String> submissionNames = new ArrayList<>();

    // Suspicious pairs received during comparison.
    private final List<SimilarityResult> suspiciousPairs =
            new ArrayList<>();

    // Latest status for each worker.
    private final Map<Integer, WorkerStatus> workerStatuses =
            new HashMap<>();

    private long startTimeMillis;

    public GuiController(MainFrame frame) {
        this.frame = frame;

        frame.inputPanel().setStartAction(this::startCheck);
    }

    /**
     * Starts the plagiarism check in a background thread.
     */
    private void startCheck() {

        Path directory = frame.inputPanel().getDirectory();
        double threshold = frame.inputPanel().getThreshold();
        int threadCount = frame.inputPanel().getThreadCount();

        // Validate the selected directory.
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

        if (threadCount < 0) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Thread count cannot be negative.",
                    "Invalid Thread Count",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        // Reset previous results.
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

        // Run the service outside the Swing Event Dispatch Thread.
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

    /**
     * Creates all required backend objects and connects them
     * to the plagiarism checking service.
     */
    private PlagiarismCheckService buildService(AppConfig config) {

        // Preparation dependencies.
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

        // Comparison dependencies.
        NgramGenerator ngramGenerator =
                new NgramGenerator();

        SimilarityCalculator similarityCalculator =
                new SimilarityCalculator();

        PairComparator pairComparator =
                new PairComparator(
                        ngramGenerator,
                        similarityCalculator
                );

        // Orchestration dependencies.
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

    /**
     * Called when a submission is discovered.
     */
    @Override
    public void onSubmissionDiscovered(String name, int index) {

        onEdt(() -> {

            while (submissionNames.size() <= index) {
                submissionNames.add("");
            }

            submissionNames.set(index, name);
        });
    }

    /**
     * Called whenever a submission finishes preparation.
     */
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

    /**
     * Called after all submissions have been prepared.
     * Comparison can begin after this callback.
     */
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

    /**
     * Called whenever a pair of submissions is compared.
     */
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

                suspiciousPairs.sort(
                        Comparator.comparingDouble(
                                SimilarityResult::similarityPercent
                        ).reversed()
                );

                frame.suspiciousPairsPanel().setResults(
                        new ArrayList<>(suspiciousPairs)
                );
            }

            frame.progressPanel().setPhase("Comparing Submissions");

            frame.progressPanel().setProgress(
                    comparedCount,
                    totalPairs
            );

            updateElapsedTime();
        });
    }

    /**
     * Called whenever a worker changes its activity.
     */
    @Override
    public void onWorkerStatusChanged(WorkerStatus status) {

        onEdt(() -> {

            workerStatuses.put(
                    status.workerId(),
                    status
            );

            List<WorkerStatus> statuses =
                    new ArrayList<>(workerStatuses.values());

            statuses.sort(
                    Comparator.comparingInt(WorkerStatus::workerId)
            );

            frame.threadStatusPanel().setStatuses(statuses);
        });
    }

    /**
     * Called when the complete plagiarism check finishes.
     */
    @Override
    public void onFinished(CheckReport report) {

        onEdt(() -> {

            frame.progressPanel().setPhase("Completed");

            frame.progressPanel().setProgress(
                    report.comparedPairs(),
                    report.totalPairs()
            );

            frame.progressPanel().setElapsedMillis(
                    report.totalExecutionMillis()
            );

            // Display the final suspicious-pairs list.
            frame.suspiciousPairsPanel().setResults(
                    report.suspiciousPairs()
            );

            suspiciousPairs.clear();
            suspiciousPairs.addAll(report.suspiciousPairs());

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
                                    report.totalExecutionMillis() / 1000.0
                            ),
                    "Completed",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    }

    /**
     * Called when an error occurs during the process.
     */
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

    /**
     * Updates elapsed time while the process is running.
     */
    private void updateElapsedTime() {

        long elapsed = System.currentTimeMillis() - startTimeMillis;

        frame.progressPanel().setElapsedMillis(elapsed);
    }

    /**
     * Ensures that Swing components are updated on the EDT.
     */
    private void onEdt(Runnable task) {

        if (SwingUtilities.isEventDispatchThread()) {
            task.run();
        } else {
            SwingUtilities.invokeLater(task);
        }
    }
}
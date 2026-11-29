package edu.os2.plagiarismchecker.orchestration;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import edu.os2.plagiarismchecker.model.CheckReport;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.WorkerStatus;

/** Thread-safe test double for the GUI callback. OWNER: Andrew. */
public final class RecordingProgressListener implements ProgressListener {

    private final List<String> events = new CopyOnWriteArrayList<>();
    private final List<SimilarityResult> results = new CopyOnWriteArrayList<>();
    private final List<WorkerStatus> statuses = new CopyOnWriteArrayList<>();
    private final List<CheckReport> reports = new CopyOnWriteArrayList<>();
    private final List<Throwable> errors = new CopyOnWriteArrayList<>();
    private boolean failOnStatus;
    private boolean failOnError;

    @Override
    public void onSubmissionDiscovered(String name, int index) {
        events.add("discovered:" + name);
    }

    @Override
    public void onSubmissionPrepared(String name, int preparedCount, int total) {
        events.add("prepared:" + name);
    }

    @Override
    public void onPreparationFinished(int total) {
        events.add("preparationFinished");
    }

    @Override
    public void onPairCompared(SimilarityResult result, int comparedCount, int totalPairs) {
        events.add("pairCompared");
        results.add(result);
    }

    @Override
    public void onWorkerStatusChanged(WorkerStatus status) {
        events.add("status");
        statuses.add(status);
        if (failOnStatus) {
            throw new IllegalStateException("status callback failed");
        }
    }

    @Override
    public void onFinished(CheckReport report) {
        events.add("finished");
        reports.add(report);
    }

    @Override
    public void onError(String phase, Throwable cause) {
        events.add("error:" + phase);
        errors.add(cause);
        if (failOnError) {
            throw new IllegalStateException("error callback failed");
        }
    }

    public void setFailOnStatus(boolean failOnStatus) {
        this.failOnStatus = failOnStatus;
    }

    public void setFailOnError(boolean failOnError) {
        this.failOnError = failOnError;
    }

    public List<String> events() {
        return List.copyOf(events);
    }

    public List<SimilarityResult> results() {
        return List.copyOf(results);
    }

    public List<WorkerStatus> statuses() {
        return List.copyOf(statuses);
    }

    public List<CheckReport> reports() {
        return List.copyOf(reports);
    }

    public List<Throwable> errors() {
        return List.copyOf(errors);
    }

    public int countEvent(String prefix) {
        return (int) events.stream().filter(event -> event.startsWith(prefix)).count();
    }
}

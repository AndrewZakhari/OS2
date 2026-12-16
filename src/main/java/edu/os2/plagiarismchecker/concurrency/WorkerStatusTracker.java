package edu.os2.plagiarismchecker.concurrency;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import edu.os2.plagiarismchecker.model.WorkerStatus;

public final class WorkerStatusTracker {

    private final Map<Integer, WorkerStatus> statuses = new ConcurrentHashMap<>();

    public WorkerStatusTracker(int workerCount) {
        if (workerCount < 0) {
            throw new IllegalArgumentException("workerCount must be >= 0: " + workerCount);
        }
        for (int i = 1; i <= workerCount; i++) {
            statuses.put(i, new WorkerStatus(i, "Idle", 0L));
        }
    }

    public void update(int workerId, String activity, long elapsedMillis) {
        Objects.requireNonNull(activity, "activity");
        statuses.put(workerId, new WorkerStatus(workerId, activity, Math.max(0L, elapsedMillis)));
    }

    public List<WorkerStatus> snapshot() {
        List<WorkerStatus> snapshot = new ArrayList<>(statuses.values());
        snapshot.sort(Comparator.comparingInt(WorkerStatus::workerId));
        return List.copyOf(snapshot);
    }
}

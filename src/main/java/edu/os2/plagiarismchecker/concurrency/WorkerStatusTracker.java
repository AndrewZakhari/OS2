package edu.os2.plagiarismchecker.concurrency;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import edu.os2.plagiarismchecker.model.WorkerStatus;

/**
 * Thread-safe per-worker activity tracker used for the GUI's live
 * "Thread 2: comparing Team 3 vs Team 7" display.
 *
 * <p>Each worker owns exactly one key, so updates are independent; {@link ConcurrentHashMap}
 * guarantees safe publication to the reader that takes a snapshot.</p>
 *
 * <p>OWNER: Andrew.</p>
 */
public final class WorkerStatusTracker {

    private final Map<Integer, WorkerStatus> statuses = new ConcurrentHashMap<>();

    /**
     * Workers are numbered 1..workerCount (the GUI shows "Thread 2", not "Thread 1"), so the
     * tracker uses the same 1-based ids.
     */
    public WorkerStatusTracker(int workerCount) {
        if (workerCount < 0) {
            throw new IllegalArgumentException("workerCount must be >= 0: " + workerCount);
        }
        for (int i = 1; i <= workerCount; i++) {
            statuses.put(i, new WorkerStatus(i, "Idle", 0L));
        }
    }

    /** Replace one worker's activity. */
    public void update(int workerId, String activity, long elapsedMillis) {
        Objects.requireNonNull(activity, "activity");
        statuses.put(workerId, new WorkerStatus(workerId, activity, Math.max(0L, elapsedMillis)));
    }

    /** Snapshot ordered by worker id. */
    public List<WorkerStatus> snapshot() {
        List<WorkerStatus> snapshot = new ArrayList<>(statuses.values());
        snapshot.sort(Comparator.comparingInt(WorkerStatus::workerId));
        return List.copyOf(snapshot);
    }
}

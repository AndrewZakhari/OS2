package edu.os2.plagiarismchecker.concurrency;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import edu.os2.plagiarismchecker.model.WorkerStatus;

/**
 * Thread-safe per-worker activity tracker used to show "Thread 2: comparing Team 3 vs Team 7"
 * live in the GUI.
 *
 * <p>OWNER: Andrew.</p>
 */
public final class WorkerStatusTracker {

    private final Map<Integer, WorkerStatus> statuses = new ConcurrentHashMap<>();

    public WorkerStatusTracker(int workerCount) {
        for (int i = 0; i < workerCount; i++) {
            statuses.put(i, new WorkerStatus(i, "Idle", 0L));
        }
    }

    /** Update one worker's activity. TODO(Andrew): implement. */
    public void update(int workerId, String activity, long elapsedMillis) {
        throw new UnsupportedOperationException("TODO(Andrew): implement WorkerStatusTracker.update()");
    }

    /** Snapshot ordered by worker id. TODO(Andrew): implement. */
    public List<WorkerStatus> snapshot() {
        throw new UnsupportedOperationException("TODO(Andrew): implement WorkerStatusTracker.snapshot()");
    }
}

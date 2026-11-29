package edu.os2.plagiarismchecker.concurrency;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.WorkerStatus;

/** OWNER: Andrew. */
class WorkerStatusTrackerTest {

    @Test
    void initializesWorkersAsIdle() {
        List<WorkerStatus> snapshot = new WorkerStatusTracker(3).snapshot();
        assertEquals(3, snapshot.size());
        for (int i = 0; i < 3; i++) {
            assertEquals(i + 1, snapshot.get(i).workerId());
            assertEquals("Idle", snapshot.get(i).activity());
        }
    }

    @Test
    void updatesOneWorkerWithoutDisturbingOthers() {
        WorkerStatusTracker tracker = new WorkerStatusTracker(2);
        tracker.update(2, "Comparing Team 3 vs Team 7", 12L);

        List<WorkerStatus> snapshot = tracker.snapshot();
        assertEquals("Idle", snapshot.get(0).activity());
        assertEquals("Comparing Team 3 vs Team 7", snapshot.get(1).activity());
        assertEquals(2, snapshot.get(1).workerId());
        assertEquals(12L, snapshot.get(1).elapsedMillis());
    }

    @Test
    void clampsNegativeElapsedTime() {
        WorkerStatusTracker tracker = new WorkerStatusTracker(1);
        tracker.update(1, "Working", -10L);
        assertEquals(0L, tracker.snapshot().get(0).elapsedMillis());
    }
}

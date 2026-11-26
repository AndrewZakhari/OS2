package edu.os2.plagiarismchecker.model;

/**
 * Immutable snapshot of one worker's current activity, shown live in the GUI.
 *
 * <p>OWNER: Andrew — produced by WorkerStatusTracker, displayed by Nouran's ThreadStatusPanel.</p>
 *
 * @param workerId       zero-based worker id (e.g. 1 for "Thread 2")
 * @param activity       human-readable text, e.g. "Comparing Team 3 vs Team 7"
 * @param elapsedMillis  milliseconds spent on the current activity
 */
public record WorkerStatus(int workerId, String activity, long elapsedMillis) {
}

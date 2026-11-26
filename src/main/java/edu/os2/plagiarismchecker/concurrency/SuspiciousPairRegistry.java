package edu.os2.plagiarismchecker.concurrency;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import edu.os2.plagiarismchecker.model.SimilarityResult;

/**
 * Thread-safe collection of suspicious pairs (similarity >= threshold), kept sorted by
 * descending similarity for the GUI table.
 *
 * <p>OWNER: Andrew.</p>
 */
public final class SuspiciousPairRegistry {

    private final List<SimilarityResult> results = new CopyOnWriteArrayList<>();

    /** Record the result only when it is suspicious. TODO(Andrew): implement. */
    public void recordIfSuspicious(SimilarityResult result) {
        throw new UnsupportedOperationException("TODO(Andrew): implement SuspiciousPairRegistry.recordIfSuspicious()");
    }

    /** Snapshot sorted by descending similarity. TODO(Andrew): implement. */
    public List<SimilarityResult> snapshotSortedBySimilarity() {
        throw new UnsupportedOperationException("TODO(Andrew): implement SuspiciousPairRegistry.snapshotSortedBySimilarity()");
    }
}

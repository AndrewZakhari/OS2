package edu.os2.plagiarismchecker.concurrency;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

import edu.os2.plagiarismchecker.model.SimilarityResult;

/**
 * Thread-safe collection of suspicious pairs (similarity &gt;= threshold).
 *
 * <p>Uses a {@link CopyOnWriteArrayList}: readers (the GUI snapshot) never block writers, which
 * is ideal because writes are rare compared to reads. Snapshots are sorted by descending
 * similarity as required by the GUI table.</p>
 *
 * <p>OWNER: Andrew.</p>
 */
public final class SuspiciousPairRegistry {

    private final List<SimilarityResult> results = new CopyOnWriteArrayList<>();

    /** Record the result only when its suspicious flag is set. */
    public void recordIfSuspicious(SimilarityResult result) {
        Objects.requireNonNull(result, "result");
        if (result.suspicious()) {
            results.add(result);
        }
    }

    /** Snapshot sorted by descending similarity (most suspicious first). */
    public List<SimilarityResult> snapshotSortedBySimilarity() {
        List<SimilarityResult> sorted = new ArrayList<>(results);
        sorted.sort(Comparator.comparingDouble(SimilarityResult::similarityPercent).reversed());
        return List.copyOf(sorted);
    }
}

package edu.os2.plagiarismchecker.concurrency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.SimilarityResult;

/** OWNER: Andrew. */
class SuspiciousPairRegistryTest {

    @Test
    void recordsOnlySuspiciousResultsSortedDescending() {
        SuspiciousPairRegistry registry = new SuspiciousPairRegistry();
        registry.recordIfSuspicious(new SimilarityResult(0, 1, 72.0, true));
        registry.recordIfSuspicious(new SimilarityResult(0, 2, 10.0, false));
        registry.recordIfSuspicious(new SimilarityResult(1, 2, 95.5, true));

        List<SimilarityResult> sorted = registry.snapshotSortedBySimilarity();
        assertEquals(2, sorted.size());
        assertEquals(95.5, sorted.get(0).similarityPercent());
        assertEquals(72.0, sorted.get(1).similarityPercent());
        assertTrue(sorted.stream().allMatch(SimilarityResult::suspicious));
    }

    @Test
    void emptyRegistryReturnsEmptyImmutableSnapshot() {
        List<SimilarityResult> snapshot = new SuspiciousPairRegistry().snapshotSortedBySimilarity();
        assertTrue(snapshot.isEmpty());
        assertThrows(UnsupportedOperationException.class,
                () -> snapshot.add(new SimilarityResult(0, 1, 100.0, true)));
    }
}

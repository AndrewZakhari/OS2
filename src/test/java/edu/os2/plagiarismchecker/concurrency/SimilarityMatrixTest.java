package edu.os2.plagiarismchecker.concurrency;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** OWNER: Andrew — remove @Disabled when SimilarityMatrix is implemented. */
@Disabled("TODO(Andrew): implement concurrency tests for SimilarityMatrix")
class SimilarityMatrixTest {

    @Test
    void concurrentWritesAndSnapshotAreSafe() {
        // TODO(Andrew): many threads write distinct cells, then assert snapshot contents.
        throw new UnsupportedOperationException("TODO(Andrew): implement test");
    }

    @Test
    void snapshotIsDeepCopy() {
        // TODO(Andrew): mutate snapshot and assert the matrix is unchanged.
        throw new UnsupportedOperationException("TODO(Andrew): implement test");
    }
}

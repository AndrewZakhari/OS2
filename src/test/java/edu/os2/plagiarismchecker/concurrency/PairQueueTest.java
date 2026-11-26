package edu.os2.plagiarismchecker.concurrency;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** OWNER: Andrew — remove @Disabled when PairQueue is implemented. */
@Disabled("TODO(Andrew): implement concurrency tests for PairQueue")
class PairQueueTest {

    @Test
    void closedEmptyQueueReturnsEmpty() {
        // TODO(Andrew): close a fresh queue and assert pollNext().isEmpty().
        throw new UnsupportedOperationException("TODO(Andrew): implement test");
    }

    @Test
    void multipleConsumersNeverSeeDuplicatePairs() {
        // TODO(Andrew): add N pairs, drain with several threads, assert each pair seen exactly once.
        throw new UnsupportedOperationException("TODO(Andrew): implement test");
    }
}

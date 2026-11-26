package edu.os2.plagiarismchecker.concurrency;

import java.util.Collection;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

import edu.os2.plagiarismchecker.model.SubmissionPair;

/**
 * Thread-safe shared work queue for Phase 2. Producers add all pairs once, then close it;
 * multiple consumer workers poll until it is closed and drained.
 *
 * <p>OWNER: Andrew — shared state must be protected; no pair may be lost or processed twice.</p>
 */
public final class PairQueue {

    private final Queue<SubmissionPair> queue = new ConcurrentLinkedQueue<>();
    private final AtomicBoolean acceptingSubmissions = new AtomicBoolean(true);

    /** Add all pairs before starting workers. TODO(Andrew): implement (guard with the flag). */
    public void addAll(Collection<SubmissionPair> pairs) {
        throw new UnsupportedOperationException("TODO(Andrew): implement PairQueue.addAll()");
    }

    /** Take the next pair, or empty when closed and drained. TODO(Andrew): implement. */
    public Optional<SubmissionPair> pollNext() {
        throw new UnsupportedOperationException("TODO(Andrew): implement PairQueue.pollNext()");
    }

    /** Forbid further additions. TODO(Andrew): implement. */
    public void closeForSubmissions() {
        throw new UnsupportedOperationException("TODO(Andrew): implement PairQueue.closeForSubmissions()");
    }

    /** Number of pairs not yet taken. TODO(Andrew): implement. */
    public int remaining() {
        throw new UnsupportedOperationException("TODO(Andrew): implement PairQueue.remaining()");
    }
}

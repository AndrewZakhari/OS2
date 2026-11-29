package edu.os2.plagiarismchecker.concurrency;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

import edu.os2.plagiarismchecker.model.SubmissionPair;

/**
 * Thread-safe shared work queue for Phase 2.
 *
 * <p>Contract: the producer fills the queue with {@link #addAll(Collection)} and then calls
 * {@link #closeForSubmissions()} <em>before</em> consumer workers are started. {@link #pollNext()}
 * is lock-free: {@link ConcurrentLinkedQueue#poll()} atomically removes one pair, so no pair can be
 * delivered to two workers. Closing only forbids further additions; draining an empty queue simply
 * returns {@link Optional#empty()}, which is how a worker knows to stop.</p>
 *
 * <p>OWNER: Andrew.</p>
 */
public final class PairQueue {

    private final Queue<SubmissionPair> queue = new ConcurrentLinkedQueue<>();
    private final AtomicBoolean acceptingSubmissions = new AtomicBoolean(true);

    /**
     * Add all pairs before starting workers.
     *
     * @throws IllegalStateException if the queue has already been closed
     */
    public void addAll(Collection<SubmissionPair> pairs) {
        Objects.requireNonNull(pairs, "pairs");
        if (!acceptingSubmissions.get()) {
            throw new IllegalStateException("PairQueue is closed; no more pairs may be added");
        }
        queue.addAll(pairs);
    }

    /** Take the next pair, or empty when the queue has been drained. */
    public Optional<SubmissionPair> pollNext() {
        return Optional.ofNullable(queue.poll());
    }

    /** Forbid further additions. Idempotent. */
    public void closeForSubmissions() {
        acceptingSubmissions.set(false);
    }

    /** Number of pairs not yet taken ( ConcurrentLinkedQueue.size() is O(n) ). */
    public int remaining() {
        return queue.size();
    }
}

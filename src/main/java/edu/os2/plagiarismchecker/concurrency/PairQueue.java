package edu.os2.plagiarismchecker.concurrency;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

import edu.os2.plagiarismchecker.model.SubmissionPair;

public final class PairQueue {

    private final Queue<SubmissionPair> queue = new ConcurrentLinkedQueue<>();
    private final AtomicBoolean acceptingSubmissions = new AtomicBoolean(true);

    public void addAll(Collection<SubmissionPair> pairs) {
        Objects.requireNonNull(pairs, "pairs");
        if (!acceptingSubmissions.get()) {
            throw new IllegalStateException("PairQueue is closed; no more pairs may be added");
        }
        queue.addAll(pairs);
    }

    public Optional<SubmissionPair> pollNext() {
        return Optional.ofNullable(queue.poll());
    }

    public void closeForSubmissions() {
        acceptingSubmissions.set(false);
    }

    public int remaining() {
        return queue.size();
    }
}

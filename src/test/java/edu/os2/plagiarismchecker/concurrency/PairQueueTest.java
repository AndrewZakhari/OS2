package edu.os2.plagiarismchecker.concurrency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SubmissionPair;

/** OWNER: Andrew. */
class PairQueueTest {

    private static List<SubmissionPair> pairs(int count) {
        List<PreparedSubmission> submissions = IntStream.range(0, count)
                .mapToObj(i -> new PreparedSubmission("Team" + i, List.of("t")))
                .toList();
        List<SubmissionPair> pairs = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                pairs.add(new SubmissionPair(submissions.get(i), submissions.get(j), i, j));
            }
        }
        return pairs;
    }

    @Test
    void closedEmptyQueueReturnsEmpty() {
        PairQueue queue = new PairQueue();
        queue.closeForSubmissions();
        assertTrue(queue.pollNext().isEmpty());
        assertEquals(0, queue.remaining());
    }

    @Test
    void drainsEveryPairExactlyOnceWithMultipleConsumers() throws InterruptedException {
        List<SubmissionPair> expected = pairs(10);
        PairQueue queue = new PairQueue();
        queue.addAll(expected);
        queue.closeForSubmissions();
        assertEquals(45, queue.remaining());

        ConcurrentHashMap<SubmissionPair, AtomicInteger> seen = new ConcurrentHashMap<>();
        ExecutorService pool = Executors.newFixedThreadPool(4);
        CountDownLatch done = new CountDownLatch(4);
        try {
            for (int worker = 0; worker < 4; worker++) {
                pool.execute(() -> {
                    try {
                        Optional<SubmissionPair> next;
                        while ((next = queue.pollNext()).isPresent()) {
                            seen.computeIfAbsent(next.get(), key -> new AtomicInteger())
                                    .incrementAndGet();
                        }
                    } finally {
                        done.countDown();
                    }
                });
            }
            assertTrue(done.await(5, TimeUnit.SECONDS));
        } finally {
            pool.shutdownNow();
        }

        assertEquals(45, seen.size());
        assertEquals(45, seen.values().stream().mapToInt(AtomicInteger::get).sum());
        assertTrue(seen.values().stream().allMatch(counter -> counter.get() == 1));
        assertEquals(0, queue.remaining());
    }

    @Test
    void rejectsAdditionsAfterClose() {
        PairQueue queue = new PairQueue();
        queue.closeForSubmissions();
        assertThrows(IllegalStateException.class, () -> queue.addAll(pairs(2)));
    }
}

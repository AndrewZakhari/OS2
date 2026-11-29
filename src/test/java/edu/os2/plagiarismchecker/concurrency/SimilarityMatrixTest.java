package edu.os2.plagiarismchecker.concurrency;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;

/** OWNER: Andrew. */
class SimilarityMatrixTest {

    @Test
    void storesAndReadsCellsSymmetrically() {
        SimilarityMatrix matrix = new SimilarityMatrix(3);
        assertEquals(3, matrix.size());
        matrix.set(0, 1, 87.5);
        matrix.set(1, 0, 87.5);
        assertEquals(87.5, matrix.get(0, 1));
        assertEquals(87.5, matrix.get(1, 0));
        assertEquals(0.0, matrix.get(2, 2));
    }

    @Test
    void rejectsInvalidIndices() {
        SimilarityMatrix matrix = new SimilarityMatrix(2);
        assertThrows(IndexOutOfBoundsException.class, () -> matrix.set(-1, 0, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> matrix.get(0, 2));
        assertThrows(IllegalArgumentException.class, () -> new SimilarityMatrix(-1));
    }

    @Test
    void concurrentWritesAndSnapshotAreSafe() throws InterruptedException {
        int size = 40;
        SimilarityMatrix matrix = new SimilarityMatrix(size);
        ExecutorService pool = Executors.newFixedThreadPool(8);
        CountDownLatch done = new CountDownLatch(size);
        try {
            for (int i = 0; i < size; i++) {
                final int row = i;
                pool.execute(() -> {
                    try {
                        for (int col = 0; col < size; col++) {
                            matrix.set(row, col, row * 1000.0 + col);
                        }
                    } finally {
                        done.countDown();
                    }
                });
            }
            assertEquals(true, done.await(5, TimeUnit.SECONDS));
        } finally {
            pool.shutdownNow();
        }

        double[][] snapshot = matrix.snapshot();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                assertEquals(i * 1000.0 + j, snapshot[i][j]);
            }
        }
    }

    @Test
    void snapshotIsDeepCopy() {
        SimilarityMatrix matrix = new SimilarityMatrix(2);
        matrix.set(1, 1, 42.0);
        double[][] snapshot = matrix.snapshot();
        snapshot[1][1] = -1.0;
        assertEquals(42.0, matrix.get(1, 1));
    }
}

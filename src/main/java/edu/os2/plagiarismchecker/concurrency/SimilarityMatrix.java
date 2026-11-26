package edu.os2.plagiarismchecker.concurrency;

import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Thread-safe N×N similarity matrix. Several workers write different cells concurrently while
 * the GUI reads snapshots; all access is guarded by the provided read/write lock.
 *
 * <p>OWNER: Andrew.</p>
 */
public final class SimilarityMatrix {

    private final double[][] values;
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public SimilarityMatrix(int size) {
        this.values = new double[size][size];
    }

    public int size() {
        return values.length;
    }

    /** Store a percentage in cell (row, col). TODO(Andrew): implement under the write lock. */
    public void set(int row, int col, double percent) {
        throw new UnsupportedOperationException("TODO(Andrew): implement SimilarityMatrix.set()");
    }

    /** Read a cell. TODO(Andrew): implement under the read lock. */
    public double get(int row, int col) {
        throw new UnsupportedOperationException("TODO(Andrew): implement SimilarityMatrix.get()");
    }

    /** Deep copy for GUI rendering. TODO(Andrew): implement under the read lock. */
    public double[][] snapshot() {
        throw new UnsupportedOperationException("TODO(Andrew): implement SimilarityMatrix.snapshot()");
    }
}

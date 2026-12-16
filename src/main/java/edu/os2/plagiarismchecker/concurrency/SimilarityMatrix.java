package edu.os2.plagiarismchecker.concurrency;

import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class SimilarityMatrix {

    private final double[][] values;
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public SimilarityMatrix(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("size must be >= 0: " + size);
        }
        this.values = new double[size][size];
    }

    public int size() {
        return values.length;
    }

    public void set(int row, int col, double percent) {
        checkIndices(row, col);
        lock.writeLock().lock();
        try {
            values[row][col] = percent;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public double get(int row, int col) {
        checkIndices(row, col);
        lock.readLock().lock();
        try {
            return values[row][col];
        } finally {
            lock.readLock().unlock();
        }
    }

    public double[][] snapshot() {
        lock.readLock().lock();
        try {
            double[][] copy = new double[values.length][];
            for (int i = 0; i < values.length; i++) {
                copy[i] = Arrays.copyOf(values[i], values[i].length);
            }
            return copy;
        } finally {
            lock.readLock().unlock();
        }
    }

    private void checkIndices(int row, int col) {
        if (row < 0 || row >= values.length || col < 0 || col >= values.length) {
            throw new IndexOutOfBoundsException(
                    "cell (" + row + "," + col + ") outside matrix of size " + values.length);
        }
    }
}

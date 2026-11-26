package edu.os2.plagiarismchecker.comparison;

import java.util.Set;

import edu.os2.plagiarismchecker.model.Ngram;

/**
 * Computes {@code |A ∩ B| / |A ∪ B| * 100%} over two sets of 3-grams.
 *
 * <p>OWNER: Sama. Stateless — safe to share between worker threads.</p>
 */
public final class SimilarityCalculator {

    /**
     * TODO(Sama): compute intersection/union sizes and return the percentage. Return 0.0 when
     * the union is empty (both submissions empty) to avoid division by zero.
     *
     * @param left  n-gram set of submission A
     * @param right n-gram set of submission B
     * @return similarity percentage in [0,100]
     */
    public double similarityPercent(Set<Ngram> left, Set<Ngram> right) {
        throw new UnsupportedOperationException("TODO(Sama): implement SimilarityCalculator.similarityPercent()");
    }
}

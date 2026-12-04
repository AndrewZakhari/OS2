package edu.os2.plagiarismchecker.comparison;

import java.util.Objects;
import java.util.Set;

import edu.os2.plagiarismchecker.model.Ngram;

/**
 * Computes {@code |A ∩ B| / |A ∪ B| * 100%} over two sets of 3-grams.
 *
 * <p>OWNER: Sama. Stateless — safe to share between worker threads.</p>
 */
public final class SimilarityCalculator {

    /**
     * Jaccard similarity as a percentage: {@code |left ∩ right| / |left ∪ right| * 100.0}.
     *
     * <p>Returns {@code 0.0} when the union is empty (both sets empty) to avoid division
     * by zero. Inputs are never modified.</p>
     *
     * @param left  n-gram set of submission A
     * @param right n-gram set of submission B
     * @return similarity percentage in [0,100]
     * @throws NullPointerException if {@code left} or {@code right} is null
     */
    public double similarityPercent(Set<Ngram> left, Set<Ngram> right) {
        Objects.requireNonNull(left, "left");
        Objects.requireNonNull(right, "right");

        int intersection = 0;
        for (Ngram ngram : left) {
            if (right.contains(ngram)) {
                intersection++;
            }
        }

        int union = left.size() + right.size() - intersection;
        if (union == 0) {
            return 0.0;
        }
        return intersection * 100.0 / union;
    }
}

package edu.os2.plagiarismchecker.comparison;

import java.util.Objects;
import java.util.Set;

import edu.os2.plagiarismchecker.model.Ngram;

public final class SimilarityCalculator {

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

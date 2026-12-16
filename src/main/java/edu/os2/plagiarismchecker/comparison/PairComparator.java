package edu.os2.plagiarismchecker.comparison;

import java.util.Objects;
import java.util.Set;

import edu.os2.plagiarismchecker.model.Ngram;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.SubmissionPair;

public final class PairComparator {

    private final NgramGenerator ngramGenerator;
    private final SimilarityCalculator similarityCalculator;

    public PairComparator(NgramGenerator ngramGenerator, SimilarityCalculator similarityCalculator) {
        this.ngramGenerator = Objects.requireNonNull(ngramGenerator, "ngramGenerator");
        this.similarityCalculator = Objects.requireNonNull(similarityCalculator, "similarityCalculator");
    }

    public SimilarityResult compare(SubmissionPair pair, double thresholdPercent) {
        Objects.requireNonNull(pair, "pair");

        Set<Ngram> leftNgrams = ngramGenerator.generate(pair.left());
        Set<Ngram> rightNgrams = ngramGenerator.generate(pair.right());
        double percent = similarityCalculator.similarityPercent(leftNgrams, rightNgrams);

        return new SimilarityResult(
                pair.leftIndex(),
                pair.rightIndex(),
                percent,
                percent >= thresholdPercent);
    }
}

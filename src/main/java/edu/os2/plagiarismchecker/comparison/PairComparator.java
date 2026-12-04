package edu.os2.plagiarismchecker.comparison;

import java.util.Objects;
import java.util.Set;

import edu.os2.plagiarismchecker.model.Ngram;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.SubmissionPair;

/**
 * Phase 2 algorithm entry point: compare one pair and decide if it is suspicious.
 *
 * <p>OWNER: Sama. Called by Andrew's {@code ComparisonWorker}; keep it pure/stateless.</p>
 */
public final class PairComparator {

    private final NgramGenerator ngramGenerator;
    private final SimilarityCalculator similarityCalculator;

    public PairComparator(NgramGenerator ngramGenerator, SimilarityCalculator similarityCalculator) {
        this.ngramGenerator = Objects.requireNonNull(ngramGenerator, "ngramGenerator");
        this.similarityCalculator = Objects.requireNonNull(similarityCalculator, "similarityCalculator");
    }

    /**
     * Generate both n-gram sets once, compute the Jaccard percentage, and return a
     * {@link SimilarityResult} whose suspicious flag is {@code percent >= thresholdPercent}
     * (a percentage exactly equal to the threshold is suspicious).
     *
     * @param pair              the two submissions and their matrix indices
     * @param thresholdPercent  suspicious threshold in percent (inclusive)
     * @return comparison result carrying {@code leftIndex}/{@code rightIndex} from {@code pair}
     * @throws NullPointerException if {@code pair} is null
     */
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

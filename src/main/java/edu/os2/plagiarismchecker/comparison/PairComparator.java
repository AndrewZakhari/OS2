package edu.os2.plagiarismchecker.comparison;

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
        this.ngramGenerator = ngramGenerator;
        this.similarityCalculator = similarityCalculator;
    }

    /**
     * TODO(Sama): generate n-gram sets for both sides, compute the percentage, and return a
     * {@link SimilarityResult} whose suspicious flag is {@code percent >= thresholdPercent}.
     *
     * @param pair              the two submissions and their matrix indices
     * @param thresholdPercent  suspicious threshold in percent (inclusive)
     * @return comparison result
     */
    public SimilarityResult compare(SubmissionPair pair, double thresholdPercent) {
        throw new UnsupportedOperationException("TODO(Sama): implement PairComparator.compare()");
    }
}

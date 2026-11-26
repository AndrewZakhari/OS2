package edu.os2.plagiarismchecker.orchestration;

import java.util.List;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SubmissionPair;

/**
 * Produces every unordered pair of submissions exactly once ({@code i < j}).
 *
 * <p>OWNER: Andrew.</p>
 */
public final class PairGenerator {

    /**
     * TODO(Andrew): build a SubmissionPair for each i<j combination, carrying both submissions
     * and their indices.
     */
    public List<SubmissionPair> generate(List<PreparedSubmission> submissions) {
        throw new UnsupportedOperationException("TODO(Andrew): implement PairGenerator.generate()");
    }

    /** Number of pairs for N submissions: N*(N-1)/2. TODO(Andrew): implement. */
    public static int pairCount(int submissionCount) {
        throw new UnsupportedOperationException("TODO(Andrew): implement PairGenerator.pairCount()");
    }
}

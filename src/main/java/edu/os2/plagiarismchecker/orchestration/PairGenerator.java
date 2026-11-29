package edu.os2.plagiarismchecker.orchestration;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SubmissionPair;

/**
 * Produces every unordered pair of submissions exactly once ({@code i < j}).
 *
 * <p>OWNER: Andrew. Pure/stateless; called once on the orchestrating thread before Phase 2.</p>
 */
public final class PairGenerator {

    /**
     * Build one {@link SubmissionPair} per i&lt;j combination, carrying both submissions and
     * their matrix indices. The returned list is immutable.
     *
     * @param submissions prepared submissions, in stable matrix order
     * @return all N×(N−1)/2 pairs
     */
    public List<SubmissionPair> generate(List<PreparedSubmission> submissions) {
        Objects.requireNonNull(submissions, "submissions");
        List<SubmissionPair> pairs = new ArrayList<>(pairCount(submissions.size()));
        for (int i = 0; i < submissions.size(); i++) {
            for (int j = i + 1; j < submissions.size(); j++) {
                pairs.add(new SubmissionPair(submissions.get(i), submissions.get(j), i, j));
            }
        }
        return List.copyOf(pairs);
    }

    /** Number of pairs for N submissions: N×(N−1)/2. */
    public static int pairCount(int submissionCount) {
        if (submissionCount < 0) {
            throw new IllegalArgumentException("submissionCount must be >= 0: " + submissionCount);
        }
        return Math.toIntExact((long) submissionCount * (submissionCount - 1) / 2);
    }
}

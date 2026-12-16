package edu.os2.plagiarismchecker.orchestration;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SubmissionPair;

public final class PairGenerator {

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

    public static int pairCount(int submissionCount) {
        if (submissionCount < 0) {
            throw new IllegalArgumentException("submissionCount must be >= 0: " + submissionCount);
        }
        return Math.toIntExact((long) submissionCount * (submissionCount - 1) / 2);
    }
}

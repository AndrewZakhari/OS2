package edu.os2.plagiarismchecker.preparation;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.Submission;

/**
 * Phase 1 pipeline: normalize -> replace identifiers -> tokenize, for a single submission.
 * Instances are reused by worker threads; keep this class stateless/thread-safe.
 *
 * <p>OWNER: Ameer.</p>
 */
public final class SubmissionPreparer {

    private final SourceNormalizer normalizer;
    private final IdentifierReplacer identifierReplacer;
    private final Tokenizer tokenizer;

    public SubmissionPreparer(SourceNormalizer normalizer,
                              IdentifierReplacer identifierReplacer,
                              Tokenizer tokenizer) {
        this.normalizer = normalizer;
        this.identifierReplacer = identifierReplacer;
        this.tokenizer = tokenizer;
    }

    /**
     * TODO(Ameer): run the three steps in order and return a {@link PreparedSubmission} carrying
     * the submission name and its ordered tokens.
     *
     * @param submission raw submission
     * @return prepared submission ready for Sama's Phase 2
     */
    public PreparedSubmission prepare(Submission submission) {
        throw new UnsupportedOperationException("TODO(Ameer): implement SubmissionPreparer.prepare()");
    }
}

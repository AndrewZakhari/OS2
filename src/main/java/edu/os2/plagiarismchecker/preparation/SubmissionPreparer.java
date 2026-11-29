package edu.os2.plagiarismchecker.preparation;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.Submission;

/** Phase 1 pipeline: normalize -> replace identifiers -> tokenize. OWNER: Ameer. */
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

    /** Prepare one submission. No mutable state, so worker threads can share this instance. */
    public PreparedSubmission prepare(Submission submission) {
        String normalized = normalizer.normalize(submission.rawSource());
        String replaced = identifierReplacer.replaceIdentifiers(normalized);
        return new PreparedSubmission(submission.name(), tokenizer.tokenize(replaced));
    }
}

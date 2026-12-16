package edu.os2.plagiarismchecker.preparation;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.Submission;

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

    public PreparedSubmission prepare(Submission submission) {
        String normalized = normalizer.normalize(submission.rawSource());
        String replaced = identifierReplacer.replaceIdentifiers(normalized);
        return new PreparedSubmission(submission.name(), tokenizer.tokenize(replaced));
    }
}

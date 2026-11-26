package edu.os2.plagiarismchecker.comparison;

import java.util.Set;

import edu.os2.plagiarismchecker.model.Ngram;
import edu.os2.plagiarismchecker.model.PreparedSubmission;

/**
 * Builds the set of every 3 consecutive tokens (3-gram) in a prepared submission.
 *
 * <p>OWNER: Sama. Uses {@link edu.os2.plagiarismchecker.util.Constants#NGRAM_SIZE}.</p>
 */
public final class NgramGenerator {

    /**
     * TODO(Sama): slide a window of size 3 over the token list and collect a Set of Ngrams
     * (duplicates collapse). Fewer than 3 tokens yields an empty set.
     *
     * @param submission prepared submission
     * @return set of distinct 3-grams
     */
    public Set<Ngram> generate(PreparedSubmission submission) {
        throw new UnsupportedOperationException("TODO(Sama): implement NgramGenerator.generate()");
    }
}

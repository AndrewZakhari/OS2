package edu.os2.plagiarismchecker.comparison;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import edu.os2.plagiarismchecker.model.Ngram;
import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.util.Constants;

/**
 * Builds the set of every 3 consecutive tokens (3-gram) in a prepared submission.
 *
 * <p>OWNER: Sama. Uses {@link edu.os2.plagiarismchecker.util.Constants#NGRAM_SIZE}.</p>
 */
public final class NgramGenerator {

    /**
     * Slide a window of size {@link Constants#NGRAM_SIZE} over the token list and collect
     * every distinct {@link Ngram}; duplicates collapse. A submission with fewer than
     * {@link Constants#NGRAM_SIZE} tokens yields an empty set.
     *
     * <p>Pure and stateless: does not mutate {@code submission} or its tokens.</p>
     *
     * @param submission prepared submission
     * @return immutable set of distinct 3-grams (empty when there are fewer than 3 tokens)
     * @throws NullPointerException if {@code submission} is null
     */
    public Set<Ngram> generate(PreparedSubmission submission) {
        Objects.requireNonNull(submission, "submission");
        List<String> tokens = submission.tokens();
        if (tokens == null || tokens.size() < Constants.NGRAM_SIZE) {
            return Set.of();
        }
        Set<Ngram> ngrams = new HashSet<>();
        for (int startIndex = 0; startIndex + Constants.NGRAM_SIZE <= tokens.size(); startIndex++) {
            ngrams.add(Ngram.of(tokens, startIndex));
        }
        return Set.copyOf(ngrams);
    }
}

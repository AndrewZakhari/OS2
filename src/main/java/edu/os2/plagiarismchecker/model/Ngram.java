package edu.os2.plagiarismchecker.model;

import java.util.List;

/**
 * An immutable 3-gram: three consecutive tokens from a prepared submission.
 *
 * <p>OWNER: Sama — value equality makes sets of 3-grams work for Jaccard similarity.</p>
 *
 * @param first  first token
 * @param second second token
 * @param third  third token
 */
public record Ngram(String first, String second, String third) {

    /**
     * Build a 3-gram starting at {@code startIndex}.
     * TODO(Sama): validate bounds and construct from the three consecutive tokens.
     */
    public static Ngram of(List<String> tokens, int startIndex) {
        throw new UnsupportedOperationException("TODO(Sama): implement Ngram.of()");
    }
}

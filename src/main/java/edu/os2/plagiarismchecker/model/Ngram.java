package edu.os2.plagiarismchecker.model;

import java.util.List;
import java.util.Objects;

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

    /** Number of consecutive tokens in one 3-gram. */
    private static final int GRAM_SIZE = 3;

    /**
     * Build a 3-gram starting at {@code startIndex}, taking tokens
     * {@code startIndex}, {@code startIndex + 1} and {@code startIndex + 2}.
     *
     * @param tokens     ordered token list
     * @param startIndex index of the first token; must satisfy {@code 0 <= startIndex} and
     *                   {@code startIndex + 3 <= tokens.size()}
     * @return a new immutable 3-gram
     * @throws NullPointerException     if {@code tokens} is null
     * @throws IndexOutOfBoundsException if {@code startIndex} is negative or fewer than three
     *                                   tokens remain from {@code startIndex}
     */
    public static Ngram of(List<String> tokens, int startIndex) {
        Objects.requireNonNull(tokens, "tokens");
        if (startIndex < 0 || startIndex > tokens.size() - GRAM_SIZE) {
            throw new IndexOutOfBoundsException(
                    "startIndex " + startIndex + " out of bounds for token list of size "
                            + tokens.size() + " (need startIndex + " + GRAM_SIZE + " <= size)");
        }
        return new Ngram(tokens.get(startIndex), tokens.get(startIndex + 1), tokens.get(startIndex + 2));
    }
}

package edu.os2.plagiarismchecker.model;

import java.util.List;
import java.util.Objects;

public record Ngram(String first, String second, String third) {

    private static final int GRAM_SIZE = 3;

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

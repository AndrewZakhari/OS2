package edu.os2.plagiarismchecker.model;

import java.util.List;

/**
 * A submission after Phase 1 preparation: comments/blank lines/extra spaces removed,
 * non-keyword identifiers replaced by {@code ID}, and source split into ordered tokens.
 *
 * <p>OWNER: Ameer — consumed by Sama's {@code NgramGenerator}.</p>
 *
 * @param name   team name
 * @param tokens ordered list of words, numbers and symbols
 */
public record PreparedSubmission(String name, List<String> tokens) {
}

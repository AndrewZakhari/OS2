package edu.os2.plagiarismchecker.preparation;

/**
 * Phase 1, step 3 — replace every identifier that is not a Java keyword with the same symbol
 * ({@link edu.os2.plagiarismchecker.util.Constants#IDENTIFIER_PLACEHOLDER}), so renaming variables
 * cannot hide copying. Numbers, symbols and literals are left alone.
 *
 * <p>OWNER: Ameer. Keyword source of truth: {@code JavaKeywords.KEYWORDS} (Andrew's file).</p>
 */
public final class IdentifierReplacer {

    /**
     * TODO(Ameer): scan the normalized source and replace each non-keyword identifier with "ID".
     * Use {@code JavaKeywords.KEYWORDS.contains(...)}; do not replace parts of strings/numbers.
     *
     * @param normalizedSource output of {@link SourceNormalizer#normalize(String)}
     * @return source with all non-keyword identifiers replaced
     */
    public String replaceIdentifiers(String normalizedSource) {
        throw new UnsupportedOperationException("TODO(Ameer): implement IdentifierReplacer.replaceIdentifiers()");
    }
}

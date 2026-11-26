package edu.os2.plagiarismchecker.preparation;

/**
 * Phase 1, step 2 — remove line and block comments, blank lines and extra whitespace.
 *
 * <p>OWNER: Ameer.</p>
 */
public final class SourceNormalizer {

    /**
     * TODO(Ameer): strip {@code //} and {@code /* ... * /} comments without touching comment-like
     * text inside string/char literals, drop blank lines, and collapse whitespace runs.
     *
     * @param rawSource concatenated raw Java source
     * @return normalized source text
     */
    public String normalize(String rawSource) {
        throw new UnsupportedOperationException("TODO(Ameer): implement SourceNormalizer.normalize()");
    }
}

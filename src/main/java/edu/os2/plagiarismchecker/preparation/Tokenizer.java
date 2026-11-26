package edu.os2.plagiarismchecker.preparation;

import java.util.List;

/**
 * Phase 1, step 4 — split the prepared source into an ordered list of tokens
 * (words, numbers and symbols such as braces, semicolons, equals signs).
 *
 * <p>OWNER: Ameer.</p>
 */
public final class Tokenizer {

    /**
     * TODO(Ameer): tokenize in source order. Preserve symbol tokens as separate elements so that
     * consecutive-token (3-gram) windows are meaningful for Sama's comparison phase.
     *
     * @param source prepared source text
     * @return ordered tokens
     */
    public List<String> tokenize(String source) {
        throw new UnsupportedOperationException("TODO(Ameer): implement Tokenizer.tokenize()");
    }
}

package edu.os2.plagiarismchecker.preparation;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** OWNER: Ameer — remove @Disabled when Tokenizer is implemented. */
@Disabled("TODO(Ameer): implement tests after Tokenizer.tokenize()")
class TokenizerTest {

    @Test
    void splitsWordsNumbersAndSymbolsInOrder() {
        // TODO(Ameer): e.g. "int x=1;" -> ["int", "x", "=", "1", ";"].
        throw new UnsupportedOperationException("TODO(Ameer): implement test");
    }

    @Test
    void renamedIdentifiersProduceIdenticalTokens() {
        // TODO(Ameer): compare token lists of two identifier-renamed sources.
        throw new UnsupportedOperationException("TODO(Ameer): implement test");
    }
}

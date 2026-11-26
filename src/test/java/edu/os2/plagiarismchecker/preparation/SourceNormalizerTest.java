package edu.os2.plagiarismchecker.preparation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/** OWNER: Ameer — remove @Disabled when SourceNormalizer is implemented. */
@Disabled("TODO(Ameer): implement tests after SourceNormalizer.normalize()")
class SourceNormalizerTest {

    @Test
    void removesCommentsBlankLinesAndExtraSpaces() {
        // TODO(Ameer): assert comments (line + block), blank lines and extra spaces are gone.
        assertEquals("", new SourceNormalizer().normalize(""));
    }

    @Test
    void keepsCommentLikeTextInsideStringLiterals() {
        // TODO(Ameer): e.g. String s = "// not a comment"; must survive unchanged.
        throw new UnsupportedOperationException("TODO(Ameer): implement test");
    }
}

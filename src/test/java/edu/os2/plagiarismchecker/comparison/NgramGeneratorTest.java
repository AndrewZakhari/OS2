package edu.os2.plagiarismchecker.comparison;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.Ngram;
import edu.os2.plagiarismchecker.model.PreparedSubmission;

/** OWNER: Sama — remove @Disabled when NgramGenerator is implemented. */
@Disabled("TODO(Sama): implement tests after NgramGenerator.generate()")
class NgramGeneratorTest {

    @Test
    void shortSubmissionHasNoNgrams() {
        PreparedSubmission shortOne = new PreparedSubmission("T1", java.util.List.of("a", "b"));
        assertEquals(Set.of(), new NgramGenerator().generate(shortOne));
    }

    @Test
    void slidesWindowAndDeduplicates() {
        // TODO(Sama): assert 3-grams from ["a","b","c","d"] and duplicate handling.
        throw new UnsupportedOperationException("TODO(Sama): implement test");
    }

    @Test
    void ngramOfBuildsThreeTokens() {
        // TODO(Sama): assert Ngram.of(tokens, index) contents.
        throw new UnsupportedOperationException("TODO(Sama): implement test");
    }
}

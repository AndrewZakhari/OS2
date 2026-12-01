package edu.os2.plagiarismchecker.comparison;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.Ngram;
import edu.os2.plagiarismchecker.model.PreparedSubmission;

/** OWNER: Sama — tests for 3-gram generation. */
class NgramGeneratorTest {

    @Test
    void shortSubmissionHasNoNgrams() {
        PreparedSubmission shortOne = new PreparedSubmission("T1", java.util.List.of("a", "b"));
        assertEquals(Set.of(), new NgramGenerator().generate(shortOne));
    }

    @Test
    void slidesWindowAndDeduplicates() {
        PreparedSubmission submission = new PreparedSubmission(
                "T1", List.of("a", "b", "c", "a", "b", "c"));

        assertEquals(Set.of(
                new Ngram("a", "b", "c"),
                new Ngram("b", "c", "a"),
                new Ngram("c", "a", "b")),
                new NgramGenerator().generate(submission));
    }

    @Test
    void ngramOfBuildsThreeTokens() {
        assertEquals(new Ngram("b", "c", "d"), Ngram.of(List.of("a", "b", "c", "d"), 1));
    }
}

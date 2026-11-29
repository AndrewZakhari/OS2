package edu.os2.plagiarismchecker.orchestration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SubmissionPair;

/** OWNER: Andrew. */
class PairGeneratorTest {

    private static List<PreparedSubmission> submissions(int count) {
        return java.util.stream.IntStream.range(0, count)
                .mapToObj(i -> new PreparedSubmission("Team" + i, List.of("token")))
                .toList();
    }

    @Test
    void pairCountFollowsFormula() {
        assertEquals(0, PairGenerator.pairCount(0));
        assertEquals(0, PairGenerator.pairCount(1));
        assertEquals(1, PairGenerator.pairCount(2));
        assertEquals(3, PairGenerator.pairCount(3));
        assertEquals(6, PairGenerator.pairCount(4));
        assertEquals(45, PairGenerator.pairCount(10));
        assertThrows(IllegalArgumentException.class, () -> PairGenerator.pairCount(-1));
    }

    @Test
    void generatesEachPairOnceWithCorrectIndices() {
        List<SubmissionPair> pairs = new PairGenerator().generate(submissions(10));
        assertEquals(45, pairs.size());

        Set<String> seen = new HashSet<>();
        for (SubmissionPair pair : pairs) {
            assertTrue(pair.leftIndex() < pair.rightIndex());
            assertEquals("Team" + pair.leftIndex(), pair.left().name());
            assertEquals("Team" + pair.rightIndex(), pair.right().name());
            assertTrue(seen.add(pair.leftIndex() + "-" + pair.rightIndex()), "duplicate pair");
        }
        assertEquals(45, seen.size());
    }

    @Test
    void emptyInputProducesNoPairs() {
        assertTrue(new PairGenerator().generate(List.of()).isEmpty());
        assertTrue(new PairGenerator().generate(submissions(1)).isEmpty());
    }
}

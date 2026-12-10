package edu.os2.plagiarismchecker.comparison;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.Ngram;
import edu.os2.plagiarismchecker.model.PreparedSubmission;
import edu.os2.plagiarismchecker.model.SimilarityResult;
import edu.os2.plagiarismchecker.model.SubmissionPair;

/** OWNER: Sama — tests for Jaccard similarity and pair classification. */
class SimilarityCalculatorTest {

    private static final Ngram A = new Ngram("a", "b", "c");
    private static final Ngram B = new Ngram("x", "y", "z");

    @Test
    void identicalSetsAreHundredPercent() {
        assertEquals(100.0, new SimilarityCalculator().similarityPercent(Set.of(A), Set.of(A)), 1e-9);
    }

    @Test
    void disjointSetsAreZero() {
        assertEquals(0.0, new SimilarityCalculator().similarityPercent(Set.of(A), Set.of(B)), 1e-9);
    }

    @Test
    void partialOverlapUsesIntersectionOverUnion() {
        Ngram C = new Ngram("p", "q", "r");
        assertEquals(100.0 / 3.0,
                new SimilarityCalculator().similarityPercent(Set.of(A, B), Set.of(A, C)), 1e-9);
    }

    @Test
    void emptyUnionDoesNotDivideByZero() {
        assertEquals(0.0, new SimilarityCalculator().similarityPercent(Set.of(), Set.of()), 1e-9);
    }

    @Test
    void thresholdBoundaryIsSuspicious() {
        PreparedSubmission left = new PreparedSubmission("T1", List.of("a", "b", "c"));
        PreparedSubmission right = new PreparedSubmission("T2", List.of("a", "b", "c"));
        SubmissionPair pair = new SubmissionPair(left, right, 2, 5);

        SimilarityResult result = new PairComparator(new NgramGenerator(), new SimilarityCalculator())
                .compare(pair, 100.0);

        assertEquals(2, result.leftIndex());
        assertEquals(5, result.rightIndex());
        assertEquals(100.0, result.similarityPercent(), 1e-9);
        assertTrue(result.suspicious());
    }
}

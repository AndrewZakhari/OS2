package edu.os2.plagiarismchecker.comparison;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import edu.os2.plagiarismchecker.model.Ngram;

/** OWNER: Sama — remove @Disabled when SimilarityCalculator is implemented. */
@Disabled("TODO(Sama): implement tests after SimilarityCalculator.similarityPercent()")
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
    void emptyUnionDoesNotDivideByZero() {
        assertEquals(0.0, new SimilarityCalculator().similarityPercent(Set.of(), Set.of()), 1e-9);
    }

    @Test
    void thresholdBoundaryIsSuspicious() {
        // TODO(Sama): assert PairComparator.compare(...) marks percent == threshold suspicious.
        throw new UnsupportedOperationException("TODO(Sama): implement test");
    }
}

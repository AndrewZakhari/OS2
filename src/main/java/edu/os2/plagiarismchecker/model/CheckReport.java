package edu.os2.plagiarismchecker.model;

import java.util.List;

/**
 * Final result returned by the orchestration service to the GUI.
 *
 * <p>OWNER: Andrew.</p>
 *
 * @param similarityMatrix   deep-copied N×N percentage matrix
 * @param suspiciousPairs    suspicious results sorted by descending similarity
 * @param totalExecutionMillis wall-clock duration of the whole check
 * @param comparedPairs      pairs actually compared
 * @param totalPairs         N×(N−1)/2
 */
public record CheckReport(double[][] similarityMatrix, List<SimilarityResult> suspiciousPairs,
                          long totalExecutionMillis, int comparedPairs, int totalPairs) {
}

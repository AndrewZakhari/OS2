package edu.os2.plagiarismchecker.model;

import java.util.List;

public record CheckReport(double[][] similarityMatrix, List<SimilarityResult> suspiciousPairs,
                          long totalExecutionMillis, int comparedPairs, int totalPairs) {
}

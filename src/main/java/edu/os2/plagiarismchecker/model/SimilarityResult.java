package edu.os2.plagiarismchecker.model;

public record SimilarityResult(int leftIndex, int rightIndex,
                               double similarityPercent, boolean suspicious) {
}

package edu.os2.plagiarismchecker.model;

/**
 * Result of comparing one pair of submissions.
 *
 * <p>OWNER: Sama — consumed by Andrew's shared registry and Nouran's SuspiciousPairsPanel.</p>
 *
 * @param leftIndex         index of the first submission in the matrix
 * @param rightIndex        index of the second submission
 * @param similarityPercent Jaccard percentage in [0,100]
 * @param suspicious        true when similarity is at or above the configured threshold
 */
public record SimilarityResult(int leftIndex, int rightIndex,
                               double similarityPercent, boolean suspicious) {
}

package edu.os2.plagiarismchecker.model;

/**
 * One unordered comparison task: two prepared submissions plus their matrix indices.
 *
 * <p>OWNER: Andrew — placed in the shared pair queue by PairGenerator.</p>
 *
 * @param left      first submission
 * @param right     second submission
 * @param leftIndex matrix row index of {@code left}
 * @param rightIndex matrix column index of {@code right}
 */
public record SubmissionPair(PreparedSubmission left, PreparedSubmission right,
                             int leftIndex, int rightIndex) {
}

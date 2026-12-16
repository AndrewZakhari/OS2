package edu.os2.plagiarismchecker.model;

public record SubmissionPair(PreparedSubmission left, PreparedSubmission right,
                             int leftIndex, int rightIndex) {
}

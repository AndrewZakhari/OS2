package edu.os2.plagiarismchecker.model;

import java.nio.file.Path;
import java.util.List;

/**
 * A raw team submission: all {@code .java} files from one subdirectory combined into one source.
 *
 * <p>OWNER: Ameer — created by {@code SubmissionLoader}, consumed by {@code SubmissionPreparer}.</p>
 *
 * @param name      team name (the subdirectory name)
 * @param directory source subdirectory
 * @param javaFiles the .java files that were combined
 * @param rawSource concatenated raw source text before normalization
 */
public record Submission(String name, Path directory, List<Path> javaFiles, String rawSource) {
}

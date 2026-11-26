package edu.os2.plagiarismchecker.preparation;

import java.nio.file.Path;
import java.util.List;

import edu.os2.plagiarismchecker.exception.PlagiarismCheckerException;
import edu.os2.plagiarismchecker.model.Submission;

/**
 * Phase 1, step 1 — runs on the main thread. Discovers submissions in the input directory:
 * every subdirectory is one team, and all its {@code .java} files are combined into one submission.
 *
 * <p>OWNER: Ameer.</p>
 */
public final class SubmissionLoader {

    /**
     * Load all team submissions under {@code rootDirectory}.
     *
     * <p>TODO(Ameer): validate the directory, list its subdirectories (teams), recursively collect
     * their .java files, concatenate their contents, and build a {@link Submission} per team.
     * Throw {@code SubmissionReadException} on unreadable paths.</p>
     *
     * @param rootDirectory directory whose subdirectories are team submissions
     * @return one submission per team subdirectory
     * @throws PlagiarismCheckerException if the directory is invalid or files cannot be read
     */
    public List<Submission> load(Path rootDirectory) throws PlagiarismCheckerException {
        throw new UnsupportedOperationException("TODO(Ameer): implement SubmissionLoader.load()");
    }
}

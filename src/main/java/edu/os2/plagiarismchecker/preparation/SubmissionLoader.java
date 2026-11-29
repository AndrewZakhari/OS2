package edu.os2.plagiarismchecker.preparation;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

import edu.os2.plagiarismchecker.exception.PlagiarismCheckerException;
import edu.os2.plagiarismchecker.exception.SubmissionReadException;
import edu.os2.plagiarismchecker.model.Submission;

/** Discovers team submissions and combines their .java files. OWNER: Ameer. */
public final class SubmissionLoader {

    /**
     * Load one submission per subdirectory, concatenating its .java files in sorted order.
     *
     * @throws PlagiarismCheckerException if the directory or a file is invalid/unreadable
     */
    public List<Submission> load(Path rootDirectory) throws PlagiarismCheckerException {
        if (rootDirectory == null || !Files.exists(rootDirectory)
                || !Files.isDirectory(rootDirectory) || !Files.isReadable(rootDirectory)) {
            throw new SubmissionReadException(
                    "Submission root directory does not exist or is not readable: " + rootDirectory);
        }

        List<Path> teamDirectories;
        try (Stream<Path> children = Files.list(rootDirectory)) {
            teamDirectories = children
                    .filter(Files::isDirectory)
                    .sorted(Comparator.comparing(path -> path.getFileName().toString()))
                    .toList();
        } catch (IOException e) {
            throw new SubmissionReadException(
                    "Cannot list team submissions in directory: " + rootDirectory, e);
        }

        List<Submission> submissions = new ArrayList<>();
        for (Path teamDirectory : teamDirectories) {
            List<Path> javaFiles = collectJavaFiles(teamDirectory);
            StringBuilder rawSource = new StringBuilder();
            for (Path javaFile : javaFiles) {
                try {
                    rawSource.append(Files.readString(javaFile, StandardCharsets.UTF_8)).append('\n');
                } catch (IOException e) {
                    throw new SubmissionReadException("Cannot read Java file: " + javaFile, e);
                }
            }
            submissions.add(new Submission(
                    teamDirectory.getFileName().toString(),
                    teamDirectory,
                    javaFiles,
                    rawSource.toString()));
        }
        return List.copyOf(submissions);
    }

    /** Collect the sorted .java files of one team. */
    private List<Path> collectJavaFiles(Path teamDirectory) throws SubmissionReadException {
        if (!Files.isReadable(teamDirectory)) {
            throw new SubmissionReadException("Team directory is not readable: " + teamDirectory);
        }
        List<Path> javaFiles;
        try (Stream<Path> paths = Files.walk(teamDirectory)) {
            javaFiles = paths
                    .filter(Files::isRegularFile)
                    .filter(path -> path.getFileName().toString()
                            .toLowerCase(Locale.ROOT).endsWith(".java"))
                    .sorted(Comparator.comparing(Path::toString))
                    .toList();
        } catch (IOException e) {
            throw new SubmissionReadException(
                    "Cannot scan Java files under team directory: " + teamDirectory, e);
        }
        for (Path javaFile : javaFiles) {
            if (!Files.isReadable(javaFile)) {
                throw new SubmissionReadException("Java file is not readable: " + javaFile);
            }
        }
        return javaFiles;
    }
}

package edu.os2.plagiarismchecker.model;

import java.nio.file.Path;
import java.util.List;

public record Submission(String name, Path directory, List<Path> javaFiles, String rawSource) {
}

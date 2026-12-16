package edu.os2.plagiarismchecker.model;

import java.util.List;

public record PreparedSubmission(String name, List<String> tokens) {
}

package edu.os2.plagiarismchecker.model;

public record WorkerStatus(int workerId, String activity, long elapsedMicros) {
}

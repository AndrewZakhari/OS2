package edu.os2.plagiarismchecker.config;

import java.nio.file.Path;

/**
 * Immutable, externalized configuration for the plagiarism checker.
 *
 * <p>OWNER: Andrew. All values come from {@code application.properties} (or CLI args);
 * nothing is hardcoded in the feature classes.</p>
 *
 * @param submissionDirectory root directory containing one subdirectory per team
 * @param similarityThreshold suspicious threshold in percent, inclusive (0..100)
 * @param threadCount         number of worker threads; 0 means available processors
 * @param stepDelayMillis      optional pause to make real-time GUI updates visible
 */
public final class AppConfig {

    private final Path submissionDirectory;
    private final double similarityThreshold;
    private final int threadCount;
    private final long stepDelayMillis;

    public AppConfig(Path submissionDirectory,
                     double similarityThreshold,
                     int threadCount,
                     long stepDelayMillis) {
        this.submissionDirectory = submissionDirectory;
        this.similarityThreshold = similarityThreshold;
        this.threadCount = threadCount;
        this.stepDelayMillis = stepDelayMillis;
    }

    public Path submissionDirectory() {
        return submissionDirectory;
    }

    public double similarityThreshold() {
        return similarityThreshold;
    }

    /** Resolved count: if configured value is 0, uses the number of available processors. */
    public int threadCount() {
        return threadCount == 0 ? defaultThreadCount() : threadCount;
    }

    public long stepDelayMillis() {
        return stepDelayMillis;
    }

    public static int defaultThreadCount() {
        return Runtime.getRuntime().availableProcessors();
    }

    /**
     * Load configuration from {@code application.properties} (classpath) and/or CLI args.
     * Validate threshold in [0,100] and thread count in [0, availableProcessors]; a bad value
     * must raise {@link edu.os2.plagiarismchecker.exception.InvalidConfigurationException}.
     *
     * <p>OWNER: Andrew — TODO(Andrew): implement loading + validation.</p>
     */
    public static AppConfig load() {
        throw new UnsupportedOperationException("TODO(Andrew): implement AppConfig.load()");
    }
}

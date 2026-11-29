package edu.os2.plagiarismchecker.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import edu.os2.plagiarismchecker.exception.InvalidConfigurationException;
import edu.os2.plagiarismchecker.util.Constants;

/**
 * Immutable, externalized configuration for the plagiarism checker.
 *
 * <p>OWNER: Andrew. All values come from {@code application.properties}; nothing is hardcoded in
 * the feature classes.</p>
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
     * Load {@code application.properties} from the classpath and validate every value.
     *
     * @throws InvalidConfigurationException if the resource is missing, unreadable or contains
     *                                       an out-of-range value
     */
    public static AppConfig load() throws InvalidConfigurationException {
        Properties properties = new Properties();
        try (InputStream in = AppConfig.class.getClassLoader()
                .getResourceAsStream(Constants.CONFIG_RESOURCE)) {
            if (in == null) {
                throw new InvalidConfigurationException(
                        "Missing classpath resource: " + Constants.CONFIG_RESOURCE);
            }
            properties.load(in);
        } catch (IOException e) {
            throw new InvalidConfigurationException(
                    "Could not read " + Constants.CONFIG_RESOURCE, e);
        }
        return parse(properties);
    }

    /** Validate and convert already-loaded properties. Package-private for tests. */
    static AppConfig parse(Properties properties) throws InvalidConfigurationException {
        String directoryText = properties.getProperty("submissions.directory", "").trim();
        if (directoryText.isEmpty()) {
            throw new InvalidConfigurationException("submissions.directory must not be empty");
        }
        Path directory = Path.of(directoryText);
        if (!Files.isDirectory(directory)) {
            throw new InvalidConfigurationException(
                    "submissions.directory is not a directory: " + directory.toAbsolutePath());
        }

        double threshold = readDouble(properties, "similarity.threshold", Constants.DEFAULT_THRESHOLD);
        if (threshold < 0.0 || threshold > 100.0) {
            throw new InvalidConfigurationException(
                    "similarity.threshold must be in [0,100]: " + threshold);
        }

        int threads = readInt(properties, "threads.count", 0);
        if (threads < 0 || threads > defaultThreadCount()) {
            throw new InvalidConfigurationException(
                    "threads.count must be in [0," + defaultThreadCount() + "]: " + threads);
        }

        long delay = readLong(properties, "gui.step-delay-millis", Constants.DEFAULT_STEP_DELAY_MILLIS);
        if (delay < 0L) {
            throw new InvalidConfigurationException("gui.step-delay-millis must be >= 0: " + delay);
        }

        return new AppConfig(directory, threshold, threads, delay);
    }

    private static double readDouble(Properties properties, String key, double defaultValue)
            throws InvalidConfigurationException {
        String raw = properties.getProperty(key);
        if (raw == null || raw.isBlank()) {
            return defaultValue;
        }
        try {
            return Double.parseDouble(raw.trim());
        } catch (NumberFormatException e) {
            throw new InvalidConfigurationException(key + " is not a number: " + raw, e);
        }
    }

    private static int readInt(Properties properties, String key, int defaultValue)
            throws InvalidConfigurationException {
        String raw = properties.getProperty(key);
        if (raw == null || raw.isBlank()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            throw new InvalidConfigurationException(key + " is not an integer: " + raw, e);
        }
    }

    private static long readLong(Properties properties, String key, long defaultValue)
            throws InvalidConfigurationException {
        String raw = properties.getProperty(key);
        if (raw == null || raw.isBlank()) {
            return defaultValue;
        }
        try {
            return Long.parseLong(raw.trim());
        } catch (NumberFormatException e) {
            throw new InvalidConfigurationException(key + " is not a long: " + raw, e);
        }
    }
}

package edu.os2.plagiarismchecker.util;

/**
 * Shared constants. OWNER: Andrew.
 */
public final class Constants {

    /** Size of the consecutive-token window used for similarity (a "3-gram"). */
    public static final int NGRAM_SIZE = 3;

    /** Placeholder that replaces every non-keyword identifier during preparation. */
    public static final String IDENTIFIER_PLACEHOLDER = "ID";

    /** Classpath resource holding externalized configuration. */
    public static final String CONFIG_RESOURCE = "application.properties";

    public static final double DEFAULT_THRESHOLD = 70.0;
    public static final long DEFAULT_STEP_DELAY_MILLIS = 0L;

    private Constants() {
        // utility class
    }
}

package edu.os2.plagiarismchecker.exception;

/**
 * Raised for invalid threshold, thread count, directory path or other externalized settings.
 * OWNER: Andrew; thrown by AppConfig.load().
 */
public class InvalidConfigurationException extends PlagiarismCheckerException {

    public InvalidConfigurationException(String message) {
        super(message);
    }

    public InvalidConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}

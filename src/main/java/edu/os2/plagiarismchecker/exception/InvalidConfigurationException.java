package edu.os2.plagiarismchecker.exception;

public class InvalidConfigurationException extends PlagiarismCheckerException {

    public InvalidConfigurationException(String message) {
        super(message);
    }

    public InvalidConfigurationException(String message, Throwable cause) {
        super(message, cause);
    }
}

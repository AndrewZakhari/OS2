package edu.os2.plagiarismchecker.exception;

/**
 * Base checked exception for every domain/configuration failure in the checker.
 * OWNER: Andrew.
 */
public class PlagiarismCheckerException extends Exception {

    public PlagiarismCheckerException(String message) {
        super(message);
    }

    public PlagiarismCheckerException(String message, Throwable cause) {
        super(message, cause);
    }
}

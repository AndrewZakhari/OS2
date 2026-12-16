package edu.os2.plagiarismchecker.exception;

public class PlagiarismCheckerException extends Exception {

    public PlagiarismCheckerException(String message) {
        super(message);
    }

    public PlagiarismCheckerException(String message, Throwable cause) {
        super(message, cause);
    }
}

package edu.os2.plagiarismchecker.exception;

public class SubmissionReadException extends PlagiarismCheckerException {

    public SubmissionReadException(String message) {
        super(message);
    }

    public SubmissionReadException(String message, Throwable cause) {
        super(message, cause);
    }
}

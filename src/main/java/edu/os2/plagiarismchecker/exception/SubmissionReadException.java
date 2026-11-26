package edu.os2.plagiarismchecker.exception;

/**
 * Raised when a submission directory cannot be discovered or its .java files cannot be read.
 * OWNER: Andrew; thrown by Ameer's SubmissionLoader.
 */
public class SubmissionReadException extends PlagiarismCheckerException {

    public SubmissionReadException(String message) {
        super(message);
    }

    public SubmissionReadException(String message, Throwable cause) {
        super(message, cause);
    }
}

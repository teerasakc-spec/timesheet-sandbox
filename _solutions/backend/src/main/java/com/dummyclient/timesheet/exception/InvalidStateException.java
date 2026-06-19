package com.dummyclient.timesheet.exception;

/**
 * Thrown when a timesheet status transition is not allowed.
 * E.g., trying to APPROVE a DRAFT entry that hasn't been SUBMITTED.
 */
public class InvalidStateException extends RuntimeException {
    public InvalidStateException(String message) {
        super(message);
    }
}

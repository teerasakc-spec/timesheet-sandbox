package com.dummyclient.timesheet.exception;

/**
 * Thrown when a timesheet save would exceed the daily 8-hour limit.
 * Mapped to HTTP 422 Unprocessable Entity by GlobalExceptionHandler.
 */
public class OvertimeLimitException extends RuntimeException {

    public OvertimeLimitException(String message) {
        super(message);
    }
}

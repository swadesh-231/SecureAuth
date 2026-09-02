package com.secureauth.exception;

public class TooManyRequestsException extends RuntimeException {
    long retryAfterSeconds;

    public TooManyRequestsException() {
        super("Too many requests. Please try again later");
    }

    public TooManyRequestsException(String message) {
        super(message);
    }

    public TooManyRequestsException(long retryAfterSeconds) {
        super(String.format("Too many requests. Please try again in %d seconds", retryAfterSeconds));
        this.retryAfterSeconds = retryAfterSeconds;
    }

    public long getRetryAfterSeconds() {
        return retryAfterSeconds;
    }
}

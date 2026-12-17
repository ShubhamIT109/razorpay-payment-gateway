package com.shubham.razorpay.common.exception;

public class RateLimitException extends RuntimeException {
    private final int retryAfterSeconds;
    private final int remaining;

    public RateLimitException(String message, int retryAfterSeconds) {
        super(message);
        this.retryAfterSeconds = retryAfterSeconds;
        this.remaining = 0;
    }

    public long getRetryAfterSeconds() {
        return retryAfterSeconds;
    }
}

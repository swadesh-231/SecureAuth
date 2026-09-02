package com.secureauth.exception;

public class AccountLockedException extends RuntimeException {

    public AccountLockedException() {
        super("Account is locked. Please contact support");
    }

    public AccountLockedException(String message) {
        super(message);
    }
}

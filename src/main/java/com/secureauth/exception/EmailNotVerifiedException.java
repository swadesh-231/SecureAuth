package com.secureauth.exception;

public class EmailNotVerifiedException extends RuntimeException {

    public EmailNotVerifiedException() {
        super("Email address is not verified");
    }

    public EmailNotVerifiedException(String email) {
        super(String.format("Email address is not verified: %s", email));
    }
}

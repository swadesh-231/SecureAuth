package com.secureauth.exception;

public class EmailAlreadyExistsException extends ResourceAlreadyExistsException {

    public EmailAlreadyExistsException(String email) {
        super("User", "email", email);
    }
}

package com.secureauth.exception;

public class UsernameAlreadyExistsException extends ResourceAlreadyExistsException {

    public UsernameAlreadyExistsException(String username) {
        super("User", "username", username);
    }
}

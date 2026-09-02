package com.secureauth.exception;

public class TokenExpiredException extends InvalidTokenException {

    public TokenExpiredException() {
        super("Token has expired");
    }

    public TokenExpiredException(String message) {
        super(message);
    }
}

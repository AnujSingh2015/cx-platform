package com.facient.cx.auth.utils.exception.customexception;

public class AuthenticationFailedException extends RuntimeException {

    public AuthenticationFailedException(String message) {

        super(message);
    }
}

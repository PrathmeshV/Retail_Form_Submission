package com.retailstore.exception;

public class SessionExpiredException extends RuntimeException {
    public SessionExpiredException(String msg) {
        super(msg);
    }
}

package com.retailstore.exception;

public class WeakPasswordException extends RuntimeException {
    public WeakPasswordException(String msg) {
        super(msg);
    }
}

package com.taxtracker.exception;

public class CustomException extends RuntimeException {

    public CustomException(String messageKey) {
        super(messageKey);
    }
}


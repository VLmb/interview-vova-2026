package ru.tbank.interview.vova.exception;

public class DuplicateProductInOrderException extends RuntimeException {
    public DuplicateProductInOrderException(String message) {
        super(message);
    }
}


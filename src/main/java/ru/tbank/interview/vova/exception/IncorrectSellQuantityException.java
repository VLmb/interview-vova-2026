package ru.tbank.interview.vova.exception;

public class IncorrectSellQuantityException extends RuntimeException {
    public IncorrectSellQuantityException(String message) {
        super(message);
    }
}
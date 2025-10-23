package com.example.banking_app.exception;

// Hereda de RuntimeException (no necesita manejo obligatorio con try/catch)
public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(String message) {
        super(message);
    }
}


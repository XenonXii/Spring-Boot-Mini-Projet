package com.example.jeune_medecins.exceptions;

public class AccountUnactiveException extends RuntimeException {
    public AccountUnactiveException(String message) {
        super(message);
    }
}

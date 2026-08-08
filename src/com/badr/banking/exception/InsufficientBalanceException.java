package com.badr.banking.exception;

public class InsufficientBalanceException extends BankingException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
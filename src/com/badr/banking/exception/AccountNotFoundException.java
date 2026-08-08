package com.badr.banking.exception;

public class AccountNotFoundException extends BankingException {

    public AccountNotFoundException(String message) {
        super(message);
    }
}
package com.badr.banking.exception;

public class TransactionNotFoundException extends BankingException {
    public TransactionNotFoundException(String message) {
        super(message);
    }
}

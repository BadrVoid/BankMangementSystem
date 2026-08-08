package com.badr.banking.model;

import com.badr.banking.enums.TransactionStatus;
import com.badr.banking.enums.TransactionType;

import java.io.Serializable;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Transaction implements Serializable  {

    private static long nextId = 1;

    private final long id;
    private final long accountNumber;
    private final double amount;
    private final TransactionType transactionType;
    private final TransactionStatus transactionStatus;
    private final ZonedDateTime dateTime;
    private final String description;

    public Transaction(
            String description,
            long accountNumber,
            TransactionStatus transactionStatus,
            TransactionType transactionType,
            double amount
    ) {
        this.id = nextId++;
        this.accountNumber = accountNumber;
        this.dateTime = ZonedDateTime.now(ZoneId.of("Africa/Cairo"));
        this.description = description;
        this.transactionStatus = transactionStatus;
        this.transactionType = transactionType;
        this.amount = amount;
    }
    public static void updateNextId(long id) {
        if (id >= nextId) {
            nextId = id + 1;
        }
    }
    public String getDescription() {
        return description;
    }

    public ZonedDateTime getDateTime() {
        return dateTime;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }
    public long getAccountNumber() {
        return accountNumber;
    }
    public TransactionType getTransactionType() {
        return transactionType;
    }

    public long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }
}
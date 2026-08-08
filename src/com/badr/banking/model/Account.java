package com.badr.banking.model;

import com.badr.banking.exception.InsufficientBalanceException;
import com.badr.banking.exception.InvalidAmountException;

import java.io.Serializable;

public abstract class Account implements Serializable {
    private static long nextAccountNumber = 1000;
    private final long accountNumber;
    private double balance;
    private final Customer owner;


    protected Account(Customer owner) {
        this.accountNumber = nextAccountNumber++;
        this.owner = owner;
        this.balance = 0.0;
    }
    public static void updateNextAccountNumber(long accountNumber) {
        if (accountNumber >= nextAccountNumber) {
            nextAccountNumber = accountNumber + 1;
        }
    }
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero.");
        }

        balance += amount;
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }

        balance -= amount;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }

    protected void updateBalance(double amount) {
        balance = amount;
    }
}
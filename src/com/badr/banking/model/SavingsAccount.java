package com.badr.banking.model;

public class SavingsAccount extends Account {

    private double interestRate;

    public SavingsAccount(Customer owner, double interestRate) {
        super(owner);
        this.interestRate = interestRate;
    }

    public double calculateInterest() {
        return getBalance() * interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}
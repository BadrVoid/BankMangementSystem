package com.badr.banking.model;

import com.badr.banking.exception.InsufficientBalanceException;
import com.badr.banking.exception.InvalidAmountException;

public class CheckingAccount extends Account {

    private long overdraftLimit;

    public CheckingAccount(Customer owner, long overdraftLimit) {
        super(owner);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > getBalance() + overdraftLimit) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Withdrawal exceeds the overdraft limit."
            );
        }
        updateBalance(getBalance() - amount);
    }

    public long getOverDraftLimit() {
        return overdraftLimit;
    }
}
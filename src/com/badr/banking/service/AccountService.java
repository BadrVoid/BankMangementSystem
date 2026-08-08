package com.badr.banking.service;

import com.badr.banking.enums.TransactionStatus;
import com.badr.banking.enums.TransactionType;
import com.badr.banking.exception.AccountNotFoundException;
import com.badr.banking.exception.CustomerNotFoundException;
import com.badr.banking.exception.InvalidTransferException;
import com.badr.banking.model.*;
import com.badr.banking.repository.AccountRepository;
import com.badr.banking.repository.CustomerRepository;
import com.badr.banking.repository.TransactionRepository;

import java.util.List;

public class AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final CustomerRepository customerRepository;

    public AccountService(AccountRepository accountRepository, TransactionRepository transactionRepository, CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.customerRepository = customerRepository;
    }


    private Account getRequiredAccount(long accountNumber) {
        Account account = accountRepository.findById(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("Account with number " + accountNumber + " not found.");
        }
        return account;
    }

    public void deposit(long accountNumber, double amount) {
        Account account = getRequiredAccount(accountNumber);
        account.deposit(amount);
        accountRepository.save(account);
        Transaction transaction = new Transaction(
                "You have deposited " + amount + " into your bank account.",
                accountNumber,
                TransactionStatus.COMPLETED,
                TransactionType.DEPOSIT,
                amount
        );
        transactionRepository.save(transaction);
    }

    public void withdraw(long accountNumber, double amount) {
        Account account = getRequiredAccount(accountNumber);
        account.withdraw(amount);
        accountRepository.save(account);
        Transaction transaction = new Transaction(
                "You have withdrawn " + amount + " from your bank account.",
                accountNumber,
                TransactionStatus.COMPLETED,
                TransactionType.WITHDRAW,
                amount
        );
        transactionRepository.save(transaction);
    }

    public Account getAccountById(long accountNumber) {
        return getRequiredAccount(accountNumber);
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public void transfer(long srcAccountNumber, double amount, long destAccountNumber) {
        if (srcAccountNumber == destAccountNumber) {
            throw new InvalidTransferException("You cannot transfer money to the same account");
        }
        Account src = getRequiredAccount(srcAccountNumber);
        Account dest = getAccountById(destAccountNumber);

        src.withdraw(amount);
        dest.deposit(amount);
        accountRepository.save(src);
        accountRepository.save(dest);
        Transaction sender = new Transaction(
                "Transferred " + amount +
                        " to account " + destAccountNumber,
                srcAccountNumber,
                TransactionStatus.COMPLETED,
                TransactionType.WITHDRAW,
                amount
        );

        Transaction receiver = new Transaction(
                "Received " + amount +
                        " from account " + srcAccountNumber,
                destAccountNumber,
                TransactionStatus.COMPLETED,
                TransactionType.DEPOSIT,
                amount
        );
        transactionRepository.save(sender);
        transactionRepository.save(receiver);

    }

    public SavingsAccount createSavingsAccount(long customerId, double intersetRate) {
        Customer customer = customerRepository.findById(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer Not Found");
        }
        SavingsAccount savingsAccount = new SavingsAccount(customer, intersetRate);
        customer.addAccount(savingsAccount);
        accountRepository.save(savingsAccount);
        return savingsAccount;

    }

    public CheckingAccount createCheckingAccount(long customerId, long overdraftLimit) {
        Customer customer = customerRepository.findById(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException("Customer Not Found");
        }
        CheckingAccount checkingAccount = new CheckingAccount(customer, overdraftLimit);
        customer.addAccount(checkingAccount);
        accountRepository.save(checkingAccount);
        return checkingAccount;
    }

    public void deleteAccount(long accountNumber) {

        Account account = getRequiredAccount(accountNumber);

        Customer owner = account.getOwner();

        if (account.getBalance() != 0) {
            throw new IllegalStateException(
                    "Cannot delete an account with a non-zero balance."
            );
        }
        owner.removeAccount(account);

        accountRepository.deleteById(accountNumber);
    }

}
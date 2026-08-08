package com.badr.banking.service;

import com.badr.banking.enums.TransactionType;
import com.badr.banking.model.Account;
import com.badr.banking.model.Customer;
import com.badr.banking.model.Transaction;
import com.badr.banking.repository.AccountRepository;
import com.badr.banking.repository.CustomerRepository;
import com.badr.banking.repository.TransactionRepository;

import java.util.List;

public class ReportService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public ReportService(
            CustomerRepository customerRepository,
            AccountRepository accountRepository,
            TransactionRepository transactionRepository
    ) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public int getTotalCustomers() {
        return customerRepository.findAll().size();
    }

    public int getTotalAccounts() {
        return accountRepository.findAll().size();
    }

    public double getTotalBalance() {

        return accountRepository.findAll()
                .stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public double getTotalDeposits() {

        return transactionRepository.findAll()
                .stream()
                .filter(transaction ->
                        transaction.getTransactionType()
                                == TransactionType.DEPOSIT
                )
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getTotalWithdrawals() {

        return transactionRepository.findAll()
                .stream()
                .filter(transaction ->
                        transaction.getTransactionType()
                                == TransactionType.WITHDRAW
                )
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public long getTotalTransactions() {
        return transactionRepository.findAll().size();
    }
}
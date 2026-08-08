package com.badr.banking.service;

import com.badr.banking.enums.TransactionType;
import com.badr.banking.exception.TransactionNotFoundException;
import com.badr.banking.model.Transaction;
import com.badr.banking.repository.TransactionRepository;

import java.util.List;

public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transaction getTransactionById(long id) {

        Transaction transaction = transactionRepository.findById(id);

        if (transaction == null) {
            throw new TransactionNotFoundException(
                    "Transaction with ID " + id + " not found."
            );
        }

        return transaction;
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionsByAccount(long accountNumber) {
        return transactionRepository.getTransactionsByAccount(accountNumber);
    }

    public List<Transaction> getTransactionsByType(TransactionType type) {

        return transactionRepository.findByType(type);
    }
}
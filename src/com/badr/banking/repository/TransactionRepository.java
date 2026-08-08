package com.badr.banking.repository;

import com.badr.banking.enums.TransactionType;
import com.badr.banking.model.Transaction;
import com.badr.banking.persistence.DataManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionRepository {

    private final Map<Long, Transaction> transactionMap =
            new HashMap<>();

    private final DataManager dataManager;
    private final String fileName = "data/transactions.dat";

    public TransactionRepository(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public void save(Transaction transaction) {

        transactionMap.put(
                transaction.getId(),
                transaction
        );

        dataManager.save(transactionMap, fileName);
    }

    public Transaction findById(long id) {
        return transactionMap.get(id);
    }

    public List<Transaction> findAll() {
        return transactionMap.values()
                .stream()
                .toList();
    }

    public List<Transaction> getTransactionsByAccount(
            long accountNumber
    ) {

        return transactionMap.values()
                .stream()
                .filter(transaction ->
                        transaction.getAccountNumber()
                                == accountNumber
                )
                .toList();
    }

    @SuppressWarnings("unchecked")
    public void load() {

        Object data = dataManager.load(fileName);

        if (data == null) {
            return;
        }

        Map<Long, Transaction> savedTransactions =
                (Map<Long, Transaction>) data;

        transactionMap.clear();
        transactionMap.putAll(savedTransactions);

        for (Transaction transaction :
                transactionMap.values()) {

            dataManager.restoreTransactionId(transaction);
        }
    }

    public List<Transaction> findByType(TransactionType type) {
        return transactionMap.values()
                .stream()
                .filter(
                        transaction -> transaction.getTransactionType() == type
                ).toList();
    }
}
package com.badr.banking.repository;

import com.badr.banking.model.Account;
import com.badr.banking.persistence.DataManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccountRepository {

    private final Map<Long, Account> accountMap = new HashMap<>();

    private final DataManager dataManager;
    private final String fileName = "data/accounts.dat";

    public AccountRepository(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public void save(Account account) {

        accountMap.put(
                account.getAccountNumber(),
                account
        );

        dataManager.save(accountMap, fileName);
    }

    public Account findById(long accountNumber) {
        return accountMap.get(accountNumber);
    }

    public List<Account> findAll() {
        return accountMap.values()
                .stream()
                .toList();
    }

    public boolean existsById(long accountNumber) {
        return accountMap.containsKey(accountNumber);
    }

    public Account deleteById(long accountNumber) {

        Account account =
                accountMap.remove(accountNumber);

        dataManager.save(accountMap, fileName);

        return account;
    }

    @SuppressWarnings("unchecked")
    public void load() {

        Object data = dataManager.load(fileName);

        if (data == null) {
            return;
        }

        Map<Long, Account> savedAccounts =
                (Map<Long, Account>) data;

        accountMap.clear();
        accountMap.putAll(savedAccounts);

        for (Account account : accountMap.values()) {

            dataManager.restoreAccountId(account);
        }
    }
}
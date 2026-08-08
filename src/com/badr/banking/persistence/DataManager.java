package com.badr.banking.persistence;

import com.badr.banking.model.Account;
import com.badr.banking.model.Customer;
import com.badr.banking.model.Transaction;

import java.io.*;

public class DataManager {

    public void save(Object object, String fileName) {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(fileName))) {

            output.writeObject(object);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to save data.",
                    e
            );
        }
    }

    public Object load(String fileName) {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(fileName))) {

            return input.readObject();

        } catch (FileNotFoundException e) {

            return null;

        } catch (IOException | ClassNotFoundException e) {

            throw new RuntimeException(
                    "Failed to load data.",
                    e
            );
        }
    }
    public void restoreCustomerId(Customer customer) {
        Customer.updateNextId(customer.getId());
    }

    public void restoreAccountId(Account account) {
        Account.updateNextAccountNumber(
                account.getAccountNumber()
        );
    }

    public void restoreTransactionId(Transaction transaction) {
        Transaction.updateNextId(transaction.getId());
    }
}
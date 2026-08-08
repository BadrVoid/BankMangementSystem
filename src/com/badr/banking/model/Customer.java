package com.badr.banking.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Customer  implements Serializable {
    private static long nextId = 1;
    private final long id;
    private final String name;
    private final String email;
    private final String phone;
    private final List<Account> accounts = new ArrayList<>();

    public Customer(String name, String email, String phone) {
        this.id = nextId++;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
    public static void updateNextId(long id) {

        if (id >= nextId) {
            nextId = id + 1;
        }
    }
    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


    public String getPhone() {
        return phone;
    }

    public List<Account> getAccounts() {
        return List.copyOf(accounts);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", accounts=" + accounts +
                '}';
    }
}
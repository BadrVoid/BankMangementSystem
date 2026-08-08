package com.badr.banking.repository;

import com.badr.banking.model.Customer;
import com.badr.banking.persistence.DataManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerRepository {

    private final Map<Long, Customer> customerMap = new HashMap<>();

    private final DataManager dataManager;
    private final String fileName = "data/customers.dat";

    public CustomerRepository(DataManager dataManager) {
        this.dataManager = dataManager;
    }

    public void save(Customer customer) {

        customerMap.put(customer.getId(), customer);

        dataManager.save(customerMap, fileName);
    }

    public Customer findById(long id) {
        return customerMap.get(id);
    }

    public List<Customer> findAll() {
        return customerMap.values()
                .stream()
                .toList();
    }

    public Customer deleteById(long id) {

        Customer customer = customerMap.remove(id);

        dataManager.save(customerMap, fileName);

        return customer;
    }

    public boolean existsById(long id) {
        return customerMap.containsKey(id);
    }

    @SuppressWarnings("unchecked")
    public void load() {

        Object data = dataManager.load(fileName);

        if (data == null) {
            return;
        }

        Map<Long, Customer> savedCustomers =
                (Map<Long, Customer>) data;

        customerMap.clear();
        customerMap.putAll(savedCustomers);

        for (Customer customer : customerMap.values()) {
            dataManager.restoreCustomerId(customer);
        }
    }
}
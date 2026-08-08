package com.badr.banking.service;

import com.badr.banking.exception.CustomerNotFoundException;
import com.badr.banking.model.Customer;
import com.badr.banking.repository.CustomerRepository;

import java.util.List;

public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(String name, String email, String phone) {

        Customer customer = new Customer(name, email, phone);

        customerRepository.save(customer);

        return customer;
    }

    public Customer getCustomerById(long id) {

        Customer customer = customerRepository.findById(id);

        if (customer == null) {
            throw new CustomerNotFoundException(
                    "Customer with ID " + id + " not found."
            );
        }

        return customer;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    public void deleteCustomer(long id) {

        Customer customer = getCustomerById(id);

        if (!customer.getAccounts().isEmpty()) {
            throw new IllegalStateException(
                    "Cannot delete customer while they have accounts."
            );
        }
        customerRepository.deleteById(customer.getId());
    }
}
package com.badr.banking;

import com.badr.banking.persistence.DataManager;
import com.badr.banking.repository.AccountRepository;
import com.badr.banking.repository.CustomerRepository;
import com.badr.banking.repository.TransactionRepository;
import com.badr.banking.service.AccountService;
import com.badr.banking.service.CustomerService;
import com.badr.banking.service.ReportService;
import com.badr.banking.service.TransactionService;
import com.badr.banking.ui.BankConsole;

public class Main {

    public static void main(String[] args) {

        DataManager dataManager = new DataManager();

        CustomerRepository customerRepository =
                new CustomerRepository(dataManager);

        AccountRepository accountRepository =
                new AccountRepository(dataManager);

        TransactionRepository transactionRepository =
                new TransactionRepository(dataManager);

        customerRepository.load();
        accountRepository.load();
        transactionRepository.load();

        CustomerService customerService =
                new CustomerService(customerRepository);

        AccountService accountService =
                new AccountService(
                        accountRepository,
                        transactionRepository,
                        customerRepository
                );

        TransactionService transactionService =
                new TransactionService(transactionRepository);
        ReportService reportService =
                new ReportService(
                        customerRepository,
                        accountRepository,
                        transactionRepository
                );
        BankConsole bankConsole =
                new BankConsole(
                        customerService,
                        accountService,
                        transactionService,
                        reportService
                );

        bankConsole.start();
    }
}
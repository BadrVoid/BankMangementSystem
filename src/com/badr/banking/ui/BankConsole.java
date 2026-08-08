package com.badr.banking.ui;

import com.badr.banking.exception.*;
import com.badr.banking.model.Account;
import com.badr.banking.model.Customer;
import com.badr.banking.model.Transaction;
import com.badr.banking.service.AccountService;
import com.badr.banking.service.CustomerService;
import com.badr.banking.service.ReportService;
import com.badr.banking.service.TransactionService;
import com.badr.banking.util.InputValidator;

import java.util.List;
import java.util.Scanner;

public class BankConsole {
    private final Scanner scanner;
    private final InputValidator inputValidator;
    private final CustomerService customerService;
    private final AccountService accountService;
    private final TransactionService transactionService;
    private final ReportService reportService;

    public BankConsole(
            CustomerService customerService,
            AccountService accountService,
            TransactionService transactionService,
            ReportService reportService
    ) {
        this.customerService = customerService;
        this.accountService = accountService;
        this.transactionService = transactionService;
        this.reportService = reportService;

        this.scanner = new Scanner(System.in);
        this.inputValidator = new InputValidator(scanner);
    }

    public void start() {

        boolean running = true;

        while (running) {

            showMenu();

            int choice = inputValidator.readInt();

            try {

                switch (choice) {

                    case 1 -> createCustomer();

                    case 2 -> createSavingsAccount();

                    case 3 -> createCheckingAccount();

                    case 4 -> deposit();

                    case 5 -> withdraw();

                    case 6 -> transfer();

                    case 7 -> findAccount();

                    case 8 -> showAllAccounts();

                    case 9 -> showTransactionHistory();

                    case 10 -> deleteCustomer();

                    case 11 -> deleteAccount();

                    case 12 -> showReports();

                    case 0 -> {
                        System.out.println("Goodbye!");
                        running = false;
                    }

                    default -> System.out.println("Invalid choice.");
                }

            } catch (AccountNotFoundException |
                     CustomerNotFoundException |
                     TransactionNotFoundException |
                     InsufficientBalanceException |
                     InvalidAmountException |
                     InvalidTransferException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private void showMenu() {

        System.out.println();
        System.out.println("================================");
        System.out.println("       BADR BANKING SYSTEM");
        System.out.println("================================");
        System.out.println("1. Create Customer");
        System.out.println("2. Create Savings Account");
        System.out.println("3. Create Checking Account");
        System.out.println("4. Deposit");
        System.out.println("5. Withdraw");
        System.out.println("6. Transfer");
        System.out.println("7. Find Account");
        System.out.println("8. Show All Accounts");
        System.out.println("9. Transaction History");
        System.out.println("10. Delete Customer");
        System.out.println("11. Delete Account");
        System.out.println("12. Reports & Statistics");
        System.out.println("0. Exit");
        System.out.println("================================");
        System.out.print("Choose: ");
    }

    private void createCustomer() {

        System.out.print("Enter name: ");
        String name = inputValidator.readNonEmptyString();

        System.out.print("Enter email: ");
        String email = inputValidator.readEmail();

        System.out.print("Enter phone: ");
        String phone = inputValidator.readPhone();


        Customer customer = customerService.createCustomer(name, email, phone);

        System.out.println("Customer created successfully. ID: " + customer.getId());
    }

    private void createSavingsAccount() {

        System.out.print("Enter customer ID: ");
        long customerId = inputValidator.readPositiveLong();

        System.out.print("Enter interest rate: ");
        double interestRate = inputValidator.readPositiveDouble();

        Account account = accountService.createSavingsAccount(customerId, interestRate);

        System.out.println("Savings account created successfully.");

        System.out.println("Account Number: " + account.getAccountNumber());
    }

    private void createCheckingAccount() {

        System.out.print("Enter customer ID: ");
        long customerId = inputValidator.readPositiveLong();

        System.out.print("Enter overdraft limit: ");
        long overdraftLimit = inputValidator.readPositiveLong();

        Account account = accountService.createCheckingAccount(customerId, overdraftLimit);

        System.out.println("Checking account created successfully.");

        System.out.println("Account Number: " + account.getAccountNumber());
    }

    private void deposit() {

        System.out.print("Enter account number: ");
        long accountNumber = inputValidator.readPositiveLong();

        System.out.print("Enter amount: ");
        double amount = inputValidator.readPositiveDouble();

        accountService.deposit(accountNumber, amount);

        System.out.println("Deposit completed successfully.");
    }

    private void withdraw() {

        System.out.print("Enter account number: ");
        long accountNumber = inputValidator.readPositiveLong();

        System.out.print("Enter amount: ");
        double amount = inputValidator.readPositiveDouble();

        accountService.withdraw(accountNumber, amount);

        System.out.println("Withdrawal completed successfully.");
    }

    private void transfer() {

        System.out.print("Enter source account number: ");
        long sourceAccount = inputValidator.readPositiveLong();

        System.out.print("Enter destination account number: ");
        long destinationAccount = inputValidator.readPositiveLong();

        System.out.print("Enter amount: ");
        double amount = inputValidator.readPositiveDouble();

        accountService.transfer(sourceAccount, amount, destinationAccount);

        System.out.println("Transfer completed successfully.");
    }

    private void findAccount() {

        System.out.print("Enter account number: ");
        long accountNumber = inputValidator.readPositiveLong();

        Account account = accountService.getAccountById(accountNumber);

        System.out.println();
        System.out.println("Account Number: " + account.getAccountNumber());

        System.out.println("Owner: " + account.getOwner().getName());

        System.out.println("Balance: " + account.getBalance());
    }

    private void showAllAccounts() {

        List<Account> accounts = accountService.getAllAccounts();

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        System.out.println("\n===== ALL ACCOUNTS =====");

        for (Account account : accounts) {

            System.out.println("Account: " + account.getAccountNumber() + " | Owner: " + account.getOwner().getName() + " | Balance: " + account.getBalance());
        }
    }

    private void showTransactionHistory() {

        System.out.print("Enter account number: ");
        long accountNumber = inputValidator.readPositiveLong();

        List<Transaction> transactions = transactionService.getTransactionsByAccount(accountNumber);

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction transaction : transactions) {

            System.out.println("ID: " + transaction.getId() + " | Type: " + transaction.getTransactionType() + " | Amount: " + transaction.getAmount() + " | Status: " + transaction.getTransactionStatus() + " | Date: " + transaction.getDateTime());
        }
    }

    private void deleteCustomer() {

        System.out.print("Enter customer ID: ");

        long customerId = inputValidator.readPositiveLong();

        customerService.deleteCustomer(customerId);

        System.out.println("Customer deleted successfully.");
    }

    private void deleteAccount() {

        System.out.print("Enter account number: ");

        long accountNumber = inputValidator.readPositiveLong();

        accountService.deleteAccount(accountNumber);

        System.out.println("Account deleted successfully.");
    }
    private void showReports() {

        System.out.println();

        System.out.println("  REPORTS & STATISTICS : ");


        System.out.println(
                "Total Customers: "
                        + reportService.getTotalCustomers()
        );

        System.out.println(
                "Total Accounts: "
                        + reportService.getTotalAccounts()
        );

        System.out.println(
                "Total Transactions: "
                        + reportService.getTotalTransactions()
        );

        System.out.println(
                "Total Balance: "
                        + reportService.getTotalBalance()
        );

        System.out.println(
                "Total Deposits: "
                        + reportService.getTotalDeposits()
        );

        System.out.println(
                "Total Withdrawals: "
                        + reportService.getTotalWithdrawals()
        );

        System.out.println("================================");
    }
}
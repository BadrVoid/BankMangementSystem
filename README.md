# Badr Banking System

A console-based banking system built with **Java** using Object-Oriented Programming principles and a layered architecture.

## Features

* Customer management
* Savings accounts
* Checking accounts
* Deposits
* Withdrawals
* Money transfers
* Transaction history
* Account and customer deletion
* Input validation
* Exception handling
* File-based persistence
* Reports and statistics
* Data restoration after application restart

## Technologies

* Java
* Object-Oriented Programming
* Java Collections
* Streams API
* Java Serialization
* File I/O
* PlantUML
* Git / GitHub

## Architecture

The project follows a simple layered architecture:

```text
UI
 │
 ▼
Services
 │
 ▼
Repositories
 │
 ▼
DataManager
 │
 ▼
Serialized Files
```

### Main Layers

**UI**

Handles user interaction through the console.

**Services**

Contains the application's business logic.

**Repositories**

Manages customers, accounts, and transactions in memory.

**Persistence**

`DataManager` saves and loads application data using Java Serialization.

## Main Classes

### Models

* `Customer`
* `Account`
* `SavingsAccount`
* `CheckingAccount`
* `Transaction`

### Services

* `CustomerService`
* `AccountService`
* `TransactionService`
* `ReportService`

### Repositories

* `CustomerRepository`
* `AccountRepository`
* `TransactionRepository`

### Persistence

* `DataManager`

### UI

* `BankConsole`
* `InputValidator`

## Account Types

### Savings Account

A savings account stores an interest rate and can calculate interest based on the current balance.

### Checking Account

A checking account supports an overdraft limit.

## Transactions

The system records transactions for:

* Deposits
* Withdrawals
* Transfers

Each transaction contains:

* ID
* Account number
* Amount
* Transaction type
* Transaction status
* Date and time
* Description

## Persistence

The application uses Java Serialization to persist data.

Data is stored in:

```text
data/
├── customers.dat
├── accounts.dat
└── transactions.dat
```

When the application starts, the repositories load the saved data.

When data changes, the repositories save the updated state.

This allows customer, account, balance, and transaction information to survive application restarts.

## Input Validation

The application validates user input before passing it to the services.

Examples:

* Positive numbers
* Non-empty strings
* Valid email addresses
* Valid phone numbers
* Valid numeric input

## Exception Handling

The application uses custom exceptions for business errors such as:

* `AccountNotFoundException`
* `CustomerNotFoundException`
* `TransactionNotFoundException`
* `InsufficientBalanceException`
* `InvalidAmountException`
* `InvalidTransferException`

## Example

```text
================================
       BADR BANKING SYSTEM
================================
1. Create Customer
2. Create Savings Account
3. Create Checking Account
4. Deposit
5. Withdraw
6. Transfer
7. Find Account
8. Show All Accounts
9. Transaction History
10. Delete Customer
11. Delete Account
12. Reports & Statistics
0. Exit
================================
Choose:
```

## UML

The UML diagram is available in:

```text
UML/banking-system.puml
```

## Project Goals

This project was built to practice:

* Encapsulation
* Inheritance
* Polymorphism
* Abstraction
* Composition and aggregation
* Interfaces and abstract classes
* Collections
* Streams
* Exception handling
* File persistence
* Layered architecture
* Clean code organization



## Author

**Badr Mohamed**

Computer Science & AI Student

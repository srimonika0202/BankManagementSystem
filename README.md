# Bank Management System
A console-based Bank Management System built in Java demonstrating core **Object-Oriented Programming (OOP)** principles and **Multithreading**.

## Features
* **Account Types:** Supports both Savings Accounts and Current Accounts (with overdraft protection) built on an abstract `Account` base class.
* **Transactions & Transfers:** Handles deposits, withdrawals, and fund transfers via the `Transaction` interface.
* **Bill Payments:** Supports utility/bill payment processing through the `BillPayment` interface.
* **Account Management:** Centralized operations managed by `BankManager`.
* **Concurrency:** Includes multithreaded withdrawal simulations (`Multithreading_test.java`) to demonstrate thread-safe banking operations.

## Project Structure
* `Account.java` – Abstract base class defining common account attributes and methods.
* `SavingsAccount.java` – Implements savings account rules and transaction methods.
* `CurrentAccount.java` – Implements current account behavior with overdraft support.
* `BankManager.java` – Manages bank accounts and core operations.
* `Transaction.java` – Interface for fund transfer functionality.
* `BillPayment.java` – Interface for bill payment operations.
* `Multithreading_test.java` – Demonstrates concurrent account withdrawals using threads.
* `demo.java` – Main entry point to run and test the system.

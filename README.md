# 🏦 Bank Management System (Core Java)

A console-based **Bank Management System** developed using **Core Java** to demonstrate Object-Oriented Programming (OOP) concepts such as Encapsulation, Inheritance, Abstraction, Interfaces, and Polymorphism.

This project is designed for learning Core Java fundamentals and simulates basic banking operations through a menu-driven console application.

---

## 📌 Features

- ✅ Create Bank Account
- ✅ Savings Account
- ✅ Current Account
- ✅ View All Accounts
- ✅ Search Account by Account Number
- ✅ Deposit Money
- ✅ Withdraw Money
- ✅ Calculate Interest
- ✅ UPI Payment
- ✅ Card Payment
- ✅ Menu Driven Application

---

## 🛠 Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Arrays
- Scanner Class
- Console Application

---

## 📚 Java Concepts Used

- Classes and Objects
- Constructors
- Methods
- Arrays
- Encapsulation
- Inheritance
- Method Overriding
- Runtime Polymorphism
- Abstract Classes
- Interfaces
- Switch Case
- Loops
- Conditional Statements

---

## 📂 Project Structure

```text
BankManagementSystem/
│
├── Main.java
├── BankService.java
├── BankAccount.java
├── SavingsAccount.java
├── CurrentAccount.java
├── Payment.java
├── UPIPayment.java
├── CardPayment.java
└── README.md
```

---

## 🏗 Project Architecture

```text
                Main
                  │
                  ▼
            BankService
                  │
      ┌───────────┼───────────┐
      ▼           ▼           ▼
Create       Deposit      Withdraw
Account
      │
      ▼
BankAccount (Abstract Class)
      ▲
      │
 ┌────┴────┐
 ▼         ▼
Savings   Current
Account   Account

Payment (Interface)
      ▲
      │
 ┌────┴────┐
 ▼         ▼
UPIPayment CardPayment
```

---

## 🔄 Application Flow

```text
Start Program
      │
      ▼
Display Menu
      │
      ▼
Select Operation
      │
      ▼
Call BankService Method
      │
      ▼
Perform Banking Operation
      │
      ▼
Display Result
      │
      ▼
Return to Menu
```

---

## 📷 Menu

```text
===============================
      BANK MANAGEMENT SYSTEM
===============================

1. Create Account
2. View Accounts
3. Deposit Money
4. Withdraw Money
5. Calculate Interest
6. Exit
```

---

## 💳 Payment Flow

```text
Deposit Money
      │
      ▼
Enter Amount
      │
      ▼
Select Payment Method
      │
 ┌────┴─────┐
 ▼          ▼
UPI        Card
 ▼          ▼
Payment Successful
      │
      ▼
Deposit Money into Account
```

---

## 🎯 OOP Concepts Demonstrated

### Encapsulation

Sensitive account data is stored using private fields with appropriate methods.

---

### Inheritance

`SavingsAccount` and `CurrentAccount` inherit common properties and behaviors from `BankAccount`.

---

### Abstraction

`BankAccount` is implemented as an abstract class to define common behavior while allowing different account types to implement interest calculation.

---

### Interface

`Payment` defines a common payment contract.

Implemented by:

- UPIPayment
- CardPayment

---

### Runtime Polymorphism

A single `Payment` reference is used to work with multiple payment implementations.

Example:

```java
Payment payment = new UPIPayment();
payment.pay(amount);

payment = new CardPayment();
payment.pay(amount);
```

---

## 🚀 How to Run

### Compile

```bash
javac *.java
```

### Run

```bash
java Main
```

---

## 📖 Sample Output

```text
BANK MANAGEMENT SYSTEM

1. Create Account
2. View Accounts
3. Deposit Money
4. Withdraw Money
5. Calculate Interest
6. Exit

Enter Choice : 1

Enter Account Number : 101
Enter Customer Name : Gautam
Enter Balance : 10000

Select Account Type

1. Savings Account
2. Current Account

Choice : 1

Account Created Successfully.
```

---

## 🎓 Learning Outcomes

After completing this project, I gained practical experience with:

- Core Java Programming
- Object-Oriented Programming
- Console-Based Application Development
- CRUD-like Operations
- Banking System Design
- Java Interfaces
- Abstract Classes
- Runtime Polymorphism
- Code Reusability
- Menu-Driven Applications

---

## 🔮 Future Enhancements

- Login Authentication
- Transfer Money
- Transaction History
- Update Account Details
- Delete Account
- File Handling
- JDBC with MySQL
- Spring Boot REST APIs
- Web-based User Interface

---

## 👨‍💻 Author

**Gautam Gaud**

GitHub: https://github.com/Gaucore

---

## ⭐ If you found this project useful, consider giving it a Star on GitHub.

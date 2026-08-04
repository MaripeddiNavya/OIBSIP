# ATM Interface - Java Console Application

## 📌 Project Overview

The ATM Interface is a console-based Java application that simulates the basic operations of an Automated Teller Machine (ATM). The project is developed using Object-Oriented Programming (OOP) concepts in Java.

Users can securely log in using their User ID and PIN and perform banking transactions such as withdrawal, deposit, money transfer, and viewing transaction history.

---

## 🚀 Features

- 🔐 User authentication using User ID and PIN
- 🔢 Maximum 3 login attempts for security
- 💰 Check account balance before withdrawal and transfer
- 💸 Withdraw money
- 💵 Deposit money
- 🔄 Transfer money between accounts
- 📜 View transaction history
- 🚪 Exit ATM with a goodbye message

---

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList Collection Framework
- Console Application

---

## 📂 Project Structure
Java-Task3-ATMInterface
│
├── Main.java
├── ATM.java
├── Bank.java
├── Account.java
├── Transaction.java
└── README.md


---

## 🏗️ OOP Concepts Implemented

### Encapsulation
- Private data members are used in classes.
- Getter methods provide controlled access.

### Classes and Objects
The project is divided into multiple classes:

- **Account.java**  
  Stores user details, PIN, account number, and balance.

- **Transaction.java**  
  Stores transaction details and maintains transaction records.

- **Bank.java**  
  Manages customer accounts and authentication.

- **ATM.java**  
  Handles ATM operations and menu navigation.

- **Main.java**  
  Starts the application.

---

## ▶️ How to Run

### Step 1: Compile the Java files

```bash
javac *.java
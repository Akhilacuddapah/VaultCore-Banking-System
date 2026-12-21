# VaultCore-Banking-System

A console-based banking application developed using **Core Java, JDBC and MySQL**, following Object-Oriented Programming principles and the **DAO (Data Access Object) Design Pattern**.

The application allows users to manage bank accounts and perform basic banking transactions through a menu-driven interface.

## Features

- **Account Creation:** Create a new account with a unique 6-digit account number, 4-digit PIN and initial balance.
- **Money Transfer:** Transfer money between accounts with balance validation and transaction management.
- **Balance Enquiry:** View account holder details and available balance after authentication.
- **PIN Management:** Change an existing account PIN after validating the old PIN.
- **Cash Deposit:** Deposit money into an existing account.
- **Input Validation:** Validate account numbers, PINs, amounts and menu selections.
- **Transaction Management:** Use JDBC commit and rollback to maintain consistency during money transfers.

## Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- Eclipse IDE

## Design Pattern

This project implements the **DAO (Data Access Object) Design Pattern** to organize the application's data access logic.

The application is divided into three packages:

### 1. DTO Package (Data Transfer Object)

Contains the `AccountDetails` class, which represents account information.

- Uses private data members for encapsulation.
- Includes default and parameterized constructors.
- Provides getter and setter methods.
- Transfers account data between application components.

### 2. DAO Package (Data Access Object)

Contains two classes:

- `dao.java` – An interface that declares the banking operations.
- `DaoImpl.java` – Implements the DAO interface and contains the main application logic.

The implementation handles account creation, money transfers, balance enquiries, PIN changes and deposits using JDBC and SQL queries.

### 3. Connector Package

Contains the `DBConnection.java` class.

- Loads the MySQL JDBC driver.
- Establishes a connection between the Java application and MySQL database.
- Provides the database connection for performing operations.

## Project Structure

```text
VaultCore-Banking-Engine/
│
├── src/
│   └── com/
│       ├── dto/
│       │   └── AccountDetails.java
│       │
│       ├── dao/
│       │   ├── dao.java
│       │   └── DaoImpl.java
│       │
│       └── connector/
│           └── DBConnection.java
│
├── README.md
└── .gitignore
```

## Database Configuration

Create a database in MySQL:

```sql
CREATE DATABASE Account;
USE Account;
```

Create the account details table:

```sql
CREATE TABLE AccountDetails (
    account_num VARCHAR(6) PRIMARY KEY,
    pin VARCHAR(4) NOT NULL,
    holder_name VARCHAR(100) NOT NULL,
    balance INT NOT NULL
);
```

Update the database URL, username and password in `DBConnection.java` according to your MySQL configuration.

## How to Run

1. Clone the repository.
2. Open the project in Eclipse IDE.
3. Add the MySQL Connector/J library to the project.
4. Create the database and table using the SQL commands provided above.
5. Configure your MySQL connection details.
6. Run `DaoImpl.java`.

## Application Menu

```text
=================================
   VAULTCORE BANKING ENGINE
=================================

1. Add Account
2. Transfer Money
3. Check Balance
4. Change PIN
5. Deposit Amount
6. Exit

Enter your choice:
```

## Concepts Implemented

- Object-Oriented Programming
- Encapsulation
- Constructors and Methods
- Interfaces and Implementation
- DAO Design Pattern
- Data Transfer Object (DTO)
- JDBC Connectivity
- PreparedStatement and ResultSet
- SQL Operations (INSERT, SELECT and UPDATE)
- Exception Handling
- Transaction Management (Commit and Rollback)
- Input Validation

## Future Enhancements

- Transaction history and mini statements.
- Admin login and account management.
- Secure PIN hashing.
- Improved transaction handling and validation.

## Author

**Akhila Cuddapah**

B.Tech – Computer Science and Engineering

[LinkedIn](https://www.linkedin.com/in/akhila-cuddapah/) | [GitHub](https://github.com/AkhilaCuddapah)

---

*This project is developed for educational purposes to demonstrate Java, JDBC, MySQL, OOP principles and the DAO design pattern. It is not intended for real banking transactions.*

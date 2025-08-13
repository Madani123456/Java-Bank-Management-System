# Enhanced Java Bank Management System

A comprehensive Java-based bank management system with customer management, account operations, and MySQL database integration.

## 🚀 New Features

### Customer Management
- ✅ Add new customers with complete personal information
- ✅ Update customer details including address and contact information
- ✅ Search customers by name or email
- ✅ Delete customers (cascading delete for associated accounts)
- ✅ View all customers in a tabular format

### Enhanced Account Management
- ✅ Create different types of accounts (Savings, Checking, Business)
- ✅ Link accounts to existing customers
- ✅ View all accounts with customer information
- ✅ Account type and balance tracking

### Transaction Operations
- ✅ Deposit money to accounts
- ✅ Withdraw money from accounts
- ✅ Check account balance
- ✅ Real-time balance updates

### Reporting & Analytics
- ✅ System summary with total customers and accounts
- ✅ Total bank balance calculation
- ✅ Detailed customer and account listings

## 🗄️ Database Schema

### Customers Table
```sql
CREATE TABLE customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    address VARCHAR(200) NOT NULL,
    city VARCHAR(50) NOT NULL,
    state VARCHAR(50) NOT NULL,
    zip_code VARCHAR(10) NOT NULL,
    date_of_birth DATE NOT NULL,
    national_id VARCHAR(20) UNIQUE NOT NULL,
    date_created DATE NOT NULL
);
```

### Accounts Table
```sql
CREATE TABLE accounts (
    account_number VARCHAR(20) PRIMARY KEY,
    account_holder_name VARCHAR(100) NOT NULL,
    balance DOUBLE NOT NULL DEFAULT 0.0,
    customer_id INT,
    account_type VARCHAR(20) NOT NULL DEFAULT 'SAVINGS',
    date_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE
);
```

## 📋 Requirements
- Java JDK 8 or higher
- MySQL Server (version 5.7 or higher)
- MySQL Connector/J (included in lib folder)

## ⚙️ Database Setup

1. **Install MySQL Server** on your system
2. **Create a database** named `bankdb`:
   ```sql
   CREATE DATABASE bankdb;
   ```
3. **Update database credentials** in `DatabaseManager.java`:
   ```java
   private static final String DB_URL = "jdbc:mysql://localhost:3306/bankdb";
   private static final String USER = "your_username";
   private static final String PASS = "your_password";
   ```

## 🚀 Installation and Setup

1. **Clone or download** this repository
2. **Navigate** to the project directory
3. **Ensure MySQL is running** and accessible
4. **Update database credentials** in `src/DatabaseManager.java`
5. **Compile the project**:
   ```bash
   # Windows (PowerShell)
   javac -cp "lib/mysql-connector-j-9.4.0.jar;src" src/*.java
   
   # Linux/Mac
   javac -cp "lib/mysql-connector-j-9.4.0.jar:src" src/*.java
   ```

## ▶️ Running the Application

### Method 1: Enhanced GUI (Recommended)
```bash
# Windows (PowerShell)
java -cp "lib/mysql-connector-j-9.4.0.jar;src" EnhancedBankGUI

# Linux/Mac  
java -cp "lib/mysql-connector-j-9.4.0.jar:src" EnhancedBankGUI
```

### Method 2: Original GUI (Legacy)
```bash
# Windows (PowerShell)
java -cp "lib/mysql-connector-j-9.4.0.jar;src" BankGUI

# Linux/Mac
java -cp "lib/mysql-connector-j-9.4.0.jar:src" BankGUI
```

## 📖 Usage Guide

### Adding a New Customer
1. Go to the **Customer Management** tab
2. Fill in all required fields:
   - First Name and Last Name
   - Email (must be unique)
   - Phone Number
   - Complete Address (Address, City, State, ZIP Code)
   - Date of Birth (format: YYYY-MM-DD)
   - National ID (must be unique)
3. Click **Add Customer**

### Creating an Account
1. Go to the **Account Management** tab
2. Select a customer from the dropdown
3. Choose account type (Savings, Checking, or Business)
4. Enter initial deposit amount
5. Click **Create Account**

### Performing Transactions
1. Go to the **Transactions** tab
2. Enter the account number
3. Enter the transaction amount
4. Click **Deposit**, **Withdraw**, or **Check Balance**

### Updating Customer Information
1. Go to the **Customer Management** tab
2. Double-click on a customer in the table to load their information
3. Modify the desired fields
4. Click **Update Customer**

## 📁 Project Structure

```
src/
├── Customer.java              # Customer entity class (NEW)
├── BankAccount.java          # Bank account entity class (ENHANCED)
├── DatabaseManager.java     # Database operations (ENHANCED)
├── BankService.java         # Business logic layer (ENHANCED)
├── EnhancedBankGUI.java    # New comprehensive GUI (NEW)
├── BankGUI.java            # Original GUI (legacy)
├── SimpleBankGUI.java      # Simple GUI (legacy)
└── Other legacy files...

lib/
└── mysql-connector-j-9.4.0.jar  # MySQL JDBC driver

README.md                    # This file
```

## 🔧 Key Classes

- **Customer**: Manages customer information including personal details and address
- **BankAccount**: Enhanced to include customer relationship and account types
- **DatabaseManager**: Handles all database operations with support for both customers and accounts
- **BankService**: Business logic layer providing methods for customer and account management
- **EnhancedBankGUI**: Comprehensive GUI with tabs for customer management, accounts, transactions, and reports

## 🔗 Database Relationships

- Each customer can have multiple accounts (one-to-many relationship)
- Each account belongs to exactly one customer
- Deleting a customer will automatically delete all associated accounts (CASCADE DELETE)

## 🛠️ Troubleshooting

### Common Issues

1. **Database Connection Failed**
   - Verify MySQL is running
   - Check database credentials in `DatabaseManager.java`
   - Ensure `bankdb` database exists

2. **ClassNotFoundException for MySQL Driver**
   - Verify `mysql-connector-j-9.4.0.jar` is in the lib folder
   - Check classpath in compile and run commands

3. **Compilation Errors**
   - Ensure all Java files are in the src directory
   - Check Java version compatibility
   - Verify MySQL connector is accessible

## 📝 License

This project is for educational purposes. Feel free to modify and distribute as needed.



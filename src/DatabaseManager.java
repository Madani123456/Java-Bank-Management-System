import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/bankdb";
    private static final String USER = "root";
    private static final String PASS = "Madani@@2005";
    private Connection connection;
    
    // Constructor - Initialize database
    public DatabaseManager() {
        initializeDatabase();
    }
    
    // Initialize database and create tables if not exists
    private void initializeDatabase() {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(DB_URL, USER, PASS);
            
            // Create customers table
            String createCustomersTableSQL = "CREATE TABLE IF NOT EXISTS customers ("
                + "customer_id INT AUTO_INCREMENT PRIMARY KEY,"
                + "first_name VARCHAR(50) NOT NULL,"
                + "last_name VARCHAR(50) NOT NULL,"
                + "email VARCHAR(100) UNIQUE NOT NULL,"
                + "phone_number VARCHAR(20) NOT NULL,"
                + "address VARCHAR(200) NOT NULL,"
                + "city VARCHAR(50) NOT NULL,"
                + "state VARCHAR(50) NOT NULL,"
                + "zip_code VARCHAR(10) NOT NULL,"
                + "date_of_birth DATE NOT NULL,"
                + "national_id VARCHAR(20) UNIQUE NOT NULL,"
                + "date_created DATE NOT NULL)";
            
            // Create accounts table with foreign key to customers
            String createAccountsTableSQL = "CREATE TABLE IF NOT EXISTS accounts ("
                + "account_number VARCHAR(20) PRIMARY KEY,"
                + "account_holder_name VARCHAR(100) NOT NULL,"
                + "balance DOUBLE NOT NULL DEFAULT 0.0,"
                + "customer_id INT,"
                + "account_type VARCHAR(20) NOT NULL DEFAULT 'SAVINGS',"
                + "date_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE)";
            
            // Create transactions table
            String createTransactionsTableSQL = "CREATE TABLE IF NOT EXISTS transactions ("
                + "transaction_id INT AUTO_INCREMENT PRIMARY KEY,"
                + "from_account VARCHAR(20),"
                + "to_account VARCHAR(20),"
                + "amount DOUBLE NOT NULL,"
                + "transaction_type VARCHAR(20) NOT NULL,"
                + "description TEXT,"
                + "transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"
                + "balance_after DOUBLE NOT NULL,"
                + "FOREIGN KEY (from_account) REFERENCES accounts(account_number),"
                + "FOREIGN KEY (to_account) REFERENCES accounts(account_number))";
            
            Statement statement = connection.createStatement();
            statement.execute(createCustomersTableSQL);
            statement.execute(createAccountsTableSQL);
            statement.execute(createTransactionsTableSQL);
            statement.close();
            
            System.out.println("Database initialized successfully!");
            
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }
    
    // Customer Management Methods
    
    // Create a new customer
    public int createCustomer(Customer customer) {
        String insertSQL = "INSERT INTO customers (first_name, last_name, email, phone_number, address, " +
                          "city, state, zip_code, date_of_birth, national_id, date_created) " +
                          "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, customer.getFirstName());
            pstmt.setString(2, customer.getLastName());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getPhoneNumber());
            pstmt.setString(5, customer.getAddress());
            pstmt.setString(6, customer.getCity());
            pstmt.setString(7, customer.getState());
            pstmt.setString(8, customer.getZipCode());
            pstmt.setDate(9, Date.valueOf(customer.getDateOfBirth()));
            pstmt.setString(10, customer.getNationalId());
            pstmt.setDate(11, Date.valueOf(customer.getDateCreated()));
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                ResultSet generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1); // Return the generated customer ID
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error creating customer: " + e.getMessage());
        }
        
        return -1; // Return -1 if failed
    }
    
    // Get customer by ID
    public Customer getCustomer(int customerId) {
        String selectSQL = "SELECT * FROM customers WHERE customer_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("phone_number"),
                    rs.getString("address"),
                    rs.getString("city"),
                    rs.getString("state"),
                    rs.getString("zip_code"),
                    rs.getDate("date_of_birth").toLocalDate(),
                    rs.getString("national_id"),
                    rs.getDate("date_created").toLocalDate()
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving customer: " + e.getMessage());
        }
        
        return null;
    }
    
    // Get all customers
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String selectSQL = "SELECT * FROM customers ORDER BY last_name, first_name";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {
            
            while (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("phone_number"),
                    rs.getString("address"),
                    rs.getString("city"),
                    rs.getString("state"),
                    rs.getString("zip_code"),
                    rs.getDate("date_of_birth").toLocalDate(),
                    rs.getString("national_id"),
                    rs.getDate("date_created").toLocalDate()
                );
                customers.add(customer);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving all customers: " + e.getMessage());
        }
        
        return customers;
    }
    
    // Update customer information
    public boolean updateCustomer(Customer customer) {
        String updateSQL = "UPDATE customers SET first_name = ?, last_name = ?, email = ?, " +
                          "phone_number = ?, address = ?, city = ?, state = ?, zip_code = ?, " +
                          "date_of_birth = ?, national_id = ? WHERE customer_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(updateSQL)) {
            pstmt.setString(1, customer.getFirstName());
            pstmt.setString(2, customer.getLastName());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getPhoneNumber());
            pstmt.setString(5, customer.getAddress());
            pstmt.setString(6, customer.getCity());
            pstmt.setString(7, customer.getState());
            pstmt.setString(8, customer.getZipCode());
            pstmt.setDate(9, Date.valueOf(customer.getDateOfBirth()));
            pstmt.setString(10, customer.getNationalId());
            pstmt.setInt(11, customer.getCustomerId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating customer: " + e.getMessage());
            return false;
        }
    }
    
    // Delete customer (this will also delete associated accounts due to CASCADE)
    public boolean deleteCustomer(int customerId) {
        String deleteSQL = "DELETE FROM customers WHERE customer_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(deleteSQL)) {
            pstmt.setInt(1, customerId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting customer: " + e.getMessage());
            return false;
        }
    }
    
    // Search customers by name or email
    public List<Customer> searchCustomers(String searchTerm) {
        List<Customer> customers = new ArrayList<>();
        String searchSQL = "SELECT * FROM customers WHERE first_name LIKE ? OR last_name LIKE ? OR email LIKE ? " +
                          "ORDER BY last_name, first_name";
        
        try (PreparedStatement pstmt = connection.prepareStatement(searchSQL)) {
            String likeTerm = "%" + searchTerm + "%";
            pstmt.setString(1, likeTerm);
            pstmt.setString(2, likeTerm);
            pstmt.setString(3, likeTerm);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("phone_number"),
                    rs.getString("address"),
                    rs.getString("city"),
                    rs.getString("state"),
                    rs.getString("zip_code"),
                    rs.getDate("date_of_birth").toLocalDate(),
                    rs.getString("national_id"),
                    rs.getDate("date_created").toLocalDate()
                );
                customers.add(customer);
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching customers: " + e.getMessage());
        }
        
        return customers;
    }
    
    // Account Management Methods (Updated)
    
    // Create a new account with customer association
    public boolean createAccount(BankAccount account) {
        String insertSQL = "INSERT INTO accounts (account_number, account_holder_name, balance, customer_id, account_type) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
            pstmt.setString(1, account.getAccountNumber());
            pstmt.setString(2, account.getAccountHolderName());
            pstmt.setDouble(3, account.getBalance());
            pstmt.setInt(4, account.getCustomerId());
            pstmt.setString(5, account.getAccountType());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error creating account: " + e.getMessage());
            return false;
        }
    }
    
    // Get account by account number
    public BankAccount getAccount(String accountNumber) {
        String selectSQL = "SELECT * FROM accounts WHERE account_number = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
            pstmt.setString(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new BankAccount(
                    rs.getString("account_number"),
                    rs.getString("account_holder_name"),
                    rs.getDouble("balance"),
                    rs.getInt("customer_id"),
                    rs.getString("account_type")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving account: " + e.getMessage());
        }
        
        return null;
    }
    
    // Get all accounts for a specific customer
    public List<BankAccount> getAccountsByCustomerId(int customerId) {
        List<BankAccount> accounts = new ArrayList<>();
        String selectSQL = "SELECT * FROM accounts WHERE customer_id = ? ORDER BY account_number";
        
        try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
            pstmt.setInt(1, customerId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                BankAccount account = new BankAccount(
                    rs.getString("account_number"),
                    rs.getString("account_holder_name"),
                    rs.getDouble("balance"),
                    rs.getInt("customer_id"),
                    rs.getString("account_type")
                );
                accounts.add(account);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving accounts for customer: " + e.getMessage());
        }
        
        return accounts;
    }
    
    // Update account balance
    public boolean updateBalance(String accountNumber, double newBalance) {
        String updateSQL = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(updateSQL)) {
            pstmt.setDouble(1, newBalance);
            pstmt.setString(2, accountNumber);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating balance: " + e.getMessage());
            return false;
        }
    }
    
    // Get all accounts
    public List<BankAccount> getAllAccounts() {
        List<BankAccount> accounts = new ArrayList<>();
        String selectSQL = "SELECT * FROM accounts ORDER BY account_number";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {
            
            while (rs.next()) {
                BankAccount account = new BankAccount(
                    rs.getString("account_number"),
                    rs.getString("account_holder_name"),
                    rs.getDouble("balance"),
                    rs.getInt("customer_id"),
                    rs.getString("account_type")
                );
                accounts.add(account);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving all accounts: " + e.getMessage());
        }
        
        return accounts;
    }
    
    // Transaction Management Methods
    
    // Record a transaction
    public boolean recordTransaction(Transaction transaction) {
        String insertSQL = "INSERT INTO transactions (from_account, to_account, amount, transaction_type, " +
                          "description, transaction_date, balance_after) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {
            pstmt.setString(1, transaction.getFromAccount());
            pstmt.setString(2, transaction.getToAccount());
            pstmt.setDouble(3, transaction.getAmount());
            pstmt.setString(4, transaction.getTransactionType());
            pstmt.setString(5, transaction.getDescription());
            pstmt.setTimestamp(6, Timestamp.valueOf(transaction.getTransactionDate()));
            pstmt.setDouble(7, transaction.getBalanceAfter());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error recording transaction: " + e.getMessage());
            return false;
        }
    }
    
    // Get transaction history for an account
    public List<Transaction> getTransactionHistory(String accountNumber) {
        List<Transaction> transactions = new ArrayList<>();
        String selectSQL = "SELECT * FROM transactions WHERE from_account = ? OR to_account = ? " +
                          "ORDER BY transaction_date DESC";
        
        try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
            pstmt.setString(1, accountNumber);
            pstmt.setString(2, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Transaction transaction = new Transaction(
                    rs.getInt("transaction_id"),
                    rs.getString("from_account"),
                    rs.getString("to_account"),
                    rs.getDouble("amount"),
                    rs.getString("transaction_type"),
                    rs.getString("description"),
                    rs.getTimestamp("transaction_date").toLocalDateTime(),
                    rs.getDouble("balance_after")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving transaction history: " + e.getMessage());
        }
        
        return transactions;
    }
    
    // Get recent transactions (limited count)
    public List<Transaction> getRecentTransactions(String accountNumber, int limit) {
        List<Transaction> transactions = new ArrayList<>();
        String selectSQL = "SELECT * FROM transactions WHERE from_account = ? OR to_account = ? " +
                          "ORDER BY transaction_date DESC LIMIT ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
            pstmt.setString(1, accountNumber);
            pstmt.setString(2, accountNumber);
            pstmt.setInt(3, limit);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Transaction transaction = new Transaction(
                    rs.getInt("transaction_id"),
                    rs.getString("from_account"),
                    rs.getString("to_account"),
                    rs.getDouble("amount"),
                    rs.getString("transaction_type"),
                    rs.getString("description"),
                    rs.getTimestamp("transaction_date").toLocalDateTime(),
                    rs.getDouble("balance_after")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving recent transactions: " + e.getMessage());
        }
        
        return transactions;
    }
    
    // Get transactions by date range
    public List<Transaction> getTransactionsByDateRange(String accountNumber, 
                                                       LocalDate startDate, LocalDate endDate) {
        List<Transaction> transactions = new ArrayList<>();
        String selectSQL = "SELECT * FROM transactions WHERE (from_account = ? OR to_account = ?) " +
                          "AND DATE(transaction_date) BETWEEN ? AND ? ORDER BY transaction_date DESC";
        
        try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
            pstmt.setString(1, accountNumber);
            pstmt.setString(2, accountNumber);
            pstmt.setDate(3, Date.valueOf(startDate));
            pstmt.setDate(4, Date.valueOf(endDate));
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Transaction transaction = new Transaction(
                    rs.getInt("transaction_id"),
                    rs.getString("from_account"),
                    rs.getString("to_account"),
                    rs.getDouble("amount"),
                    rs.getString("transaction_type"),
                    rs.getString("description"),
                    rs.getTimestamp("transaction_date").toLocalDateTime(),
                    rs.getDouble("balance_after")
                );
                transactions.add(transaction);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving transactions by date range: " + e.getMessage());
        }
        
        return transactions;
    }
    
    // Transfer money between accounts (atomic transaction)
    public boolean transferMoney(String fromAccount, String toAccount, double amount) {
        try {
            connection.setAutoCommit(false); // Start transaction
            
            // Get current balances
            BankAccount fromAcc = getAccount(fromAccount);
            BankAccount toAcc = getAccount(toAccount);
            
            if (fromAcc == null || toAcc == null) {
                connection.rollback();
                return false;
            }
            
            if (fromAcc.getBalance() < amount) {
                connection.rollback();
                return false; // Insufficient funds
            }
            
            // Update balances
            double newFromBalance = fromAcc.getBalance() - amount;
            double newToBalance = toAcc.getBalance() + amount;
            
            boolean fromUpdated = updateBalance(fromAccount, newFromBalance);
            boolean toUpdated = updateBalance(toAccount, newToBalance);
            
            if (fromUpdated && toUpdated) {
                // Record transactions
                Transaction withdrawTransaction = new Transaction(
                    fromAccount, null, amount, "TRANSFER_OUT", 
                    "Transfer to " + toAccount, newFromBalance
                );
                
                Transaction depositTransaction = new Transaction(
                    null, toAccount, amount, "TRANSFER_IN", 
                    "Transfer from " + fromAccount, newToBalance
                );
                
                boolean fromTxnRecorded = recordTransaction(withdrawTransaction);
                boolean toTxnRecorded = recordTransaction(depositTransaction);
                
                if (fromTxnRecorded && toTxnRecorded) {
                    connection.commit();
                    return true;
                } else {
                    connection.rollback();
                    return false;
                }
            } else {
                connection.rollback();
                return false;
            }
            
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException rollbackEx) {
                System.err.println("Error during rollback: " + rollbackEx.getMessage());
            }
            System.err.println("Error during money transfer: " + e.getMessage());
            return false;
        } finally {
            try {
                connection.setAutoCommit(true); // Reset auto-commit
            } catch (SQLException e) {
                System.err.println("Error resetting auto-commit: " + e.getMessage());
            }
        }
    }
    
    // Check if account exists
    public boolean accountExists(String accountNumber) {
        String selectSQL = "SELECT COUNT(*) FROM accounts WHERE account_number = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(selectSQL)) {
            pstmt.setString(1, accountNumber);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            System.err.println("Error checking account existence: " + e.getMessage());
        }
        
        return false;
    }
    
    // Close database connection
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }
}

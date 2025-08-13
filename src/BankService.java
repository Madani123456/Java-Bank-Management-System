import java.util.List;
import java.util.Random;
import java.time.LocalDate;

public class BankService {
    private final DatabaseManager dbManager;
    private final Random random;
    
    public BankService() {
        this.dbManager = new DatabaseManager();
        this.random = new Random();
    }
    
    // Generate unique account number
    private String generateAccountNumber() {
        String accountNumber;
        do {
            // Generate 8-digit account number
            accountNumber = String.format("%08d", random.nextInt(100000000));
        } while (dbManager.accountExists(accountNumber));
        
        return accountNumber;
    }
    
    // Customer Management Methods
    
    // Create new customer
    public int createCustomer(String firstName, String lastName, String email, String phoneNumber,
                             String address, String city, String state, String zipCode,
                             LocalDate dateOfBirth, String nationalId) {
        Customer customer = new Customer(firstName, lastName, email, phoneNumber, address,
                                       city, state, zipCode, dateOfBirth, nationalId);
        
        if (!customer.isValid()) {
            return -1; // Invalid customer data
        }
        
        return dbManager.createCustomer(customer);
    }
    
    // Get customer by ID
    public Customer getCustomer(int customerId) {
        return dbManager.getCustomer(customerId);
    }
    
    // Get all customers
    public List<Customer> getAllCustomers() {
        return dbManager.getAllCustomers();
    }
    
    // Update customer information
    public boolean updateCustomer(Customer customer) {
        if (!customer.isValid()) {
            return false;
        }
        return dbManager.updateCustomer(customer);
    }
    
    // Delete customer
    public boolean deleteCustomer(int customerId) {
        return dbManager.deleteCustomer(customerId);
    }
    
    // Search customers
    public List<Customer> searchCustomers(String searchTerm) {
        return dbManager.searchCustomers(searchTerm);
    }
    
    // Account Management Methods (Enhanced)
    
    // Create new account for existing customer
    public String createAccountForCustomer(int customerId, String accountType, double initialDeposit) {
        Customer customer = dbManager.getCustomer(customerId);
        if (customer == null) {
            return null; // Customer doesn't exist
        }
        
        if (initialDeposit < 0) {
            return null; // Invalid initial deposit
        }
        
        String accountNumber = generateAccountNumber();
        BankAccount newAccount = new BankAccount(accountNumber, customer.getFullName(), 
                                               initialDeposit, customerId, accountType);
        
        if (dbManager.createAccount(newAccount)) {
            return accountNumber;
        }
        
        return null;
    }
    
    // Create new account (legacy method for backward compatibility)
    public String createAccount(String accountHolderName, double initialDeposit) {
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            return null; // Invalid name
        }
        
        if (initialDeposit < 0) {
            return null; // Invalid initial deposit
        }
        
        String accountNumber = generateAccountNumber();
        BankAccount newAccount = new BankAccount(accountNumber, accountHolderName.trim(), initialDeposit);
        
        if (dbManager.createAccount(newAccount)) {
            return accountNumber;
        }
        
        return null;
    }
    
    // Get accounts for a customer
    public List<BankAccount> getAccountsByCustomerId(int customerId) {
        return dbManager.getAccountsByCustomerId(customerId);
    }
    
    // Get account information
    public BankAccount getAccountInfo(String accountNumber) {
        return dbManager.getAccount(accountNumber);
    }
    
    // Deposit money with transaction recording
    public boolean deposit(String accountNumber, double amount) {
        if (amount <= 0) {
            return false;
        }
        
        BankAccount account = dbManager.getAccount(accountNumber);
        if (account != null) {
            account.deposit(amount);
            boolean updated = dbManager.updateBalance(accountNumber, account.getBalance());
            
            if (updated) {
                // Record transaction
                Transaction transaction = new Transaction(
                    null, accountNumber, amount, "DEPOSIT", 
                    "Cash deposit", account.getBalance()
                );
                dbManager.recordTransaction(transaction);
                return true;
            }
        }
        
        return false;
    }
    
    // Withdraw money with transaction recording
    public boolean withdraw(String accountNumber, double amount) {
        if (amount <= 0) {
            return false;
        }
        
        BankAccount account = dbManager.getAccount(accountNumber);
        if (account != null && account.hasSufficientBalance(amount)) {
            account.withdraw(amount);
            boolean updated = dbManager.updateBalance(accountNumber, account.getBalance());
            
            if (updated) {
                // Record transaction
                Transaction transaction = new Transaction(
                    accountNumber, null, amount, "WITHDRAWAL", 
                    "Cash withdrawal", account.getBalance()
                );
                dbManager.recordTransaction(transaction);
                return true;
            }
        }
        
        return false;
    }
    
    // Transfer money between accounts
    public boolean transferMoney(String fromAccount, String toAccount, double amount) {
        if (amount <= 0) {
            return false;
        }
        
        return dbManager.transferMoney(fromAccount, toAccount, amount);
    }
    
    // Transaction History Methods
    
    // Get transaction history for an account
    public List<Transaction> getTransactionHistory(String accountNumber) {
        return dbManager.getTransactionHistory(accountNumber);
    }
    
    // Get recent transactions
    public List<Transaction> getRecentTransactions(String accountNumber, int limit) {
        return dbManager.getRecentTransactions(accountNumber, limit);
    }
    
    // Get transactions by date range
    public List<Transaction> getTransactionsByDateRange(String accountNumber, 
                                                       LocalDate startDate, LocalDate endDate) {
        return dbManager.getTransactionsByDateRange(accountNumber, startDate, endDate);
    }
    
    // Check balance
    public double checkBalance(String accountNumber) {
        BankAccount account = dbManager.getAccount(accountNumber);
        return account != null ? account.getBalance() : -1;
    }
    
    // Get all accounts
    public List<BankAccount> getAllAccounts() {
        return dbManager.getAllAccounts();
    }
    
    // Check if account exists
    public boolean accountExists(String accountNumber) {
        return dbManager.accountExists(accountNumber);
    }
    
    // Close service (cleanup)
    public void close() {
        dbManager.closeConnection();
    }
}

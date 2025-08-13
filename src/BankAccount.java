public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private int customerId;
    private String accountType;
    
    // Constructor for existing accounts
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.accountType = "SAVINGS"; // Default type
    }
    
    // Enhanced constructor with customer ID and account type
    public BankAccount(String accountNumber, String accountHolderName, double initialBalance, 
                      int customerId, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.customerId = customerId;
        this.accountType = accountType;
    }
    
    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public int getCustomerId() {
        return customerId;
    }
    
    public String getAccountType() {
        return accountType;
    }
    
    // Setters
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
    
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    
    // Deposit method
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
    
    // Withdraw method
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    // Check if sufficient balance for withdrawal
    public boolean hasSufficientBalance(double amount) {
        return balance >= amount;
    }
    
    @Override
    public String toString() {
        return "Account: " + accountNumber + " | Name: " + accountHolderName + 
               " | Type: " + accountType + " | Balance: ₹" + String.format("%.2f", balance);
    }
}

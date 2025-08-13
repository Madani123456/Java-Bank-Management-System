import java.time.LocalDateTime;

public class Transaction {
    private int transactionId;
    private String fromAccount;
    private String toAccount;
    private double amount;
    private String transactionType;
    private String description;
    private LocalDateTime transactionDate;
    private double balanceAfter;
    
    // Constructor for new transactions
    public Transaction(String fromAccount, String toAccount, double amount, 
                      String transactionType, String description, double balanceAfter) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.transactionDate = LocalDateTime.now();
        this.balanceAfter = balanceAfter;
    }
    
    // Constructor for existing transactions (from database)
    public Transaction(int transactionId, String fromAccount, String toAccount, double amount,
                      String transactionType, String description, LocalDateTime transactionDate, 
                      double balanceAfter) {
        this.transactionId = transactionId;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.transactionDate = transactionDate;
        this.balanceAfter = balanceAfter;
    }
    
    // Getters
    public int getTransactionId() {
        return transactionId;
    }
    
    public String getFromAccount() {
        return fromAccount;
    }
    
    public String getToAccount() {
        return toAccount;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public String getTransactionType() {
        return transactionType;
    }
    
    public String getDescription() {
        return description;
    }
    
    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }
    
    public double getBalanceAfter() {
        return balanceAfter;
    }
    
    // Setters
    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }
    
    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }
    
    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }
    
    public void setBalanceAfter(double balanceAfter) {
        this.balanceAfter = balanceAfter;
    }
    
    // Helper methods
    public boolean isTransfer() {
        return "TRANSFER".equals(transactionType);
    }
    
    public boolean isDeposit() {
        return "DEPOSIT".equals(transactionType);
    }
    
    public boolean isWithdrawal() {
        return "WITHDRAWAL".equals(transactionType);
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s: ₹%.2f - %s (Balance: ₹%.2f)", 
                           transactionDate.toString(), transactionType, amount, description, balanceAfter);
    }
    
    public String getFormattedDate() {
        return transactionDate.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseSetup {
    public static void main(String[] args) {
        String serverUrl = "jdbc:mysql://localhost:3306/";
        String dbUrl = "jdbc:mysql://localhost:3306/bankdb";
        String username = "root";
        String password = "Madani@@2005";
        
        try {
            // First, connect to MySQL server (without database)
            System.out.println("Connecting to MySQL server...");
            Connection serverConnection = DriverManager.getConnection(serverUrl, username, password);
            
            // Create database
            System.out.println("Creating database 'bankdb'...");
            Statement stmt = serverConnection.createStatement();
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS bankdb");
            System.out.println("Database 'bankdb' created successfully!");
            
            serverConnection.close();
            
            // Now connect to the new database
            System.out.println("Connecting to bankdb database...");
            Connection dbConnection = DriverManager.getConnection(dbUrl, username, password);
            Statement dbStmt = dbConnection.createStatement();
            
            // Create customers table
            System.out.println("Creating customers table...");
            String createCustomersTable = "CREATE TABLE IF NOT EXISTS customers (" +
                "customer_id INT AUTO_INCREMENT PRIMARY KEY," +
                "first_name VARCHAR(50) NOT NULL," +
                "last_name VARCHAR(50) NOT NULL," +
                "email VARCHAR(100) UNIQUE NOT NULL," +
                "phone_number VARCHAR(20) NOT NULL," +
                "address VARCHAR(200) NOT NULL," +
                "city VARCHAR(50) NOT NULL," +
                "state VARCHAR(50) NOT NULL," +
                "zip_code VARCHAR(10) NOT NULL," +
                "date_of_birth DATE NOT NULL," +
                "national_id VARCHAR(20) UNIQUE NOT NULL," +
                "date_created DATE NOT NULL)";
            
            dbStmt.executeUpdate(createCustomersTable);
            System.out.println("Customers table created successfully!");
            
            // Create accounts table
            System.out.println("Creating accounts table...");
            String createAccountsTable = "CREATE TABLE IF NOT EXISTS accounts (" +
                "account_number VARCHAR(20) PRIMARY KEY," +
                "account_holder_name VARCHAR(100) NOT NULL," +
                "balance DOUBLE NOT NULL DEFAULT 0.0," +
                "customer_id INT," +
                "account_type VARCHAR(20) NOT NULL DEFAULT 'SAVINGS'," +
                "date_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE)";
            
            dbStmt.executeUpdate(createAccountsTable);
            System.out.println("Accounts table created successfully!");
            
            // Insert sample data
            System.out.println("Inserting sample data...");
            String insertSampleData = "INSERT IGNORE INTO customers (first_name, last_name, email, phone_number, address, city, state, zip_code, date_of_birth, national_id, date_created) VALUES " +
                "('John', 'Doe', 'john.doe@email.com', '+1-555-0101', '123 Main Street', 'New York', 'NY', '10001', '1990-01-15', 'SSN123456789', CURDATE())," +
                "('Jane', 'Smith', 'jane.smith@email.com', '+1-555-0102', '456 Oak Avenue', 'Los Angeles', 'CA', '90001', '1985-05-20', 'SSN987654321', CURDATE())," +
                "('Bob', 'Johnson', 'bob.johnson@email.com', '+1-555-0103', '789 Pine Road', 'Chicago', 'IL', '60601', '1992-08-10', 'SSN456789123', CURDATE())";
            
            dbStmt.executeUpdate(insertSampleData);
            System.out.println("Sample data inserted successfully!");
            
            dbConnection.close();
            
            System.out.println("\\n=== DATABASE SETUP COMPLETED SUCCESSFULLY! ===");
            System.out.println("You can now run your Bank Management System!");
            
        } catch (Exception e) {
            System.err.println("Error setting up database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

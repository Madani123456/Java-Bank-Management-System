import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.DatabaseMetaData;

public class DatabaseInspector {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/bankdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Madani@@2005";
    
    public static void main(String[] args) {
        try {
            Connection connection = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);
            
            System.out.println("=== DATABASE INSPECTION REPORT ===\n");
            
            // Method 1: Show all tables using SHOW TABLES
            showAllTables(connection);
            
            // Method 2: Get detailed table information
            getTableDetails(connection);
            
            // Method 3: Show table structures
            showTableStructures(connection);
            
            connection.close();
            
        } catch (Exception e) {
            System.err.println("Error inspecting database: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // Show all tables using SHOW TABLES command
    public static void showAllTables(Connection connection) {
        try {
            System.out.println("1. ALL TABLES IN BANKDB DATABASE:");
            System.out.println("================================");
            
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SHOW TABLES");
            
            int tableCount = 0;
            while (rs.next()) {
                tableCount++;
                System.out.println(tableCount + ". " + rs.getString(1));
            }
            
            if (tableCount == 0) {
                System.out.println("No tables found in the database.");
            }
            
            System.out.println("Total tables: " + tableCount + "\n");
            
        } catch (Exception e) {
            System.err.println("Error showing tables: " + e.getMessage());
        }
    }
    
    // Get detailed table information
    public static void getTableDetails(Connection connection) {
        try {
            System.out.println("2. DETAILED TABLE INFORMATION:");
            System.out.println("==============================");
            
            Statement stmt = connection.createStatement();
            String query = "SELECT TABLE_NAME, TABLE_TYPE, ENGINE, TABLE_ROWS, " +
                          "CREATE_TIME, UPDATE_TIME " +
                          "FROM INFORMATION_SCHEMA.TABLES " +
                          "WHERE TABLE_SCHEMA = 'bankdb'";
            
            ResultSet rs = stmt.executeQuery(query);
            
            System.out.printf("%-15s %-12s %-10s %-10s %-20s %-20s%n", 
                            "TABLE_NAME", "TYPE", "ENGINE", "ROWS", "CREATED", "UPDATED");
            System.out.println("---------------------------------------------------------------------------------");
            
            while (rs.next()) {
                System.out.printf("%-15s %-12s %-10s %-10s %-20s %-20s%n",
                    rs.getString("TABLE_NAME"),
                    rs.getString("TABLE_TYPE"),
                    rs.getString("ENGINE"),
                    rs.getString("TABLE_ROWS"),
                    rs.getString("CREATE_TIME"),
                    rs.getString("UPDATE_TIME")
                );
            }
            System.out.println();
            
        } catch (Exception e) {
            System.err.println("Error getting table details: " + e.getMessage());
        }
    }
    
    // Show structure of each table
    public static void showTableStructures(Connection connection) {
        try {
            System.out.println("3. TABLE STRUCTURES:");
            System.out.println("===================");
            
            // Get all table names first
            Statement stmt = connection.createStatement();
            ResultSet tables = stmt.executeQuery("SHOW TABLES");
            
            while (tables.next()) {
                String tableName = tables.getString(1);
                System.out.println("\n--- " + tableName.toUpperCase() + " TABLE STRUCTURE ---");
                
                ResultSet columns = stmt.executeQuery("DESCRIBE " + tableName);
                System.out.printf("%-20s %-15s %-10s %-10s %-15s %-10s%n", 
                                "FIELD", "TYPE", "NULL", "KEY", "DEFAULT", "EXTRA");
                System.out.println("--------------------------------------------------------------------------------");
                
                while (columns.next()) {
                    System.out.printf("%-20s %-15s %-10s %-10s %-15s %-10s%n",
                        columns.getString("Field"),
                        columns.getString("Type"),
                        columns.getString("Null"),
                        columns.getString("Key"),
                        columns.getString("Default"),
                        columns.getString("Extra")
                    );
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error showing table structures: " + e.getMessage());
        }
    }
    
    // Method to get foreign key relationships
    public static void showForeignKeys(Connection connection) {
        try {
            System.out.println("\n4. FOREIGN KEY RELATIONSHIPS:");
            System.out.println("=============================");
            
            DatabaseMetaData metaData = connection.getMetaData();
            ResultSet foreignKeys = metaData.getImportedKeys(null, "bankdb", null);
            
            System.out.printf("%-15s %-15s %-15s %-15s%n", 
                            "TABLE", "COLUMN", "REF_TABLE", "REF_COLUMN");
            System.out.println("------------------------------------------------------------");
            
            while (foreignKeys.next()) {
                System.out.printf("%-15s %-15s %-15s %-15s%n",
                    foreignKeys.getString("FKTABLE_NAME"),
                    foreignKeys.getString("FKCOLUMN_NAME"),
                    foreignKeys.getString("PKTABLE_NAME"),
                    foreignKeys.getString("PKCOLUMN_NAME")
                );
            }
            
        } catch (Exception e) {
            System.err.println("Error showing foreign keys: " + e.getMessage());
        }
    }
}

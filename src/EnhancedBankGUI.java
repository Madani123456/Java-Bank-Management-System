import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class EnhancedBankGUI extends JFrame {
    private BankService bankService;
    private JTabbedPane tabbedPane;
    
    // Customer Management Components
    private JTextField firstNameField, lastNameField, emailField, phoneField;
    private JTextField addressField, cityField, stateField, zipField;
    private JTextField dobField, nationalIdField;
    private JTextArea customerResultArea;
    private JTable customerTable;
    private DefaultTableModel customerTableModel;
    private JTextField customerSearchField;
    
    // Account Management Components
    private JComboBox<String> customerComboBox;
    private JComboBox<String> accountTypeComboBox;
    private JTextField initialDepositField;
    private JTextArea accountResultArea;
    private JTable accountTable;
    private DefaultTableModel accountTableModel;
    
    // Transaction Components
    private JTextField accountNumberField;
    private JTextField amountField;
    private JTextArea transactionResultArea;
    
    public EnhancedBankGUI() {
        bankService = new BankService();
        initializeGUI();
        loadCustomers();
        loadAccounts();
    }
    
    private void initializeGUI() {
        setTitle("Enhanced Bank Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Add tabs
        tabbedPane.addTab("Customer Management", createCustomerManagementPanel());
        tabbedPane.addTab("Account Management", createAccountManagementPanel());
        tabbedPane.addTab("Transactions", createTransactionPanel());
        tabbedPane.addTab("Money Transfer", createMoneyTransferPanel());
        tabbedPane.addTab("Account Summary", createAccountSummaryPanel());
        
        add(tabbedPane);
        
        // Add window closing listener
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                bankService.close();
                System.exit(0);
            }
        });
    }
    
    private JPanel createCustomerManagementPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Create form panel
        JPanel formPanel = createCustomerFormPanel();
        
        // Create table panel
        JPanel tablePanel = createCustomerTablePanel();
        
        // Create button panel
        JPanel buttonPanel = createCustomerButtonPanel();
        
        // Layout
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createCustomerFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Customer Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // First row
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(15);
        panel.add(firstNameField, gbc);
        
        gbc.gridx = 2;
        panel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 3;
        lastNameField = new JTextField(15);
        panel.add(lastNameField, gbc);
        
        // Second row
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(15);
        panel.add(emailField, gbc);
        
        gbc.gridx = 2;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 3;
        phoneField = new JTextField(15);
        panel.add(phoneField, gbc);
        
        // Third row
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        addressField = new JTextField(45);
        panel.add(addressField, gbc);
        
        // Fourth row
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("City:"), gbc);
        gbc.gridx = 1;
        cityField = new JTextField(15);
        panel.add(cityField, gbc);
        
        gbc.gridx = 2;
        panel.add(new JLabel("State:"), gbc);
        gbc.gridx = 3;
        stateField = new JTextField(15);
        panel.add(stateField, gbc);
        
        // Fifth row
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("ZIP Code:"), gbc);
        gbc.gridx = 1;
        zipField = new JTextField(15);
        panel.add(zipField, gbc);
        
        gbc.gridx = 2;
        panel.add(new JLabel("Date of Birth (YYYY-MM-DD):"), gbc);
        gbc.gridx = 3;
        dobField = new JTextField(15);
        panel.add(dobField, gbc);
        
        // Sixth row
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(new JLabel("National ID:"), gbc);
        gbc.gridx = 1;
        nationalIdField = new JTextField(15);
        panel.add(nationalIdField, gbc);
        
        return panel;
    }
    
    private JPanel createCustomerButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        JButton addButton = new JButton("Add Customer");
        JButton updateButton = new JButton("Update Customer");
        JButton deleteButton = new JButton("Delete Customer");
        JButton clearButton = new JButton("Clear Form");
        
        // Search components
        customerSearchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        
        addButton.addActionListener(new AddCustomerListener());
        updateButton.addActionListener(new UpdateCustomerListener());
        deleteButton.addActionListener(new DeleteCustomerListener());
        clearButton.addActionListener(e -> clearCustomerForm());
        searchButton.addActionListener(new SearchCustomerListener());
        
        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(clearButton);
        panel.add(new JLabel("Search:"));
        panel.add(customerSearchField);
        panel.add(searchButton);
        
        return panel;
    }
    
    private JPanel createCustomerTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Customer List"));
        
        // Create table
        String[] columnNames = {"ID", "First Name", "Last Name", "Email", "Phone", "City", "State"};
        customerTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        customerTable = new JTable(customerTableModel);
        customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        customerTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    loadSelectedCustomer();
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(customerTable);
        scrollPane.setPreferredSize(new Dimension(0, 200));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Result area
        customerResultArea = new JTextArea(3, 0);
        customerResultArea.setEditable(false);
        customerResultArea.setBackground(getBackground());
        JScrollPane resultScrollPane = new JScrollPane(customerResultArea);
        panel.add(resultScrollPane, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createAccountManagementPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Create New Account"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Customer:"), gbc);
        gbc.gridx = 1;
        customerComboBox = new JComboBox<>();
        customerComboBox.setPreferredSize(new Dimension(200, 25));
        formPanel.add(customerComboBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Account Type:"), gbc);
        gbc.gridx = 1;
        accountTypeComboBox = new JComboBox<>(new String[]{"SAVINGS", "CHECKING", "BUSINESS"});
        formPanel.add(accountTypeComboBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Initial Deposit:"), gbc);
        gbc.gridx = 1;
        initialDepositField = new JTextField(15);
        formPanel.add(initialDepositField, gbc);
        
        JButton createAccountButton = new JButton("Create Account");
        createAccountButton.addActionListener(new CreateAccountListener());
        gbc.gridx = 1; gbc.gridy = 3;
        formPanel.add(createAccountButton, gbc);
        
        // Create table panel
        JPanel tablePanel = createAccountTablePanel();
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(tablePanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createAccountTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Account List"));
        
        // Create table
        String[] columnNames = {"Account Number", "Holder Name", "Type", "Balance", "Customer ID"};
        accountTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        accountTable = new JTable(accountTableModel);
        accountTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(accountTable);
        scrollPane.setPreferredSize(new Dimension(0, 300));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Result area
        accountResultArea = new JTextArea(3, 0);
        accountResultArea.setEditable(false);
        accountResultArea.setBackground(getBackground());
        JScrollPane resultScrollPane = new JScrollPane(accountResultArea);
        panel.add(resultScrollPane, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createTransactionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Transaction"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Account Number:"), gbc);
        gbc.gridx = 1;
        accountNumberField = new JTextField(15);
        formPanel.add(accountNumberField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Amount:"), gbc);
        gbc.gridx = 1;
        amountField = new JTextField(15);
        formPanel.add(amountField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton balanceButton = new JButton("Check Balance");
        JButton clearButton = new JButton("Clear History");
        
        depositButton.addActionListener(new DepositListener());
        withdrawButton.addActionListener(new WithdrawListener());
        balanceButton.addActionListener(new BalanceListener());
        clearButton.addActionListener(e -> {
            transactionResultArea.setText("");
            transactionResultArea.append("=== Transaction History Cleared ===\n\n");
        });
        
        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(balanceButton);
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Result area with auto-scroll
        transactionResultArea = new JTextArea(15, 50);
        transactionResultArea.setEditable(false);
        transactionResultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        transactionResultArea.setLineWrap(true);
        transactionResultArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(transactionResultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Transaction Results"));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        
        // Initialize with welcome message
        transactionResultArea.append("=== Bank Management System - Transaction Log ===\n");
        transactionResultArea.append("Timestamp: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n\n");
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createMoneyTransferPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Create form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Money Transfer"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("From Account:"), gbc);
        gbc.gridx = 1;
        JTextField fromAccountField = new JTextField(15);
        formPanel.add(fromAccountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("To Account:"), gbc);
        gbc.gridx = 1;
        JTextField toAccountField = new JTextField(15);
        formPanel.add(toAccountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Amount:"), gbc);
        gbc.gridx = 1;
        JTextField transferAmountField = new JTextField(15);
        formPanel.add(transferAmountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        JTextField descriptionField = new JTextField(15);
        formPanel.add(descriptionField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton transferButton = new JButton("Transfer Money");
        JButton validateButton = new JButton("Validate Accounts");
        
        transferButton.addActionListener(e -> {
            try {
                String fromAccount = fromAccountField.getText().trim();
                String toAccount = toAccountField.getText().trim();
                double amount = Double.parseDouble(transferAmountField.getText().trim());
                
                if (fromAccount.equals(toAccount)) {
                    JOptionPane.showMessageDialog(panel, "Cannot transfer to the same account!");
                    return;
                }
                
                if (bankService.transferMoney(fromAccount, toAccount, amount)) {
                    JOptionPane.showMessageDialog(panel, 
                        "Transfer successful!\n" +
                        "₹" + String.format("%.2f", amount) + " transferred\n" +
                        "From: " + fromAccount + "\n" +
                        "To: " + toAccount);
                    
                    // Clear fields
                    fromAccountField.setText("");
                    toAccountField.setText("");
                    transferAmountField.setText("");
                    descriptionField.setText("");
                    
                    // Refresh account data
                    loadAccounts();
                } else {
                    JOptionPane.showMessageDialog(panel, 
                        "Transfer failed!\n" +
                        "Please check account numbers and balance.",
                        "Transfer Error", JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Please enter a valid amount!", 
                                            "Invalid Amount", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        validateButton.addActionListener(e -> {
            String fromAccount = fromAccountField.getText().trim();
            String toAccount = toAccountField.getText().trim();
            
            StringBuilder validation = new StringBuilder();
            validation.append("Account Validation:\n\n");
            
            BankAccount fromAcc = bankService.getAccountInfo(fromAccount);
            if (fromAcc != null) {
                validation.append("FROM Account: ").append(fromAccount).append("\n");
                validation.append("Holder: ").append(fromAcc.getAccountHolderName()).append("\n");
                validation.append("Balance: ₹").append(String.format("%.2f", fromAcc.getBalance())).append("\n\n");
            } else {
                validation.append("FROM Account: ").append(fromAccount).append(" - NOT FOUND\n\n");
            }
            
            BankAccount toAcc = bankService.getAccountInfo(toAccount);
            if (toAcc != null) {
                validation.append("TO Account: ").append(toAccount).append("\n");
                validation.append("Holder: ").append(toAcc.getAccountHolderName()).append("\n");
                validation.append("Balance: ₹").append(String.format("%.2f", toAcc.getBalance())).append("\n");
            } else {
                validation.append("TO Account: ").append(toAccount).append(" - NOT FOUND\n");
            }
            
            JOptionPane.showMessageDialog(panel, validation.toString(), 
                                        "Account Validation", JOptionPane.INFORMATION_MESSAGE);
        });
        
        buttonPanel.add(validateButton);
        buttonPanel.add(transferButton);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Recent transfers display
        JTextArea recentTransfersArea = new JTextArea(12, 50);
        recentTransfersArea.setEditable(false);
        recentTransfersArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(recentTransfersArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Recent Transfers"));
        
        // Load recent transfers
        recentTransfersArea.append("=== Recent Money Transfers ===\n\n");
        recentTransfersArea.append("Transfers will appear here after you make them.\n");
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createAccountSummaryPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Create search panel
        JPanel searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setBorder(BorderFactory.createTitledBorder("Account Summary Options"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        searchPanel.add(new JLabel("Account Number:"), gbc);
        gbc.gridx = 1;
        JTextField summaryAccountField = new JTextField(15);
        searchPanel.add(summaryAccountField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        searchPanel.add(new JLabel("From Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        JTextField fromDateField = new JTextField(15);
        fromDateField.setText(LocalDate.now().minusMonths(1).toString()); // Default to 1 month ago
        searchPanel.add(fromDateField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        searchPanel.add(new JLabel("To Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        JTextField toDateField = new JTextField(15);
        toDateField.setText(LocalDate.now().toString()); // Default to today
        searchPanel.add(toDateField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton generateSummaryButton = new JButton("Generate Summary");
        JButton recentTransactionsButton = new JButton("Recent 10 Transactions");
        JButton fullHistoryButton = new JButton("Full History");
        
        buttonPanel.add(generateSummaryButton);
        buttonPanel.add(recentTransactionsButton);
        buttonPanel.add(fullHistoryButton);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        searchPanel.add(buttonPanel, gbc);
        
        // Results area
        JTextArea summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(summaryArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Account Summary & Transaction History"));
        
        // Button event listeners
        generateSummaryButton.addActionListener(e -> {
            try {
                String accountNumber = summaryAccountField.getText().trim();
                LocalDate fromDate = LocalDate.parse(fromDateField.getText().trim());
                LocalDate toDate = LocalDate.parse(toDateField.getText().trim());
                
                generateAccountSummary(accountNumber, fromDate, toDate, summaryArea);
                
            } catch (Exception ex) {
                summaryArea.setText("Error: Please check account number and date format (YYYY-MM-DD)\n" + 
                                  ex.getMessage());
            }
        });
        
        recentTransactionsButton.addActionListener(e -> {
            String accountNumber = summaryAccountField.getText().trim();
            if (accountNumber.isEmpty()) {
                summaryArea.setText("Please enter an account number.");
                return;
            }
            
            generateRecentTransactions(accountNumber, summaryArea);
        });
        
        fullHistoryButton.addActionListener(e -> {
            String accountNumber = summaryAccountField.getText().trim();
            if (accountNumber.isEmpty()) {
                summaryArea.setText("Please enter an account number.");
                return;
            }
            
            generateFullHistory(accountNumber, summaryArea);
        });
        
        // Initialize with instructions
        summaryArea.setText("=== Account Summary & Transaction History ===\n\n" +
                          "Instructions:\n" +
                          "1. Enter an account number\n" +
                          "2. Choose date range for summary (optional)\n" +
                          "3. Click 'Generate Summary' for date range analysis\n" +
                          "4. Click 'Recent 10 Transactions' for latest activity\n" +
                          "5. Click 'Full History' for complete transaction history\n\n" +
                          "Results will appear here...");
        
        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JButton refreshButton = new JButton("Refresh All Data");
        refreshButton.addActionListener(e -> {
            loadCustomers();
            loadAccounts();
            JOptionPane.showMessageDialog(this, "Data refreshed successfully!");
        });
        
        panel.add(refreshButton, BorderLayout.NORTH);
        
        // Summary information
        JTextArea summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        
        // Load summary data
        updateSummary(summaryArea);
        
        JScrollPane scrollPane = new JScrollPane(summaryArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("System Summary"));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void updateSummary(JTextArea summaryArea) {
        List<Customer> customers = bankService.getAllCustomers();
        List<BankAccount> accounts = bankService.getAllAccounts();
        
        double totalBalance = accounts.stream().mapToDouble(BankAccount::getBalance).sum();
        
        StringBuilder summary = new StringBuilder();
        summary.append("=== BANK MANAGEMENT SYSTEM SUMMARY ===\\n\\n");
        summary.append("Total Customers: ").append(customers.size()).append("\\n");
        summary.append("Total Accounts: ").append(accounts.size()).append("\\n");
        summary.append("Total Bank Balance: ₹").append(String.format("%.2f", totalBalance)).append("\\n\\n");
        
        summary.append("=== CUSTOMER DETAILS ===\\n");
        for (Customer customer : customers) {
            summary.append("Customer ID: ").append(customer.getCustomerId()).append("\\n");
            summary.append("Name: ").append(customer.getFullName()).append("\\n");
            summary.append("Email: ").append(customer.getEmail()).append("\\n");
            summary.append("Phone: ").append(customer.getPhoneNumber()).append("\\n");
            summary.append("Address: ").append(customer.getFormattedAddress()).append("\\n");
            
            List<BankAccount> customerAccounts = bankService.getAccountsByCustomerId(customer.getCustomerId());
            summary.append("Accounts: ").append(customerAccounts.size()).append("\\n");
            for (BankAccount account : customerAccounts) {
                summary.append("  - ").append(account.toString()).append("\\n");
            }
            summary.append("\\n");
        }
        
        summaryArea.setText(summary.toString());
    }
    
    // Event Listeners
    
    private class AddCustomerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String firstName = firstNameField.getText().trim();
                String lastName = lastNameField.getText().trim();
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();
                String address = addressField.getText().trim();
                String city = cityField.getText().trim();
                String state = stateField.getText().trim();
                String zip = zipField.getText().trim();
                String nationalId = nationalIdField.getText().trim();
                
                LocalDate dob = LocalDate.parse(dobField.getText().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
                
                int customerId = bankService.createCustomer(firstName, lastName, email, phone,
                                                          address, city, state, zip, dob, nationalId);
                
                if (customerId > 0) {
                    customerResultArea.setText("Customer created successfully! Customer ID: " + customerId);
                    clearCustomerForm();
                    loadCustomers();
                    loadCustomerComboBox();
                } else {
                    customerResultArea.setText("Failed to create customer. Please check the information.");
                }
                
            } catch (DateTimeParseException ex) {
                customerResultArea.setText("Invalid date format. Please use YYYY-MM-DD format.");
            } catch (Exception ex) {
                customerResultArea.setText("Error: " + ex.getMessage());
            }
        }
    }
    
    private class UpdateCustomerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = customerTable.getSelectedRow();
            if (selectedRow == -1) {
                customerResultArea.setText("Please select a customer to update.");
                return;
            }
            
            try {
                int customerId = (Integer) customerTableModel.getValueAt(selectedRow, 0);
                Customer customer = bankService.getCustomer(customerId);
                
                if (customer != null) {
                    customer.setFirstName(firstNameField.getText().trim());
                    customer.setLastName(lastNameField.getText().trim());
                    customer.setEmail(emailField.getText().trim());
                    customer.setPhoneNumber(phoneField.getText().trim());
                    customer.setAddress(addressField.getText().trim());
                    customer.setCity(cityField.getText().trim());
                    customer.setState(stateField.getText().trim());
                    customer.setZipCode(zipField.getText().trim());
                    customer.setNationalId(nationalIdField.getText().trim());
                    
                    LocalDate dob = LocalDate.parse(dobField.getText().trim(), DateTimeFormatter.ISO_LOCAL_DATE);
                    customer.setDateOfBirth(dob);
                    
                    if (bankService.updateCustomer(customer)) {
                        customerResultArea.setText("Customer updated successfully!");
                        clearCustomerForm();
                        loadCustomers();
                        loadCustomerComboBox();
                    } else {
                        customerResultArea.setText("Failed to update customer.");
                    }
                }
                
            } catch (DateTimeParseException ex) {
                customerResultArea.setText("Invalid date format. Please use YYYY-MM-DD format.");
            } catch (Exception ex) {
                customerResultArea.setText("Error: " + ex.getMessage());
            }
        }
    }
    
    private class DeleteCustomerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int selectedRow = customerTable.getSelectedRow();
            if (selectedRow == -1) {
                customerResultArea.setText("Please select a customer to delete.");
                return;
            }
            
            int customerId = (Integer) customerTableModel.getValueAt(selectedRow, 0);
            String customerName = customerTableModel.getValueAt(selectedRow, 1) + " " + 
                                customerTableModel.getValueAt(selectedRow, 2);
            
            int result = JOptionPane.showConfirmDialog(
                EnhancedBankGUI.this,
                "Are you sure you want to delete customer: " + customerName + "?\\n" +
                "This will also delete all associated accounts!",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );
            
            if (result == JOptionPane.YES_OPTION) {
                if (bankService.deleteCustomer(customerId)) {
                    customerResultArea.setText("Customer deleted successfully!");
                    clearCustomerForm();
                    loadCustomers();
                    loadCustomerComboBox();
                    loadAccounts();
                } else {
                    customerResultArea.setText("Failed to delete customer.");
                }
            }
        }
    }
    
    private class SearchCustomerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String searchTerm = customerSearchField.getText().trim();
            if (searchTerm.isEmpty()) {
                loadCustomers();
                return;
            }
            
            List<Customer> customers = bankService.searchCustomers(searchTerm);
            updateCustomerTable(customers);
            customerResultArea.setText("Found " + customers.size() + " customer(s) matching: " + searchTerm);
        }
    }
    
    private class CreateAccountListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (customerComboBox.getSelectedItem() == null) {
                    accountResultArea.setText("Please select a customer first.");
                    return;
                }
                
                String customerInfo = (String) customerComboBox.getSelectedItem();
                int customerId = Integer.parseInt(customerInfo.split(" - ")[0]);
                String accountType = (String) accountTypeComboBox.getSelectedItem();
                double initialDeposit = Double.parseDouble(initialDepositField.getText().trim());
                
                String accountNumber = bankService.createAccountForCustomer(customerId, accountType, initialDeposit);
                
                if (accountNumber != null) {
                    accountResultArea.setText("Account created successfully!\\nAccount Number: " + accountNumber);
                    initialDepositField.setText("");
                    loadAccounts();
                } else {
                    accountResultArea.setText("Failed to create account. Please check the information.");
                }
                
            } catch (NumberFormatException ex) {
                accountResultArea.setText("Please enter a valid initial deposit amount.");
            } catch (Exception ex) {
                accountResultArea.setText("Error: " + ex.getMessage());
            }
        }
    }
    
    private class DepositListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String accountNumber = accountNumberField.getText().trim();
                double amount = Double.parseDouble(amountField.getText().trim());
                
                if (bankService.deposit(accountNumber, amount)) {
                    double newBalance = bankService.checkBalance(accountNumber);
                    logTransaction("DEPOSIT SUCCESSFUL\n");
                    logTransaction("Account: " + accountNumber + "\n");
                    logTransaction("Amount Deposited: ₹" + String.format("%.2f", amount) + "\n");
                    logTransaction("New Balance: ₹" + String.format("%.2f", newBalance) + "\n");
                    logTransaction("----------------------------------------\n\n");
                    loadAccounts();
                } else {
                    logTransaction("DEPOSIT FAILED\n");
                    logTransaction("Account: " + accountNumber + "\n");
                    logTransaction("Error: Please check account number and amount.\n");
                    logTransaction("----------------------------------------\n\n");
                }
                
                amountField.setText("");
                
            } catch (NumberFormatException ex) {
                logTransaction("DEPOSIT ERROR\n");
                logTransaction("Error: Please enter a valid amount.\n");
                logTransaction("----------------------------------------\n\n");
            }
        }
    }
    
    private class WithdrawListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String accountNumber = accountNumberField.getText().trim();
                double amount = Double.parseDouble(amountField.getText().trim());
                
                if (bankService.withdraw(accountNumber, amount)) {
                    double newBalance = bankService.checkBalance(accountNumber);
                    logTransaction("WITHDRAWAL SUCCESSFUL\n");
                    logTransaction("Account: " + accountNumber + "\n");
                    logTransaction("Amount Withdrawn: ₹" + String.format("%.2f", amount) + "\n");
                    logTransaction("New Balance: ₹" + String.format("%.2f", newBalance) + "\n");
                    logTransaction("----------------------------------------\n\n");
                    loadAccounts();
                } else {
                    logTransaction("WITHDRAWAL FAILED\n");
                    logTransaction("Account: " + accountNumber + "\n");
                    logTransaction("Error: Insufficient balance or invalid account.\n");
                    logTransaction("----------------------------------------\n\n");
                }
                
                amountField.setText("");
                
            } catch (NumberFormatException ex) {
                logTransaction("WITHDRAWAL ERROR\n");
                logTransaction("Error: Please enter a valid amount.\n");
                logTransaction("----------------------------------------\n\n");
            }
        }
    }
    
    private class BalanceListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String accountNumber = accountNumberField.getText().trim();
            double balance = bankService.checkBalance(accountNumber);
            
            if (balance >= 0) {
                BankAccount account = bankService.getAccountInfo(accountNumber);
                logTransaction("BALANCE INQUIRY\n");
                logTransaction("Account: " + accountNumber + "\n");
                logTransaction("Holder: " + account.getAccountHolderName() + "\n");
                logTransaction("Type: " + account.getAccountType() + "\n");
                logTransaction("Current Balance: ₹" + String.format("%.2f", balance) + "\n");
                logTransaction("----------------------------------------\n\n");
            } else {
                logTransaction("BALANCE INQUIRY FAILED\n");
                logTransaction("Error: Account not found - " + accountNumber + "\n");
                logTransaction("----------------------------------------\n\n");
            }
        }
    }
    
    // Helper Methods
    
    // Add timestamped transaction log with auto-scroll
    private void logTransaction(String message) {
        String timestamp = java.time.LocalDateTime.now().format(
            java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
        transactionResultArea.append("[" + timestamp + "] " + message);
        
        // Auto-scroll to bottom
        transactionResultArea.setCaretPosition(transactionResultArea.getDocument().getLength());
    }
    
    // Generate account summary for date range
    private void generateAccountSummary(String accountNumber, LocalDate fromDate, LocalDate toDate, JTextArea summaryArea) {
        BankAccount account = bankService.getAccountInfo(accountNumber);
        if (account == null) {
            summaryArea.setText("Account not found: " + accountNumber);
            return;
        }
        
        List<Transaction> transactions = bankService.getTransactionsByDateRange(accountNumber, fromDate, toDate);
        Customer customer = bankService.getCustomer(account.getCustomerId());
        
        StringBuilder summary = new StringBuilder();
        summary.append("=== ACCOUNT SUMMARY ===\n\n");
        summary.append("Account Number: ").append(accountNumber).append("\n");
        summary.append("Account Holder: ").append(account.getAccountHolderName()).append("\n");
        summary.append("Account Type: ").append(account.getAccountType()).append("\n");
        summary.append("Current Balance: ₹").append(String.format("%.2f", account.getBalance())).append("\n");
        
        if (customer != null) {
            summary.append("\n--- Customer Information ---\n");
            summary.append("Customer ID: ").append(customer.getCustomerId()).append("\n");
            summary.append("Name: ").append(customer.getFullName()).append("\n");
            summary.append("Email: ").append(customer.getEmail()).append("\n");
            summary.append("Phone: ").append(customer.getPhoneNumber()).append("\n");
            summary.append("Address: ").append(customer.getFormattedAddress()).append("\n");
        }
        
        summary.append("\n--- Transaction Summary (").append(fromDate).append(" to ").append(toDate).append(") ---\n");
        summary.append("Total Transactions: ").append(transactions.size()).append("\n");
        
        double totalDeposits = 0, totalWithdrawals = 0, totalTransfersIn = 0, totalTransfersOut = 0;
        int depositCount = 0, withdrawalCount = 0, transferInCount = 0, transferOutCount = 0;
        
        for (Transaction txn : transactions) {
            switch (txn.getTransactionType()) {
                case "DEPOSIT":
                    totalDeposits += txn.getAmount();
                    depositCount++;
                    break;
                case "WITHDRAWAL":
                    totalWithdrawals += txn.getAmount();
                    withdrawalCount++;
                    break;
                case "TRANSFER_IN":
                    totalTransfersIn += txn.getAmount();
                    transferInCount++;
                    break;
                case "TRANSFER_OUT":
                    totalTransfersOut += txn.getAmount();
                    transferOutCount++;
                    break;
            }
        }
        
        summary.append("\nDeposits: ").append(depositCount).append(" transactions, ₹").append(String.format("%.2f", totalDeposits)).append("\n");
        summary.append("Withdrawals: ").append(withdrawalCount).append(" transactions, ₹").append(String.format("%.2f", totalWithdrawals)).append("\n");
        summary.append("Transfers In: ").append(transferInCount).append(" transactions, ₹").append(String.format("%.2f", totalTransfersIn)).append("\n");
        summary.append("Transfers Out: ").append(transferOutCount).append(" transactions, ₹").append(String.format("%.2f", totalTransfersOut)).append("\n");
        
        double netChange = totalDeposits + totalTransfersIn - totalWithdrawals - totalTransfersOut;
        summary.append("\nNet Change: ₹").append(String.format("%.2f", netChange)).append("\n");
        
        summary.append("\n=== DETAILED TRANSACTION HISTORY ===\n\n");
        
        if (transactions.isEmpty()) {
            summary.append("No transactions found for the specified date range.\n");
        } else {
            for (Transaction txn : transactions) {
                summary.append(txn.getFormattedDate()).append(" | ");
                summary.append(String.format("%-12s", txn.getTransactionType())).append(" | ");
                summary.append("₹").append(String.format("%8.2f", txn.getAmount())).append(" | ");
                summary.append(txn.getDescription()).append(" | ");
                summary.append("Balance: ₹").append(String.format("%.2f", txn.getBalanceAfter())).append("\n");
            }
        }
        
        summaryArea.setText(summary.toString());
        summaryArea.setCaretPosition(0); // Scroll to top
    }
    
    // Generate recent transactions report
    private void generateRecentTransactions(String accountNumber, JTextArea summaryArea) {
        BankAccount account = bankService.getAccountInfo(accountNumber);
        if (account == null) {
            summaryArea.setText("Account not found: " + accountNumber);
            return;
        }
        
        List<Transaction> transactions = bankService.getRecentTransactions(accountNumber, 10);
        
        StringBuilder summary = new StringBuilder();
        summary.append("=== RECENT 10 TRANSACTIONS ===\n\n");
        summary.append("Account: ").append(accountNumber).append(" (").append(account.getAccountHolderName()).append(")\n");
        summary.append("Current Balance: ₹").append(String.format("%.2f", account.getBalance())).append("\n\n");
        
        if (transactions.isEmpty()) {
            summary.append("No transactions found for this account.\n");
        } else {
            summary.append("Date & Time           | Type         | Amount    | Description                    | Balance After\n");
            summary.append("--------------------------------------------------------------------------------\n");
            
            for (Transaction txn : transactions) {
                summary.append(String.format("%-20s | %-12s | ₹%8.2f | %-30s | ₹%8.2f\n",
                    txn.getFormattedDate(),
                    txn.getTransactionType(),
                    txn.getAmount(),
                    txn.getDescription().length() > 30 ? txn.getDescription().substring(0, 27) + "..." : txn.getDescription(),
                    txn.getBalanceAfter()
                ));
            }
        }
        
        summaryArea.setText(summary.toString());
        summaryArea.setCaretPosition(0); // Scroll to top
    }
    
    // Generate full transaction history
    private void generateFullHistory(String accountNumber, JTextArea summaryArea) {
        BankAccount account = bankService.getAccountInfo(accountNumber);
        if (account == null) {
            summaryArea.setText("Account not found: " + accountNumber);
            return;
        }
        
        List<Transaction> transactions = bankService.getTransactionHistory(accountNumber);
        
        StringBuilder summary = new StringBuilder();
        summary.append("=== COMPLETE TRANSACTION HISTORY ===\n\n");
        summary.append("Account: ").append(accountNumber).append(" (").append(account.getAccountHolderName()).append(")\n");
        summary.append("Account Type: ").append(account.getAccountType()).append("\n");
        summary.append("Current Balance: ₹").append(String.format("%.2f", account.getBalance())).append("\n");
        summary.append("Total Transactions: ").append(transactions.size()).append("\n\n");
        
        if (transactions.isEmpty()) {
            summary.append("No transactions found for this account.\n");
        } else {
            summary.append("Date & Time           | Type         | Amount    | Description                    | Balance After\n");
            summary.append("--------------------------------------------------------------------------------\n");
            
            for (Transaction txn : transactions) {
                summary.append(String.format("%-20s | %-12s | ₹%8.2f | %-30s | ₹%8.2f\n",
                    txn.getFormattedDate(),
                    txn.getTransactionType(),
                    txn.getAmount(),
                    txn.getDescription().length() > 30 ? txn.getDescription().substring(0, 27) + "..." : txn.getDescription(),
                    txn.getBalanceAfter()
                ));
            }
            
            // Summary statistics
            double totalDeposits = transactions.stream()
                .filter(t -> "DEPOSIT".equals(t.getTransactionType()) || "TRANSFER_IN".equals(t.getTransactionType()))
                .mapToDouble(Transaction::getAmount)
                .sum();
            
            double totalWithdrawals = transactions.stream()
                .filter(t -> "WITHDRAWAL".equals(t.getTransactionType()) || "TRANSFER_OUT".equals(t.getTransactionType()))
                .mapToDouble(Transaction::getAmount)
                .sum();
            
            summary.append("\n=== SUMMARY STATISTICS ===\n");
            summary.append("Total Money In: ₹").append(String.format("%.2f", totalDeposits)).append("\n");
            summary.append("Total Money Out: ₹").append(String.format("%.2f", totalWithdrawals)).append("\n");
            summary.append("Net Activity: ₹").append(String.format("%.2f", totalDeposits - totalWithdrawals)).append("\n");
        }
        
        summaryArea.setText(summary.toString());
        summaryArea.setCaretPosition(0); // Scroll to top
    }
    
    private void loadCustomers() {
        List<Customer> customers = bankService.getAllCustomers();
        updateCustomerTable(customers);
    }
    
    private void updateCustomerTable(List<Customer> customers) {
        customerTableModel.setRowCount(0);
        for (Customer customer : customers) {
            Object[] row = {
                customer.getCustomerId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                customer.getCity(),
                customer.getState()
            };
            customerTableModel.addRow(row);
        }
    }
    
    private void loadAccounts() {
        List<BankAccount> accounts = bankService.getAllAccounts();
        accountTableModel.setRowCount(0);
        for (BankAccount account : accounts) {
            Object[] row = {
                account.getAccountNumber(),
                account.getAccountHolderName(),
                account.getAccountType(),
                "₹" + String.format("%.2f", account.getBalance()),
                account.getCustomerId()
            };
            accountTableModel.addRow(row);
        }
    }
    
    private void loadCustomerComboBox() {
        customerComboBox.removeAllItems();
        List<Customer> customers = bankService.getAllCustomers();
        for (Customer customer : customers) {
            customerComboBox.addItem(customer.getCustomerId() + " - " + customer.getFullName());
        }
    }
    
    private void loadSelectedCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow != -1) {
            int customerId = (Integer) customerTableModel.getValueAt(selectedRow, 0);
            Customer customer = bankService.getCustomer(customerId);
            
            if (customer != null) {
                firstNameField.setText(customer.getFirstName());
                lastNameField.setText(customer.getLastName());
                emailField.setText(customer.getEmail());
                phoneField.setText(customer.getPhoneNumber());
                addressField.setText(customer.getAddress());
                cityField.setText(customer.getCity());
                stateField.setText(customer.getState());
                zipField.setText(customer.getZipCode());
                dobField.setText(customer.getDateOfBirth().toString());
                nationalIdField.setText(customer.getNationalId());
            }
        }
    }
    
    private void clearCustomerForm() {
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        addressField.setText("");
        cityField.setText("");
        stateField.setText("");
        zipField.setText("");
        dobField.setText("");
        nationalIdField.setText("");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new EnhancedBankGUI().setVisible(true);
        });
    }
}

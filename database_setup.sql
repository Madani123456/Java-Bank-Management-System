-- Enhanced Bank Management System Database Setup
-- Run this script in your MySQL server to set up the database

-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS bankdb;

-- Use the database
USE bankdb;

-- Create customers table
CREATE TABLE IF NOT EXISTS customers (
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

-- Create accounts table with foreign key to customers
CREATE TABLE IF NOT EXISTS accounts (
    account_number VARCHAR(20) PRIMARY KEY,
    account_holder_name VARCHAR(100) NOT NULL,
    balance DOUBLE NOT NULL DEFAULT 0.0,
    customer_id INT,
    account_type VARCHAR(20) NOT NULL DEFAULT 'SAVINGS',
    date_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id) ON DELETE CASCADE
);

-- Insert sample data (optional)
INSERT INTO customers (first_name, last_name, email, phone_number, address, city, state, zip_code, date_of_birth, national_id, date_created) VALUES
('John', 'Doe', 'john.doe@email.com', '+1-555-0101', '123 Main Street', 'New York', 'NY', '10001', '1990-01-15', 'SSN123456789', CURDATE()),
('Jane', 'Smith', 'jane.smith@email.com', '+1-555-0102', '456 Oak Avenue', 'Los Angeles', 'CA', '90001', '1985-05-20', 'SSN987654321', CURDATE()),
('Bob', 'Johnson', 'bob.johnson@email.com', '+1-555-0103', '789 Pine Road', 'Chicago', 'IL', '60601', '1992-08-10', 'SSN456789123', CURDATE());

-- Display success message
SELECT 'Database setup completed successfully!' AS message;

-- Show created tables
SHOW TABLES;

-- Show sample customers
SELECT 'Sample Customers:' AS info;
SELECT customer_id, first_name, last_name, email, city, state FROM customers;

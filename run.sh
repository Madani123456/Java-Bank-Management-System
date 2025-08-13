#!/bin/bash

echo "========================================"
echo "Enhanced Bank Management System"
echo "========================================"
echo

echo "Compiling Java files..."
javac -cp "lib/mysql-connector-j-9.4.0.jar:src" src/*.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo
    echo "Starting Enhanced Bank Management System..."
    java -cp "lib/mysql-connector-j-9.4.0.jar:src" EnhancedBankGUI
else
    echo "Compilation failed! Please check for errors."
    read -p "Press any key to continue..."
fi

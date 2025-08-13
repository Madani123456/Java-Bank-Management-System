@echo off
echo ========================================
echo Enhanced Bank Management System
echo ========================================
echo.

echo Compiling Java files...
javac -cp "lib/mysql-connector-j-9.4.0.jar;src" src/*.java

if %ERRORLEVEL% == 0 (
    echo Compilation successful!
    echo.
    echo Starting Enhanced Bank Management System...
    java -cp "lib/mysql-connector-j-9.4.0.jar;src" EnhancedBankGUI
) else (
    echo Compilation failed! Please check for errors.
    pause
)

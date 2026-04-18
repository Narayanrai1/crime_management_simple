#!/bin/bash
# Run script for Crime Record Management System
# Linux/Mac shell script

echo "===================================================="
echo "  Running Crime Record Management System"
echo "===================================================="
echo ""

# Check if bin directory exists
if [ ! -d "bin" ]; then
    echo "Error: Compiled classes not found!"
    echo "Please run compile.sh first."
    exit 1
fi

# Run the application
java -cp bin com.crimerecord.Main

echo ""
echo "===================================================="
echo "  Application terminated."
echo "===================================================="

#!/bin/bash
# Spring Boot Web Application Runner
# Crime Record Management System - Web Edition

echo "===================================================="
echo "  Crime Record Management System - Web Edition"
echo "===================================================="
echo ""

# Check if JAR exists
if [ ! -f "target/crime-record-system-2.0-web.jar" ]; then
    echo "Error: JAR file not found!"
    echo "Please run: ./build-web.sh"
    echo ""
    exit 1
fi

# Run the application
echo "Launching Spring Boot Web Application..."
echo "Opening: http://localhost:8080/"
echo ""
echo "Press Ctrl+C to stop the server"
echo ""

java -jar target/crime-record-system-2.0-web.jar

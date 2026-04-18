#!/bin/bash
# Spring Boot Web Application Builder
# Crime Record Management System - Web Edition

echo "===================================================="
echo "  Building Spring Boot Web Application"
echo "===================================================="
echo ""
echo "Checking for Maven..."

if ! command -v mvn &> /dev/null; then
    echo "ERROR: Maven not found!"
    echo "Please install Maven from: https://maven.apache.org/"
    exit 1
fi

echo "Maven found. Building application..."
echo ""

cd "$(dirname "$0")"

# Clean and package
mvn clean package -DskipTests

if [ $? -eq 0 ]; then
    echo ""
    echo "===================================================="
    echo "  Build Successful!"
    echo "===================================================="
    echo ""
    echo "JAR file location: target/crime-record-system-2.0-web.jar"
    echo ""
    echo "To run the application, execute:"
    echo "  ./run-web.sh"
    echo ""
else
    echo ""
    echo "===================================================="
    echo "  Build Failed!"
    echo "===================================================="
    echo "Please check errors above."
    echo ""
fi

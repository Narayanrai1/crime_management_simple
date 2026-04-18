#!/bin/bash
# Compile script for Crime Record Management System
# Linux/Mac shell script

echo "===================================================="
echo "  Compiling Crime Record Management System"
echo "===================================================="

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
echo "Compiling Java files..."
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/model/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/util/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/dao/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/service/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/ui/*.java
javac -d bin -sourcepath src/main/java src/main/java/com/crimerecord/Main.java

if [ $? -eq 0 ]; then
    echo ""
    echo "===================================================="
    echo "  Compilation successful!"
    echo "  Output directory: bin/"
    echo "===================================================="
    echo ""
    echo "To run the application, execute:"
    echo "  ./run.sh"
    echo ""
else
    echo ""
    echo "===================================================="
    echo "  Compilation failed!"
    echo "===================================================="
    echo "Please check for errors above."
    echo ""
fi

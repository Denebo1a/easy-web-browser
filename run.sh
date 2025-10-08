#!/bin/bash

echo "Starting JavaFX Web Browser..."
echo

# 检查Java环境
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    echo "Please install Java 11 or higher"
    exit 1
fi

# 检查Maven环境
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed or not in PATH"
    echo "Please install Maven 3.6 or higher"
    exit 1
fi

echo "Compiling project..."
mvn clean compile
if [ $? -ne 0 ]; then
    echo "Error: Compilation failed"
    exit 1
fi

echo "Starting application..."
mvn javafx:run
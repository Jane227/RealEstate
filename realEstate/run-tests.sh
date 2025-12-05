#!/bin/bash

# Script to run JUnit tests for the RealEstate project
# This script requires Maven to be installed

echo "Running JUnit tests for RealEstate project..."
echo "=============================================="
echo ""

# Check if Maven is installed
if ! command -v mvn &> /dev/null
then
    echo "Maven is not installed. Please install Maven to run the tests."
    echo "Visit: https://maven.apache.org/install.html"
    exit 1
fi

# Run tests
mvn clean test

echo ""
echo "=============================================="
echo "Test execution completed!"

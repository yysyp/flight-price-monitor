#!/bin/bash

echo "===================================="
echo "Building DB-MQ-Demo Project"
echo "===================================="
echo

echo "[1] Cleaning previous builds"
mvn clean

echo "[2] Compiling the project"
mvn compile

if [ $? -ne 0 ]; then
    echo
    echo "===================================="
    echo "Build FAILED!"
    echo "===================================="
    exit 1
fi

echo
echo "===================================="
echo "Build SUCCESSFUL!"
echo "===================================="

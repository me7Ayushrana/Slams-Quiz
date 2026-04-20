#!/bin/bash

# Student Learning & Assessment Management System - Setup Script

echo "🚀 Starting SLAMS Setup..."

# 1. Check if MySQL is installed
if ! command -v mysql &> /dev/null
then
    echo "❌ MySQL CLI not found. Please ensure MySQL is installed and in your PATH."
    exit
fi

# 2. Create Database
echo "Creating database 'student_assessment' if it doesn't exist..."
mysql -u root -e "CREATE DATABASE IF NOT EXISTS student_assessment;"

if [ $? -eq 0 ]; then
    echo "✅ Database created successfully."
else
    echo "❌ Failed to create database. Please check your MySQL permissions."
    exit
fi

echo "✨ Setup complete! You can now run the project from IntelliJ IDEA or Maven."
echo "URL: http://localhost:8080"

## User Registration System

This is a simple Java console application where users can register by entering a valid username and password. The program checks the inputs based on basic rules and asks the user to try again if something is wrong.

# Features

Username and password input through the console
Basic validation for both fields
Clear error messages when the input doesn’t match the rules
Password is hidden with * characters when displayed
Separate class (UserValidator) for validation logic

# Validation Rules

Username
At least 5 characters long
Only letters and numbers are allowed

Password
At least 8 characters
Must include one uppercase letter
Must include at least one number

# How It Works
Main.java handles user interaction and prints messages on the console
UserValidator.java checks whether the username and password follow the rules
If both fields are valid, the program prints a simple “registration successful” message

# Purpose
This small project is mainly for practicing Java basics like input handling, regex, and organizing code using multiple classes.

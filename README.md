# Java Calculator

A simple, interactive command-line calculator built in Java. Supports basic arithmetic, exponentiation, and modulus operations with input validation and error handling.

## Features

- **Addition** (`+`) - Add two numbers
- **Subtraction** (`-`) - Subtract two numbers
- **Multiplication** (`*`) - Multiply two numbers
- **Division** (`/`) - Divide two numbers (with division-by-zero protection)
- **Power** (`^`) - Raise a number to a given exponent
- **Modulus** (`%`) - Get the remainder of a division (with division-by-zero protection)

## Requirements

- Java JDK 8 or higher

## How to Compile & Run

```bash
# Compile
javac Calculator.java

# Run
java Calculator
```

## Usage

```
========================================
          JAVA CALCULATOR
========================================
Operations:
  1. Addition       (+)
  2. Subtraction    (-)
  3. Multiplication (*)
  4. Division       (/)
  5. Power          (^)
  6. Modulus        (%)
  0. Exit
========================================

Select operation (0 to exit): 1
Enter first number : 10
Enter second number: 5
Result: 10 + 5 = 15

Select operation (0 to exit): 5
Enter first number : 2
Enter second number: 10
Result: 2 ^ 10 = 1024

Select operation (0 to exit): 0
Goodbye!
```

## Error Handling

- **Division by zero**: Displays an error message instead of crashing.
- **Invalid menu choice**: Prompts the user to try again.
- **Non-numeric input**: Catches `NumberFormatException` and asks for valid numbers.

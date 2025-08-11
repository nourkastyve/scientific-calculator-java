# Java Scientific Calculator

A comprehensive scientific calculator developed in Java with high-precision decimal handling.

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Usage](#usage)
- [Architecture](#architecture)
- [Usage Examples](#usage-examples)
- [Testing](#testing)
- [Contributing](#contributing)
- [License](#license)

## 🔍 Overview

This Java scientific calculator provides a complete interface for performing advanced mathematical calculations with optimal decimal precision through the use of `BigDecimal`. It supports basic arithmetic operations as well as complex scientific functions.

## ✨ Features

### Arithmetic Operations
- ➕ Addition
- ➖ Subtraction
- ✖️ Multiplication
- ➗ Division
- 🔢 Modulo
- 📈 Power

### Scientific Functions
- 🧮 Trigonometric functions (sin, cos, tan)
- 🔄 Inverse trigonometric functions (asin, acos, atan)
- 📊 Logarithms (log, ln)
- ⚡ Exponentials (exp)
- √ Square root
- 🎯 Factorial
- 🔢 Hyperbolic functions

### Advanced Features
- 🎯 **High Precision**: Uses `BigDecimal` to avoid floating-point errors
- 🔄 **Error Handling**: Input validation and exception management
- 📱 **Intuitive Interface**: Console support and optional GUI
- 💾 **Calculation History**: Save previous operations

## 🔧 Prerequisites

- **Java**: Version 8 or higher
- **JDK**: OpenJDK or Oracle JDK
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code (recommended)
- **Build Tool**: Maven or Gradle (optional)

## 🚀 Installation

### Option 1: Repository Clone

```bash
git clone https://github.com/your-username/java-scientific-calculator.git
cd java-scientific-calculator
```

### Option 2: Direct Download

1. Download the source code from GitHub
2. Extract the archive to your working directory
3. Open the project in your preferred IDE

### Compilation

```bash
# Simple compilation
javac -d bin src/*.java

# With Maven (if pom.xml available)
mvn compile

# With Gradle (if build.gradle available)
gradle build
```

## 📖 Usage

### Execution

```bash
# Direct execution
java -cp bin ScientificCalculator

# With Maven
mvn exec:java -Dexec.mainClass="ScientificCalculator"
```

### Console Interface

```java
Java Scientific Calculator
=========================
1. Basic operations (+, -, *, /, %)
2. Scientific functions (sin, cos, log, etc.)
3. Calculation history
4. Exit

Your choice: _
```

## 🏗️ Architecture

```
src/
├── main/
│   ├── ScientificCalculator.java        # Main class
│   ├── BasicOperations.java             # Arithmetic operations
│   ├── ScientificFunctions.java         # Advanced mathematical functions
│   ├── PrecisionManager.java            # BigDecimal management
│   ├── UserInterface.java               # Console/GUI interface
│   └── CalculationHistory.java          # History saving
├── test/
│   ├── TestBasicOperations.java
│   ├── TestScientificFunctions.java
│   └── TestPrecisionManager.java
└── resources/
    ├── config.properties
    └── history.txt
```

### Main Classes

- **`ScientificCalculator`**: Entry point and orchestration
- **`BasicOperations`**: Implementation of arithmetic operations
- **`ScientificFunctions`**: Advanced mathematical functions
- **`PrecisionManager`**: BigDecimal wrapper for high precision

## 💡 Usage Examples

### Java Code

```java
// Initialization
ScientificCalculator calc = new ScientificCalculator();

// Basic operations with high precision
BigDecimal result1 = calc.add(
    new BigDecimal("10.123456789"), 
    new BigDecimal("5.987654321")
);

// Scientific functions
BigDecimal sine = calc.sine(new BigDecimal("1.5707963267948966")); // π/2
BigDecimal logarithm = calc.naturalLog(new BigDecimal("2.718281828"));

// Complex operations
BigDecimal power = calc.power(new BigDecimal("2"), new BigDecimal("10"));
```

### Console Usage

```
> Addition: 15.5 + 23.7
Result: 39.2

> Function: sin(90°)
Result: 1.0000000000

> Expression: 2^8 + log(100)
Result: 258.0000000000
```

## 🧪 Testing

### Running Tests

```bash
# Unit tests
java -cp "bin:junit-4.12.jar" org.junit.runner.JUnitCore TestSuite

# With Maven
mvn test

# With coverage
mvn test jacoco:report
```

### Test Coverage

- ✅ Arithmetic operations: 100%
- ✅ Trigonometric functions: 95%
- ✅ Error handling: 90%
- ✅ BigDecimal precision: 100%

## 🤝 Contributing

Contributions are welcome! Here's how to participate:

1. **Fork** the repository
2. Create a **feature branch** (`git checkout -b feature/new-functionality`)
3. **Commit** your changes (`git commit -m 'Add new functionality'`)
4. **Push** to the branch (`git push origin feature/new-functionality`)
5. Open a **Pull Request**

### Code Standards

- Follow Java naming conventions
- Document all public methods with Javadoc
- Maintain test coverage > 85%
- Use `BigDecimal` for all precision calculations

## 📝 Changelog

### Version 2.0.0 (2024-08-11)
- ✨ Added hyperbolic functions
- 🔧 Improved BigDecimal management
- 🐛 Fixed division by zero bugs
- 📱 Optional graphical interface

### Version 1.5.0 (2024-07-15)
- ✨ Implementation of inverse trigonometric functions
- 💾 Calculation history system
- 🔧 Performance optimization
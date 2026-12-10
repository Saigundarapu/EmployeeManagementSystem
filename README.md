# Employee Management System

## 1. Project Overview

The **Employee Management System** is a Core Java console-based application developed to manage employee information and perform basic payroll operations.

The main objective of this project is to apply Core Java and Object-Oriented Programming (OOP) concepts to a practical business application.

The application supports two types of employees:
- Full-Time Employees
- Contract Employees

It allows users to add employees, view employee details, search employees by ID, calculate monthly salaries, and track the total number of employees.

## 2. Technologies Used

- **Programming Language:** Java
- **Java Version:** Java 21
- **IDE:** Eclipse
- **Application Type:** Console-Based Application

## 3. Project Features

1. **Add Full-Time Employee:** Register a full-time employee with employee ID, name, department, basic salary, HRA percentage, and other allowances.

2. **Add Contract Employee:** Register a contract employee with employee ID, name, department, daily rate, and working days.

3. **View All Employees:** Display the details of all registered employees.

4. **Search Employee by ID:** Search for an employee using a unique employee ID.

5. **Calculate Monthly Pay:** Calculate monthly pay based on the employee type.

6. **Display Total Employee Count:** Display the total number of employees registered in the system.

7. **Exit:** Exit the application.

## 4. Object-Oriented Programming Concepts Implemented

This project demonstrates the following OOP concepts:

### 1. Encapsulation
Employee data members are declared private, and controlled access is provided through getter methods and appropriate methods.

**Why:** To protect employee information and maintain data integrity.

### 2. Inheritance
`FullTimeEmployee` and `ContractEmployee` inherit common properties and behaviours from the parent `Employee` class.

**Why:** To achieve code reusability and avoid duplicate code.

### 3. Abstraction
The `Employee` class defines common employee behaviour and provides an abstract structure for calculating monthly pay.

**Why:** To hide implementation details and enforce common functionality across employee types.

### 4. Polymorphism
The `calculateMonthlyPay()` method is implemented differently in the child classes.

**Why:** To execute employee-specific salary calculations through a common parent-class reference.

## 5. Exception Handling and Input Validation

The application handles invalid user inputs and prevents unexpected application termination.

Examples:

- Entering characters instead of an employee ID.
- Entering invalid salary values.
- Entering negative allowances.
- Entering negative daily rates.
- Searching for an employee ID that does not exist.
- Handling invalid menu choices.

Exception handling and validation help improve application reliability and user experience.

## 6. Salary Calculation Logic

### Full-Time Employee

Monthly Pay = Basic Salary + HRA + Other Allowances

HRA = Basic Salary × HRA Percentage / 100

### Contract Employee

Monthly Pay = Daily Rate × Number of Working Days

Each employee type follows its own salary calculation logic.

## 7. Project Structure

```text
EmployeeManagementSystem
│
└── src
    └── com.employee.management
        │
        ├── Employee.java
        ├── FullTimeEmployee.java
        ├── ContractEmployee.java
        └── EmployeeManagementSystem.java
```

### Class Responsibilities

- **Employee.java:** Defines common employee properties and behaviours.
- **FullTimeEmployee.java:** Implements full-time employee-specific properties and salary calculation.
- **ContractEmployee.java:** Implements contract employee-specific properties and salary calculation.
- **EmployeeManagementSystem.java:** Contains the main application logic, menu-driven operations, employee registration, searching, displaying, and payroll processing.

## 8. How to Run the Project

1. Clone or download this repository.
2. Open Eclipse IDE.
3. Import the project into Eclipse.
4. Configure the Java build path.
5. Open `EmployeeManagementSystem.java`.
6. Run the application as a Java Application.
7. Select the required operation from the console menu.

## 9. Learning Outcomes

Through this project, I gained practical experience in:

- Applying Core Java concepts.
- Implementing OOP principles in a real-world scenario.
- Designing classes and establishing inheritance relationships.
- Implementing method overriding and runtime polymorphism.
- Handling exceptions and validating user inputs.
- Developing menu-driven console applications.
- Organizing Java applications using packages and separate classes.

## 10. Future Enhancements

The application can be extended with:

- JDBC integration for database connectivity.
- MySQL database for permanent employee data storage.
- Update and delete employee operations.
- Advanced search and filtering.
- Spring Boot REST API integration.
- Frontend integration for a web-based employee management application.

---

**Project Name:** Employee Management System

**Developed Using:** Core Java and Object-Oriented Programming

**Purpose:** Practical implementation of Java fundamentals through a real-world business application.

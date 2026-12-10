
package com.employee.management;
//
import java.util.Scanner;

public class EmployeeManagementApp {

    private static final int MAX_EMPLOYEES = 100;

    private static Employee[] employees =
            new Employee[MAX_EMPLOYEES];

    private static int employeeCount = 0;

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Contract Employee");
            System.out.println("3. View All Employees");
            System.out.println("4. Search Employee by ID");
            System.out.println("5. Calculate Employee Monthly Pay");
            System.out.println("6. Display Total Employee Count");
            System.out.println("7. Exit");

            choice = readInteger("Enter your choice: ");

            switch (choice) {

                case 1:
                    addFullTimeEmployee();
                    break;

                case 2:
                    addContractEmployee();
                    break;

                case 3:
                    viewAllEmployees();
                    break;

                case 4:
                    searchEmployeeById();
                    break;

                case 5:
                    calculateEmployeeMonthlyPay();
                    break;

                case 6:
                    System.out.println("Total Employees: " + employeeCount);
                    break;

                case 7:
                    System.out.println("Exiting Employee Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 7.");
            }

        } while (choice != 7);

        scanner.close();
    }

    // ADD FULL-TIME EMPLOYEE

    private static void addFullTimeEmployee() {

        if (employeeCount == MAX_EMPLOYEES) {
            System.out.println("Employee storage is full!");
            return;
        }

        int id = readInteger("Enter Employee ID: ");

        if (id <= 0) {
            System.out.println("Employee ID must be positive!");
            return;
        }

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == id) {
                System.out.println("Employee ID already exists!");
                return;
            }
        }

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Employee name cannot be blank!");
            return;
        }

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        if (department.trim().isEmpty()) {
            System.out.println("Department cannot be blank!");
            return;
        }

        double basicSalary = readDouble("Enter Basic Salary: ");

        if (basicSalary < 0) {
            System.out.println("Basic salary cannot be negative!");
            return;
        }

        double hraPercentage = readDouble("Enter HRA Percentage: ");

        if (hraPercentage < 0 || hraPercentage > 100) {
            System.out.println("HRA must be between 0 and 100!");
            return;
        }

        double otherAllowance = readDouble("Enter Other Allowance: ");

        if (otherAllowance < 0) {
            System.out.println("Allowance cannot be negative!");
            return;
        }

        FullTimeEmployee employee = new FullTimeEmployee(
                id, name, department,
                basicSalary, hraPercentage, otherAllowance);

        employees[employeeCount] = employee;
        employeeCount++;

        System.out.println("Full-Time Employee added successfully!");
    }

    // ADD CONTRACT EMPLOYEE

    private static void addContractEmployee() {

        if (employeeCount == MAX_EMPLOYEES) {
            System.out.println("Employee storage is full!");
            return;
        }

        int id = readInteger("Enter Employee ID: ");

        if (id <= 0) {
            System.out.println("Employee ID must be positive!");
            return;
        }

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == id) {
                System.out.println("Employee ID already exists!");
                return;
            }
        }

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Employee name cannot be blank!");
            return;
        }

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        if (department.trim().isEmpty()) {
            System.out.println("Department cannot be blank!");
            return;
        }

        double dailyRate = readDouble("Enter Daily Rate: ");

        if (dailyRate < 0) {
            System.out.println("Daily rate cannot be negative!");
            return;
        }

        int payableDays = readInteger("Enter Payable Days: ");

        if (payableDays < 0 || payableDays > 31) {
            System.out.println("Payable days must be between 0 and 31!");
            return;
        }

        ContractEmployee employee = new ContractEmployee(
                id, name, department, dailyRate, payableDays);

        employees[employeeCount] = employee;
        employeeCount++;

        System.out.println("Contract Employee added successfully!");
    }

    // VIEW ALL EMPLOYEES

    private static void viewAllEmployees() {

        if (employeeCount == 0) {
            System.out.println("No employees found!");
            return;
        }

        System.out.println("\n========== EMPLOYEE DETAILS ==========");

        for (int i = 0; i < employeeCount; i++) {

            System.out.println("\nEmployee " + (i + 1));

            employees[i].displayEmployeeDetails();

            System.out.println("--------------------------------------");
        }
    }

    // SEARCH EMPLOYEE BY ID

    private static void searchEmployeeById() {

        if (employeeCount == 0) {
            System.out.println("No employees available to search!");
            return;
        }

        int searchId = readInteger("Enter Employee ID to search: ");

        boolean found = false;

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == searchId) {

                System.out.println("\nEmployee Found!");
                employees[i].displayEmployeeDetails();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee ID " + searchId + " not found!");
        }
    }

    // CALCULATE EMPLOYEE MONTHLY PAY

    private static void calculateEmployeeMonthlyPay() {

        if (employeeCount == 0) {
            System.out.println("No employees available!");
            return;
        }

        int searchId = readInteger("Enter Employee ID: ");

        boolean found = false;

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i].getEmployeeId() == searchId) {

                double monthlyPay = employees[i].calculateMonthlyPay();

                System.out.println("\nEmployee Found!");
                System.out.println("Employee ID   : " + employees[i].getEmployeeId());
                System.out.println("Employee Name : " + employees[i].getEmployeeName());
                System.out.println("Monthly Pay   : " + monthlyPay);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee ID " + searchId + " not found!");
        }
    }

    // READ INTEGER INPUT SAFELY

    private static int readInteger(String message) {

        while (true) {

            try {

                System.out.print(message);
                int value = Integer.parseInt(scanner.nextLine());

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a valid integer.");
            }
        }
    }

    // READ DECIMAL INPUT SAFELY

    private static double readDouble(String message) {

        while (true) {

            try {

                System.out.print(message);
                double value = Double.parseDouble(scanner.nextLine());

                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println("Please enter a valid finite number.");
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
}

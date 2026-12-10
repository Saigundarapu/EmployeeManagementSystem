
package com.employee.management;

public abstract class Employee implements Payable {

    // Common employee properties
    private int employeeId;
    private String employeeName;
    private String department;

    // Constructor
    public Employee(int employeeId, String employeeName, String department) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;

    }

    // Getter methods
    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    // Abstract method
    @Override
    public abstract double calculateMonthlyPay();

    // Common display method
    public void displayEmployeeDetails() {

        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Department    : " + department);

    }

}
//
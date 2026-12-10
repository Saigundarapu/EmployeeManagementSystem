
package com.employee.management;

public class FullTimeEmployee extends Employee {

    // Full-time employee specific properties
    private double basicSalary;
    private double hraPercentage;
    private double otherAllowance;

    // Constructor
    public FullTimeEmployee(int employeeId, String employeeName,
            String department, double basicSalary,
            double hraPercentage, double otherAllowance) {

        // Calling parent constructor
        super(employeeId, employeeName, department);

        this.basicSalary = basicSalary;
        this.hraPercentage = hraPercentage;
        this.otherAllowance = otherAllowance;

    }

    // HRA calculation
    private double calculateHRA() {

        return (basicSalary * hraPercentage) / 100;

    }

    // Overriding monthly salary calculation
    @Override
    public double calculateMonthlyPay() {

        double hra = calculateHRA();

        return basicSalary + hra + otherAllowance;

    }

    // Overriding employee display method
    @Override
    public void displayEmployeeDetails() {

        super.displayEmployeeDetails();

        System.out.println("Employee Type   : Full-Time");
        System.out.println("Basic Salary    : " + basicSalary);
        System.out.println("HRA Percentage  : " + hraPercentage);
        System.out.println("HRA Amount      : " + calculateHRA());
        System.out.println("Other Allowance : " + otherAllowance);
        System.out.println("Monthly Pay     : " + calculateMonthlyPay());
//
    }

}

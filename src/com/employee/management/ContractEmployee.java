
package com.employee.management;

public class ContractEmployee extends Employee {
//
    private double dailyRate;
    private int payableDays;

    public ContractEmployee(int employeeId, String employeeName,
            String department, double dailyRate, int payableDays) {

        super(employeeId, employeeName, department);

        this.dailyRate = dailyRate;
        this.payableDays = payableDays;
    }

    @Override
    public double calculateMonthlyPay() {
        return dailyRate * payableDays;
    }

    @Override
    public void displayEmployeeDetails() {

        super.displayEmployeeDetails();

        System.out.println("Employee Type : Contract");
        System.out.println("Daily Rate    : " + dailyRate);
        System.out.println("Payable Days  : " + payableDays);
        System.out.println("Monthly Pay   : " + calculateMonthlyPay());
    }
}

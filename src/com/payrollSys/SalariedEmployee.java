package com.payrollSys;

import payroll.InvalidSalaryException;

/**
 * SalariedEmployee - calculates pay based on a fixed weekly salary.
 */
public class SalariedEmployee extends Employee {

    private double weeklySalary;

    public SalariedEmployee(String firstName, String lastName, String ssn, double weeklySalary)
            throws InvalidSalaryException {
        super(firstName, lastName, ssn);
        setWeeklySalary(weeklySalary);
    }

    public double getWeeklySalary() { return weeklySalary; }

    public void setWeeklySalary(double weeklySalary) throws InvalidSalaryException {
        if (weeklySalary < 0)
            throw new InvalidSalaryException("Weekly salary cannot be negative: " + weeklySalary);
        this.weeklySalary = weeklySalary;
    }

    @Override
    public double getPaymentAmount() {
        return weeklySalary;
    }

    @Override
    public String toString() {
        return String.format("Salaried | %s | Salary: $%.2f", super.toString(), weeklySalary);
    }
}

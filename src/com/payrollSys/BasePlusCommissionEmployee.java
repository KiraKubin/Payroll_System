package com.payrollSys;

import payroll.InvalidSalaryException;

/**
 * BasePlusCommissionEmployee - inherits from CommissionEmployee and adds a base salary.
 */
public class BasePlusCommissionEmployee extends CommissionEmployee {

    private double baseSalary;

    public BasePlusCommissionEmployee(String firstName, String lastName, String ssn,
                                      double grossSales, double commissionRate, double baseSalary)
            throws InvalidSalaryException {
        super(firstName, lastName, ssn, grossSales, commissionRate);
        setBaseSalary(baseSalary);
    }

    public double getBaseSalary() { return baseSalary; }

    public void setBaseSalary(double baseSalary) throws InvalidSalaryException {
        if (baseSalary < 0)
            throw new InvalidSalaryException("Base salary cannot be negative: " + baseSalary);
        this.baseSalary = baseSalary;
    }

    @Override
    public double getPaymentAmount() {
        return baseSalary + super.getPaymentAmount();
    }

    @Override
    public String toString() {
        return String.format("BasePlusCommission | %s | Base: $%.2f",
                super.toString(), baseSalary);
    }
}

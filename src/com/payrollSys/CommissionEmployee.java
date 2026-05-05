package com.payrollSys;

import payroll.InvalidSalaryException;

/**
 * CommissionEmployee - calculates pay based on gross sales and commission rate.
 */
public class CommissionEmployee extends Employee {

    private double grossSales;
    private double commissionRate;

    public CommissionEmployee(String firstName, String lastName, String ssn,
                              double grossSales, double commissionRate) throws InvalidSalaryException {
        super(firstName, lastName, ssn);
        setGrossSales(grossSales);
        setCommissionRate(commissionRate);
    }

    public double getGrossSales() { return grossSales; }

    public void setGrossSales(double grossSales) throws InvalidSalaryException {
        if (grossSales < 0)
            throw new InvalidSalaryException("Gross sales cannot be negative: " + grossSales);
        this.grossSales = grossSales;
    }

    public double getCommissionRate() { return commissionRate; }

    public void setCommissionRate(double commissionRate) throws InvalidSalaryException {
        if (commissionRate < 0)
            throw new InvalidSalaryException("Commission rate cannot be negative: " + commissionRate);
        this.commissionRate = commissionRate;
    }

    @Override
    public double getPaymentAmount() {
        return grossSales * commissionRate;
    }

    @Override
    public String toString() {
        return String.format("Commission | %s | Sales: $%.2f | Rate: %.2f",
                super.toString(), grossSales, commissionRate);
    }
}

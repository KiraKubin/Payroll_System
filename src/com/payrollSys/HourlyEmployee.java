package com.payrollSys;

import payroll.InvalidSalaryException;

/**
 * HourlyEmployee - calculates pay based on wage and hours worked.
 * Overtime (hours > 40) is paid at 1.5x the regular wage.
 */
public class HourlyEmployee extends Employee {

    private double wage;
    private double hours;

    public HourlyEmployee(String firstName, String lastName, String ssn, double wage, double hours)
            throws InvalidSalaryException {
        super(firstName, lastName, ssn);
        setWage(wage);
        setHours(hours);
    }

    public double getWage() { return wage; }

    public void setWage(double wage) throws InvalidSalaryException {
        if (wage < 0)
            throw new InvalidSalaryException("Wage cannot be negative: " + wage);
        this.wage = wage;
    }

    public double getHours() { return hours; }

    public void setHours(double hours) throws InvalidSalaryException {
        if (hours < 0)
            throw new InvalidSalaryException("Hours cannot be negative: " + hours);
        this.hours = hours;
    }

    /**
     * Regular pay for up to 40 hours; overtime at 1.5x rate beyond 40 hours.
     */
    @Override
    public double getPaymentAmount() {
        if (hours <= 40) {
            return wage * hours;
        } else {
            return (40 * wage) + ((hours - 40) * wage * 1.5);
        }
    }

    @Override
    public String toString() {
        return String.format("Hourly | %s | Wage: $%.2f | Hours: %.1f", super.toString(), wage, hours);
    }
}

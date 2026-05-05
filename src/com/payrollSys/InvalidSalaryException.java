package com.payrollSys;

/**
 * Custom exception thrown when a negative salary, wage, or sales value is entered.
 */
public class InvalidSalaryException extends Exception {

    public InvalidSalaryException(String message) {
        super(message);
    }
}

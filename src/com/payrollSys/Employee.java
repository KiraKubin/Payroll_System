package com.payrollSys;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

/**
 * Abstract Employee class implementing Payable.
 * Stores common employee data: firstName, lastName, socialSecurityNumber.
 */
public abstract class Employee implements Payable {

    private String firstName;
    private String lastName;
    private String socialSecurityNumber;

    public Employee(String firstName, String lastName, String socialSecurityNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialSecurityNumber = socialSecurityNumber;
    }

    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getSocialSecurityNumber() { return socialSecurityNumber; }
    public void setSocialSecurityNumber(String ssn) { this.socialSecurityNumber = ssn; }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Writes pay stub to paystub.txt with name, payment amount, and current date.
     */
    @Override
    public void writeToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("paystub.txt", true))) {
            writer.println("=== PAY STUB ===");
            writer.println("Employee  : " + getFullName());
            writer.println("SSN       : " + socialSecurityNumber);
            writer.println("Amount    : $" + String.format("%.2f", getPaymentAmount()));
            writer.println("Date      : " + LocalDate.now());
            writer.println("================");
            writer.println();
        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                "Error writing pay stub: " + e.getMessage(),
                "File Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public String toString() {
        return String.format("%s %s | SSN: %s", firstName, lastName, socialSecurityNumber);
    }
}

package com.payrollSys;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

/**
 * Invoice class - allows contractor invoices to be processed through the Payable interface.
 */
public class Invoice implements Payable {

    private String partNumber;
    private String partDescription;
    private int quantity;
    private double pricePerItem;

    public Invoice(String partNumber, String partDescription, int quantity, double pricePerItem) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    public String getPartNumber() { return partNumber; }
    public void setPartNumber(String partNumber) { this.partNumber = partNumber; }

    public String getPartDescription() { return partDescription; }
    public void setPartDescription(String partDescription) { this.partDescription = partDescription; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPricePerItem() { return pricePerItem; }
    public void setPricePerItem(double pricePerItem) { this.pricePerItem = pricePerItem; }

    @Override
    public double getPaymentAmount() {
        return quantity * pricePerItem;
    }

    /**
     * Writes an invoice stub to paystub.txt.
     */
    @Override
    public void writeToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("paystub.txt", true))) {
            writer.println("=== INVOICE ===");
            writer.println("Part #    : " + partNumber);
            writer.println("Desc      : " + partDescription);
            writer.println("Qty       : " + quantity);
            writer.println("Unit Price: $" + String.format("%.2f", pricePerItem));
            writer.println("Amount    : $" + String.format("%.2f", getPaymentAmount()));
            writer.println("Date      : " + LocalDate.now());
            writer.println("===============");
            writer.println();
        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                "Error writing invoice stub: " + e.getMessage(),
                "File Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public String toString() {
        return String.format("Invoice | Part#: %s | %s | Qty: %d | Price: $%.2f",
                partNumber, partDescription, quantity, pricePerItem);
    }
}

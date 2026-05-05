package com.payrollSys;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * JsonExporter - exports payroll records to a human-readable JSON file.
 *
 * WHY JSON OVER NATIVE JAVA SERIALIZATION:
 * Java's ObjectOutputStream produces a binary, Java-specific format that is:
 *  - Not human-readable (impossible to inspect or debug with a text editor)
 *  - Tightly coupled to Java class structure (serialVersionUID, package names) - any class
 *    refactor can corrupt previously saved files
 *  - Incompatible with non-Java systems (no JavaScript, Python, REST API can consume it directly)
 *
 * JSON, by contrast, is:
 *  - Human-readable and self-documenting
 *  - Language-agnostic: any modern language or web service can parse it
 *  - Resilient to minor schema changes (unknown fields are simply ignored)
 *  - The de facto standard for REST APIs, cloud services, and inter-service communication
 *
 * For modern, web-connected payroll systems that must integrate with HR platforms, cloud storage,
 * or reporting dashboards, JSON is the overwhelmingly preferred serialization format.
 */
public class JsonExporter {

    private static final String JSON_FILE = "payroll_data.json";

    /**
     * Exports all payroll records to payroll_data.json.
     * Uses manual JSON building to avoid requiring GSON at runtime
     * (GSON can be swapped in by replacing this method body with Gson.toJson()).
     */
    public static void exportToJson(List<Payable> records) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(JSON_FILE))) {
            writer.println("{");
            writer.println("  \"exportDate\": \"" + LocalDate.now() + "\",");
            writer.println("  \"totalRecords\": " + records.size() + ",");
            writer.println("  \"records\": [");

            for (int i = 0; i < records.size(); i++) {
                Payable p = records.get(i);
                writer.println("    {");

                if (p instanceof SalariedEmployee e) {
                    writer.println("      \"type\": \"SalariedEmployee\",");
                    writer.println("      \"firstName\": \"" + e.getFirstName() + "\",");
                    writer.println("      \"lastName\": \"" + e.getLastName() + "\",");
                    writer.println("      \"ssn\": \"" + e.getSocialSecurityNumber() + "\",");
                    writer.println("      \"weeklySalary\": " + e.getWeeklySalary() + ",");
                } else if (p instanceof BasePlusCommissionEmployee e) {
                    writer.println("      \"type\": \"BasePlusCommissionEmployee\",");
                    writer.println("      \"firstName\": \"" + e.getFirstName() + "\",");
                    writer.println("      \"lastName\": \"" + e.getLastName() + "\",");
                    writer.println("      \"ssn\": \"" + e.getSocialSecurityNumber() + "\",");
                    writer.println("      \"grossSales\": " + e.getGrossSales() + ",");
                    writer.println("      \"commissionRate\": " + e.getCommissionRate() + ",");
                    writer.println("      \"baseSalary\": " + e.getBaseSalary() + ",");
                } else if (p instanceof CommissionEmployee e) {
                    writer.println("      \"type\": \"CommissionEmployee\",");
                    writer.println("      \"firstName\": \"" + e.getFirstName() + "\",");
                    writer.println("      \"lastName\": \"" + e.getLastName() + "\",");
                    writer.println("      \"ssn\": \"" + e.getSocialSecurityNumber() + "\",");
                    writer.println("      \"grossSales\": " + e.getGrossSales() + ",");
                    writer.println("      \"commissionRate\": " + e.getCommissionRate() + ",");
                } else if (p instanceof HourlyEmployee e) {
                    writer.println("      \"type\": \"HourlyEmployee\",");
                    writer.println("      \"firstName\": \"" + e.getFirstName() + "\",");
                    writer.println("      \"lastName\": \"" + e.getLastName() + "\",");
                    writer.println("      \"ssn\": \"" + e.getSocialSecurityNumber() + "\",");
                    writer.println("      \"wage\": " + e.getWage() + ",");
                    writer.println("      \"hours\": " + e.getHours() + ",");
                } else if (p instanceof Invoice inv) {
                    writer.println("      \"type\": \"Invoice\",");
                    writer.println("      \"partNumber\": \"" + inv.getPartNumber() + "\",");
                    writer.println("      \"partDescription\": \"" + inv.getPartDescription() + "\",");
                    writer.println("      \"quantity\": " + inv.getQuantity() + ",");
                    writer.println("      \"pricePerItem\": " + inv.getPricePerItem() + ",");
                }

                writer.println("      \"paymentAmount\": " + String.format("%.2f", p.getPaymentAmount()));
                writer.print("    }");
                if (i < records.size() - 1) writer.print(",");
                writer.println();
            }

            writer.println("  ]");
            writer.println("}");

            JOptionPane.showMessageDialog(null,
                "Exported " + records.size() + " records to " + JSON_FILE,
                "JSON Export", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Error exporting JSON: " + e.getMessage(),
                "Export Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

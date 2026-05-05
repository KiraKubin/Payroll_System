package com.payrollSys;

import java.io.Serializable;

/**
 * Payable interface - implemented by both Employee and Invoice.
 * Allows uniform processing of all payable entities.
 */
public interface Payable extends Serializable {

    /**
     * Returns the payment amount for this payable entity.
     */
    double getPaymentAmount();

    /**
     * Writes a pay stub to paystub.txt containing name, payment amount, and current date.
     */
    void writeToFile();
}

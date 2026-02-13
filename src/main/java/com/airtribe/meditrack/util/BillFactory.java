package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.Bill;

/**
 * Factory class responsible for Bill creation.
 * Demonstrates Factory Design Pattern.
 */
public class BillFactory {

    private BillFactory() {
        // prevent instantiation
    }

    /**
     * Creates a normal consultation bill.
     */
    public static Bill createNormalBill(Appointment appointment) {
        return new Bill(
                IdGenerator.getNextId(),
                appointment,
                appointment.getDoctor().getConsultationFee()
        );
    }

    /**
     * Creates a discounted bill (example: 20% off).
     */
    public static Bill createDiscountBill(Appointment appointment) {
        double discountedFee =
                appointment.getDoctor().getConsultationFee() * 0.8;

        return new Bill(
                IdGenerator.getNextId(),
                appointment,
                discountedFee
        );
    }
}


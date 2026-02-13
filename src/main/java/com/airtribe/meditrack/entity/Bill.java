package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.interfaces.Payable;

public class Bill implements Payable {

    private int billId;
    private Appointment appointment;
    private double consultationFee;
    private double tax;
    private double totalAmount;

    // 🔒 Constructor kept public (simple factory style)
    public Bill(int billId, Appointment appointment, double consultationFee) {
        this.billId = billId;
        this.appointment = appointment;
        this.consultationFee = consultationFee;
        calculateBill();
    }

    // ---------------- FACTORY METHOD ----------------
    // ✅ FACTORY PATTERN IMPLEMENTATION
    public static Bill createBill(int billId, Appointment appointment) {
        double fee = appointment.getDoctor().getConsultationFee();
        return new Bill(billId, appointment, fee);
    }

    // ---------------- BUSINESS LOGIC ----------------
    private void calculateBill() {
        this.tax = consultationFee * Constants.TAX_RATE;
        this.totalAmount = consultationFee + tax;
    }

    // ---------------- OUTPUT ----------------
    @Override
    public BillSummary generateBillSummary() {
        return new BillSummary(
                billId,
                appointment.getPatient().getName(),
                appointment.getDoctor().getName(),
                totalAmount
        );
    }
}


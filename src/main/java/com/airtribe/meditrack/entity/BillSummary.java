package com.airtribe.meditrack.entity;

import java.io.Serializable;

public final class BillSummary implements Serializable {


    private final int billId;
    private final String patientName;
    private final String doctorName;
    private final double totalAmount;

    public BillSummary(int billId,
                       String patientName,
                       String doctorName,
                       double totalAmount) {

        this.billId = billId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.totalAmount = totalAmount;
    }

    public int getBillId() {
        return billId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}


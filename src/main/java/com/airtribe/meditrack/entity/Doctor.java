package com.airtribe.meditrack.entity;

import java.io.Serializable;

public class Doctor extends Person implements Cloneable, Serializable {


    // ✅ ENUM inside Doctor (structure-safe)
    public enum Specialization {
        CARDIOLOGY,
        NEUROLOGY,
        ORTHOPEDICS,
        DERMATOLOGY,
        GENERAL
    }

    // Doctor-specific fields
    private Specialization specialization;
    private double consultationFee;

    // Default constructor
    public Doctor() {
        super();
    }

    // Parameterized constructor
    public Doctor(int id,
                  String name,
                  String phone,
                  Specialization specialization,
                  double consultationFee) {

        super(id, name, phone);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    // Getters & setters
    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    // Abstraction requirement
    @Override
    public String getRole() {
        return "Doctor";
    }

    // Shallow clone (acceptable for Doctor)
    @Override
    public Doctor clone() {
        try {
            return (Doctor) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Doctor cloning failed", e);
        }
    }

    // ✅ REQUIRED: equals & hashCode
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Doctor)) return false;

        Doctor other = (Doctor) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

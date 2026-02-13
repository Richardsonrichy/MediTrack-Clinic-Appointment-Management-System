package com.airtribe.meditrack.entity;
import java.io.Serializable;


public class Patient extends Person implements Cloneable, Serializable {


    // Patient-specific fields
    private int age;
    private String medicalHistory;

    // Default constructor
    public Patient() {
        super(); // calls Person()
    }

    // Parameterized constructor
    public Patient(int id, String name, String phone,
                   int age, String medicalHistory) {

        super(id, name, phone);
        this.age = age;
        this.medicalHistory = medicalHistory;
    }

    // Getters and setters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    // Required by abstract Person
    @Override
    public String getRole() {
        return "Patient";
    }

    // Shallow clone (sufficient for Patient)
    @Override
    public Patient clone() {
        try {
            return (Patient) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Patient cloning failed", e);
        }
    }

    // ✅ REQUIRED: equals & hashCode
    // Identity is based on patient ID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Patient)) return false;

        Patient other = (Patient) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}




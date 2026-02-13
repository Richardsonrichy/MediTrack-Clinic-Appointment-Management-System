package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Appointment implements Cloneable, Serializable {


    private int id;
    private Doctor doctor;
    private Patient patient;
    private LocalDateTime appointmentTime;
    private AppointmentStatus status;

    // Default constructor
    public Appointment() {
        this.status = AppointmentStatus.PENDING;
    }

    // Parameterized constructor
    public Appointment(int id,
                       Doctor doctor,
                       Patient patient,
                       LocalDateTime appointmentTime) {

        this.id = id;
        this.doctor = doctor;
        this.patient = patient;
        this.appointmentTime = appointmentTime;
        this.status = AppointmentStatus.PENDING;
    }

    // Getters & setters
    public int getId() {
        return id;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    // ✅ Deep clone
    @Override
    public Appointment clone() {
        try {
            Appointment copy = (Appointment) super.clone();

            // Deep copy nested objects
            copy.doctor = this.doctor.clone();
            copy.patient = this.patient.clone();

            // LocalDateTime is immutable → safe to reuse
            copy.appointmentTime = this.appointmentTime;

            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Appointment cloning failed", e);
        }
    }

    // ✅ REQUIRED: equals & hashCode (ID-based identity)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Appointment)) return false;

        Appointment other = (Appointment) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}



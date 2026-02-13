package com.airtribe.meditrack.test;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.BillFactory;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DateUtil;

import java.time.LocalDateTime;

public class TestRunner {

    public static void main(String[] args) {

        System.out.println("=== MediTrack Manual Tests ===");

        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService =
                new AppointmentService(doctorService, patientService);

        // ================= DOCTOR SERVICE TEST =================
        Doctor d1 = new Doctor(
                1,
                "Dr Smith",
                "8888888888",
                Doctor.Specialization.CARDIOLOGY,
                500
        );

        Doctor d2 = new Doctor(
                2,
                "Dr John",
                "9999999999",
                Doctor.Specialization.GENERAL,
                300
        );

        doctorService.addDoctor(d1);
        doctorService.addDoctor(d2);

        System.out.println("Doctors count: " +
                doctorService.getAllDoctors().size());

        // ================= PATIENT SERVICE TEST =================
        Patient p1 = new Patient(
                1,
                "Alice",
                "7777777777",
                30,
                "Diabetes"
        );

        patientService.addPatient(p1);

        System.out.println("Patients count: " +
                patientService.getAllPatients().size());

        // ================= APPOINTMENT SERVICE TEST =================
        Appointment appointment = appointmentService.createAppointment(
                101,
                1,
                1,
                LocalDateTime.now()
        );

        System.out.println("Appointment initial status: " +
                appointment.getStatus());

        try {
            appointmentService.cancelAppointment(101);
            System.out.println("Appointment cancelled successfully");
        } catch (AppointmentNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Final appointment status: " +
                appointment.getStatus());

        // ================= FACTORY PATTERN TEST =================
        Bill bill = BillFactory.createNormalBill(appointment);
        BillSummary summary = bill.generateBillSummary();

        System.out.println("\n--- BILL SUMMARY ---");
        System.out.println("Patient: " + summary.getPatientName());
        System.out.println("Doctor: " + summary.getDoctorName());
        System.out.println("Total: " + summary.getTotalAmount());

        // ================= STREAMS ANALYTICS TEST =================
        System.out.println("\n--- STREAMS ANALYTICS ---");

        doctorService
                .filterBySpecialization(Doctor.Specialization.CARDIOLOGY)
                .forEach(d ->
                        System.out.println("Cardiology Doctor: " + d.getName())
                );

        System.out.println("Average consultation fee: " +
                doctorService.getAverageConsultationFee());

        appointmentService.getAppointmentsPerDoctor()
                .forEach((doc, count) ->
                        System.out.println(doc + " -> " + count + " appointments")
                );

        // ================= CSV UTIL TEST =================
        System.out.println("\n--- CSV UTIL TEST ---");

        CSVUtil.saveDoctors(
                Constants.DOCTORS_CSV,
                doctorService.getAllDoctors()
        );

        CSVUtil.savePatients(
                Constants.PATIENTS_CSV,
                patientService.getAllPatients()
        );

        System.out.println("Data saved to CSV files.");

        System.out.println("Loading doctors from CSV...");
        CSVUtil.loadDoctors(Constants.DOCTORS_CSV)
                .forEach(d -> System.out.println(d.getName()));

        System.out.println("Loading patients from CSV...");
        CSVUtil.loadPatients(Constants.PATIENTS_CSV)
                .forEach(p -> System.out.println(p.getName()));

        // ================= DATE UTIL TEST =================
        System.out.println("\nCurrent Time: " +
                DateUtil.format(DateUtil.now()));

        System.out.println("\n=== Tests Completed Successfully ===");
    }
}

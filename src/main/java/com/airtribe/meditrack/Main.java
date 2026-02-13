package com.airtribe.meditrack;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.*;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    private static final DoctorService doctorService = new DoctorService();
    private static final PatientService patientService = new PatientService();
    private static final AppointmentService appointmentService =
            new AppointmentService(doctorService, patientService);

    public static void main(String[] args) {

        loadData();

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            choice = InputUtil.readInt(scanner, "Enter choice: ");

            switch (choice) {
                case 1 -> addDoctor(scanner);
                case 2 -> addPatient(scanner);
                case 3 -> createAppointment(scanner);
                case 4 -> viewAppointments();
                case 5 -> cancelAppointment(scanner);
                case 6 -> generateBill(scanner);
                case 7 -> showAnalytics();
                case 8 -> updateDoctor(scanner);
                case 9 -> deleteDoctor(scanner);
                case 10 -> updatePatient(scanner);
                case 11 -> deletePatient(scanner);
                case 0 -> {
                    saveData();
                    System.out.println(" Exiting MediTrack. Goodbye!");
                }
                default -> System.out.println(" Invalid choice.");
            }

        } while (choice != 0);

        scanner.close();
    }

    // ================= CSV =================

    private static void loadData() {
        System.out.println("Loading data...");
        CSVUtil.loadDoctors(Constants.DOCTORS_CSV)
                .forEach(doctorService::addDoctor);
        CSVUtil.loadPatients(Constants.PATIENTS_CSV)
                .forEach(patientService::addPatient);
        System.out.println("Data loaded.");
    }

    private static void saveData() {
        CSVUtil.saveDoctors(Constants.DOCTORS_CSV, doctorService.getAllDoctors());
        CSVUtil.savePatients(Constants.PATIENTS_CSV, patientService.getAllPatients());
        System.out.println("Data saved.");
    }

    // ================= MENU =================

    private static void showMenu() {
        System.out.println("\n====== MediTrack ======");
        System.out.println("1.  Add Doctor");
        System.out.println("2.  Add Patient");
        System.out.println("3.  Create Appointment");
        System.out.println("4.  View Appointments");
        System.out.println("5.  Cancel Appointment");
        System.out.println("6.  Generate Bill");
        System.out.println("7.  View Analytics");
        System.out.println("8.  Update Doctor");
        System.out.println("9.  Delete Doctor");
        System.out.println("10. Update Patient");
        System.out.println("11. Delete Patient");
        System.out.println("0.  Exit");
        System.out.println("=======================");
    }

    // ================= DOCTOR =================

    private static void addDoctor(Scanner sc) {
        int id = IdGenerator.getNextId();
        String name = InputUtil.readString(sc, "Doctor Name: ");
        String phone = InputUtil.readString(sc, "Phone: ");

        System.out.println("Specializations: " +
                Arrays.toString(Doctor.Specialization.values()));

        Doctor.Specialization spec =
                Doctor.Specialization.valueOf(
                        InputUtil.readString(sc, "Specialization: ").toUpperCase());

        double fee = InputUtil.readDouble(sc, "Consultation Fee: ");

        doctorService.addDoctor(new Doctor(id, name, phone, spec, fee));
        System.out.println(" Doctor added (ID: " + id + ")");
    }

    private static void updateDoctor(Scanner sc) {
        showDoctors();
        int id = InputUtil.readInt(sc, "Doctor ID to update: ");

        Doctor d = doctorService.findDoctorById(id);
        if (d == null) {
            System.out.println(" Doctor not found.");
            return;
        }

        d.setName(InputUtil.readString(sc, "New Name: "));
        d.setPhone(InputUtil.readString(sc, "New Phone: "));
        d.setConsultationFee(InputUtil.readDouble(sc, "New Fee: "));
        System.out.println(" Doctor updated.");
    }

    private static void deleteDoctor(Scanner sc) {
        showDoctors();
        int id = InputUtil.readInt(sc, "Doctor ID to delete: ");

        if (doctorService.deleteDoctor(id)) {
            System.out.println(" Doctor deleted.");
        } else {
            System.out.println(" Doctor not found.");
        }
    }

    // ================= PATIENT =================

    private static void addPatient(Scanner sc) {
        int id = IdGenerator.getNextId();
        String name = InputUtil.readString(sc, "Patient Name: ");
        String phone = InputUtil.readString(sc, "Phone: ");
        int age = InputUtil.readInt(sc, "Age: ");
        String history = InputUtil.readString(sc, "Medical History: ");

        patientService.addPatient(new Patient(id, name, phone, age, history));
        System.out.println("Patient added (ID: " + id + ")");
    }

    private static void updatePatient(Scanner sc) {
        showPatients();
        int id = InputUtil.readInt(sc, "Patient ID to update: ");

        Patient p = patientService.findPatientById(id);
        if (p == null) {
            System.out.println(" Patient not found.");
            return;
        }

        p.setName(InputUtil.readString(sc, "New Name: "));
        p.setPhone(InputUtil.readString(sc, "New Phone: "));
        p.setAge(InputUtil.readInt(sc, "New Age: "));
        p.setMedicalHistory(InputUtil.readString(sc, "New History: "));
        System.out.println(" Patient updated.");
    }

    private static void deletePatient(Scanner sc) {
        showPatients();
        int id = InputUtil.readInt(sc, "Patient ID to delete: ");

        if (patientService.deletePatient(id)) {
            System.out.println(" Patient deleted.");
        } else {
            System.out.println(" Patient not found.");
        }
    }

    // ================= APPOINTMENTS =================

    private static void createAppointment(Scanner sc) {
        int id = IdGenerator.getNextId();

        showDoctors();
        int doctorId = InputUtil.readInt(sc, "Doctor ID: ");

        showPatients();
        int patientId = InputUtil.readInt(sc, "Patient ID: ");

        Appointment a = appointmentService.createAppointment(
                id, doctorId, patientId, LocalDateTime.now());

        System.out.println("\n Appointment Created");
        System.out.println("ID    : " + a.getId());
        System.out.println("Date  : " + DateUtil.format(a.getAppointmentTime()));
        System.out.println("Status: " + a.getStatus());
    }

    private static void viewAppointments() {
        System.out.println("\n===== APPOINTMENTS =====");

        if (appointmentService.getAllAppointments().isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        appointmentService.getAllAppointments().forEach(a ->
                System.out.println(
                        a.getId() + " | " +
                                a.getDoctor().getName() + " | " +
                                a.getPatient().getName() + " | " +
                                DateUtil.format(a.getAppointmentTime()) + " | " +
                                a.getStatus()
                ));
    }

    private static void cancelAppointment(Scanner sc) {
        viewAppointments();
        int id = InputUtil.readInt(sc, "Appointment ID: ");

        try {
            appointmentService.cancelAppointment(id);
            System.out.println(" Appointment cancelled.");
        } catch (AppointmentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ================= BILLING =================

    private static void generateBill(Scanner sc) {
        viewAppointments();
        int id = InputUtil.readInt(sc, "Appointment ID: ");

        Appointment a = appointmentService.findAppointmentById(id);
        if (a == null || a.getStatus() == AppointmentStatus.CANCELLED) {
            System.out.println(" Invalid appointment.");
            return;
        }

        Bill bill = BillFactory.createNormalBill(a);
        BillSummary s = bill.generateBillSummary();

        System.out.println("\n===== BILL =====");
        System.out.println("Patient: " + s.getPatientName());
        System.out.println("Doctor : " + s.getDoctorName());
        System.out.println("Amount : " + s.getTotalAmount());
        System.out.println("Date   : " + DateUtil.format(DateUtil.now()));
        System.out.println("================");

        try {
            appointmentService.confirmAppointment(id);
        } catch (AppointmentNotFoundException ignored) {}
    }

    // ================= ANALYTICS =================

    private static void showAnalytics() {
        System.out.println("\n=== Appointment Analytics ===");

        appointmentService.getAppointmentsPerDoctor()
                .forEach((d, c) ->
                        System.out.println(d + " -> " + c + " appointments"));

        System.out.println("Confirmed Appointments: " +
                appointmentService.filterByStatus(
                        AppointmentStatus.CONFIRMED).size());

        System.out.println("\n=== Doctor Analytics ===");
        System.out.println("Average Fee: " +
                doctorService.getAverageConsultationFee());

        doctorService.countDoctorsBySpecialization()
                .forEach((s, c) ->
                        System.out.println(s + " -> " + c));
    }

    // ================= HELPERS =================

    private static void showDoctors() {
        System.out.println("\nAvailable Doctors:");
        doctorService.getAllDoctors().forEach(d ->
                System.out.println(
                        "ID: " + d.getId() +
                                " | " + d.getName() +
                                " | " + d.getSpecialization() +
                                " | Fee: " + d.getConsultationFee()));
    }

    private static void showPatients() {
        System.out.println("\nAvailable Patients:");
        patientService.getAllPatients().forEach(p ->
                System.out.println(
                        "ID: " + p.getId() +
                                " | " + p.getName() +
                                " | Age: " + p.getAge()));
    }
}

package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class CSVUtil {

    // ==================================================
    // =================== SAVE =========================
    // ==================================================

    public static void saveDoctors(String filePath, List<Doctor> doctors) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (Doctor d : doctors) {
                writer.write(
                        d.getId() + "," +
                                d.getName() + "," +
                                d.getPhone() + "," +
                                d.getSpecialization().name() + "," +
                                d.getConsultationFee()
                );
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving doctors: " + e.getMessage());
        }
    }

    public static void savePatients(String filePath, List<Patient> patients) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (Patient p : patients) {
                writer.write(
                        p.getId() + "," +
                                p.getName() + "," +
                                p.getPhone() + "," +
                                p.getAge() + "," +
                                p.getMedicalHistory()
                );
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving patients: " + e.getMessage());
        }
    }

    public static void saveAppointments(String filePath,
                                        List<Appointment> appointments) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            for (Appointment a : appointments) {
                writer.write(
                        a.getId() + "," +
                                a.getDoctor().getId() + "," +
                                a.getPatient().getId() + "," +
                                a.getAppointmentTime() + "," + // ISO-8601
                                a.getStatus().name()
                );
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving appointments: " + e.getMessage());
        }
    }

    // ==================================================
    // =================== LOAD =========================
    // ==================================================

    public static List<Doctor> loadDoctors(String filePath) {
        List<Doctor> doctors = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists() || file.length() == 0) {
            System.out.println("Doctors CSV not found or empty. Starting fresh.");
            return doctors;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] p = line.split(",");

                doctors.add(new Doctor(
                        Integer.parseInt(p[0].trim()),
                        p[1].trim(),
                        p[2].trim(),
                        Doctor.Specialization.valueOf(p[3].trim().toUpperCase()),
                        Double.parseDouble(p[4].trim())
                ));
            }

        } catch (Exception e) {
            System.out.println("Error loading doctors: " + e.getMessage());
        }

        return doctors;
    }

    public static List<Patient> loadPatients(String filePath) {
        List<Patient> patients = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists() || file.length() == 0) {
            System.out.println("Patients CSV not found or empty. Starting fresh.");
            return patients;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] p = line.split(",");

                patients.add(new Patient(
                        Integer.parseInt(p[0].trim()),
                        p[1].trim(),
                        p[2].trim(),
                        Integer.parseInt(p[3].trim()),
                        p[4].trim()
                ));
            }

        } catch (Exception e) {
            System.out.println("Error loading patients: " + e.getMessage());
        }

        return patients;
    }

    public static List<Appointment> loadAppointments(
            String filePath,
            DoctorService doctorService,
            PatientService patientService) {

        List<Appointment> appointments = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists() || file.length() == 0) {
            System.out.println("Appointments CSV not found or empty. Starting fresh.");
            return appointments;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] p = line.split(",");

                int id = Integer.parseInt(p[0].trim());
                int doctorId = Integer.parseInt(p[1].trim());
                int patientId = Integer.parseInt(p[2].trim());
                LocalDateTime time = LocalDateTime.parse(p[3].trim());
                AppointmentStatus status =
                        AppointmentStatus.valueOf(p[4].trim());

                Doctor doctor = doctorService.findDoctorById(doctorId);
                Patient patient = patientService.findPatientById(patientId);

                if (doctor == null || patient == null) continue;

                Appointment a =
                        new Appointment(id, doctor, patient, time);
                a.setStatus(status);

                appointments.add(a);
            }

        } catch (Exception e) {
            System.out.println("Error loading appointments: " + e.getMessage());
        }

        return appointments;
    }

    // ==================================================
    // ================ CONSTRUCTOR =====================
    // ==================================================

    private CSVUtil() {} // utility class
}


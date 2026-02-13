package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AppointmentService {

    private final DataStore<Appointment> appointmentStore = new DataStore<>();
    private final DoctorService doctorService;
    private final PatientService patientService;

    // ================= CONSTRUCTOR =================
    public AppointmentService(DoctorService doctorService,
                              PatientService patientService) {

        this.doctorService = doctorService;
        this.patientService = patientService;

        // ✅ LOAD FROM CSV
        CSVUtil.loadAppointments(
                Constants.APPOINTMENTS_CSV,
                doctorService,
                patientService
        ).forEach(appointmentStore::add);
    }

    // ================= CREATE =================
    public Appointment createAppointment(int appointmentId,
                                         int doctorId,
                                         int patientId,
                                         LocalDateTime dateTime) {

        Doctor doctor = doctorService.findDoctorById(doctorId);
        Patient patient = patientService.findPatientById(patientId);

        if (doctor == null || patient == null) {
            throw new IllegalArgumentException("Doctor or Patient not found");
        }

        Appointment appointment =
                new Appointment(appointmentId, doctor, patient, dateTime);

        appointmentStore.add(appointment);
        persist();

        return appointment;
    }

    // ================= READ =================
    public List<Appointment> getAllAppointments() {
        return appointmentStore.getAll();
    }

    // ================= FIND =================
    public Appointment findAppointmentById(int appointmentId) {
        return appointmentStore.getAll()
                .stream()
                .filter(a -> a.getId() == appointmentId)
                .findFirst()
                .orElse(null);
    }

    // ================= CONFIRM =================
    public void confirmAppointment(int appointmentId)
            throws AppointmentNotFoundException {

        Appointment appointment = findAppointmentById(appointmentId);
        if (appointment == null) {
            throw new AppointmentNotFoundException(
                    "Appointment with ID " + appointmentId + " not found"
            );
        }

        appointment.setStatus(AppointmentStatus.CONFIRMED);
        persist();
    }

    // ================= CANCEL =================
    public void cancelAppointment(int appointmentId)
            throws AppointmentNotFoundException {

        Appointment appointment = findAppointmentById(appointmentId);
        if (appointment == null) {
            throw new AppointmentNotFoundException(
                    "Appointment with ID " + appointmentId + " not found"
            );
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        persist();
    }

    // ================= ANALYTICS =================

    public Map<String, Long> getAppointmentsPerDoctor() {
        return appointmentStore.getAll()
                .stream()
                .collect(Collectors.groupingBy(
                        a -> a.getDoctor().getName(),
                        Collectors.counting()
                ));
    }

    public List<Appointment> filterByStatus(AppointmentStatus status) {
        return appointmentStore.getAll()
                .stream()
                .filter(a -> a.getStatus() == status)
                .collect(Collectors.toList());
    }

    // ================= SAVE =================
    private void persist() {
        CSVUtil.saveAppointments(
                Constants.APPOINTMENTS_CSV,
                appointmentStore.getAll()
        );
    }
}

package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.Validator;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DoctorService {

    private final DataStore<Doctor> doctorStore = new DataStore<>();

    // ================= CREATE =================
    public void addDoctor(Doctor doctor) {
        doctorStore.add(doctor);
    }

    // ================= READ =================
    public List<Doctor> getAllDoctors() {
        return doctorStore.getAll();
    }

    public Doctor findDoctorById(int id) {
        return doctorStore.getAll()
                .stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // ================= UPDATE =================
    public boolean updateDoctor(int id,
                                String name,
                                String phone,
                                Doctor.Specialization specialization,
                                double fee) {

        Doctor doctor = findDoctorById(id);
        if (doctor == null) return false;

        try {
            Validator.validateName(name);
            Validator.validatePhone(phone);
        } catch (InvalidDataException e) {
            return false; // validation failed
        }

        doctor.setName(name);
        doctor.setPhone(phone);
        doctor.setSpecialization(specialization);
        doctor.setConsultationFee(fee);

        return true;
    }

    // ================= DELETE =================
    public boolean deleteDoctor(int id) {
        Doctor doctor = findDoctorById(id);
        if (doctor == null) return false;

        doctorStore.getAll().removeIf(d -> d.getId() == id);
        return true;
    }

    // ================= STREAMS / ANALYTICS =================

    public List<Doctor> filterBySpecialization(Doctor.Specialization specialization) {
        return doctorStore.getAll()
                .stream()
                .filter(d -> d.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }

    public double getAverageConsultationFee() {
        return doctorStore.getAll()
                .stream()
                .mapToDouble(Doctor::getConsultationFee)
                .average()
                .orElse(0.0);
    }

    public Map<Doctor.Specialization, Long> countDoctorsBySpecialization() {
        return doctorStore.getAll()
                .stream()
                .collect(Collectors.groupingBy(
                        Doctor::getSpecialization,
                        Collectors.counting()
                ));
    }
}

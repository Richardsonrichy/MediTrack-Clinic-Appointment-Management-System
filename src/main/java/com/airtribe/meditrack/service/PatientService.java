package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.Validator;

import java.util.List;

public class PatientService {

    private final DataStore<Patient> patientStore = new DataStore<>();

    // ========== CREATE ==========
    public void addPatient(Patient patient) {
        patientStore.add(patient);
    }

    // ========== READ ==========
    public List<Patient> getAllPatients() {
        return patientStore.getAll();
    }

    public Patient findPatientById(int id) {
        return patientStore.getAll()
                .stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // ========== UPDATE ==========
    public boolean updatePatient(int id,
                                 String name,
                                 String phone,
                                 int age,
                                 String history)
            throws InvalidDataException {

        Patient patient = findPatientById(id);
        if (patient == null) return false;

        Validator.validateName(name);
        Validator.validatePhone(phone);
        Validator.validateAge(age);

        patient.setName(name);
        patient.setPhone(phone);
        patient.setAge(age);
        patient.setMedicalHistory(history);

        return true;
    }

    // ========== DELETE ==========
    public boolean deletePatient(int id) {
        Patient patient = findPatientById(id);
        if (patient == null) return false;

        // DataStore has no remove(), so we safely mutate the backing list
        patientStore.getAll().removeIf(p -> p.getId() == id);
        return true;
    }
}

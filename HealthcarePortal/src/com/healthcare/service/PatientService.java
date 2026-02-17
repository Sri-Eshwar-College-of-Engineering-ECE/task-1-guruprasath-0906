package com.healthcare.service;

import java.util.ArrayList;
import com.healthcare.model.Patient;

public class PatientService {

    private ArrayList<Patient> patients = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Patient Added Successfully!");
    }

    public void viewAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No Patients Found.");
            return;
        }

        for (Patient p : patients) {
            p.displayPatient();
        }
    }

    public Patient searchPatient(int id) {
        for (Patient p : patients) {
            if (p.getPatientId() == id) {
                return p;
            }
        }
        return null;
    }
}

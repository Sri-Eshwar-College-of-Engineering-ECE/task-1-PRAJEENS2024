package com.portal.service;
import com.portal.model.Patient;
import java.util.ArrayList;
import java.util.List;

public class PortalService {
    private List<Patient> patients = new ArrayList<>();

    public void registerPatient(String id, String name, int age) {
        patients.add(new Patient(id, name, age));
        System.out.println("Patient registered successfully!");
    }

    public List<Patient> getAllPatients() {
        return patients;
    }
}
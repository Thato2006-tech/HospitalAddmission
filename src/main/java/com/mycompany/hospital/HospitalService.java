/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hospital;

/**
 *
 * @author Molokomme
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HospitalService {

    private final List<Patient> patients;
    private final Ward ward;

    public HospitalService() {
        patients = new ArrayList<>();
        ward = new Ward();
    }

    public Ward getWard() {
        return ward;
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public boolean registerPatient(Patient patient) {
        if (findPatientById(patient.getPatientId()) != null) {
            return false;
        }
        patients.add(patient);
        return true;
    }

    public Patient findPatientById(String id) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public boolean updatePatient(String id, String firstName, String lastName, int age, String gender, String medicalCondition) {
        Patient p = findPatientById(id);
        if (p == null) {
            return false;
        }
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setAge(age);
        p.setGender(gender);
        p.setMedicalCondition(medicalCondition);
        return true;
    }

    public boolean deletePatient(String id) {
        Patient p = findPatientById(id);
        if (p == null) {
            return false;
        }
       
        if (p instanceof Inpatient) {
            Inpatient ip = (Inpatient) p;
            if (ip.getBedNumber() != null) {
                Bed b = ward.findBed(ip.getBedNumber());
                if (b != null && b.isOccupied()) {
                    b.release();
                }
            }
        }
        patients.remove(p);
        return true;
    }

    public void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        for (Patient p : patients) {
            p.displayDetails();
            System.out.println("-----------------------------");
        }
    }

    public String allocateBed(String patientId) {
        Patient p = findPatientById(patientId);
        if (p == null) {
            return "Patient not found.";
        }
        if (p.getCategory() != PatientCategory.INPATIENT) {
            return "Only Inpatients can be allocated a bed.";
        }
        Inpatient ip = (Inpatient) p;
        if (ip.getBedNumber() != null) {
            Bed current = ward.findBed(ip.getBedNumber());
            if (current != null && current.isOccupied()) {
                return "Patient already occupies bed " + ip.getBedNumber() + ".";
            }
        }

        Bed bed = ward.findFirstAvailableBed();
        if (bed == null) {
            return "No beds available.";
        }
        bed.occupy(patientId);
        ip.setBedNumber(bed.getBedId());
        return "Bed " + bed.getBedId() + " allocated to patient " + patientId + ".";
    }

    public String releaseBed(String bedId) {
        Bed bed = ward.findBed(bedId);
        if (bed == null) {
            return "Bed not found.";
        }
        if (!bed.isOccupied()) {
            return "Bed is already available.";
        }
        String patientId = bed.getPatientId();
        bed.release();

        Patient p = findPatientById(patientId);
        if (p instanceof Inpatient) {
            ((Inpatient) p).setBedNumber(null);
        }
        return "Bed " + bedId + " released.";
    }

    public int getTotalPatients() {
        return patients.size();
    }

    public int getTotalOccupiedBeds() {
        return ward.countOccupied();
    }

    public double getOccupancyPercentage() {
        return (ward.countOccupied() / (double) Ward.TOTAL_BEDS) * 100.0;
    }

    public void displayReport() {
        System.out.println("\n===== Ward Report =====");
        System.out.println("Total registered patients : " + getTotalPatients());
        System.out.println("Total occupied beds: " + getTotalOccupiedBeds());
        System.out.println("Total available beds: " + ward.countAvailable());
        System.out.printf("Ward occupancy percentage: %.2f%%%n", getOccupancyPercentage());
    }

    public void sortBySurname() {
        patients.sort(Comparator.comparing(Patient::getLastName, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortById() {
        patients.sort(Comparator.comparing(Patient::getPatientId, String.CASE_INSENSITIVE_ORDER));
    }
}
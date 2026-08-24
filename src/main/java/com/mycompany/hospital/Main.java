/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital;

/**
 *
 * @author Molokomme
 */
import java.util.Scanner;
public class Main {
    
   private static final HospitalService service = new HospitalService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: registerPatient(); break;
                case 2: searchPatient(); break;
                case 3: updatePatient(); break;
                case 4: deletePatient(); break;
                case 5: service.displayAllPatients(); break;
                case 6: allocateBed(); break;
                case 7: releaseBed(); break;
                case 8: service.getWard().displayLayout(); break;
                case 9: service.getWard().displayAvailableBeds(); break;
                case 10: service.getWard().displayOccupiedBeds(); break;
                case 11: service.displayReport(); break;
                case 12: service.sortBySurname(); System.out.println("Patients sorted by surname."); break;
                case 13: service.sortById(); System.out.println("Patients sorted by Patient ID."); break;
                case 0: System.out.println("Exiting... Goodbye!"); break;
                default: System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 0);
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== MediCare Hospital - Patient Admission System =====");
        System.out.println(" 1. Register a new patient");
        System.out.println(" 2. Search for a patient");
        System.out.println(" 3. Update patient details");
        System.out.println(" 4. Delete a patient");
        System.out.println(" 5. Display all patients");
        System.out.println(" 6. Allocate a bed");
        System.out.println(" 7. Release a bed");
        System.out.println(" 8. Display ward layout");
        System.out.println(" 9. Display available beds");
        System.out.println("10. Display occupied beds");
        System.out.println("11. Display ward report");
        System.out.println("12. Sort patients by surname");
        System.out.println("13. Sort patients by Patient ID");
        System.out.println(" 0. Exit");
    }

    private static void registerPatient() {
        System.out.print("Patient ID: ");
        String id = scanner.nextLine();
        System.out.print("First Name: ");
        String first = scanner.nextLine();
        System.out.print("Last Name: ");
        String last = scanner.nextLine();
        int age = readInt("Age: ");
        System.out.print("Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Medical Condition: ");
        String condition = scanner.nextLine();
        int catChoice = readInt("Category (1=Inpatient, 2=Outpatient, 3=Emergency): ");

        Patient patient;
        if (catChoice == 1) {
            patient = new Inpatient(id, first, last, age, gender, condition, 1, null);
        } else if (catChoice == 2) {
            patient = new Patient(id, first, last, age, gender, condition, PatientCategory.OUTPATIENT);
        } else {
            patient = new Patient(id, first, last, age, gender, condition, PatientCategory.EMERGENCY);
        }

        boolean success = service.registerPatient(patient);
        System.out.println(success ? "Patient registered successfully."
                                    : "Error: a patient with that ID already exists.");
    }

    private static void searchPatient() {
        System.out.print("Enter Patient ID to search: ");
        String id = scanner.nextLine();
        Patient p = service.findPatientById(id);
        if (p == null) {
            System.out.println("Patient not found.");
        } else {
            p.displayDetails();
        }
    }

    private static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine();
        if (service.findPatientById(id) == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.print("New First Name: ");
        String first = scanner.nextLine();
        System.out.print("New Last Name: ");
        String last = scanner.nextLine();
        int age = readInt("New Age: ");
        System.out.print("New Gender: ");
        String gender = scanner.nextLine();
        System.out.print("New Medical Condition: ");
        String condition = scanner.nextLine();

        boolean success = service.updatePatient(id, first, last, age, gender, condition);
        System.out.println(success ? "Patient updated." : "Update failed.");
    }

    private static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine();
        boolean success = service.deletePatient(id);
        System.out.println(success ? "Patient deleted." : "Patient not found.");
    }

    private static void allocateBed() {
        System.out.print("Enter Patient ID to allocate a bed to: ");
        String id = scanner.nextLine();
        System.out.println(service.allocateBed(id));
    }

    private static void releaseBed() {
        System.out.print("Enter Bed ID to release (e.g. B01): ");
        String bedId = scanner.nextLine();
        System.out.println(service.releaseBed(bedId));
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid whole number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); 
        return value;
    }
}
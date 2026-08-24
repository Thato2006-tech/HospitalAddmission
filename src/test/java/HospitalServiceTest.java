/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.hospital;

/**
 *
 * @author Molokomme
 */
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HospitalServiceTest {

    private HospitalService service;

    @BeforeEach
    void setUp() {
        service = new HospitalService();
    }

    @Test
    void testRegisterPatient() {
        Patient p = new Patient("P001", "Jane", "Doe", 30, "Female", "Flu", PatientCategory.OUTPATIENT);
        assertTrue(service.registerPatient(p));
        assertEquals(1, service.getTotalPatients());
    }

    @Test
    void testRegisterDuplicatePatientIdFails() {
        Patient p1 = new Patient("P001", "Jane", "Doe", 30, "Female", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P001", "John", "Smith", 40, "Male", "Cold", PatientCategory.EMERGENCY);
        service.registerPatient(p1);
        assertFalse(service.registerPatient(p2)); 
        assertEquals(1, service.getTotalPatients());
    }

    @Test
    void testSearchPatient() {
        Patient p = new Patient("P002", "Alice", "Brown", 25, "Female", "Asthma", PatientCategory.EMERGENCY);
        service.registerPatient(p);
        assertNotNull(service.findPatientById("P002"));
        assertNull(service.findPatientById("P999"));
    }

    @Test
    void testUpdatePatient() {
        Patient p = new Patient("P003", "Tom", "Green", 50, "Male", "Diabetes", PatientCategory.OUTPATIENT);
        service.registerPatient(p);
        boolean updated = service.updatePatient("P003", "Tom", "Greenwood", 51, "Male", "Diabetes Type 2");
        assertTrue(updated);
        assertEquals("Greenwood", service.findPatientById("P003").getLastName());
    }

    @Test
    void testUpdateNonExistentPatientFails() {
        assertFalse(service.updatePatient("P404", "A", "B", 1, "M", "None"));
    }

    @Test
    void testDeletePatient() {
        Patient p = new Patient("P004", "Sam", "White", 22, "Male", "Injury", PatientCategory.EMERGENCY);
        service.registerPatient(p);
        assertTrue(service.deletePatient("P004"));
        assertNull(service.findPatientById("P004"));
    }

    @Test
    void testAllocateBedToInpatient() {
        Inpatient ip = new Inpatient("P005", "Nina", "Blue", 35, "Female", "Surgery", 1, null);
        service.registerPatient(ip);
        String result = service.allocateBed("P005");
        assertTrue(result.contains("allocated"));
        assertEquals(1, service.getTotalOccupiedBeds());
        assertNotNull(ip.getBedNumber());
    }

    @Test
    void testAllocateBedToOutpatientIsRejected() {
        Patient p = new Patient("P006", "Leo", "Grey", 40, "Male", "Checkup", PatientCategory.OUTPATIENT);
        service.registerPatient(p);
        String result = service.allocateBed("P006");
        assertEquals("Only Inpatients can be allocated a bed.", result);
        assertEquals(0, service.getTotalOccupiedBeds());
    }

    @Test
    void testReleaseBed() {
        Inpatient ip = new Inpatient("P007", "Kim", "Stone", 28, "Female", "Fracture", 1, null);
        service.registerPatient(ip);
        service.allocateBed("P007");
        String bedId = ip.getBedNumber();

        String result = service.releaseBed(bedId);
        assertTrue(result.contains("released"));
        assertEquals(0, service.getTotalOccupiedBeds());
        assertNull(ip.getBedNumber());
    }

    @Test
    void testBedAllocationFailsWhenWardIsFull() {
        for (int i = 1; i <= 20; i++) {
            Inpatient ip = new Inpatient("P1" + i, "First" + i, "Last" + i, 30, "Male", "Cond", 1, null);
            service.registerPatient(ip);
            service.allocateBed("P1" + i);
        }
        Inpatient extra = new Inpatient("P199", "Extra", "Patient", 45, "Male", "Cond", 1, null);
        service.registerPatient(extra);
        String result = service.allocateBed("P199");
        assertEquals("No beds available.", result);
        assertEquals(20, service.getTotalOccupiedBeds());
    }
}
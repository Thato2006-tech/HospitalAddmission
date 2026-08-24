/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospital;

/**
 *
 * @author Molokomme
 */
public class Ward {

    public static final int ROWS = 4;
    public static final int COLS = 5;
    public static final int TOTAL_BEDS = ROWS * COLS; 

    private final Bed[] beds;

    public Ward() {
        beds = new Bed[TOTAL_BEDS];
        for (int i = 0; i < TOTAL_BEDS; i++) {
            String id = String.format("B%02d", i + 1);
            beds[i] = new Bed(id);
        }
    }

    public Bed[] getBeds() {
        return beds;
    }

    public Bed findBed(String bedId) {
        for (Bed b : beds) {
            if (b.getBedId().equalsIgnoreCase(bedId)) {
                return b;
            }
        }
        return null;
    }

    public Bed findFirstAvailableBed() {
        for (Bed b : beds) {
            if (!b.isOccupied()) {
                return b;
            }
        }
        return null;
    }

    public void displayLayout() {
        System.out.println("\n--- Ward Layout (4 x 5) ---");
        for (int r = 0; r < ROWS; r++) {
            StringBuilder line = new StringBuilder();
            for (int c = 0; c < COLS; c++) {
                Bed b = beds[r * COLS + c];
                String status = b.isOccupied() ? "[X]" : "[ ]";
                line.append(b.getBedId()).append(status).append("  ");
            }
            System.out.println(line);
        }
        System.out.println("Legend: [ ] Available   [X] Occupied\n");
    }

    public void displayAvailableBeds() {
        System.out.println("\n--- Available Beds ---");
        boolean any = false;
        for (Bed b : beds) {
            if (!b.isOccupied()) {
                System.out.println(b.getBedId());
                any = true;
            }
        }
        if (!any) {
            System.out.println("No beds available.");
        }
    }

    public void displayOccupiedBeds() {
        System.out.println("\n--- Occupied Beds ---");
        boolean any = false;
        for (Bed b : beds) {
            if (b.isOccupied()) {
                System.out.println(b.getBedId() + " -> Patient ID: " + b.getPatientId());
                any = true;
            }
        }
        if (!any) {
            System.out.println("No beds occupied.");
        }
    }

    public int countOccupied() {
        int count = 0;
        for (Bed b : beds) {
            if (b.isOccupied()) count++;
        }
        return count;
    }

    public int countAvailable() {
        return TOTAL_BEDS - countOccupied();
    }
}

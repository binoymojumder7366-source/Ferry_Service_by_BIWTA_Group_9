package com.example.ferry_service_by_biwta_group_9;

import java.io.Serializable;

public class Ferry implements Serializable {

    private int ferryId;
    private String ferryName;
    private int totalSeats;
    private int availableSeats;

    public Ferry() {
    }

    public Ferry(int ferryId, String ferryName, int totalSeats, int availableSeats) {
        this.ferryId = ferryId;
        this.ferryName = ferryName;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }

    public void updateAvailableSeats() {
        System.out.println("Available seats updated for " + ferryName + ": " + availableSeats);
    }

    public String getScheduleInfo() {
        return "Ferry: " + ferryName +
                " | Total Seats: " + totalSeats +
                " | Available: " + availableSeats;
    }

    public int getFerryId() { return ferryId; }
    public void setFerryId(int ferryId) { this.ferryId = ferryId; }

    public String getFerryName() { return ferryName; }
    public void setFerryName(String ferryName) { this.ferryName = ferryName; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    @Override
    public String toString() {
        return "Ferry{ferryId=" + ferryId + ", ferryName='" + ferryName + "', totalSeats=" + totalSeats + ", availableSeats=" + availableSeats + "}";
    }
}

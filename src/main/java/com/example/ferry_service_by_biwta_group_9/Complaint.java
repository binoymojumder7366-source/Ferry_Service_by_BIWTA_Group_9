package com.example.ferry_service_by_biwta_group_9;

import java.io.Serializable;

public class Complaint implements Serializable {

    private int complaintId;
    private String description;
    private boolean isResolved;

    public Complaint() {
    }

    public Complaint(int complaintId, String description) {
        this.complaintId = complaintId;
        this.description = description;
        this.isResolved = false;
    }

    public void submitComplaint() {
        System.out.println("Complaint submitted: " + description);
    }

    public void updateResolutionStatus() {
        this.isResolved = true;
        System.out.println("Complaint " + complaintId + " marked as resolved.");
    }

    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isResolved() { return isResolved; }
    public void setResolved(boolean resolved) { isResolved = resolved; }

    @Override
    public String toString() {
        return "Complaint{complaintId=" + complaintId + ", description='" + description + "', isResolved=" + isResolved + "}";
    }
}
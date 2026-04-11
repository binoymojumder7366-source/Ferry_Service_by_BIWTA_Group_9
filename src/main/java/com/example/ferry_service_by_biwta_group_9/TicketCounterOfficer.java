package com.example.ferry_service_by_biwta_group_9;

import java.io.Serializable;

public class TicketCounterOfficer extends Person implements Serializable {

    private int counterNumber;

    public TicketCounterOfficer() {
        super();
    }

    public TicketCounterOfficer(String personId, String name, String email, String password, int counterNumber) {
        super(personId, name, email, password);
        this.counterNumber = counterNumber;
    }

    public void issueTicket(int passengerId, String route) {
        System.out.println("Issuing ticket for passenger " + passengerId + " on route: " + route);
    }

    public void modifyTicket(int ticketId, String newDate) {
        System.out.println("Modifying ticket " + ticketId + " to new date: " + newDate);
    }

    public void cancelTicket(int ticketId) {
        System.out.println("Cancelling ticket ID: " + ticketId);
    }

    public void generateDailyReport() {
        System.out.println("Generating daily sales report.");
    }

    public void checkFerryStatus() {
        System.out.println("Checking ferry status.");
    }

    public void reserveSeat(int ferryId, int seatNumber) {
        System.out.println("Reserving seat " + seatNumber + " on ferry " + ferryId);
    }

    public void generateBoardingList() {
        System.out.println("Generating boarding list.");
    }

    public int getCounterNumber() { return counterNumber; }
    public void setCounterNumber(int counterNumber) { this.counterNumber = counterNumber; }

    @Override
    public String toString() {
        return "TicketCounterOfficer{personId='" + getPersonId() + "', name='" + getName() + "', counterNumber=" + counterNumber + "}";
    }
}

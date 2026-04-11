package com.example.ferry_service_by_biwta_group_9;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Passenger extends Person implements Serializable {

    private List<Ticket> myTickets;

    public Passenger() {
        super();
        this.myTickets = new ArrayList<>();
    }

    public Passenger(String personId, String name, String email, String password) {
        super(personId, name, email, password);
        this.myTickets = new ArrayList<>();
    }

    public void buyTicket(String route, String date, int passengers) {
        System.out.println("Buying ticket for route: " + route + " on " + date + " for " + passengers + " passenger(s).");
    }

    public void cancelTicket(int ticketId) {
        System.out.println("Cancelling ticket ID: " + ticketId);
    }

    public void viewSchedule() {
        System.out.println("Viewing ferry schedule.");
    }

    public void lodgeComplaint(String description) {
        System.out.println("Lodging complaint: " + description);
    }

    public void requestBoardingPass(int ticketId) {
        System.out.println("Requesting boarding pass for ticket: " + ticketId);
    }

    public void checkSeatAvailability(int ferryId, String date) {
        System.out.println("Checking seat availability for ferry " + ferryId + " on " + date);
    }

    public void viewFareChart() {
        System.out.println("Viewing fare chart.");
    }

    public void viewTravelHistory() {
        System.out.println("Viewing travel history.");
    }

    public List<Ticket> getMyTickets() { return myTickets; }
    public void setMyTickets(List<Ticket> myTickets) { this.myTickets = myTickets; }
    public void addTicket(Ticket ticket) { this.myTickets.add(ticket); }

    @Override
    public String toString() {
        return "Passenger{personId='" + getPersonId() + "', name='" + getName() + "', tickets=" + myTickets.size() + "}";
    }
}
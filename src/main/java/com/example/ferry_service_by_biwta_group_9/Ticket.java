package com.example.ferry_service_by_biwta_group_9;

import java.io.Serializable;

public class Ticket implements Serializable {

    private int ticketId;
    private String route;
    private int seatNumber;
    private double fare;
    private String status;
    private String journeyDate;
    private String departureTime;

    public Ticket() {
    }

    public Ticket(int ticketId, String route, int seatNumber, double fare, String status, String journeyDate, String departureTime) {
        this.ticketId = ticketId;
        this.route = route;
        this.seatNumber = seatNumber;
        this.fare = fare;
        this.status = status;
        this.journeyDate = journeyDate;
        this.departureTime = departureTime;
    }

    public String getTicketDetails() {
        return "Ticket ID: " + ticketId +
                "\nRoute: " + route +
                "\nSeat: " + seatNumber +
                "\nFare: Tk." + fare +
                "\nStatus: " + status +
                "\nDate: " + journeyDate +
                "\nTime: " + departureTime;
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("Ticket " + ticketId + " status updated to: " + newStatus);
    }

    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    public double getFare() { return fare; }
    public void setFare(double fare) { this.fare = fare; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getJourneyDate() { return journeyDate; }
    public void setJourneyDate(String journeyDate) { this.journeyDate = journeyDate; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    @Override
    public String toString() {
        return "Ticket{ticketId=" + ticketId + ", route='" + route + "', seat=" + seatNumber + ", fare=" + fare + ", status='" + status + "', date='" + journeyDate + "', time='" + departureTime + "'}";
    }
}
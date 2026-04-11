package com.example.ferry_service_by_biwta_group_9;

import java.io.Serializable;

public class Payment implements Serializable {

    private int transactionId;
    private int ticketId;
    private double amount;
    private String status;

    public Payment() {
    }

    public Payment(int transactionId, int ticketId, double amount, String status) {
        this.transactionId = transactionId;
        this.ticketId = ticketId;
        this.amount = amount;
        this.status = status;
    }

    public boolean processTransaction(double amount) {
        if (amount > 0) {
            this.status = "Completed";
            return true;
        }
        return false;
    }

    public void refundAmount() {
        this.status = "Refunded";
        System.out.println("Refund processed for transaction: " + transactionId);
    }

    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Payment{transactionId=" + transactionId + ", ticketId=" + ticketId + ", amount=" + amount + ", status='" + status + "'}";
    }
}
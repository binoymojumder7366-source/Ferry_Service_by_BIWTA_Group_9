package com.example.ferry_service_by_biwta_group_9;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class IssueTicketController {

    @FXML private TextField passengerNameTextField;
    @FXML private TextField passengerIdTextField;
    @FXML private ComboBox<String> destinationComboBox;
    @FXML private DatePicker travelDatePicker;
    @FXML private ComboBox<String> ferryComboBox;
    @FXML private ComboBox<String> seatComboBox;
    @FXML private ComboBox<String> paymentMethodComboBox;
    @FXML private Label confirmationLabel;
    @FXML private Label issuedTicketIdLabel;
    @FXML private Label issuedRouteLabel;
    @FXML private Label issuedSeatLabel;
    @FXML private Label issuedFareLabel;

    public void initialize() {
        destinationComboBox.setItems(FXCollections.observableArrayList("DHK-BAR", "DHK-CHT", "BAR-CHT", "DHK-KHULNA"));
        ferryComboBox.setItems(FXCollections.observableArrayList("MV Bangla", "MV Surma", "MV Meghna", "MV Padma"));
        seatComboBox.setItems(FXCollections.observableArrayList("A1", "A2", "A3", "B1", "B2", "B3", "C1", "C2"));
        paymentMethodComboBox.setItems(FXCollections.observableArrayList("Cash", "bKash", "Nagad", "Card"));
        confirmationLabel.setText("");
        issuedTicketIdLabel.setText("");
        issuedRouteLabel.setText("");
        issuedSeatLabel.setText("");
        issuedFareLabel.setText("");
    }

    @FXML
    public void onIssuePrintTicket() {
        String name = passengerNameTextField.getText();
        String pId = passengerIdTextField.getText();
        String destination = destinationComboBox.getValue();
        String ferry = ferryComboBox.getValue();
        String seat = seatComboBox.getValue();
        String payment = paymentMethodComboBox.getValue();

        if (name == null || name.trim().isEmpty()) {
            confirmationLabel.setText("Error: Enter passenger name.");
            confirmationLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        if (pId == null || pId.trim().isEmpty()) {
            confirmationLabel.setText("Error: Enter passenger ID.");
            confirmationLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        if (destination == null || ferry == null || seat == null || payment == null) {
            confirmationLabel.setText("Error: Please fill all fields.");
            confirmationLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        int ticketId = (int)(Math.random() * 90000) + 10000;
        double fare = destination.equals("DHK-CHT") ? 800 : 500;

        confirmationLabel.setText("Ticket issued and printed successfully!");
        confirmationLabel.setStyle("-fx-text-fill: green;");
        issuedTicketIdLabel.setText("Ticket ID: " + ticketId);
        issuedRouteLabel.setText("Route: " + destination);
        issuedSeatLabel.setText("Seat: " + seat + " | Ferry: " + ferry);
        issuedFareLabel.setText("Fare: Tk " + fare + " | Payment: " + payment);
    }

    @FXML
    public void onCancel() {
        passengerNameTextField.setText("");
        passengerIdTextField.setText("");
        destinationComboBox.setValue(null);
        travelDatePicker.setValue(null);
        ferryComboBox.setValue(null);
        seatComboBox.setValue(null);
        paymentMethodComboBox.setValue(null);
        confirmationLabel.setText("");
        issuedTicketIdLabel.setText("");
        issuedRouteLabel.setText("");
        issuedSeatLabel.setText("");
        issuedFareLabel.setText("");
    }
}
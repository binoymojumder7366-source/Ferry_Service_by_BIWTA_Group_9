package com.example.ferry_service_by_biwta_group_9;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class CancelTicketController {

    @FXML private TextField ticketIdTextField;
    @FXML private Label cancellationLabel;

    public void initialize() {
        cancellationLabel.setText("");
    }

    @FXML
    public void onCancelTicket() {
        String ticketIdStr = ticketIdTextField.getText();

        if (ticketIdStr == null || ticketIdStr.isEmpty() || !ticketIdStr.matches("\\d+")) {
            cancellationLabel.setText("Error: Please enter a valid Ticket ID.");
            cancellationLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        int ticketId = Integer.parseInt(ticketIdStr);

        cancellationLabel.setText("Ticket " + ticketId + " has been cancelled successfully.");
        cancellationLabel.setStyle("-fx-text-fill: green;");
        ticketIdTextField.setText("");
    }

    @FXML
    public void onBack() {
        ticketIdTextField.setText("");
        cancellationLabel.setText("");
    }
}
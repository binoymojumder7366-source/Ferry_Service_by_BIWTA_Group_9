package com.example.ferry_service_by_biwta_group_9;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/*
 * ==================== FXML fx:id Reference ====================
 * ticketIdTextField    -> TextField
 * cancelTicketButton   -> Button  -> onAction="#onCancelTicket"
 * backButton           -> Button  -> onAction="#onBack"
 * cancellationLabel    -> Label
 * =============================================================
 */
public class CancelTicketController {

    @FXML private TextField ticketIdTextField;
    @FXML private Label cancellationLabel;

    public void initialize() {
        cancellationLabel.setText("");
    }

    @FXML
    public void onCancelTicket() {
        String ticketIdStr = ticketIdTextField.getText();

        // VL Event-4: Validate ticket ID format
        if (ticketIdStr == null || ticketIdStr.isEmpty() || !ticketIdStr.matches("\\d+")) {
            cancellationLabel.setText("Error: Please enter a valid Ticket ID.");
            cancellationLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        int ticketId = Integer.parseInt(ticketIdStr);

        // VR Event-5: Verify ticket record in database (simulated)
        // DP Event-6,7: Process cancellation and update status (simulated)

        // OP Event-8: Display cancellation confirmation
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
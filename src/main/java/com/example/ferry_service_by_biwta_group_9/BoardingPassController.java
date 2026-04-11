package com.example.ferry_service_by_biwta_group_9;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/*
 * ==================== FXML fx:id Reference ====================
 * ticketIdTextField    -> TextField
 * generateButton       -> Button  -> onAction="#onGenerateBoardingPass"
 * boardingPassLabel    -> Label
 * bpPassengerLabel     -> Label
 * bpTicketIdLabel      -> Label
 * bpRouteLabel         -> Label
 * bpSeatLabel          -> Label
 * bpDepartureLabel     -> Label
 * =============================================================
 */
public class BoardingPassController {

    @FXML private TextField ticketIdTextField;
    @FXML private Label boardingPassLabel;
    @FXML private Label bpPassengerLabel;
    @FXML private Label bpTicketIdLabel;
    @FXML private Label bpRouteLabel;
    @FXML private Label bpSeatLabel;
    @FXML private Label bpDepartureLabel;

    public void initialize() {
        boardingPassLabel.setText("");
        bpPassengerLabel.setText("Passenger: ---");
        bpTicketIdLabel.setText("Ticket ID: ---");
        bpRouteLabel.setText("Route: ---");
        bpSeatLabel.setText("Seat: ---");
        bpDepartureLabel.setText("Departure: ---");
    }

    @FXML
    public void onGenerateBoardingPass() {
        String ticketIdStr = ticketIdTextField.getText();

        // VL Event-4: Validate ticket ID format
        if (ticketIdStr == null || ticketIdStr.isEmpty() || !ticketIdStr.matches("\\d+")) {
            boardingPassLabel.setText("Error: Please enter a valid Ticket ID.");
            boardingPassLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // VR Event-5: Verify ticket authenticity (simulated)
        int ticketId = Integer.parseInt(ticketIdStr);

        // DP Event-6,7: Generate and save boarding pass (simulated)

        // OP Event-8: Display boarding pass
        boardingPassLabel.setText("Boarding Pass Generated");
        boardingPassLabel.setStyle("-fx-text-fill: green;");
        bpPassengerLabel.setText("Passenger: Binoy Mojumder");
        bpTicketIdLabel.setText("Ticket ID: " + ticketId);
        bpRouteLabel.setText("Route: DHK-BAR");
        bpSeatLabel.setText("Seat: A12");
        bpDepartureLabel.setText("Departure: 08:00 AM");
    }
}
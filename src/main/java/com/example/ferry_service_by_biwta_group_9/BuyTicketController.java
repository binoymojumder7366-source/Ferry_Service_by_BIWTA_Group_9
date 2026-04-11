package com.example.ferry_service_by_biwta_group_9;


import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/*
 * ==================== FXML fx:id Reference ====================
 * routeComboBox        -> ComboBox<String>
 * journeyDatePicker    -> DatePicker
 * passengerCountTextField -> TextField
 * buyTicketButton      -> Button  -> onAction="#onBuyTicket"
 * cancelButton         -> Button  -> onAction="#onCancel"
 * confirmationLabel    -> Label
 * ticketIdLabel        -> Label
 * ticketRouteLabel     -> Label
 * ticketDateLabel      -> Label
 * ticketSeatLabel      -> Label
 * =============================================================
 */
public class BuyTicketController {
    @FXML
    private ComboBox<String> routeComboBox;
    @FXML
    private DatePicker journeyDatePicker;
    @FXML
    private TextField passengerCountTextField;
    @FXML
    private Label confirmationLabel;
    @FXML
    private Label ticketIdLabel;
    @FXML
    private Label ticketRouteLabel;
    @FXML
    private Label ticketDateLabel;
    @FXML
    private Label ticketSeatLabel;
    @FXML

    public void initialize() {
        routeComboBox.setItems(FXCollections.observableArrayList(
                "DHK-BAR", "DHK-CHT", "BAR-CHT", "DHK-KHULNA"
        ));
        confirmationLabel.setText("");
        ticketIdLabel.setText("");
        ticketRouteLabel.setText("");
        ticketDateLabel.setText("");
        ticketSeatLabel.setText("");
    }

    @FXML
    public void onBuyTicket() {
        String route = routeComboBox.getValue();
        String date = (journeyDatePicker.getValue() != null) ? journeyDatePicker.getValue().toString() : "";
        String countStr = passengerCountTextField.getText();

        // VL Event-4: Validate travel information
        if (route == null || route.isEmpty()) {
            confirmationLabel.setText("Error: Please select a route.");
            confirmationLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        if (date == null || date.isEmpty()) {
            confirmationLabel.setText("Error: Please select a journey date.");
            confirmationLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        if (countStr == null || countStr.isEmpty() || !countStr.matches("\\d+")) {
            confirmationLabel.setText("Error: Please enter valid passenger count.");
            confirmationLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        int passengerCount = Integer.parseInt(countStr);
        if (passengerCount <= 0) {
            confirmationLabel.setText("Error: Passenger count must be at least 1.");
            confirmationLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // VR Event-5: Verify seat availability (simulated)
        // DP Event-6,7: Process and generate ticket (simulated)
        int generatedTicketId = (int)(Math.random() * 90000) + 10000;
        String seatNo = "A" + ((int)(Math.random() * 30) + 1);

        // OP Event-8: Display ticket confirmation
        confirmationLabel.setText("Ticket purchased successfully!");
        confirmationLabel.setStyle("-fx-text-fill: green;");
        ticketIdLabel.setText(String.valueOf(generatedTicketId));
        ticketRouteLabel.setText(route);
        ticketDateLabel.setText(date);
        ticketSeatLabel.setText(seatNo + " (x" + passengerCount + ")");
    }

    @FXML
    public void onCancel() {
        routeComboBox.setValue(null);
        journeyDatePicker.setValue(null);
        passengerCountTextField.setText("");
        confirmationLabel.setText("");
        ticketIdLabel.setText("");
        ticketRouteLabel.setText("");
        ticketDateLabel.setText("");
        ticketSeatLabel.setText("");
    }
}
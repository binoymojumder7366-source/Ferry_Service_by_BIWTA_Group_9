package com.example.ferry_service_by_biwta_group_9;


import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

/*
 * ==================== FXML fx:id Reference ====================
 * routeComboBox        -> ComboBox<String>
 * travelDatePicker     -> DatePicker
 * checkButton          -> Button  -> onAction="#onCheckAvailability"
 * availabilityLabel    -> Label
 * seatCountLabel       -> Label
 * seatNumbersLabel     -> Label
 * =============================================================
 */
public class SeatAvailabilityController {

    @FXML private ComboBox<String> routeComboBox;
    @FXML private DatePicker travelDatePicker;
    @FXML private Label availabilityLabel;
    @FXML private Label seatCountLabel;
    @FXML private Label seatNumbersLabel;

    public void initialize() {
        routeComboBox.setItems(FXCollections.observableArrayList(
                "DHK-BAR", "DHK-CHT", "BAR-CHT", "DHK-KHULNA"
        ));
        availabilityLabel.setText("");
        seatCountLabel.setText("Available Seats: ---");
        seatNumbersLabel.setText("Seat Numbers: ---");
    }

    @FXML
    public void onCheckAvailability() {
        String route = routeComboBox.getValue();
        String date = (travelDatePicker.getValue() != null) ? travelDatePicker.getValue().toString() : "";

        // VL Event-4: Validate search information
        if (route == null || route.isEmpty()) {
            availabilityLabel.setText("Error: Please select a route.");
            availabilityLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        if (date == null || date.isEmpty()) {
            availabilityLabel.setText("Error: Please select a travel date.");
            availabilityLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // DP Event-5,6: Retrieve seat data and calculate available seats (simulated)
        int totalSeats = 120;
        int bookedSeats = 78;
        int available = totalSeats - bookedSeats;
        String seatNumbers = "A1, A2, A3, A5, B1, B2, B4, C1, C3, C5, D1, D2";

        // OP Event-7,8: Display availability and highlight seats
        availabilityLabel.setText("Seat availability for " + route + " on " + date);
        availabilityLabel.setStyle("-fx-text-fill: green;");
        seatCountLabel.setText("Available Seats: " + available + " / " + totalSeats);
        seatNumbersLabel.setText("Seat Numbers: " + seatNumbers);
    }
}
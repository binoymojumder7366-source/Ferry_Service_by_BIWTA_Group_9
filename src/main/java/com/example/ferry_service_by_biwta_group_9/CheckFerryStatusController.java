package com.example.ferry_service_by_biwta_group_9;


import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

public class CheckFerryStatusController {

    @FXML private ComboBox<String> ferryComboBox;
    @FXML private Label locationLabel;
    @FXML private Label operationalStatusLabel;
    @FXML private Label departureTimeLabel;
    @FXML private Label arrivalTimeLabel;
    @FXML private Label statusErrorLabel;

    public void initialize() {
        ferryComboBox.setItems(FXCollections.observableArrayList(
                "MV Bangla", "MV Surma", "MV Meghna", "MV Padma"
        ));
        locationLabel.setText("Current Location: ---");
        operationalStatusLabel.setText("Operational Status: ---");
        departureTimeLabel.setText("Departure Time: ---");
        arrivalTimeLabel.setText("Arrival Time: ---");
        statusErrorLabel.setText("");
    }

    @FXML
    public void onCheckStatus() {
        String ferry = ferryComboBox.getValue();

        if (ferry == null || ferry.isEmpty()) {
            statusErrorLabel.setText("Error: Please select a ferry.");
            statusErrorLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        statusErrorLabel.setText("Status loaded for: " + ferry);
        statusErrorLabel.setStyle("-fx-text-fill: green;");
        locationLabel.setText("Current Location: Chandpur (23.0N, 90.5E)");
        operationalStatusLabel.setText("Operational Status: Active - On Schedule");
        departureTimeLabel.setText("Departure Time: 08:00 AM");
        arrivalTimeLabel.setText("Arrival Time: 02:00 PM");
    }
}
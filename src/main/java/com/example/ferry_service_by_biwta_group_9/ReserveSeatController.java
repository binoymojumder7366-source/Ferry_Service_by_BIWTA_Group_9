package com.example.ferry_service_by_biwta_group_9;


import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ReserveSeatController {

    @FXML private TextField passengerNameTextField;
    @FXML private TextField passengerIdTextField;
    @FXML private ComboBox<String> ferryComboBox;
    @FXML private ComboBox<String> routeComboBox;
    @FXML private ComboBox<String> seatComboBox;
    @FXML private Label reservationLabel;

    public void initialize() {
        ferryComboBox.setItems(FXCollections.observableArrayList("MV Bangla", "MV Surma", "MV Meghna", "MV Padma"));
        routeComboBox.setItems(FXCollections.observableArrayList("DHK-BAR", "DHK-CHT", "BAR-CHT", "DHK-KHULNA"));
        seatComboBox.setItems(FXCollections.observableArrayList("A1", "A2", "A3", "A4", "B1", "B2", "B3", "C1", "C2"));
        reservationLabel.setText("");
    }

    @FXML
    public void onConfirmReservation() {
        String name = passengerNameTextField.getText();
        String pId = passengerIdTextField.getText();
        String ferry = ferryComboBox.getValue();
        String route = routeComboBox.getValue();
        String seat = seatComboBox.getValue();

        if (name == null || name.trim().isEmpty() || pId == null || pId.trim().isEmpty()) {
            reservationLabel.setText("Error: Enter passenger details.");
            reservationLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        if (ferry == null || route == null || seat == null) {
            reservationLabel.setText("Error: Please select ferry, route, and seat.");
            reservationLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        reservationLabel.setText("Seat " + seat + " on " + ferry + " reserved for " + name + " (" + route + ")");
        reservationLabel.setStyle("-fx-text-fill: green;");
    }

    @FXML
    public void onCancel() {
        passengerNameTextField.setText("");
        passengerIdTextField.setText("");
        ferryComboBox.setValue(null);
        routeComboBox.setValue(null);
        seatComboBox.setValue(null);
        reservationLabel.setText("");
    }
}
package com.example.ferry_service_by_biwta_group_9;


import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;


public class PassengerInquiryController {

    @FXML private ComboBox<String> inquiryTypeComboBox;
    @FXML private TextField searchKeywordTextField;
    @FXML private Label resultLabel;
    @FXML private Label assistanceLabel;

    public void initialize() {
        inquiryTypeComboBox.setItems(FXCollections.observableArrayList(
                "Schedule", "Ticket", "Ferry Status"
        ));
        resultLabel.setText("");
        assistanceLabel.setText("");
    }

    @FXML
    public void onSearch() {
        String inquiryType = inquiryTypeComboBox.getValue();
        String keyword = searchKeywordTextField.getText();

        if (inquiryType == null || inquiryType.isEmpty()) {
            resultLabel.setText("Error: Please select an inquiry type.");
            resultLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        String response;
        if (inquiryType.equals("Schedule")) {
            response = "Next ferry for DHK-BAR: MV Bangla at 08:00 AM, MV Meghna at 03:00 PM.";
        } else if (inquiryType.equals("Ticket")) {
            response = "Ticket " + keyword + " status: Confirmed. Seat A5, Route DHK-BAR.";
        } else {
            response = "MV Bangla: Active at Chandpur. MV Surma: Delayed by 30 mins.";
        }

        resultLabel.setText(response);
        resultLabel.setStyle("-fx-text-fill: green;");

        assistanceLabel.setText("Do you need any further assistance?");
    }

    @FXML
    public void onNewInquiry() {
        // OP Event-8: Close inquiry session
        inquiryTypeComboBox.setValue(null);
        searchKeywordTextField.setText("");
        resultLabel.setText("");
        assistanceLabel.setText("");
    }
}
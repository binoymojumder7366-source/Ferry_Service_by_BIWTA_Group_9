package com.example.ferry_service_by_biwta_group_9;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class LodgeComplaintController {

    @FXML private TextField subjectTextField;
    @FXML private TextArea detailsTextArea;
    @FXML private Label complaintLabel;
    @FXML private Label complaintIdLabel;

    public void initialize() {
        complaintLabel.setText("");
        complaintIdLabel.setText("");
    }

    @FXML
    public void onSubmitComplaint() {
        String subject = subjectTextField.getText();
        String details = detailsTextArea.getText();

        if (subject == null || subject.trim().isEmpty()) {
            complaintLabel.setText("Error: Please enter complaint subject.");
            complaintLabel.setStyle("-fx-text-fill: red;");
            return;
        }
        if (details == null || details.trim().isEmpty()) {
            complaintLabel.setText("Error: Please enter complaint details.");
            complaintLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        int complaintId = (int)(Math.random() * 9000) + 1000;

        complaintLabel.setText("Complaint submitted successfully!");
        complaintLabel.setStyle("-fx-text-fill: green;");
        complaintIdLabel.setText("Complaint ID: " + complaintId);
        subjectTextField.setText("");
        detailsTextArea.setText("");
    }

    @FXML
    public void onCancel() {
        subjectTextField.setText("");
        detailsTextArea.setText("");
        complaintLabel.setText("");
        complaintIdLabel.setText("");
    }
}
package com.example.ferry_service_by_biwta_group_9;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/*
 * ==================== FXML fx:id Reference ====================
 * subjectTextField     -> TextField
 * detailsTextArea      -> TextArea
 * submitButton         -> Button  -> onAction="#onSubmitComplaint"
 * cancelButton         -> Button  -> onAction="#onCancel"
 * complaintLabel       -> Label
 * complaintIdLabel     -> Label
 * =============================================================
 */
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

        // VL Event-4: Validate complaint information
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

        // VR Event-5: Verify passenger identity (simulated - already logged in)
        // DP Event-6,7: Submit and store complaint (simulated)
        int complaintId = (int)(Math.random() * 9000) + 1000;

        // OP Event-8: Display submission confirmation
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
package com.example.ferry_service_by_biwta_group_9;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class BuyTicketController {

    @javafx.fxml.FXML
    private ComboBox selectrouteComboBox;

    @javafx.fxml.FXML
    private ComboBox selectdateComboBox;

    @javafx.fxml.FXML
    private ComboBox selectferryComboBox;

    @javafx.fxml.FXML
    private ComboBox DeparturetimeComboBox;

    @javafx.fxml.FXML
    private Label fareinformationLable;

    @javafx.fxml.FXML
    private Label seatavailabilityLable;

    @javafx.fxml.FXML
    private TextArea ticketconfirmationTextArea;

    @javafx.fxml.FXML
    public void initialize() {

        selectrouteComboBox.getItems().addAll(
                "Dhaka-Barisal",
                "Dhaka-Chandpur",
                "Dhola-Bhola",
                "Barisal-Chandpur",
                "Dhaka-Khulna"
        );

        selectrouteComboBox.setOnAction(event -> {
            selectdateComboBox.getItems().clear();
            selectdateComboBox.setValue(null);
            selectferryComboBox.getItems().clear();
            selectferryComboBox.setValue(null);
            DeparturetimeComboBox.getItems().clear();
            DeparturetimeComboBox.setValue(null);
            fareinformationLable.setText("Tk. --");
            seatavailabilityLable.setText("--");
            ticketconfirmationTextArea.clear();

            String route = (String) selectrouteComboBox.getValue();
            if (route != null) {
                selectdateComboBox.getItems().addAll(
                        "2026-03-15",
                        "2026-03-16",
                        "2026-03-17"
                );
            }
        });

        selectdateComboBox.setOnAction(event -> {
            selectferryComboBox.getItems().clear();
            selectferryComboBox.setValue(null);
            DeparturetimeComboBox.getItems().clear();
            DeparturetimeComboBox.setValue(null);
            fareinformationLable.setText("Tk. --");
            seatavailabilityLable.setText("--");
            ticketconfirmationTextArea.clear();

            String route = (String) selectrouteComboBox.getValue();
            String date = (String) selectdateComboBox.getValue();
            if (route != null && date != null) {
                selectferryComboBox.getItems().addAll(
                        "MV Banglar Shapla",
                        "MV Rocket Steamer",
                        "MV Oishee"
                );
            }
        });

        selectferryComboBox.setOnAction(event -> {
            DeparturetimeComboBox.getItems().clear();
            DeparturetimeComboBox.setValue(null);
            fareinformationLable.setText("Tk. --");
            seatavailabilityLable.setText("--");
            ticketconfirmationTextArea.clear();

            String route = (String) selectrouteComboBox.getValue();
            String ferry = (String) selectferryComboBox.getValue();
            if (route != null && ferry != null) {
                DeparturetimeComboBox.getItems().addAll(
                        "08:00 AM (Arr: 12:00 PM)",
                        "02:00 PM (Arr: 06:00 PM)"
                );

                if (route.equals("Dhaka-Barisal")) {
                    fareinformationLable.setText("Tk. 350");
                } else if (route.equals("Dhaka-Chandpur")) {
                    fareinformationLable.setText("Tk. 280");
                } else if (route.equals("Dhola-Bhola")) {
                    fareinformationLable.setText("Tk. 500");
                } else if (route.equals("Barisal-Chandpur")) {
                    fareinformationLable.setText("Tk. 220");
                } else if (route.equals("Dhaka-Khulna")) {
                    fareinformationLable.setText("Tk. 800");
                }

                seatavailabilityLable.setText("145");
            }
        });

        DeparturetimeComboBox.setOnAction(event -> {
            seatavailabilityLable.setText("145");
            ticketconfirmationTextArea.clear();
        });
    }

    @javafx.fxml.FXML
    public void perchaseticketButton(ActionEvent actionEvent) {
        String route = (String) selectrouteComboBox.getValue();
        String date = (String) selectdateComboBox.getValue();
        String ferry = (String) selectferryComboBox.getValue();
        String time = (String) DeparturetimeComboBox.getValue();
        String fare = fareinformationLable.getText();

        if (route == null || date == null || ferry == null || time == null) {
            ticketconfirmationTextArea.setText("❌ Please fill all journey details before purchasing!");
            return;
        }

        if (fare.equals("Tk. --")) {
            ticketconfirmationTextArea.setText("❌ Please select a valid route and ferry!");
            return;
        }

        int ticketId = (int) (Math.random() * 9000) + 1000;

        ticketconfirmationTextArea.setText(
                "═════════════════════════════════════════\n" +
                        "     BIWTA FERRY DIGITAL TICKET\n" +
                        "═════════════════════════════════════════\n" +
                        "  Ticket ID  : " + ticketId + "\n" +
                        "  Route      : " + route + "\n" +
                        "  Ferry      : " + ferry + "\n" +
                        "  Date       : " + date + "\n" +
                        "  Departure   : " + time + "\n" +
                        "  Fare       : " + fare + "\n" +
                        "  Status     : Confirmed\n" +
                        "═════════════════════════════════════════\n"
        );

        seatavailabilityLable.setText("144");
    }
}
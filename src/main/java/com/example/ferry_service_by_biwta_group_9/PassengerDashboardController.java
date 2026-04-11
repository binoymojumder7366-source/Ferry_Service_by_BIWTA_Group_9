package com.example.ferry_service_by_biwta_group_9;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PassengerDashboardController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void RequestBoardingPassButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("boarding_pass.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Boarding Pass");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void TravelHistoryButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("travel_history.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Travel History");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void FareChartButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("fare_chart.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Fare Chart");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void BuyFerryTicketButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("buy_ticket.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Buy Ferry Ticket");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void ViewScheduleButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("view_schedule.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - View Schedule");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void SeatAvailabilityButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("seat_availability.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Seat Availability");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void CancelTicketButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("cancel_ticket.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Cancel Ticket");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void LodgeComplaintButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("lodge_complaint.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Lodge Complaint");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }
}
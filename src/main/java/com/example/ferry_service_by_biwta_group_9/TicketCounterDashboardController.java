package com.example.ferry_service_by_biwta_group_9;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class TicketCounterDashboardController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void ReserveSeatButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("reserve_seat.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Reserve Seat");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void PassengerInquirySupportBotton(ActionEvent actionEvent)  throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("passenger_inquiry.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Passenger Inquiry Support");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void IssueTicketButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("issue_ticket.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Issue Ticket");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void CheckFerryStatusButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("check_ferry_status.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Check Ferry Status");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void BoardingListButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("boarding_list.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Boarding List");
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
    public void DailySalesReportButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("daily_sales_report.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Daily Sales Report");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void ModifyTicketButton(ActionEvent actionEvent) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("modify_ticket.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("BIWTA Ferry - Modify Ticket");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            System.out.println("Error: FXML file not found!");
            e.printStackTrace();
        }
    }
}
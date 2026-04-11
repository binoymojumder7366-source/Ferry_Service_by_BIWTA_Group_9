module com.example.ferry_service_by_biwta_group_9 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.ferry_service_by_biwta_group_9 to javafx.fxml;
    exports com.example.ferry_service_by_biwta_group_9;
}
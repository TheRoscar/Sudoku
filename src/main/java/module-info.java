module com.example.demomvc {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.demomvc to javafx.fxml;
    opens com.example.demomvc.controller to javafx.fxml;
    exports com.example.demomvc;
}
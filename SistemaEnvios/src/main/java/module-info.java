module com.example.sistemaenvios {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistemaenvios to javafx.fxml;
    exports com.example.sistemaenvios;
}
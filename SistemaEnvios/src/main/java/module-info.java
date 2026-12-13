module com.example.sistemaenvios {
    requires javafx.controls;
    requires javafx.fxml;

    // Permite utilizar JDBC
    requires java.sql;

    // ALVARO VE SI LOS OPENS TE FUNCIONAN A MI ME LANZA ERROR

    //Los escribistes mal paba

    // Permisos para JavaFX
    //opens com.example.controller to javafx.fxml;

    opens com.example.sistemaenvios to javafx.fxml;
    opens com.example.controller to javafx.fxml;


    //opens com.example.sistemaenvios.model to javafx.base;

    opens com.example.model to javafx.base;

    //exports com.example.controller;
    exports com.example.sistemaenvios;
    exports com.example.controller;


}


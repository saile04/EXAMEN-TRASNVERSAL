package com.example.sistemaenvios;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import java.io.IOException;

public class MainController {
    @FXML private MenuItem menuEnvios, menuClientes, menuSalir;
    @FXML private Button btnIrEnvios, btnIrClientes;

    @FXML
    public void abrirEnvios() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("envio-form-view.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Xpress - Administración de Envíos");
            stage.setScene(new Scene(loader.load()));
            stage.sizeToScene();
            stage.show();
        } catch (IOException e) {
            System.out.println("Error al abrir la ventana de envíos: " + e.getMessage());
        }
    }

    @FXML
    public void abrirClientes() {
    }

    @FXML
    public void salirSistema() {
        System.exit(0);
    }
}
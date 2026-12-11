package com.example.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private MenuItem itemAdministrarEnvios;

    @FXML
    private MenuItem itemCerrarSesion;

    @FXML
    public void initialize() {
        // Asociar las opciones del menú con sus métodos
        itemAdministrarEnvios.setOnAction(event -> abrirEnvios());
        itemCerrarSesion.setOnAction(event -> cerrarSesion());
    }

    private void abrirEnvios() {
        try {
            // Cargar la ventana de plantas
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("com/example/sistemaenvios/envio-form-view.fxml")
            );
            Parent root = loader.load();

            // Crear la nueva ventana
            Stage ventana = new Stage();
            ventana.setTitle("Envios Xpress — Administración de Envios");
            ventana.setScene(new Scene(root));

            // Mostrar la ventana
            ventana.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void cerrarSesion() {
        Platform.exit();
    }
}


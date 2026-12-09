package com.example.sistemaenvios;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class EnvioFormController {
    @FXML private TextField txtCodigo, txtRutDestinatario, txtPeso, txtBuscar;
    @FXML private ComboBox<String> cmbTipoEnvio, cmbDestino, cmbServicioModo;
    @FXML private Label lblCostoEstimado;
    @FXML private Button btnCrear, btnAvanzarEstado, btnRastrear, btnEliminar, btnBuscar;
    @FXML private TableView<?> tblEnvios;
    @FXML private TableColumn<?, ?> colCodigo, colTipo, colRut, colDestino, colServicio, colCosto, colEstado;
}
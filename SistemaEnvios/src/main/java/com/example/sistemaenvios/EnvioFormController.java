package com.example.sistemaenvios;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

public class EnvioFormController {

    @FXML private TextField txtCodigo, txtRutDestinatario, txtPeso, txtBuscar;
    @FXML private ComboBox<String> cmbTipoEnvio, cmbRegion, cmbTipoServicio, cmbPais, cmbModoEnvio;
    @FXML private AnchorPane panelNacional, panelInternacional;
    @FXML private Label lblCostoEstimado;
    @FXML private Button btnCrear, btnAvanzarEstado, btnRastrear, btnEliminar, btnBuscar;
    @FXML private TableView<?> tblEnvios;
    @FXML private TableColumn<?, ?> colCodigo, colTipo, colRut, colDestino, colServicio, colCosto, colEstado;

    @FXML
    public void initialize() {
        cmbTipoEnvio.getItems().addAll("Envío Nacional", "Envío Internacional");

        cmbRegion.getItems().addAll(
                "tusca-chetes", "xi-yan", "tupoto",
                "Puente asalto"
        );
        cmbTipoServicio.getItems().addAll("Estándar", "Exprés");

        cmbPais.getItems().addAll(
                "Argentina", "Perú", "Bolivia", "Chile"
        );
        cmbModoEnvio.getItems().addAll("Aéreo", "Marítimo");
    }

    @FXML
    public void seleccionarTipoEnvio() {
        String seleccion = cmbTipoEnvio.getValue();

        if ("Envío Nacional".equals(seleccion)) {
            panelNacional.setDisable(false);
            panelInternacional.setDisable(true);
            cmbPais.getSelectionModel().clearSelection();
            cmbModoEnvio.getSelectionModel().clearSelection();
        } else if ("Envío Internacional".equals(seleccion)) {
            panelInternacional.setDisable(false);
            panelNacional.setDisable(true);
            cmbRegion.getSelectionModel().clearSelection();
            cmbTipoServicio.getSelectionModel().clearSelection();
        }
    }
}

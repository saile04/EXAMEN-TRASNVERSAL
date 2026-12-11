package com.example.controller;

import com.example.dao.EnvioDAO;
import com.example.model.EnvioInternacional;
import com.example.model.EnvioNacional;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

public class EnvioFormController {

    private final EnvioDAO dao = null;

    @FXML
    private TextField txtCodigo, txtRutDestinatario, txtPeso, txtBuscar;
    @FXML
    private ComboBox<String> cmbTipoEnvio, cmbRegion, cmbTipoServicio, cmbPais, cmbModoEnvio;
    @FXML
    private AnchorPane panelNacional, panelInternacional;
    @FXML
    private Label lblCostoEstimado;
    @FXML
    private Button btnCrear, btnAvanzarEstado, btnRastrear, btnEliminar, btnBuscar, btnModificar, btnLimpiar;
    @FXML
    private TableView<?> tblEnvios;
    @FXML
    private TableColumn<?, ?> colCodigo, colTipo, colRut, colDestino, colServicio, colCosto, colEstado;


    @FXML
    public void initialize() {

        // Cargar ComboBox con los tipos disponibles
        cmbTipoEnvio.getItems().addAll(EnvioNacional.TIPO, EnvioInternacional.TIPO);
        cmbTipoEnvio.valueProperty().addListener((obs, anterior, actual) -> habilitarCamposPorTipo());

        // colEstado;

        // Configurar columnas del TableView
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colDestino.setCellValueFactory(new PropertyValueFactory<>("destino"));
        colServicio.setCellValueFactory(new PropertyValueFactory<>("servicio"));
        // El costo es un cálculo (no un atributo): se muestra con formato $xx.xxx
        colCosto.setCellValueFactory(c ->
                new SimpleStringProperty(formatearPesos(c.getValue().calcularPrecioVenta())));
        tblEnvios.setPlaceholder(new Label("No hay envios para mostrar."));

        // Al seleccionar una fila, sus datos pasan al formulario
        tblEnvios.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                mostrarEnFormulario(actual);
            }
        });

        // Asignar metodo a los botones
        btnCrear.setOnAction(event -> guardarPlanta());
        btnAvanzarEstado.setOnAction(event -> modificarPlanta());
        btnRastrear.setOnAction(event -> eliminarEnvio());
        btnLimpiar.setOnAction(event -> {
            limpiarCampos();
            mostrarInfo("Formulario listo para registrar una nueva planta.");
        });

        limpiarCampos();
        // Cargar plantas desde la base de datos
        listarEnvios();

    }

    @FXML
    public void seleccionarTipoEnvio() {
        String seleccion = cmbTipoEnvio.getValue();

        if ("EnvioNacional".equals(seleccion)) {
            panelNacional.setDisable(false);
            panelInternacional.setDisable(true);
            cmbPais.getSelectionModel().clearSelection();
            cmbModoEnvio.getSelectionModel().clearSelection();
        } else if ("EnvioInternacional".equals(seleccion)) {
            panelInternacional.setDisable(false);
            panelNacional.setDisable(true);
            cmbRegion.getSelectionModel().clearSelection();
            cmbTipoServicio.getSelectionModel().clearSelection();
        }
    }

    @FXML
    public void modificarEnvio() {
        // para modificar
    }

    @FXML
    public void limpiarCampos() {
        txtCodigo.clear();
        txtRutDestinatario.clear();
        txtPeso.clear();
        txtBuscar.clear();
        lblCostoEstimado.setText("Costo: $0");
        cmbTipoEnvio.getSelectionModel().clearSelection();
        cmbRegion.getSelectionModel().clearSelection();
        cmbTipoServicio.getSelectionModel().clearSelection();
        cmbPais.getSelectionModel().clearSelection();
        cmbModoEnvio.getSelectionModel().clearSelection();
        panelNacional.setDisable(true);
        panelInternacional.setDisable(true);
    }
}

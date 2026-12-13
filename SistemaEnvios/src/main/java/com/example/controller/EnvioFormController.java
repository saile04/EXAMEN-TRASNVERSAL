package com.example.controller;

import com.example.bbdd.PersistenciaException;
import com.example.dao.EnvioDAO;
import com.example.dao.EnvioDAOImpl;
import com.example.model.Envio;
import com.example.model.EnvioInternacional;
import com.example.model.EnvioNacional;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Optional;

public class EnvioFormController {

    private final EnvioDAO dao = new EnvioDAOImpl();
    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML
    private TextField txtCodigo, txtRutDestinatario, txtPeso, txtBuscar, txtRegion, txtPais;
    @FXML
    private ComboBox<String> cmbTipoEnvio;
    @FXML
    private ComboBox<String> cmbTipoServicio, cmbModoEnvio;
    @FXML
    private AnchorPane panelNacional, panelInternacional;
    @FXML
    private Label lblCostoEstimado, lblMensaje;
    @FXML
    private Button btnCrear, btnAvanzarEstado, btnRastrear, btnEliminar, btnBuscar, btnModificar, btnLimpiar;
    @FXML
    private TableView<Envio> tblEnvios;
    @FXML
    private TableColumn<Envio, String> colCodigo, colTipo, colRut, colDestino, colServicio, colCosto, colEstado;


    @FXML
    public void initialize() {

        // Cargar ComboBox con los tipos disponibles
        cmbTipoEnvio.getItems().addAll(EnvioNacional.TIPO, EnvioInternacional.TIPO);
        cmbTipoEnvio.valueProperty().addListener((obs, anterior, actual) -> habilitarCamposPorTipo());
        cmbTipoServicio.getItems().addAll("Estándar", "Exprés");
        cmbModoEnvio.getItems().addAll("Aéreo", "Marítimo");

        // colEstado;

        // Configurar columnas del TableView
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colRut.setCellValueFactory(new PropertyValueFactory<>("destinatario"));
        colDestino.setCellValueFactory(new PropertyValueFactory<>("destino"));
        colServicio.setCellValueFactory(new PropertyValueFactory<>("servicio"));
        // El costo es un cálculo (no un atributo): se muestra con formato $xx.xxx
        colCosto.setCellValueFactory(c ->
                new SimpleStringProperty(formatearPesos(c.getValue().calcularcosto())));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tblEnvios.setPlaceholder(new Label("No hay envios para mostrar."));

        // Al seleccionar una fila, sus datos pasan al formulario
        tblEnvios.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                mostrarEnFormulario(actual);
            }
        });

        // Asignar metodo a los botones
        btnCrear.setOnAction(event -> guardarEnvio());
        btnAvanzarEstado.setOnAction(event -> avanzarEstado());
        btnEliminar.setOnAction(event -> eliminarEnvio());
        btnModificar.setOnAction(event -> modificarEnvio());
        btnLimpiar.setOnAction(event -> {
            limpiarCampos();
            mostrarInfo("Formulario listo para registrar un nuevo envio.");
        });

        limpiarCampos();
        // Cargar envios desde la base de datos
        listarEnvios();

    }

    // ACCIONES ---------------------------------------------------------------------

    private void guardarEnvio() {
        if (!hayDao()) {
            return;
        }
        if (tblEnvios.getSelectionModel().getSelectedItem() != null) {
            mostrarError("Hay un envío seleccionado: presione LIMPIAR para registrar uno nuevo o EDITAR para guardar cambios.");
            return;
        }
        try {
            Envio envio = crearDesdeFormulario();
            dao.insertar(envio);
            listarEnvios(); // Se actualiza la tabla
            limpiarCampos();
            mostrarExito(describir(envio) + " registrado correctamente.");
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private void eliminarEnvio() {
        if (!hayDao()) {
            return;
        }
        Envio seleccionado = tblEnvios.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un envio de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Desea eliminar " + describir(seleccionado) + "?");
        confirmacion.setContentText("ID: " + seleccionado.getCodigo());
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }

        try {
            dao.eliminar(seleccionado.getCodigo());
            listarEnvios();
            limpiarCampos();
            mostrarExito(describir(seleccionado) + " eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    // ---------------------------------------------------------------- apoyo

    /** Vuelve a leer todas las plantas desde la base de datos y las muestra en la tabla. */
    private void listarEnvios() {
        if (!hayDao()) {
            tblEnvios.getItems().clear();
            return;
        }
        try {
            ObservableList<Envio> lista = FXCollections.observableArrayList(dao.obtenerTodos());
            tblEnvios.setItems(lista);
        } catch (PersistenciaException e) {
            tblEnvios.getItems().clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        }
    }

    private boolean hayDao() {
        if (dao == null) {
            mostrarError("Aún no hay una implementación de EnvioDAO asignada en EnvioFormController.");
            return false;
        }
        return true;
    }

    private Envio crearDesdeFormulario() {
        String tipo = cmbTipoEnvio.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Seleccione el tipo de envío.");
        }
        String codigo = txtCodigo.getText();
        String destinatario = txtRutDestinatario.getText();
        double peso = leerDecimal(txtPeso.getText(), "Peso debe ser un número (use punto o coma decimal).");

        if (EnvioNacional.TIPO.equals(tipo)) {
            boolean esExpres = "Exprés".equals(cmbTipoServicio.getValue());
            return new EnvioNacional(txtRegion.getText(), esExpres, codigo, destinatario, peso);
        }
        boolean esAereo = "Aéreo".equals(cmbModoEnvio.getValue());
        return new EnvioInternacional(txtPais.getText(), esAereo, codigo, destinatario, peso);
    }

    private void mostrarEnFormulario(Envio envio) {
        cmbTipoEnvio.setValue(envio.getTipo());
        cmbTipoEnvio.setDisable(true); // el tipo no se cambia al editar
        txtCodigo.setText(envio.getCodigo());
        txtRutDestinatario.setText(envio.getDestinatario());
        txtPeso.setText(String.valueOf(envio.getPeso()));
        if (envio instanceof EnvioNacional envioNacional) {
            txtRegion.setText(envioNacional.getRegionDestino());
            cmbTipoServicio.setValue(envioNacional.getTipoServicio() ? "Exprés" : "Estándar");
        } else if (envio instanceof EnvioInternacional envioInternacional) {
            txtPais.setText(envioInternacional.getPaisDestino());
            cmbModoEnvio.setValue(envioInternacional.getModoEnvio() ? "Aéreo" : "Marítimo");
        }
        mostrarInfo("Editando " + describir(envio) + ". Modifique los datos y presione EDITAR.");
    }

    private void habilitarCamposPorTipo() {
        String seleccion = cmbTipoEnvio.getValue();

        if (EnvioNacional.TIPO.equals(seleccion)) {
            panelNacional.setDisable(false);
            panelInternacional.setDisable(true);
            txtRegion.setDisable(false);
            cmbModoEnvio.getSelectionModel().clearSelection();
        } else if (EnvioInternacional.TIPO.equals(seleccion)) {
            panelInternacional.setDisable(false);
            panelNacional.setDisable(true);
            txtPais.setDisable(false);
            cmbTipoServicio.getSelectionModel().clearSelection();
        }
    }

    public void limpiarCampos() {
        txtCodigo.clear();
        txtRutDestinatario.clear();
        txtPeso.clear();
        txtBuscar.clear();
        lblCostoEstimado.setText("Costo: $0");
        cmbTipoEnvio.getSelectionModel().clearSelection();
        cmbTipoEnvio.setDisable(false);
        txtRegion.clear();
        cmbTipoServicio.getSelectionModel().clearSelection();
        txtPais.clear();
        cmbModoEnvio.getSelectionModel().clearSelection();
        panelNacional.setDisable(true);
        panelInternacional.setDisable(true);
    }

    private double leerDecimal(String texto, String mensajeError) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private String describir(Envio envio) {
        return envio.getCodigo() + " (" + envio.getTipo() + ")";
    }

    private String formatearPesos(double valor) {
        return String.format(LOCALE_CL, "$%,.0f", valor);
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }


    // metodo para modificar un envio
    public void modificarEnvio() {

        try {
            String tipoEnvio = cmbTipoEnvio.getValue();
            String codigo = txtCodigo.getText().trim();
            String rutCliente = txtRutDestinatario.getText().trim();
            String pesoEnvio = txtPeso.getText().trim();

            // validacion de datos
            if (tipoEnvio == null || codigo.isEmpty() || rutCliente.isEmpty() || pesoEnvio.isEmpty()) {
                mostrarError("Debe completar todos los datos sobre envío!!");
                return;
            }

            double peso = Double.parseDouble(pesoEnvio);
            if (peso <= 0) {
                mostrarError("El peso debe ser un valor positivo.");
                return;
            }
            if (peso > 500) {
                mostrarError("El peso no puede exceder los 500kg.");
                return;
            }

            // verificar que el envio exista y no este Entregado (Regla R1)
            Envio envioActual = tblEnvios.getSelectionModel().getSelectedItem();
            if (envioActual != null && "Entregado".equals(envioActual.getEstado())) {
                mostrarError("No se puede modificar un envío que ya alcanzó el estado Entregado.");
                return;
            }

            Envio envioModificado = null;

            if (EnvioNacional.TIPO.equals(tipoEnvio)) {
                String region = txtRegion.getText().trim();
                String tipoServicio = cmbTipoServicio.getValue();

                if (region.isEmpty()) {
                    mostrarError("La Región de Destino no puede estar vacía ni contener sólo espacios.");
                    return;
                }
                if (tipoServicio == null) {
                    mostrarError("Debe seleccionar un tipo de servicio.");
                    return;
                }

                boolean esExpres = "Exprés".equalsIgnoreCase(String.valueOf(tipoServicio));
                envioModificado = new EnvioNacional(region, esExpres, codigo, rutCliente, peso);

            } else if (EnvioInternacional.TIPO.equals(tipoEnvio)) {
                String pais = txtPais.getText().trim();
                String modoEnvio = cmbModoEnvio.getValue();

                if (pais.isEmpty()) {
                    mostrarError("El País de Destino no puede estar vacío ni contener sólo espacios.");
                    return;
                }
                if (modoEnvio == null) {
                    mostrarError("Debe seleccionar un modo de envío.");
                    return;
                }

                boolean esAereo = "Aéreo".equalsIgnoreCase(modoEnvio);
                envioModificado = new EnvioInternacional(pais, esAereo, codigo, rutCliente, peso);
            }

            // invocar el metodo actualizar del dao
            dao.actualizar(envioModificado);

            mostrarExito("Envío modificado exitosamente!");
            limpiarCampos();
            listarEnvios();



        } catch (NumberFormatException e) {
            mostrarError("El peso debe ser un valor numérico válido.");
        } catch (Exception e) {
            mostrarError("Error: " + e.getMessage());
        }
    }

    // metodo para avanzar estado de un envio
    @FXML
    public void avanzarEstado() {
        try {
            Envio seleccionado = tblEnvios.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                mostrarError("Debe seleccionar un envío de la tabla para avanzar el estado.");
                return;
            }

            String estadoActual = seleccionado.getEstado();
            String siguienteEstado = null;

            if ("Registrado".equalsIgnoreCase(estadoActual)) {
                siguienteEstado = "En preparación";
            } else if ("En preparación".equalsIgnoreCase(estadoActual)) {
                siguienteEstado = "Enviado";
            } else if ("Enviado".equalsIgnoreCase(estadoActual)) {
                siguienteEstado = "Entregado";
            } else if ("Entregado".equalsIgnoreCase(estadoActual)) {
                mostrarError("El envío ya alcanzó el estado final (Entregado) y no puede avanzar más.");
                return;
            } else {
                // si esta nulo o sin estdo imicial
                siguienteEstado = "En preparación";
            }

            // Actualizar estado y guardar en el dao
            seleccionado.setEstado(siguienteEstado);
            dao.actualizar(seleccionado);

            mostrarExito("Estado actualizado exitosamente a: " + siguienteEstado);
            limpiarCampos();
            listarEnvios();

        } catch (Exception e) {
            mostrarError("Error al avanzar estado: " + e.getMessage());
        }
    }

}

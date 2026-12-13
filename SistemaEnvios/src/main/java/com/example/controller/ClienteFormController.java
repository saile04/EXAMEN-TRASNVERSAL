package com.example.controller;

import com.example.bbdd.PersistenciaException;
import com.example.dao.ClienteDAO;
import com.example.dao.ClienteDAOImpl;
import com.example.model.Cliente;
import com.example.model.Envio;
import com.example.model.EnvioInternacional;
import com.example.model.EnvioNacional;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Locale;
import java.util.Optional;

public class ClienteFormController {

    private final ClienteDAO dao = new ClienteDAOImpl();
    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML
    private TextField txtRut, txtNombre, txtApellido, txtBuscar;
    @FXML
    private Label lblCantidadEnvios, lblMensaje;
    @FXML
    private Button btnCrear, btnVerEnvios, btnEliminar, btnBuscar, btnModificar, btnLimpiar;

    // Tabla principal: Clientes Registrados
    @FXML
    private TableView<Cliente> tblClientes;
    @FXML
    private TableColumn<Cliente, String> colRut, colNombre, colApellido;
    @FXML
    private TableColumn<Cliente, Integer> colCantidadEnvios;

    // Tabla secundaria: Envíos Asociados al Cliente seleccionado (Máx. 5 - Regla R2)
    @FXML
    private TableView<Envio> tblEnviosAsociados;
    @FXML
    private TableColumn<Envio, String> colEnvioCodigo, colEnvioTipo, colEnvioDestino, colEnvioCosto, colEnvioEstado;
    @FXML
    private TableColumn<Envio, Double> colEnvioPeso;

    @FXML
    public void initialize() {
        // Configurar columnas de la tabla de Clientes
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colCantidadEnvios.setCellValueFactory(c ->
                new SimpleIntegerProperty(c.getValue().getEnviosAsociados().size()).asObject());
        tblClientes.setPlaceholder(new Label("No hay clientes registrados."));

        // Configurar columnas de la tabla de Envíos Asociados
        colEnvioCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colEnvioTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colEnvioDestino.setCellValueFactory(new PropertyValueFactory<>("destino"));
        colEnvioPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));
        colEnvioCosto.setCellValueFactory(c ->
                new SimpleStringProperty(formatearPesos(c.getValue().calcularcosto())));
        colEnvioEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tblEnviosAsociados.setPlaceholder(new Label("Seleccione un cliente para ver sus envíos asociados."));

        tblClientes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                mostrarEnFormulario(actual);
            }
        });

        // Asignar eventos a los botones
        btnCrear.setOnAction(event -> guardarCliente());
        btnModificar.setOnAction(event -> modificarCliente());
        btnEliminar.setOnAction(event -> eliminarCliente());
        btnBuscar.setOnAction(event -> buscarCliente());
        btnVerEnvios.setOnAction(event -> verEnviosCliente());
        btnLimpiar.setOnAction(event -> {
            limpiarCampos();
            mostrarInfo("Formulario listo para registrar un nuevo cliente.");
        });

        limpiarCampos();
        listarClientes();
    }

    // ACCIONES

    private void guardarCliente() {
        if (!hayDao()) {
            return;
        }
        if (tblClientes.getSelectionModel().getSelectedItem() != null) {
            mostrarError("Hay un cliente seleccionado.");
            return;
        }

        try {
            String rut = txtRut.getText() != null ? txtRut.getText().trim().toUpperCase() : "";
            String nombre = txtNombre.getText() != null ? txtNombre.getText().trim() : "";
            String apellido = txtApellido.getText() != null ? txtApellido.getText().trim() : "";

            validarDatosCliente(rut, nombre, apellido);

            if (dao.buscarPorRut(rut) != null) {
                mostrarError("Ya existe un cliente registrado con el rut " + rut + ".");
                return;
            }

            Cliente nuevoCliente = new Cliente(rut, nombre, apellido);
            dao.insertar(nuevoCliente);

            listarClientes();
            limpiarCampos();
            mostrarExito("Cliente " + nombre + " " + apellido + " registrado correctamente.");
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    public void modificarCliente() {
        if (!hayDao()) {
            return;
        }
        Cliente seleccionado = tblClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un cliente de la tabla para modificar.");
            return;
        }

        try {
            String rutOriginal = seleccionado.getRut();
            String nombre = txtNombre.getText() != null ? txtNombre.getText().trim() : "";
            String apellido = txtApellido.getText() != null ? txtApellido.getText().trim() : "";

            validarDatosCliente(rutOriginal, nombre, apellido);

            if (rutOriginal)

            seleccionado.setNombre(nombre);
            seleccionado.setApellido(apellido);

            dao.actualizar(seleccionado);

            listarClientes();
            limpiarCampos();
            mostrarExito("Cliente con rut " + rutOriginal + " modificado correctamente.");
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private void eliminarCliente() {
        if (!hayDao()) {
            return;
        }
        Cliente seleccionado = tblClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un cliente de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Desea eliminar al cliente " + seleccionado.getNombre() + " " + seleccionado.getApellido() + "?");
        confirmacion.setContentText("RUT: " + seleccionado.getRut());
        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isEmpty() || respuesta.get() != ButtonType.OK) {
            return;
        }

        try {
            dao.eliminar(seleccionado.getRut());
            listarClientes();
            limpiarCampos();
            mostrarExito("Cliente eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private void buscarCliente() {
        if (!hayDao()) {
            return;
        }
        String rutBuscado = txtBuscar.getText() != null ? txtBuscar.getText().trim().toUpperCase() : "";
        if (rutBuscado.isEmpty()) {
            mostrarError("Ingrese un rut para realizar la búsqueda.");
            return;
        }

        try {
            Cliente encontrado = dao.buscarPorRut(rutBuscado);
            if (encontrado == null) {
                mostrarError("No se encontró ningún cliente con el rut " + rutBuscado + ".");
                return;
            }
            tblClientes.getSelectionModel().select(encontrado);
            mostrarEnFormulario(encontrado);
            mostrarExito("Cliente encontrado: " + encontrado.getNombre() + " " + encontrado.getApellido());
        } catch (PersistenciaException e) {
            mostrarError("Error al buscar cliente: " + e.getMessage());
        }
    }

    private void verEnviosCliente() {
        Cliente seleccionado = tblClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un cliente de la tabla para ver sus envíos asociados.");
            return;
        }
        cargarEnviosAsociados(seleccionado);
        int cantidad = seleccionado.getEnviosAsociados().size();
        if (cantidad >= 5) {
            mostrarInfo("Solicitud de envío rechazada, el cliente con el rut “" + seleccionado.getRut() + "” ya cuenta con 5 envíos asociados.");
        } else {
            mostrarInfo("El cliente tiene " + cantidad + " de 5 envíos asociados.");
        }
    }

    // APOYO Y VALIDACIONES

    private void listarClientes() {
        if (!hayDao()) {
            tblClientes.getItems().clear();
            return;
        }
        try {
            ObservableList<Cliente> lista = FXCollections.observableArrayList(dao.obtenerTodos());
            tblClientes.setItems(lista);
        } catch (PersistenciaException e) {
            tblClientes.getItems().clear();
            mostrarError("Error al leer la información de clientes: " + e.getMessage());
        }
    }

    private boolean hayDao() {
        if (dao == null) {
            mostrarError("Aún no hay una implementación de ClienteDao asignada en EnvioFormController.");
            return false;
        }
        return true;
    }

    private void mostrarEnFormulario(Cliente cliente) {
        txtRut.setText(cliente.getRut());
        txtRut.setDisable(true); // el tipo no se cambia al editar
        txtNombre.setText(cliente.getNombre());
        txtApellido.setText(cliente.getApellido());
        mostrarInfo("Editando " + describir(cliente) + ". Modifique los datos y presione EDITAR.");
    }

    public void limpiarCampos() {
        txtRut.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtBuscar.clear();
    }

    private double leerDecimal(String texto, String mensajeError) {
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private String describir(Cliente cliente) {
        return cliente.getRut() + " (" + cliente.getEnviosAsociados() + ")";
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


}
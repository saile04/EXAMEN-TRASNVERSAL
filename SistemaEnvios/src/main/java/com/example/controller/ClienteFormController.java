package com.example.controller;

import com.example.bbdd.PersistenciaException;
import com.example.dao.ClienteDAO;
import com.example.dao.ClienteDAOImpl;
import com.example.dao.EnvioDAO;
import com.example.dao.EnvioDAOImpl;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class ClienteFormController {

    private final ClienteDAO dao = new ClienteDAOImpl();
    private final EnvioDAO envioDao = new EnvioDAOImpl();
    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    @FXML
    private TextField txtRut, txtNombre, txtApellido, txtBuscar;
    @FXML
    private Label lblCantidadEnvios, lblMensaje;
    @FXML
    private Button btnCrear, btnVerEnvios, btnEliminar, btnBuscar, btnModificar, btnLimpiar;
    @FXML
    private TableView<Cliente> tblClientes;
    @FXML
    private TableColumn<Cliente, String> colRut, colNombre, colApellido;
    @FXML
    private TableColumn<Cliente, Integer> colCantidadEnvios;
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
        colEnvioDestino.setCellValueFactory(c -> {
            Envio e = c.getValue();
            if (e instanceof EnvioNacional nac) {
                return new SimpleStringProperty(nac.getRegionDestino());
            } else if (e instanceof EnvioInternacional inter) {
                return new SimpleStringProperty(inter.getPaisDestino());
            }
            return new SimpleStringProperty("");
        });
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
            listarClientes();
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
            mostrarError("Hay un cliente seleccionado: presione LIMPIAR para registrar uno nuevo o MODIFICAR.");
            return;
        }

        try {
            String rut = txtRut.getText() != null ? txtRut.getText().trim().toUpperCase() : "";
            String nombre = txtNombre.getText() != null ? txtNombre.getText().trim() : "";
            String apellido = txtApellido.getText() != null ? txtApellido.getText().trim() : "";

            validarDatosCliente(rut, nombre, apellido);

            if (dao.buscarPorRut(rut) != null) {
                mostrarError("Ya existe un cliente registrado con el RUT " + rut + ".");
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

            seleccionado.setNombre(nombre);
            seleccionado.setApellido(apellido);

            dao.actualizar(seleccionado);

            listarClientes();
            limpiarCampos();
            mostrarExito("Cliente con RUT " + rutOriginal + " modificado correctamente.");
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

        // Verificar si tiene envíos asociados antes de eliminar (Regla R1 / integridad referencial)
        if (!seleccionado.getEnviosAsociados().isEmpty()) {
            mostrarError("No se puede eliminar el cliente porque tiene "
                    + seleccionado.getEnviosAsociados().size() + " envío(s) asociado(s).");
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
            listarClientes();
            mostrarInfo("Mostrando todos los clientes registrados.");
            return;
        }

        try {
            Cliente encontrado = dao.buscarPorRut(rutBuscado);
            if (encontrado == null) {
                mostrarError("No se encontró ningún cliente con el RUT " + rutBuscado + ".");
                return;
            }
            cargarEnviosDesdeBD(encontrado);

            // Seleccionar en la tabla si existe
            for (Cliente c : tblClientes.getItems()) {
                if (c.getRut().equalsIgnoreCase(encontrado.getRut())) {
                    tblClientes.getSelectionModel().select(c);
                    break;
                }
            }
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
        try {
            cargarEnviosDesdeBD(seleccionado);
            cargarEnviosAsociados(seleccionado);
            int cantidad = seleccionado.getEnviosAsociados().size();
            lblCantidadEnvios.setText("Envíos asociados: " + cantidad + " / 5");

            if (cantidad >= 5) {
                mostrarInfo("Solicitud de envío rechazada, el cliente con el RUT \"" + seleccionado.getRut() + "\" ya cuenta con 5 envíos asociados.");
            } else {
                mostrarInfo("El cliente tiene " + cantidad + " de 5 envíos asociados.");
            }
        } catch (PersistenciaException e) {
            mostrarError("Error al cargar envíos del cliente: " + e.getMessage());
        }
    }

    // Apoyo y validaciones
    private void listarClientes() {
        if (!hayDao()) {
            tblClientes.getItems().clear();
            return;
        }
        try {
            List<Cliente> clientes = dao.obtenerTodos();
            List<Envio> todosLosEnvios = envioDao.obtenerTodos();

            // Asociar a cada cliente los envíos que tiene registrados en la base de datos
            for (Cliente c : clientes) {
                List<Envio> suyos = new ArrayList<>();
                for (Envio e : todosLosEnvios) {
                    if (e.getDestinatario().equalsIgnoreCase(c.getRut())) {
                        suyos.add(e);
                    }
                }
                c.setEnviosAsociados(suyos);
            }

            ObservableList<Cliente> lista = FXCollections.observableArrayList(clientes);
            tblClientes.setItems(lista);
        } catch (PersistenciaException e) {
            tblClientes.getItems().clear();
            mostrarError("Error al leer la información de clientes: " + e.getMessage());
        }
    }

    private void cargarEnviosDesdeBD(Cliente cliente) throws PersistenciaException {
        List<Envio> suyos = new ArrayList<>();
        for (Envio e : envioDao.obtenerTodos()) {
            if (e.getDestinatario().equalsIgnoreCase(cliente.getRut())) {
                suyos.add(e);
            }
        }
        cliente.setEnviosAsociados(suyos);
    }

    private boolean hayDao() {
        if (dao == null) {
            mostrarError("Aún no hay una implementación de ClienteDAO asignada en ClienteFormController.");
            return false;
        }
        return true;
    }

    private void validarDatosCliente(String rut, String nombre, String apellido) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío ni contener sólo espacios.");
        }
        if (!esRutValido(rut)) {
            throw new IllegalArgumentException("RUT inválido. Formato esperado: 12345678-9 o 12345678-K.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío ni contener sólo espacios.");
        }
        if (apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido del cliente no puede estar vacío ni contener sólo espacios.");
        }
    }

    private boolean esRutValido(String rut) {
        if (rut == null) {
            return false;
        }
        rut = rut.trim();
        if (!rut.contains("-")) {
            return false;
        }
        String[] partes = rut.split("-");
        if (partes.length != 2) {
            return false;
        }
        String numero = partes[0];
        String dv = partes[1];

        if (numero.length() < 7 || numero.length() > 8) {
            return false;
        }
        try {
            Integer.parseInt(numero);
        } catch (NumberFormatException e) {
            return false;
        }

        if (dv.length() != 1) {
            return false;
        }
        if (dv.equalsIgnoreCase("K")) {
            return true;
        }
        try {
            Integer.parseInt(dv);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void mostrarEnFormulario(Cliente cliente) {
        txtRut.setText(cliente.getRut());
        txtRut.setDisable(true); // el RUT no se cambia al editar
        txtNombre.setText(cliente.getNombre());
        txtApellido.setText(cliente.getApellido());

        int totalEnvios = cliente.getEnviosAsociados().size();
        lblCantidadEnvios.setText("Envíos asociados: " + totalEnvios + " / 5");
        cargarEnviosAsociados(cliente);

        mostrarInfo("Editando " + describir(cliente) + ". Modifique los datos y presione MODIFICAR.");
    }

    private void cargarEnviosAsociados(Cliente cliente) {
        ObservableList<Envio> envios = FXCollections.observableArrayList(cliente.getEnviosAsociados());
        tblEnviosAsociados.setItems(envios);
    }

    @FXML
    public void limpiarCampos() {
        txtRut.clear();
        txtRut.setDisable(false); // Vuelve a habilitar el RUT para registrar un cliente nuevo
        txtNombre.clear();
        txtApellido.clear();
        txtBuscar.clear();
        lblCantidadEnvios.setText("Envíos asociados: 0 / 5");
        tblClientes.getSelectionModel().clearSelection();
        tblEnviosAsociados.getItems().clear();
    }

    private String describir(Cliente cliente) {
        return cliente.getRut() + " - " + cliente.getNombre() + " " + cliente.getApellido()
                + " (" + cliente.getEnviosAsociados().size() + "/5 envíos)";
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
package com.example.bbdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/sistemaenvios";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private ConexionBD() {
        // Clase de utilidad: no necesita instancias.
    }

    /**
     * Entrega una conexión abierta a la base de datos.
     * Quien la utiliza debe cerrarla (se recomienda try-with-resources).
     *
     * @throws SQLException si no es posible conectarse.
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}

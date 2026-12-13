package com.example.dao;

import com.example.bbdd.ConexionBD;
import com.example.bbdd.PersistenciaException;
import com.example.model.Envio;
import com.example.model.EnvioInternacional;
import com.example.model.EnvioNacional;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnvioDAOImpl implements EnvioDAO {

    // Valores de la tabla tipo_planta (datos iniciales del script)
    private static final int TIPO_NACIONAL = 1;
    private static final int TIPO_INTERNACIONAL = 2;

    // Metodo para listar todos los envios
    @Override
    public List<Envio> obtenerTodos() throws PersistenciaException {
        List<Envio> envios = new ArrayList<>();
        String sql = "SELECT codigo, id_tipo, destinatario, estado, peso, regionDestino, tipoServicio, paisDestino, modoEnvio " +
                "FROM envio ORDER BY codigo ";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Envio envio;
                // Según id_tipo se construye el objeto de la clase que corresponde
                if (rs.getInt("id_tipo") == TIPO_NACIONAL) {
                    envio = new EnvioNacional(
                            rs.getString("regionDestino"),
                            rs.getBoolean("tipoServicio"),
                            rs.getString("codigo"),
                            rs.getString("destinatario"),
                            rs.getDouble("peso")
                    );
                } else {
                    envio = new EnvioInternacional(
                            rs.getString("paisDestino"),
                            rs.getBoolean("modoEnvio"),
                            rs.getString("codigo"),
                            rs.getString("destinatario"),
                            rs.getDouble("peso")
                    );
                }
                envio.setCodigo(rs.getString("codigo"));
                envios.add(envio);
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible listar las plantas desde la base de datos.", e
            );
        }
        return envios;
    }

    // Metodo para insertar una planta en la base de datos
    @Override
    public void insertar(Envio envio) throws PersistenciaException {
        String sql = "INSERT INTO planta " +
                "(codigo, id_tipo, destinatario, estado, peso, regionDestino, tipoServicio, paisDestino, modoEnvio \") " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, obtenerIdTipo(envio));
            ps.setString(2, envio.getCodigo());
            ps.setString(3, envio.getDestinatario());
            ps.setString(4, envio.getEstado());
            ps.setDouble(5, envio.getPeso());
            if (envio instanceof EnvioNacional envioNacional) {
                // Datos propios de EnvioNacional; los de EnvioInternacional quedan en NULL
                ps.setString(6, envioNacional.getRegionDestino());
                ps.setBoolean(7, envioNacional.getTipoServicio());
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.BOOLEAN);
            } else if (envio instanceof EnvioInternacional envioInternacional) {
                // Datos propios de EnvioInternacional; los de EnvioNacional quedan en NULL
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.BOOLEAN);
                ps.setString(8, envioInternacional.getPaisDestino());
                ps.setBoolean(9, envioInternacional.getModoEnvio());
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible registrar el envio en la base de datos.", e
            );
        }
    }

    // Metodo para modificar una planta (el criterio es el id)
    @Override
    public void actualizar(Envio envio) throws PersistenciaException {
        String sql = "UPDATE envio SET destinatario = ?, estado = ?, peso = ?, regionDestino = ?, tipoServicio = ?, paisDestino = ?, modoEnvio = ? " +
                "WHERE codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(2, envio.getDestinatario());
            ps.setString(3, envio.getEstado());
            ps.setDouble(4, envio.getPeso());
            if (envio instanceof EnvioNacional envioNacional) {
                // Datos propios de EnvioNacional; los de EnvioInternacional quedan en NULL
                ps.setString(5, envioNacional.getRegionDestino());
                ps.setBoolean(6, envioNacional.getTipoServicio());
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.BOOLEAN);
            } else if (envio instanceof EnvioInternacional envioInternacional) {
                // Datos propios de EnvioInternacional; los de EnvioNacional quedan en NULL
                ps.setNull(5, Types.VARCHAR);
                ps.setNull(6, Types.BOOLEAN);
                ps.setString(7, envioInternacional.getPaisDestino());
                ps.setBoolean(8, envioInternacional.getModoEnvio());
                ps.setString(8, envio.getCodigo());
            }
            ps.setString(8, envio.getCodigo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible actualizar el envio en la base de datos.", e
            );
        }
        }

    // Metodo para eliminar una planta por su id
    @Override
    public void eliminar (String codigo) throws PersistenciaException {
        String sql = "DELETE FROM envio WHERE codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible eliminar el envio de la base de datos.", e
            );
        }
    }

    // Metodo de apoyo: traduce el tipo del objeto al id_tipo de la tabla tipo_envio
    private int obtenerIdTipo (Envio envio){
        if (envio instanceof EnvioNacional) {
            return TIPO_NACIONAL;
        }
        return TIPO_INTERNACIONAL;
    }

}

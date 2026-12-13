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

    private static final int TIPO_NACIONAL = 1;
    private static final int TIPO_INTERNACIONAL = 2;

    //metodo para listar
    @Override
    public List<Envio> obtenerTodos() throws PersistenciaException {
        List<Envio> envios = new ArrayList<>();
        String sql = "SELECT codigo, id_tipo, destinatario, estado, peso, regionDestino, tipoServicio, paisDestino, modoEnvio " +
                "FROM envio ORDER BY codigo";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Envio envio;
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
                envio.setEstado(rs.getString("estado"));
                envios.add(envio);
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible listar los envíos desde la base de datos: " + e.getMessage(), e
            );
        }
        return envios;
    }

    //metodo para insertar
    @Override
    public void insertar(Envio envio) throws PersistenciaException {
        String sql = "INSERT INTO envio " +
                "(codigo, id_tipo, destinatario, estado, peso, regionDestino, tipoServicio, paisDestino, modoEnvio) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, envio.getCodigo());
            ps.setInt(2, obtenerIdTipo(envio));
            ps.setString(3, envio.getDestinatario());
            ps.setString(4, envio.getEstado());
            ps.setDouble(5, envio.getPeso());

            if (envio instanceof EnvioNacional envioNacional) {
                ps.setString(6, envioNacional.getRegionDestino());
                ps.setBoolean(7, envioNacional.getTipoServicio());
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.BOOLEAN);
            } else if (envio instanceof EnvioInternacional envioInternacional) {
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.BOOLEAN);
                ps.setString(8, envioInternacional.getPaisDestino());
                ps.setBoolean(9, envioInternacional.getModoEnvio());
            }

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible registrar el envío en la base de datos: " + e.getMessage(), e
            );
        }
    }

    //Metodo para modificar
    @Override
    public void actualizar(Envio envio) throws PersistenciaException {
        String sql = "UPDATE envio SET destinatario = ?, estado = ?, peso = ?, regionDestino = ?, tipoServicio = ?, paisDestino = ?, modoEnvio = ? " +
                "WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, envio.getDestinatario());
            ps.setString(2, envio.getEstado());
            ps.setDouble(3, envio.getPeso());

            if (envio instanceof EnvioNacional envioNacional) {
                ps.setString(4, envioNacional.getRegionDestino());
                ps.setBoolean(5, envioNacional.getTipoServicio());
                ps.setNull(6, Types.VARCHAR);
                ps.setNull(7, Types.BOOLEAN);
            } else if (envio instanceof EnvioInternacional envioInternacional) {
                ps.setNull(4, Types.VARCHAR);
                ps.setNull(5, Types.BOOLEAN);
                ps.setString(6, envioInternacional.getPaisDestino());
                ps.setBoolean(7, envioInternacional.getModoEnvio());
            }

            ps.setString(8, envio.getCodigo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible actualizar el envío en la base de datos: " + e.getMessage(), e
            );
        }
    }
    //metodo para eliminar
    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM envio WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible eliminar el envío de la base de datos: " + e.getMessage(), e
            );
        }
    }

    // Método de apoyo: traduce el tipo del objeto al id_tipo de la tabla
    private int obtenerIdTipo(Envio envio) {
        if (envio instanceof EnvioNacional) {
            return TIPO_NACIONAL;
        }
        return TIPO_INTERNACIONAL;
    }
}
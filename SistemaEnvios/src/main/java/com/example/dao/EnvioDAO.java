package com.example.dao;

import com.example.bbdd.PersistenciaException;
import com.example.model.Envio;

import java.util.List;

public interface EnvioDAO {

    /**
     * @return todas las envios almacenadas, cada una como objeto de su tipo
     *         (EnvioNacional o EnvioInternacional), con todos sus datos y su identificador.
     */
    List<Envio> obtenerTodos() throws PersistenciaException;

    /**
     * Guarda un envio nueva con todos sus datos, incluidos los propios de su tipo.
     * El identificador lo genera la base de datos.
     */
    void insertar(Envio envio) throws PersistenciaException;

    /**
     * Modifica todos los datos de el envio que tiene el mismo identificador,
     * incluidos los propios de su tipo.
     */
    void actualizar(Envio envio) throws PersistenciaException;

    /** Elimina el envio con el identificador indicado. */
    void eliminar(String codigo) throws PersistenciaException;

}
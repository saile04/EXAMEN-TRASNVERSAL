package com.example.dao;

import com.example.bbdd.PersistenciaException;
import com.example.model.Envio;

import java.util.List;

public class EnvioDAOImpl implements EnvioDAO{
    @Override
    public List<Envio> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Envio envio) throws PersistenciaException {

    }

    @Override
    public void actualizar(Envio envio) throws PersistenciaException {

    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {

    }
}

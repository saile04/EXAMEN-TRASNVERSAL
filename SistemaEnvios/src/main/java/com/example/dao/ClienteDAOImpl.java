package com.example.dao;

import com.example.bbdd.PersistenciaException;
import com.example.model.Cliente;

import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public List<Cliente> obtenerTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void insertar(Cliente cliente) throws PersistenciaException {

    }

    @Override
    public void actualizar(Cliente cliente) throws PersistenciaException {

    }

    @Override
    public void eliminar(String rut) throws PersistenciaException {

    }

    @Override
    public Cliente buscarPorRut(String rut) throws PersistenciaException {
        return null;
    }
}
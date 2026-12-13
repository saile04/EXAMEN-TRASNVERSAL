package com.example.dao;

import com.example.bbdd.PersistenciaException;
import com.example.model.Cliente;
import java.util.List;

public interface ClienteDAO {

    void insertar(Cliente cliente) throws PersistenciaException;

    void actualizar(Cliente cliente) throws PersistenciaException;

    void eliminar(String rut) throws PersistenciaException;

    Cliente buscarPorRut(String rut) throws PersistenciaException;

    List<Cliente> obtenerTodos() throws PersistenciaException;
}
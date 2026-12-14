package com.example.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    // Atributos
    private String rut, nombre, apellido;
    private List<Envio> enviosAsociados;

    // Constructores
    public Cliente() {
        this.enviosAsociados = new ArrayList<>();
    }

    public Cliente(String rut, String nombre, String apellido) {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        this.enviosAsociados = new ArrayList<>();
    }

    public Cliente(String rut, String nombre, String apellido, List<Envio> enviosAsociados) {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        this.enviosAsociados = (enviosAsociados != null) ? enviosAsociados : new ArrayList<>();
    }

    // Método para asociar envío con límite de 5 (Regla R2)
    public void agregarEnvio(Envio envio) {
        if (envio == null) {
            throw new IllegalArgumentException("El envío a asociar no puede ser nulo.");
        }
        if (this.enviosAsociados.size() >= 5) {
            throw new IllegalArgumentException(
                    "Solicitud de envío rechazada, el cliente con el RUT \"" + this.rut + "\" ya cuenta con 5 envíos asociados."
            );
        }
        this.enviosAsociados.add(envio);
    }

    // Getters y Setters
    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del cliente no puede estar vacío.");
        }
        this.rut = rut.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido del cliente no puede estar vacío.");
        }
        this.apellido = apellido.trim();
    }

    public List<Envio> getEnviosAsociados() {
        return enviosAsociados;
    }

    public void setEnviosAsociados(List<Envio> enviosAsociados) {
        this.enviosAsociados = (enviosAsociados != null) ? enviosAsociados : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Cliente{" + "rut=" + rut + ", nombre=" + nombre + ", apellido=" + apellido
                + ", cantidadEnvios=" + (enviosAsociados != null ? enviosAsociados.size() : 0) + '}';
    }
}
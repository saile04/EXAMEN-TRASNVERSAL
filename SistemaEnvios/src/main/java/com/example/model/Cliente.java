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
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;
        this.enviosAsociados = new ArrayList<>();
    }

    public Cliente(String rut, String nombre, String apellido, List<Envio> enviosAsociados) {
        this.rut = rut;
        this.nombre = nombre;
        this.apellido = apellido;
        this.enviosAsociados = (enviosAsociados != null) ? enviosAsociados : new ArrayList<>();
    }

    //metodo para asociar envio con limite de 5
    public void agregarEnvio(Envio envio) {
        if (this.enviosAsociados.size() >= 5) {
            throw new IllegalArgumentException(
                    "Solicitud de envío rechazada, el cliente con el RUT “" + this.rut + "” ya cuenta con 5 envíos asociados."
            );
        }
        this.enviosAsociados.add(envio);
    }

    // Getters y Setters
    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public List<Envio> getEnviosAsociados() {
        return enviosAsociados;
    }

    public void setEnviosAsociados(List<Envio> enviosAsociados) {
        this.enviosAsociados = enviosAsociados;
    }

    @Override
    public String toString() {
        return "Cliente{" + "rut=" + rut + ", nombre=" + nombre + ", apellido=" + apellido
                + ", cantidadEnvios=" + (enviosAsociados != null ? enviosAsociados.size() : 0) + '}';
    }
}

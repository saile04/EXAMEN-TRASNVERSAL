package com.example.model;

public abstract class Envio implements Rastreable{

    // atributos
    protected String codigo, destinatario, estado;
    protected double peso;

    // Constructores
    public Envio() {
        this.estado = "Registrado";
    }

    public Envio(String codigo, String destinatario, double peso) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.peso = peso;
        this.estado = "Registrado";
    }

    // getters and setters

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    //toString
    @Override
    public String toString() {
        return "Envio{" + "codigo=" + codigo + ", destinatario=" + destinatario + ", peso=" + peso + '}';
    }

    // metodos abstractos

    /** @return tipo: "Nacional" o "Internacional". */
    public abstract String getTipo();

    public abstract double calcularcosto();
    public abstract void mostrarDatos();


}

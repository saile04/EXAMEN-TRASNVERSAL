package com.example.model;

public abstract class Envio implements Rastreable{

    // atributos
    protected String codigo, destinatario;
    protected double peso;

    // Constructores
    public Envio() {
    }

    public Envio(String codigo, String destinatario, double peso) {
        this.codigo = codigo;
        this.destinatario = destinatario;
        this.peso = peso;
    }

    // getters and setters
    public String getCodigo() {
        return codigo;
    }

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

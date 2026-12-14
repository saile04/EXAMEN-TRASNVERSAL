package com.example.model;

public abstract class Envio implements Rastreable {

    // atributos
    protected String codigo, destinatario, estado;
    protected double peso;

    // Constructores
    public Envio() {
        this.estado = "Registrado";
    }

    public Envio(String codigo, String destinatario, double peso) {
        setCodigo(codigo);
        setDestinatario(destinatario);
        setPeso(peso);
        this.estado = "Registrado";
    }

    // getters and setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del envío no puede estar vacío.");
        }
        this.codigo = codigo.trim();
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT del destinatario no puede estar vacío.");
        }
        this.destinatario = destinatario.trim();
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0 kg.");
        }
        if (peso > 500) {
            throw new IllegalArgumentException("El peso no puede exceder los 500 kg.");
        }
        this.peso = peso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // toString
    @Override
    public String toString() {
        return "Envio{" + "codigo=" + codigo + ", destinatario=" + destinatario + ", peso=" + peso + ", estado=" + estado + '}';
    }

    // métodos abstractos
    /** @return tipo: "Nacional" o "Internacional". */
    public abstract String getTipo();

    public abstract double calcularcosto();

    public abstract void mostrarDatos();
}
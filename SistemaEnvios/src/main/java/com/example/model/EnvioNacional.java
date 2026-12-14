package com.example.model;

public class EnvioNacional extends Envio {

    public static final String TIPO = "Nacional";

    // atributos
    private String regionDestino;
    private boolean tipoServicio; // true = Exprés, false = Estándar

    // constructores
    public EnvioNacional() {
    }

    public EnvioNacional(String regionDestino, boolean tipoServicio, String codigo, String destinatario, double peso) {
        super(codigo, destinatario, peso);
        setRegionDestino(regionDestino);
        this.tipoServicio = tipoServicio;
    }

    // getters and setters
    public String getRegionDestino() {
        return regionDestino;
    }

    public void setRegionDestino(String regionDestino) {
        if (regionDestino == null || regionDestino.trim().isEmpty()) {
            throw new IllegalArgumentException("La región de destino no puede estar vacía.");
        }
        this.regionDestino = regionDestino.trim();
    }

    public boolean getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(boolean tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + " EnvioNacional{" + "regionDestino=" + regionDestino + ", tipoServicio=" + (tipoServicio ? "Exprés" : "Estándar") + '}';
    }

    // implementación del método abstracto
    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularcosto() {
        double precio = peso * 1500;
        if (tipoServicio) {
            precio = precio * 1.20; // Recargo 20% por servicio Exprés
        }
        return precio;
    }

    @Override
    public void mostrarEstado() {
        System.out.println("Estado del envío nacional " + getCodigo() + ": " + getEstado());
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Peso: " + peso);
        System.out.println("Tipo de envio: " + TIPO);
        System.out.println("Destino: " + regionDestino);
        System.out.println("Tipo de Servicio: " + (tipoServicio ? "Exprés" : "Estándar"));
        System.out.println("Costo total: " + calcularcosto());
        mostrarEstado();
    }
}
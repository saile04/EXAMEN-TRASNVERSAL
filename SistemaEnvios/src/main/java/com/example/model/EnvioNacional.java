package com.example.model;

public class EnvioNacional extends Envio{

    public static final String TIPO = "Nacional";

    // atributos
    private String regionDestino;
    private boolean tipoServicio;

    // constructores
    public EnvioNacional() {
    }

    public EnvioNacional(String regionDestino, boolean tipoServicio, String codigo, String destinatario, double peso) {
        super(codigo, destinatario, peso);
        this.regionDestino = regionDestino;
        this.tipoServicio = tipoServicio;
    }

    // getters and setters
    public String getRegionDestino() {
        return regionDestino;
    }

    public void setRegionDestino(String regionDestino) {
        this.regionDestino = regionDestino;
    }

    public boolean getTipoServicio() { return tipoServicio; }

    public void setTipoServicio(boolean tipoServicio) { this.tipoServicio = tipoServicio; }

    //toString
    @Override
    public String toString() {
        return super.toString() + "EnvioNacional{" + "regionDestino=" + regionDestino + "tipoServicio=" + tipoServicio +'}';
    }

    // implementacion del metodo abstracto

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularcosto() {
        double precio = peso * 1500;
        return precio;
    }

    @Override
    public void mostrarEstado() {
        System.out.println("Estado del envio: Registrado");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Peso: " + peso);
        System.out.println("Tipo de envio: " + TIPO);
        System.out.println("Destino: " + regionDestino);
        // SI EL TIPO DE SERVICIO ES VERDADERO ENTONCES ES ESTANDAR, DE LO CONTRARIO ES EXPRES.
        System.out.println("Tipo de Servicio: " +  (tipoServicio ? "Estandar":"Expres"));
        System.out.println("Costo total: " + calcularcosto());
        mostrarEstado();
    }

}

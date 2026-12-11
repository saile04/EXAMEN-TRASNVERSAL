package com.example.model;

public class EnvioNacional extends Envio{

    public static final String TIPO = "Internacional";

    // atributos
    private String regionDestino;

    // constructores
    public EnvioNacional() {
    }

    public EnvioNacional(String regionDestino, String codigo, String destinatario, double peso) {
        super(codigo, destinatario, peso);
        this.regionDestino = regionDestino;
    }

    // getters and setters
    public String getRegionDestino() {
        return regionDestino;
    }

    public void setRegionDestino(String regionDestino) {
        this.regionDestino = regionDestino;
    }

    //toString
    @Override
    public String toString() {
        return super.toString() + "EnvioNacional{" + "regionDestino=" + regionDestino + '}';
    }

    // implementacion del metodo abstracto

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularcosto() {
        return peso * 1500;
    }

    @Override
    public void mostrarEstado() {
        System.out.println("Estado del envio: En Preparación");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Peso: " + peso);
        System.out.println("Tipo de envio: Nacional");
        System.out.println("Destino: " + regionDestino);
        System.out.println("Costo total: " + calcularcosto());
        mostrarEstado();
    }

}

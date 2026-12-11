package com.example.model;

public class EnvioInternacional extends Envio{

    public static final String TIPO = "Nacional";

    //Atributos
    private String paisDestino;
    private int modoEnvio;

    //constructores
    public EnvioInternacional() {
    }

    public EnvioInternacional(String paisDestino, int modoEnvio, String codigo, String destinatario, double peso) {
        super(codigo, destinatario, peso);
        this.paisDestino = paisDestino;
        this.modoEnvio = modoEnvio;
    }

    // Getters and Setters
    public String getPaisDestino() {
        return paisDestino;
    }

    public void setPaisDestino(String paisDestino) {
        this.paisDestino = paisDestino;
    }

    public int getModoEnvio() { return modoEnvio; }

    public void setModoEnvio(int modoEnvio) { this.modoEnvio = modoEnvio; }

    //toString
    @Override
    public String toString() {
        return "EnvioInternacional{" + "paisDestino=" + paisDestino + "modoEnvio=" + modoEnvio + '}';
    }

    // metodoAbstract

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularcosto() {
        return peso * 5000;
    }

    @Override
    public void mostrarEstado() {
        System.out.println("Estado del envio: En Ruta");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Peso: " + peso);
        System.out.println("Tipo de envio: Internacional");
        System.out.println("Destino: " + paisDestino);
        System.out.println("Costo total: " + calcularcosto());
        mostrarEstado();
    }

}

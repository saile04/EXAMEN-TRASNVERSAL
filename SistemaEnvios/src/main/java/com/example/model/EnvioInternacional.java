package com.example.model;

public class EnvioInternacional extends Envio{

    public static final String TIPO = "Internacional";

    //Atributos
    private String paisDestino;
    private boolean modoEnvio;

    //constructores
    public EnvioInternacional() {
    }

    public EnvioInternacional(String paisDestino, boolean modoEnvio, String codigo, String destinatario, double peso) {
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

    public boolean getModoEnvio() { return modoEnvio; }

    public void setModoEnvio(boolean modoEnvio) { this.modoEnvio = modoEnvio; }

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
        double precio = peso * 5000;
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
        System.out.println("Destino: " + paisDestino);
        // SI EL MODO DE ENVIO ES VERDADERO ENTONCES ES AEREO, DE LO CONTRARIO ES MARITIMO.
        System.out.println("Modo de envío: " +  (modoEnvio ? "Aereo":"Maritimo"));
        System.out.println("Costo total: " + calcularcosto());
        mostrarEstado();
    }

}

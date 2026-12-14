package com.example.model;

public class EnvioInternacional extends Envio {

    public static final String TIPO = "Internacional";

    // Atributos
    private String paisDestino;
    private String modoEnvio;

    // Constructores
    public EnvioInternacional() {
    }

    public EnvioInternacional(String paisDestino, String modoEnvio, String codigo, String destinatario, double peso) {
        super(codigo, destinatario, peso);
        setPaisDestino(paisDestino);
        this.modoEnvio = modoEnvio;
    }

    // Getters and Setters
    public String getPaisDestino() {
        return paisDestino;
    }

    public void setPaisDestino(String paisDestino) {
        if (paisDestino == null || paisDestino.trim().isEmpty()) {
            throw new IllegalArgumentException("El país de destino no puede estar vacío.");
        }
        this.paisDestino = paisDestino.trim();
    }

    public String getModoEnvio() {
        return modoEnvio;
    }

    public void setModoEnvio(String modoEnvio) {
        this.modoEnvio = modoEnvio;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + " EnvioInternacional{" + "paisDestino=" + paisDestino + ", modoEnvio=" + modoEnvio + '}';
    }

    // Métodos abstractos e interfaz Rastreable
    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularcosto() {
        double precio = peso * 5000;
        if (modoEnvio.equals("Aéreo")) {
            precio = precio * 1.30; // Recargo 30% por envío Aéreo
        }
        return precio;
    }

    @Override
    public void mostrarEstado() {
        System.out.println("Estado del envío internacional " + getCodigo() + ": " + getEstado());
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Destinatario: " + destinatario);
        System.out.println("Peso: " + peso);
        System.out.println("Tipo de envio: " + TIPO);
        System.out.println("Destino: " + paisDestino);
        System.out.println("Modo de envío: " + modoEnvio);
        System.out.println("Costo total: " + calcularcosto());
        mostrarEstado();
    }
}
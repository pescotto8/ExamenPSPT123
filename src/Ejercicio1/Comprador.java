package Ejercicio1;

import java.util.Random;

public class Comprador implements Runnable {

    private final String nombre;
    private final Taquilla taquilla;
    private final int cantidad;
    private String resultado;

    public Comprador(String nombre, Taquilla taquilla) {
        this.nombre = nombre;
        this.taquilla = taquilla;
        this.cantidad = new Random().nextInt(4) + 2;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(new Random().nextInt(200));
            resultado = taquilla.comprarEntradas(nombre, cantidad);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            resultado = nombre + " fue interrumpido";
        }
    }

    public String getResultado() {
        return resultado;
    }
}

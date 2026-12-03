package Ejercicio2;

import java.util.Random;

public class OperarioAlmacen implements Runnable {

    private final String nombre;
    private final MostradorPedidos mostrador;
    private int preparados = 0;

    public OperarioAlmacen(String nombre, MostradorPedidos mostrador) {
        this.nombre = nombre;
        this.mostrador = mostrador;
    }

    @Override
    public void run() {
        Random random = new Random();
        try {
            String pedido;
            while ((pedido = mostrador.prepararPedido(nombre)) != null) {
                Thread.sleep(250 + random.nextInt(201));
                preparados++;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getPreparados() {
        return preparados;
    }
}

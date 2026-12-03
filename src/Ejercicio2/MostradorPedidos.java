package Ejercicio2;

import java.util.LinkedList;
import java.util.Queue;

public class MostradorPedidos {

    private final Queue<String> pedidos = new LinkedList<>();
    private final int capacidad;
    private final int totalPedidos;
    private int recogidos = 0;

    public MostradorPedidos(int capacidad, int totalPedidos) {
        this.capacidad = capacidad;
        this.totalPedidos = totalPedidos;
    }

    public synchronized void recibirPedido(String pedido) throws InterruptedException {
        while (pedidos.size() == capacidad) {
            wait();
        }
        pedidos.add(pedido);
        System.out.println("[RECEPCION] Entra " + pedido + " -> Mostrador " + pedidos.size() + "/" + capacidad);
        notifyAll();
    }

    public synchronized String prepararPedido(String operario) throws InterruptedException {
        while (pedidos.isEmpty() && recogidos < totalPedidos) {
            wait();
        }
        if (recogidos == totalPedidos) {
            return null;
        }
        String pedido = pedidos.poll();
        recogidos++;
        System.out.println("[" + operario + "] Recoge " + pedido + " -> Mostrador " + pedidos.size() + "/" + capacidad);
        notifyAll();
        return pedido;
    }
}

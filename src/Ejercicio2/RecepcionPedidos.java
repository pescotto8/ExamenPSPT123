package Ejercicio2;

public class RecepcionPedidos implements Runnable {

    private final String nombre;
    private final MostradorPedidos mostrador;
    private final int numPedidos;

    public RecepcionPedidos(String nombre, MostradorPedidos mostrador, int numPedidos) {
        this.nombre = nombre;
        this.mostrador = mostrador;
        this.numPedidos = numPedidos;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= numPedidos; i++) {
                mostrador.recibirPedido("Pedido-" + nombre + "-" + i);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

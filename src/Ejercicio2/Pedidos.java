package Ejercicio2;

public class Pedidos {

    public static void main(String[] args) {
        MostradorPedidos mostrador = new MostradorPedidos(3, 12);

        Thread[] recepciones = {
                new Thread(new RecepcionPedidos("R1", mostrador, 6)),
                new Thread(new RecepcionPedidos("R2", mostrador, 6))
        };

        OperarioAlmacen[] operarios = new OperarioAlmacen[3];
        Thread[] hilosOperarios = new Thread[3];
        for (int i = 0; i < 3; i++) {
            operarios[i] = new OperarioAlmacen("Operario-" + (i + 1), mostrador);
            hilosOperarios[i] = new Thread(operarios[i]);
        }

        for (Thread hilo : recepciones) {
            hilo.start();
        }
        for (Thread hilo : hilosOperarios) {
            hilo.start();
        }

        try {
            for (Thread hilo : recepciones) {
                hilo.join();
            }
            for (Thread hilo : hilosOperarios) {
                hilo.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("RESUMEN:");
        int total = 0;
        for (OperarioAlmacen o : operarios) {
            System.out.println(o.getNombre() + " ha preparado " + o.getPreparados() + " pedidos");
            total += o.getPreparados();
        }
        System.out.println("Total preparados: " + total);
    }
}

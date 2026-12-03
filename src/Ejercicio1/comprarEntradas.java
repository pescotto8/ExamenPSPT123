package Ejercicio1;

public class comprarEntradas {

    public static void main(String[] args) {
        Taquilla taquilla = new Taquilla(20);

        Comprador[] compradores = new Comprador[6];
        Thread[] hilos = new Thread[6];

        for (int i = 0; i < 6; i++) {
            compradores[i] = new Comprador("Cliente " + (i + 1), taquilla);
            hilos[i] = new Thread(compradores[i]);
            hilos[i].start();
        }

        for (Thread hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("RESUMEN DE SOLICITUDES:");
        for (Comprador c : compradores) {
            System.out.println(c.getResultado());
        }
        System.out.println("Restantes: " + taquilla.getStock());
    }
}

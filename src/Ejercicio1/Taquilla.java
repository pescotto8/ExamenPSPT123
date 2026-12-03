package Ejercicio1;

public class Taquilla {

    private int stock;

    public Taquilla(int stockInicial) {
        this.stock = stockInicial;
    }

    public synchronized String comprarEntradas(String cliente, int cantidad) {
        if (cantidad <= stock) {
            stock -= cantidad;
            return "OK -> " + cliente + " ha comprado " + cantidad
                    + " entradas. Quedan " + stock;
        } else {
            return "RECHAZADA -> " + cliente + " pidió " + cantidad
                    + " entradas pero solo quedaban " + stock;
        }
    }

    public synchronized int getStock() {
        return stock;
    }
}

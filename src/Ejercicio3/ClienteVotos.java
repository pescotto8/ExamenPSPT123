package Ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ClienteVotos {

    private static final String HOST = "localhost";
    private static final int PUERTO = 7300;

    public static void main(String[] args) {
        try (DatagramSocket socket = new DatagramSocket();
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {

            InetAddress direccion = InetAddress.getByName(HOST);

            while (true) {
                System.out.print("Tu voto (JAVA, PYTHON, C++) o SALIR: ");
                String voto = teclado.readLine();
                if (voto == null || voto.trim().equalsIgnoreCase("SALIR")) {
                    break;
                }

                byte[] datos = voto.getBytes();
                DatagramPacket envio = new DatagramPacket(datos, datos.length, direccion, PUERTO);
                socket.send(envio);

                byte[] buffer = new byte[1024];
                DatagramPacket respuesta = new DatagramPacket(buffer, buffer.length);
                socket.receive(respuesta);

                System.out.println("Servidor: " + new String(respuesta.getData(), 0,
                        respuesta.getLength()));
            }
        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}

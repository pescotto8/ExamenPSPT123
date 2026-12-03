package Ejercicio3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.LinkedHashMap;
import java.util.Map;

public class ServidorVotos {

    private static final int PUERTO = 7300;

    public static void main(String[] args) {
        Map<String, Integer> votos = new LinkedHashMap<>();
        votos.put("JAVA", 0);
        votos.put("PYTHON", 0);
        votos.put("C++", 0);

        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {
            System.out.println("Servidor de votos escuchando en el puerto " + PUERTO);
            byte[] buffer = new byte[1024];

            while (true) {
                DatagramPacket peticion = new DatagramPacket(buffer, buffer.length);
                socket.receive(peticion);

                String voto = new String(peticion.getData(), 0, peticion.getLength())
                        .trim().toUpperCase();
                System.out.println("Recibido de " + peticion.getAddress() + ":" + peticion.getPort() + " -> " + voto);

                String respuesta;
                if (votos.containsKey(voto)) {
                    votos.put(voto, votos.get(voto) + 1);
                    respuesta = "Voto registrado. Totales -> JAVA: " + votos.get("JAVA")
                            + ", PYTHON: " + votos.get("PYTHON")
                            + ", C++: " + votos.get("C++");
                } else {
                    respuesta = "VOTO NULO";
                }

                byte[] datos = respuesta.getBytes();
                DatagramPacket envio = new DatagramPacket(datos, datos.length,
                        peticion.getAddress(), peticion.getPort());
                socket.send(envio);
            }
        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}

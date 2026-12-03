# Examen PSP - Temas 1, 2 y 3
#### Pablo Escotto Pérez

Buenas Jose Antonio,
Aqui te dejo los tres ejercicios del examen de Programacion de Servicios y Procesos.

---

## Ejercicio 1 - Venta de entradas de cine

Una taquilla que empieza con 20 entradas y 6 clientes que intentan comprar a la vez.

**Clases:**
- `Taquilla` -> tiene el stock y el metodo `synchronized comprarEntradas(String cliente, int cantidad)`. Si hay entradas suficientes las descuenta, si no la compra se rechaza. Asi el stock nunca baja de 0.
- `Comprador` -> implementa `Runnable`. Cada uno pide entre 2 y 5 entradas al azar y se guarda el resultado.
- `comprarEntradas` -> el main. Lanza los 6 hilos, espera con `join()` y al final saca el resumen y las entradas que quedan.

**Como se ejecuta:** run de `comprarEntradas`.

**Lo que sale:**
```
RESUMEN DE SOLICITUDES:
OK -> Cliente 1 ha comprado 5 entradas. Quedan 9
OK -> Cliente 2 ha comprado 2 entradas. Quedan 2
...
Restantes: 2
```
Como entre los 6 pueden pedir hasta 30 y solo hay 20, a veces alguna sale como `RECHAZADA`.

---

## Ejercicio 2 - Pedidos con mostrador compartido

Productor-consumidor. Dos recepcionistas meten pedidos en un mostrador de 3 huecos y tres operarios los van sacando y preparando.

**Clases:**
- `MostradorPedidos` -> la cola de pedidos con capacidad 3. Tiene los dos metodos `synchronized`:
  - `recibirPedido(String pedido)` -> si el mostrador esta lleno espera con `wait()`, si no mete el pedido y hace `notifyAll()`.
  - `prepararPedido(String operario)` -> si esta vacio espera con `wait()`, si no saca un pedido y hace `notifyAll()`. Cuando ya se han sacado los 12 devuelve `null` para que los operarios terminen y no se queden esperando.
  - El `wait()` siempre va dentro de un `while`.
- `RecepcionPedidos` -> `Runnable`, mete 6 pedidos cada uno (12 en total).
- `OperarioAlmacen` -> `Runnable`, saca pedidos hasta que le llega `null`. Cada pedido tarda entre 250 y 450 ms y lleva la cuenta de los que ha hecho.
- `Pedidos` -> el main. Lanza los 5 hilos, hace `join()` y saca cuantos ha preparado cada operario.

**Como se ejecuta:** run de `Pedidos`.

**Lo que sale:**
```
[RECEPCION] Entra Pedido-R1-1 -> Mostrador 1/3
[RECEPCION] Entra Pedido-R2-1 -> Mostrador 2/3
[Operario-3] Recoge Pedido-R1-1 -> Mostrador 1/3
...
RESUMEN:
Operario-1 ha preparado 4 pedidos
Operario-2 ha preparado 4 pedidos
Operario-3 ha preparado 4 pedidos
Total preparados: 12
```

---

## Ejercicio 3 - Votacion por UDP

Un servidor UDP en el puerto 7300 que recibe votos de JAVA, PYTHON o C++ y lleva el recuento.

**Clases:**
- `ServidorVotos` -> abre un `DatagramSocket` en el 7300 y se queda recibiendo `DatagramPacket`. El recuento va en un `Map<String, Integer>`. Si el voto es valido suma 1 y contesta con los totales, si no contesta `VOTO NULO`. La respuesta se manda a la IP y puerto del cliente que ha votado.
- `ClienteVotos` -> lee el voto por teclado con `BufferedReader`, lo manda a `localhost:7300` y saca lo que contesta el servidor. Puedes votar varias veces, para salir escribes `SALIR`.

No se usa `BufferedReader` para la red porque eso es de TCP. En UDP no hay flujo, cada mensaje llega entero en un `DatagramPacket` y se pasa a texto con `new String(paquete.getData(), 0, paquete.getLength())`.

**Como se ejecuta:**
1. Primero run de `ServidorVotos`.
2. Despues run de `ClienteVotos`.

**Lo que sale en el cliente:**
```
Tu voto (JAVA, PYTHON, C++) o SALIR: JAVA
Servidor: Voto registrado. Totales -> JAVA: 1, PYTHON: 0, C++: 0
Tu voto (JAVA, PYTHON, C++) o SALIR: RUST
Servidor: VOTO NULO
```

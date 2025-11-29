# 💻 Programación de Servicios y Procesos (PSP)

Este repositorio contiene la solución a la prueba trimestral de la asignatura de Programación de Servicios y Procesos (PSP), que cubre la gestión de procesos externos (ProcessBuilder) y el desarrollo de sistemas Cliente/Servidor concurrentes con sockets TCP y multihilo.

## Tecnologías y Entorno Utilizados

* **Lenguaje:** Java
* **IDE:** IntelliJ IDEA
* **Procesos:** Gestión de la ejecución de clases externas (`GameLauncher.java`) mediante la clase `java.lang.ProcessBuilder`.
* **Networking:** Comunicación Cliente/Servidor mediante sockets TCP en el puerto 666.
* **Concurrencia:** Implementación de un servidor multihilo para atender múltiples clientes simultáneamente.

## Descripción de las Actividades

La prueba se dividió en tres secciones principales:

### PREGUNTA 1: Gestión de Procesos con ProcessBuilder

Se implementaron dos clases lanzadoras (`LanzadorGame.java` y `LanzadorGameMod.java`) que ejecutan una clase externa (`GameLauncher.java`).

* **LanzadorGame:** Lee un argumento numérico de un fichero (`entrada.txt`), ejecuta `GameLauncher`, hereda la consola para mostrar la salida y espera su finalización.
* **LanzadorGameMod:** Lee el argumento desde `entrada.txt`, pero redirige la salida estándar a un fichero (`salida.txt`) y los errores a otro (`error.txt`) mediante `redirectOutput()` y `redirectError()`.

### PREGUNTA 2: Sistema Cliente/Servidor Sencillo (Sockets TCP)

Se desarrolló un sistema Cliente/Servidor para consultar y modificar un inventario de ítems de Mario Kart (Plátanos y Caparazones Verdes).

* **ServidorKart.java:** Escucha en el puerto 666, gestiona un inventario inicial de 300 kg de plátanos y 150 kg de caparazones, y responde a 6 opciones de consulta o modificación (incremento/decremento de 1 kg). Cierra la conexión tras cada respuesta.
* **ClienteKart.java:** Se conecta a `127.0.0.1:666`, muestra un menú, permite al usuario introducir una opción, la envía al servidor y muestra la respuesta recibida antes de cerrar la conexión.

### PREGUNTA 3: Servidor Multihilo Concurrente

Se amplió el sistema de la Pregunta 2 para permitir la gestión simultánea del inventario por múltiples clientes.

* **ServidorKartMH.java:** Utiliza un bucle `while(true)` para aceptar conexiones indefinidamente. Por cada cliente conectado, crea un hilo nuevo para atender la solicitud.
* **Variables Compartidas:** Las variables del inventario (`kilosPlatanos` y `kilosCaparazones`) se mantienen estáticas en el servidor para que todos los hilos accedan al mismo inventario.

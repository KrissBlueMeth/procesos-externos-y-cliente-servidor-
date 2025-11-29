# 💻 Programación de Servicios y Procesos (PSP) 

Este repositorio contiene la solución a la prueba trimestral de la asignatura de Programación de Servicios y Procesos (PSP), que cubre la gestión de procesos externos (ProcessBuilder) y el desarrollo de sistemas Cliente/Servidor concurrentes con sockets TCP y multihilo.

## Tecnologías y Entorno Utilizados

* [cite_start]**Lenguaje:** Java [cite: 45]
* **IDE:** IntelliJ IDEA
* [cite_start]**Procesos:** Gestión de la ejecución de clases externas (`GameLauncher.java`) mediante la clase `java.lang.ProcessBuilder`[cite: 42, 76].
* [cite_start]**Networking:** Comunicación Cliente/Servidor mediante sockets TCP en el puerto 666[cite: 92, 95].
* [cite_start]**Concurrencia:** Implementación de un servidor multihilo para atender múltiples clientes simultáneamente[cite: 133, 135].

## Descripción de las Actividades

La prueba se dividió en tres secciones principales:

### PREGUNTA 1: Gestión de Procesos con ProcessBuilder

[cite_start]Se implementaron dos clases lanzadoras (`LanzadorGame.java` y `LanzadorGameMod.java`) que ejecutan una clase externa (`GameLauncher.java`)[cite: 42, 76].

* [cite_start]**LanzadorGame:** Lee un argumento numérico de un fichero (`entrada.txt`) [cite: 77][cite_start], ejecuta `GameLauncher` [cite: 76][cite_start], hereda la consola para mostrar la salida y espera su finalización[cite: 79, 80].
* [cite_start]**LanzadorGameMod:** Lee el argumento desde `entrada.txt` [cite: 85][cite_start], pero redirige la salida estándar a un fichero (`salida.txt`) y los errores a otro (`error.txt`) mediante `redirectOutput()` y `redirectError()`[cite: 86, 87].

### PREGUNTA 2: Sistema Cliente/Servidor Sencillo (Sockets TCP)

[cite_start]Se desarrolló un sistema Cliente/Servidor para consultar y modificar un inventario de ítems de Mario Kart (Plátanos y Caparazones Verdes)[cite: 91, 92].

* [cite_start]**ServidorKart.java:** Escucha en el puerto 666 [cite: 95][cite_start], gestiona un inventario inicial de 300 kg de plátanos y 150 kg de caparazones [cite: 96, 97][cite_start], y responde a 6 opciones de consulta o modificación (incremento/decremento de 1 kg)[cite: 99, 101, 103, 105, 107, 109, 111]. [cite_start]Cierra la conexión tras cada respuesta[cite: 124].
* [cite_start]**ClienteKart.java:** Se conecta a `127.0.0.1:666`, muestra un menú, permite al usuario introducir una opción, la envía al servidor y muestra la respuesta recibida antes de cerrar la conexión[cite: 127, 128, 129].

### PREGUNTA 3: Servidor Multihilo Concurrente

[cite_start]Se amplió el sistema de la Pregunta 2 para permitir la gestión simultánea del inventario por múltiples clientes[cite: 133, 136].

* [cite_start]**ServidorKartMH.java:** Utiliza un bucle `while(true)` para aceptar conexiones indefinidamente[cite: 150]. [cite_start]Por cada cliente conectado, crea un nuevo hilo (`Thread`) que usa la lógica de un `ManejadorCliente` para atender la solicitud[cite: 139, 140, 141].
* [cite_start]**Variables Compartidas:** Las variables del inventario (`kilosPlatanos` y `kilosCaparazones`) se mantienen estáticas en el servidor para que todos los hilos accedan al mismo inventario[cite: 151].
* [cite_start]**ManejadorCliente (o HiloCliente.java):** Implementa `Runnable` y contiene la lógica para recibir la opción, modificar las variables estáticas (sin medidas de sincronización) [cite: 144][cite_start], enviar la respuesta y cerrar el socket[cite: 142, 148, 149].

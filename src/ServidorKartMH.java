import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorKartMH {

//1. Modifica la clase Servidor para que:
//    a) Atienda a múltiples clientes a la vez, creando un hilo nuevo cada vez que un cliente se
//    conecta.
//    Cada hilo será responsable de manejar su propia comunicación (leer la opción del cliente,
//                                                                  procesarla y devolver la respuesta).
//    b) Extraigas la lógica de atención a un cliente a una clase auxiliar, por ejemplo llamada
//    ManejadorCliente, que implemente Runnable.
//    Esta clase debe contener toda la lógica:
//    recibir la opción,
//    modificar las variables compartidas si es necesario (incrementos y decrementos), NO
//    TENGAS EN CUENTA EN EL DESARROLLO LAS POSIBLES MEDIDAS PARA EVITAR EL
//    ACCESO SIMULTANEO.
//    enviar la respuesta correspondiente,
//    cerrar el socket.
//            c) El servidor principal debe permanecer escuchando indefinidamente en un bucle while(true)
//    aceptando conexiones entrantes hasta que la ejecución se detenga manualmente.
//    d) Las variables compartidas (kilosPlatanos y kilosCaparazones) deben mantenerse estáticas
//    para que todos los hilos trabajen sobre el mismo inventario.

    public static void main(String[] args) {

        final int PUERTO = 666;
        try {
            ServerSocket serverSocket = new ServerSocket(PUERTO);
            System.out.println("Servidor escuchando en el puerto " + PUERTO);
            // Bucle infinito: atiende muchos clientes, cada uno en un hilo
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Cliente conectado.");
                // Crear un manejador y lanzarlo en un hilo
                ManejadorCliente manejador = new ManejadorCliente(socket);
                Thread hilo = new Thread(manejador);
                hilo.start();
            }
        } catch (Exception e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}



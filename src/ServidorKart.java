import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorKart {

//    Desarrolla una clase Cliente que se conecte a 127.0.0.1:666, muestre un menú con las 6
//    opciones anteriores, permita al usuario escribir la opción por teclado, la envíe al servidor y
//    muestre en pantalla la respuesta recibida.
//    Tras recibir la respuesta del servidor, el cliente debe cerrar la conexión.


    public static void main(String[] args) {

        final int PUERTO = 666;
        int kilosPlatanos = 300;
        int kilosCaparazones = 150;

        InetSocketAddress direccion = new InetSocketAddress(PUERTO);

        try (ServerSocket serverSocket = new ServerSocket()) {
            serverSocket.bind(direccion);
            System.out.println("Servidor escuchando en el puerto: " + PUERTO);

            Socket clientSocket = serverSocket.accept();
            System.out.println("Cliente conectado");

            InputStream inputStream = clientSocket.getInputStream();
            byte[] buffer = new byte[1024];
            int bytesRead = inputStream.read(buffer);

            if (bytesRead== -1){
                System.out.println("No se ha recibido ningún dato");
                return;
            }

            String mensajeCliente = new String(buffer, 0, bytesRead).trim();
            System.out.println("Se ha recibido el mensaje del cliente " + mensajeCliente);

            // Preparar respuesta
            String mensajeServidor;

            if ("1".equals(mensajeCliente)) {
                mensajeServidor = "Kilos de platanos disponibles: " + kilosPlatanos;
            } else if ("2".equals(mensajeCliente)) {
                mensajeServidor = "Kilos de caparazones disponibles: " + kilosCaparazones;
            } else if ("3".equals(mensajeCliente)) {
                kilosPlatanos++;
                mensajeServidor = "Se ha recogido 1kg de platanos. Te quedan: " + kilosPlatanos + " Kg";
            } else if ("4".equals(mensajeCliente)) {
                kilosPlatanos--;
                mensajeServidor = "Se ha usado 1kg de platanos. Te quedan: " + kilosPlatanos +" Kg";
            } else if ("5".equals(mensajeCliente)) {
                kilosCaparazones++;
                mensajeServidor = "Se ha recogido 1kg de caparazones. Te quedan: " + kilosCaparazones + " Kg";
            } else if ("6".equals(mensajeCliente)) {
                kilosCaparazones--;
                mensajeServidor = "Se ha usado 1kg de caparazones. Te quedan: " + kilosCaparazones + " Kg";
            } else {
                mensajeServidor = "No se encuentra disponible esa opción en el menú.";
            }

            // Enviar respuesta al cliente
            OutputStream outputStream = clientSocket.getOutputStream();
            outputStream.write(mensajeServidor.getBytes());
            outputStream.flush();
            System.out.println("Mensaje enviado al cliente: " + mensajeServidor);
            System.out.println("Conexión con el cliente cerrada.");

        System.out.println("Servidor cerrado (fin del programa).");



    }catch (IOException e){
            System.err.println("Fallo al conectar " + e.getMessage());
        }



    }
}

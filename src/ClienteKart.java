import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Scanner;

public class ClienteKart {

    public static void main(String[] args) {
        final String IP_SERVIDOR = "127.0.0.1";
        final int PUERTO_SERVIDOR = 666;

        InetSocketAddress direccion = new InetSocketAddress(IP_SERVIDOR, PUERTO_SERVIDOR);
        Socket socket = null;

        try {
            socket = new Socket();
            socket.connect(direccion);

            // Mostrar menú al usuario
            System.out.println("MENÚ ACTIVIDAD PSP PLÁTANOS Y CAPARAZONES");
            System.out.println("1) KILOS DE PLATANOS EN ALMACÉN");
            System.out.println("2) KILOS DE CAPARAZONES EN EL ALMACÉN");
            System.out.println("3) RECOGER 1 KG DE PLÁTANOS");
            System.out.println("4) USAR 1 KG DE PLÁTANOS");
            System.out.println("5) RECOGER 1 KG DE CAPARAZONES");
            System.out.println("6) USAR 1 KG DE CAPARAZONES");
            System.out.print("Elige una opción (1, 2, 3, 4, 5 o 6): ");
            Scanner teclado = new Scanner(System.in);
            String opcion = teclado.nextLine().trim();

            // Enviar la opción al servidor
            OutputStream outputStream = socket.getOutputStream();
            outputStream.write(opcion.getBytes());
            outputStream.flush();

            InputStream inputStream = socket.getInputStream();
            byte[] buffer = new byte[1024];
            int bytesRead = inputStream.read(buffer);
            if (bytesRead != -1) {
                String respuestaServidor = new String(buffer, 0, bytesRead).trim();
                System.out.println("Respuesta del servidor: " + respuestaServidor);
            } else {
                System.out.println("No se ha recibido respuesta del servidor.");
            }

            socket.close();
            System.out.println("Conexión cerrada.");

        } catch (IOException e) {
            System.out.println("Error en el cliente: " + e.getMessage());
            try {
                if (socket != null) socket.close();

            } catch (Exception ex) {
                // ignoramos errores al cerrar
            }
        }
    }
}
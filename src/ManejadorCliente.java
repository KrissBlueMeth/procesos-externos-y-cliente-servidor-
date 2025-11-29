import java.net.Socket;
import java.io.InputStream;
import java.io.OutputStream;
public class ManejadorCliente implements Runnable {
    private Socket socket;

    static int kilosPlatanos = 300;
    static int kilosCaparazones = 150;
    public ManejadorCliente(Socket socket) {
        this.socket = socket;
    }
    @Override
    public void run() {
        try {
            InputStream inputStream = socket.getInputStream();
            OutputStream outputStream = socket.getOutputStream();
            // Leer la opción enviada por el cliente
            byte[] buffer = new byte[1024];
            int bytesRead = inputStream.read(buffer);
            if (bytesRead != -1) {
                String mensajeCliente = new String(buffer, 0, bytesRead).trim();
                System.out.println("Mensaje del cliente: " + mensajeCliente);
                String respuesta;
                if ("1".equals(mensajeCliente)) {
                    respuesta = "Kilos de platanos disponibles: " + kilosPlatanos;
                } else if ("2".equals(mensajeCliente)) {
                    respuesta =  "Kilos de caparazones disponibles: " + kilosCaparazones;
                } else if ("3".equals(mensajeCliente)) {
                    kilosPlatanos++;
                    respuesta = "Se ha recogido 1kg de platanos. Te quedan: " + kilosPlatanos + " Kg";
                } else if ("4".equals(mensajeCliente)) {
                    kilosPlatanos--;
                    respuesta = "Se ha usado 1kg de platanos. Te quedan: " + kilosPlatanos +" Kg";
                } else if ("5".equals(mensajeCliente)) {
                    kilosCaparazones++;
                    respuesta = "Se ha recogido 1kg de caparazones. Te quedan: " + kilosCaparazones + " Kg";
                } else if ("6".equals(mensajeCliente)) {
                    kilosCaparazones--;
                    respuesta = "Se ha usado 1kg de caparazones. Te quedan: " + kilosCaparazones + " Kg";
                } else {
                    respuesta = "No se encuentra disponible esa opción en el menú.";
                }
                // Enviar respuesta al cliente
                outputStream.write(respuesta.getBytes());
                outputStream.flush();
            }
            // Cerrar conexión con este cliente
            socket.close();
            System.out.println("Conexión con el cliente cerrada.");
        } catch (Exception e) {
            System.out.println("Error al atender a un cliente: " + e.getMessage());
        }
    }
}

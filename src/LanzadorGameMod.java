import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

public class LanzadorGameMod {


    public static void main(String[] args) {

        String classPath = System.getProperty("java.class.path");


        ProcessBuilder processBuilder = new ProcessBuilder("java", "-cp", classPath, "GameLauncher", leerArchivo());
        processBuilder.redirectOutput(crearArchivo("salida.txt"));
        processBuilder.redirectError(crearArchivo("error.txt"));
        try {
            //SIMULAR ERROR (descomentar la siguiente linea para simular error)
           // processBuilder.command("java", "-cp", "ClassPathERRONEO", "GameLauncher", leerArchivo());


            Process process = processBuilder.start();
            process.waitFor();
            System.out.println("El proceso se ha ejecutado correctamente");

        } catch (IOException | InterruptedException e) {
            System.err.println("Error al lanzar el proceso" + e.getMessage());
        }


    }

    public static String leerArchivo() {
        String resultado = "";
        String valorEntrada = "3";
        File archivoEntrada = new File("entrada.txt");

        try {
            Files.write(archivoEntrada.toPath(), valorEntrada.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            resultado = Files.readString(archivoEntrada.toPath());

        } catch (IOException e) {
            System.err.println("No se ha encontrado el archivo" + e.getMessage());

        }

        return resultado;
    }

    public static File crearArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);

        try {
            Files.createFile(archivo.toPath());

        } catch (IOException e) {
            System.err.println("No se pudo crear el archivo " + e.getMessage());

        }
        return archivo;


    }
}

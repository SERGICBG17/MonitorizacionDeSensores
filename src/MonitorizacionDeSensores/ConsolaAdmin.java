package MonitorizacionDeSensores;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ConsolaAdmin {
    private String servidor;
    private int puerto;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Scanner scanner;

    public ConsolaAdmin(String servidor, int puerto) {
    // TODO: Inicializar variables
    }

    public void conectar() throws IOException {
    // TODO:
    // 1. Crear Socket conectando a servidor:puerto
    // 2. Crear BufferedReader del InputStream
    // 3. Crear PrintWriter del OutputStream con autoFlush
    // 4. Leer mensaje de bienvenida del servidor
    }

    public void mostrarMenu() {
    // TODO: Mostrar comandos disponibles
    }

    public void ejecutar() {
    // TODO:
    // 1. Crear Scanner para leer del usuario
    // 2. Bucle infinito:
    // a. Mostrar prompt
    // b. Leer comando del usuario
    // c. Si es "SALIR", enviar al servidor y break
    // d. Si es "AYUDA", mostrar menú
    // e. Si es otro comando, enviarlo al servidor
    // f. Leer respuesta del servidor (puede ser multilínea)
    // g. Mostrar respuesta
    // 3. Cerrar recursos
    }

    private String leerRespuesta() throws IOException {
    // TODO: Leer respuesta del servidor
    // Puede ser multilínea, termina con línea vacía o "---FIN---"
        return "";
    }

    public void cerrar() {
    // TODO: Cerrar streams, socket y scanner
    }

    public static void main(String[] args) {
    // TODO:
    // 1. Validar args (servidor y puerto)
    // 2. Crear instancia de ConsolaAdmin
    // 3. Conectar al servidor
    // 4. Mostrar menú
    // 5. Ejecutar bucle de comandos
    // 6. Cerrar al terminar
    }

}
package MonitorizacionDeSensores;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ConsolaAdmin {
    private String servidor;
    private int puerto;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Scanner sc;

    public ConsolaAdmin(String servidor, int puerto) {
        // TODO: Inicializar variables
        this.servidor = servidor;
        this.puerto = puerto;
    }

    public void conectar() {
        // TODO:
        try {
            // 1. Crear Socket conectando a servidor:puerto
            socket = new Socket(servidor, puerto);
            // 2. Crear BufferedReader del InputStream
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            // 3. Crear PrintWriter del OutputStream con autoFlush
            out = new PrintWriter(socket.getOutputStream(), true);
            // 4. Leer mensaje de bienvenida del servidor
            String bienvenida = in.readLine();
            if(bienvenida != null) {
                System.out.println(bienvenida);
            }else{
                System.out.println("No se obtuvo mensaje de bienvenida");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public void mostrarMenu() {
        // TODO: Mostrar comandos disponibles
        System.out.println("Comandos disponibles:");
        System.out.println("ESTADO - Obtener resumen de todos los sensores");
        System.out.println("SENSOR <TIPO> <ID> - Obtener dato específico de un sensor");
        System.out.println("AYUDA - Mostrar lista de comandos");
        System.out.println("SALIR - Cerrar conexión");
    }

    public void ejecutar() {
        // TODO:
        // 1. Crear Scanner para leer del usuario
        sc = new Scanner(System.in);
        // 2. Bucle infinito:
        while (true) {
            // a. Mostrar prompt
            System.out.print(servidor+"> ");
            // b. Leer comando del usuario
            String opcion = sc.nextLine();
            // c. Si es "SALIR", enviar al servidor y break
            if (opcion.equalsIgnoreCase("SALIR")) {
                out.println("SALIR");
                break;

            } else if (opcion.equalsIgnoreCase("AYUDA")) {
                // d. Si es "AYUDA", mostrar menú
                mostrarMenu();
            } else {
                // e. Si es otro comando, enviarlo al servidor
                out.println(opcion);
                // f. Leer respuesta del servidor (puede ser multilínea)
                try {
                    String mensaje = leerRespuesta();
                    System.out.println(mensaje);
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }

            }

        }

    }

    private String leerRespuesta() throws IOException {
        // TODO: Leer respuesta del servidor
        // Puede ser multilínea, termina con línea vacía o "---FIN---"
        String linea;
        StringBuffer sb = new StringBuffer();
        try {
            while ((linea = in.readLine()) != null) {
                if (linea.equalsIgnoreCase("---FIN---")){
                    break;
                }
                sb.append(linea).append('\n');
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return sb.toString();
    }

    public void cerrar() {
        // TODO: Cerrar streams, socket y scanner
        try {
            in.close();
            out.close();
            sc.close();
            socket.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        // TODO:
        // 1. Validar args (servidor y puerto)
        if(args.length==2){
            // 2. Crear instancia de ConsolaAdmin
            ConsolaAdmin consolaAdmin = new ConsolaAdmin(args[0], Integer.parseInt(args[1]));
            // 3. Conectar al servidor
            consolaAdmin.conectar();
            // 4. Mostrar menú
            consolaAdmin.mostrarMenu();
            // 5. Ejecutar bucle de comandos
            consolaAdmin.ejecutar();
            // 6. Cerrar al terminar
            consolaAdmin.cerrar();
        }else{
            System.out.println("Argumentos incorrectos");
        }

    }

}
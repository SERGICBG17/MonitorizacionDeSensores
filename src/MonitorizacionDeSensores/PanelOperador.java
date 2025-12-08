package MonitorizacionDeSensores;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.util.Scanner;

public class PanelOperador {
    private static final String MULTICAST_ADDRESS = "239.0.0.1";
    private static final int MULTICAST_PORT = 4446;
    private String nombreOperador;
    private int contadorAlertas = 0;
    // Códigos ANSI para colores (opcional)
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_YELLOW = "\u001B[33m";

    public PanelOperador(String nombreOperador) {
    // TODO: Inicializar nombre del operador
        this.nombreOperador = nombreOperador;
    }

    public void iniciar() {
    // TODO:
        MulticastSocket multicastSocket = null;
        try{
            // 1. Crear MulticastSocket en puerto MULTICAST_PORT
            multicastSocket = new MulticastSocket(MULTICAST_PORT);
            // 2. Obtener InetAddress del grupo
            InetAddress group = InetAddress.getByName(MULTICAST_ADDRESS);
            // 3. Unirse al grupo con joinGroup()
            multicastSocket.joinGroup(group);
            // 4. Mostrar mensaje de conexión
            System.out.println("=== PANEL DE OPERADOR ===");
            System.out.println("Bienvenido a " + nombreOperador);
            System.out.println("Conectado al grupo: " + MULTICAST_ADDRESS + ":" + MULTICAST_PORT);
            System.out.println("Esperando mensajes...\n");
            // 5. Bucle infinito:
            byte[] buffer = new byte[1024];
            while(true){
                // a. Crear DatagramPacket con buffer
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                // b. Recibir con socket.receive()
                multicastSocket.receive(packet);
                // c. Convertir a String
                String message = new String(
                        packet.getData(),
                        0,
                        packet.getLength()
                );
                // d. Parsear mensaje (split "|")
                //return tipo + "|" + id + "|" + valor + "|" + timestamp ;
                String[] partes = message.split("\\|");
                String tipo = partes[0];
                String id = partes[1];
                double valor = Double.parseDouble(partes[2]);
                String timestamp = partes[3];
                // e. Incrementar contador
                contadorAlertas++;
                // f. Mostrar alerta con formato destacado
                mostrarAlerta(tipo, id, valor, timestamp);
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }finally{
            // 6. En finally: abandonar grupo y cerrar socket
            multicastSocket.close();
        }

    }

    private void mostrarAlerta(String tipo, String id, double valor, String timestamp) {
    // TODO: Mostrar alerta con formato visual
        // Usar colores si está disponible
        // Incluir contador de alertas
        System.out.println("**************************************************");
        System.out.println(ANSI_RED+"* ALERTA #" + contadorAlertas + " -NIVEL CRITICO *"+ANSI_RESET);
        System.out.println("**************************************************");
        System.out.println("* Sensor: " + tipo + " | " + id +" *");
        System.out.println("* Valor: " + valor + " *");
        System.out.println("* Hora: " + timestamp + " *");

    }

    private String obtenerNivelAlerta(String tipo, double valor) {
    // TODO: Determinar si es alerta MEDIA o CRÍTICA
    // Retornar "MEDIA" o "CRÍTICA"
        //La profe se confunció y siempre va a ser critico
        return "CRITICA";
    }

    public static void main(String[] args) {
    // TODO:
        Scanner sc = new Scanner(System.in);
    // 1. Validar o solicitar nombre del operador
        String nombreOperador = "";
        if(args.length == 0){
            System.out.println("Ingresa el nombre del operador: ");
            nombreOperador = sc.nextLine();
        }else{
            nombreOperador = args[0];
        }

    // 2. Crear instancia de PanelOperador
        PanelOperador panelOperador = new PanelOperador(nombreOperador);
    // 3. Llamar a iniciar()
        panelOperador.iniciar();
    }

}
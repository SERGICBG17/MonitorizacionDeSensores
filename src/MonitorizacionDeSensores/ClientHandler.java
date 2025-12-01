package MonitorizacionDeSensores;

import java.io.*;
import java.net.Socket;

import static MonitorizacionDeSensores.ServidorCentral.ultimosDatos;

public class ClientHandler extends Thread {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
    // TODO:
        // 1. Crear BufferedReader y PrintWriter
        try(PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            // 2. Enviar mensaje de bienvenida
            out.println("Bienvenido a Monitorizacion de Sensores");
            // 3. Bucle de comandos:
            while(true){
                // a. Leer comando del cliente
                String linea = in.readLine();
                // b. Si es "ESTADO": enviar resumen de todos los sensores
                // c. Si es "SENSOR tipo id": enviar dato específico
                // d. Si es "SALIR": cerrar conexión
                if(linea.equalsIgnoreCase("ESTADO")){
                    String resumen = generarResumen();
                    out.println(resumen);
                }else if(linea.contains("|")){
                    String dato = ultimosDatos.get(linea);
                    out.println(dato);
                } else if(linea.equalsIgnoreCase("SALIR")){
                    socket.close();
                }
                // 4. Cerrar streams y socket
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    private String generarResumen() {
    // TODO: Crear resumen de todos los sensores
        StringBuilder sb = new StringBuilder();
        sb.append("=== ESTADO DEL SISTEMA ===\n");
        sb.append("Total sensores: " + ultimosDatos.size() + "\n\n");
        // Recorrer ultimosDatos y agregar cada sensor
        for(int i = 0; i < ultimosDatos.size(); i++){
            sb.append(ultimosDatos.get(i) + "\n");
        }
        return sb.toString();
    }

}

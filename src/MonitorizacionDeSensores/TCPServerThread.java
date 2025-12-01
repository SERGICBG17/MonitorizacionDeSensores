package MonitorizacionDeSensores;

import java.net.ServerSocket;

import static MonitorizacionDeSensores.ServidorCentral.TCP_PORT;

public class TCPServerThread extends Thread {
    @Override
    public void run() {
    // TODO:
        ServerSocket serverSocket = null;
        try{
            // 1. Crear ServerSocket en puerto TCP_PORT
            serverSocket = new ServerSocket(TCP_PORT);
            // 2. Bucle infinito:
            while(true){
                // a. Aceptar conexión con accept()
                serverSocket.accept();
                // b. Crear ClientHandler para manejar la conexión
                    ClientHandler cliente = new ClientHandler(serverSocket.accept());
                // c. Lanzar ClientHandler en nuevo hilo
                    cliente.start();
                    cliente.join();
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

}

package MonitorizacionDeSensores;

import java.util.concurrent.ConcurrentHashMap;

public class ServidorCentral {
    public static final int UDP_PORT = 5000;
    public static final int TCP_PORT = 6000;
    public static final String MULTICAST_ADDRESS = "239.0.0.1";
    public static final int MULTICAST_PORT = 4446;
    // Almacena último valor de cada sensor: clave = "TIPO|ID", valor = último dato
    public static ConcurrentHashMap<String, String> ultimosDatos = new ConcurrentHashMap<>();

    public static void main(String[] args) {
    // TODO:
    // 1. Crear y lanzar UDPReceiverThread
        UDPReceiverThread udpReceiverThread = new UDPReceiverThread();
        udpReceiverThread.start();
    // 2. Crear y lanzar TCPServerThread
        TCPServerThread tcpServerThread = new TCPServerThread();
        tcpServerThread.start();

//        try {
//            udpReceiverThread.join();
//            tcpServerThread.join();
//        } catch (InterruptedException e) {
//            System.out.println(e);
//        }

    }

}
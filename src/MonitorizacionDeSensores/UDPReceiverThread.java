package MonitorizacionDeSensores;

import java.net.InetAddress;
import java.net.MulticastSocket;

public class UDPReceiverThread extends Thread {
    @Override
    public void run() {
    // TODO:
    // 1. Crear DatagramSocket en puerto UDP_PORT
    // 2. Crear MulticastSocket para enviar alertas
    // 3. Obtener InetAddress del grupo multicast
    // 4. Bucle infinito:
    // a. Recibir DatagramPacket
    // b. Convertir a String y parsear (split "|")
    // c. Guardar en ultimosDatos
    // d. Verificar si hay alerta
    // e. Si hay alerta, enviar por multicast
    // f. Mostrar dato recibido en consola
    }

    private boolean esAlerta(String tipo, double valor) {
    // TODO: Verificar umbrales según tipo
        return false;
    }

    private void enviarAlerta(MulticastSocket mSocket, InetAddress group, String tipo, String id, double valor) {
    // TODO: Enviar mensaje de alerta por multicast
    // Formato: ALERTA|TIPO|ID|VALOR|TIMESTAMP
    }

}

package MonitorizacionDeSensores;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static MonitorizacionDeSensores.ServidorCentral.*;

public class UDPReceiverThread extends Thread {
    @Override
    public void run() {
    // TODO:
        DatagramSocket datagramSocket = null;
        MulticastSocket multicastSocket = null;
        try{
            // 1. Crear DatagramSocket en puerto UDP_PORT
            datagramSocket = new DatagramSocket(UDP_PORT);
            // 2. Crear MulticastSocket para enviar alertas
            multicastSocket = new MulticastSocket(MULTICAST_PORT);
            // 3. Obtener InetAddress del grupo multicast
            InetAddress group = InetAddress.getByName(MULTICAST_ADDRESS);
            // 4. Bucle infinito:
            byte[] buffer = new byte[1024];//Creo un buffer de 1024 bytes
            while(true){
                // a. Recibir DatagramPacket
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                datagramSocket.receive(packet);
                // b. Convertir a String y parsear (split "|")
                String message = new String(
                        packet.getData(),
                        0,
                        packet.getLength()
                );
                //return tipo + "|" + id + "|" + valor + "|" + timestamp ;
                String[] partes = message.split("\\|");
                String tipo = partes[0];
                String id  = partes[1];
                double valor = Double.parseDouble(partes[2]);
                String timestamp = partes[3];
                // c. Guardar en ultimosDatos
                String clave = tipo+"|"+id;
                ultimosDatos.put(clave,"Valor: "+valor+" timestamp: "+timestamp);
                // d. Verificar si hay alerta
                if(esAlerta(tipo,valor)){
                    // e. Si hay alerta, enviar por multicast
                    enviarAlerta(multicastSocket,group,tipo,id,valor);
                    // f. Mostrar dato recibido en consola
                    System.out.println("recibido: " + message);
                }
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    private boolean esAlerta(String tipo, double valor) {
    // TODO: Verificar umbrales según tipo
        boolean respuesta = false;

        if(tipo.equalsIgnoreCase("TEMPERATURA")){
            //TEMPERATURA > 30°C → ALERTA
            if(valor > 30){
                respuesta = true;
            }
        }else if(tipo.equalsIgnoreCase("PRESION")){
            //o PRESION < 990 hPa o > 1040 hPa → ALERTA
            if(valor < 990 || valor > 1040){
                respuesta = true;
            }
        }else if(tipo.equalsIgnoreCase("HUMEDAD")){
            //o HUMEDAD > 80% → ALERTA
            if(valor > 80){
                respuesta = true;
            }
        }

        return respuesta;
    }

    private void enviarAlerta(MulticastSocket mSocket, InetAddress group, String tipo, String id, double valor) {
    // TODO: Enviar mensaje de alerta por multicast
    // Formato: ALERTA|TIPO|ID|VALOR|TIMESTAMP
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String timestamp = LocalDateTime.now().format(formatter);
        String mensaje = "ALERTA" + "|" + tipo + "|" + id + "|" + valor + "|" + timestamp;

        byte[] buffer = mensaje.getBytes();
        DatagramPacket packet = new DatagramPacket(
                buffer,
                buffer.length,
                group,
                mSocket.getLocalPort()
        );
        try {
            mSocket.send(packet);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

}

package MonitorizacionDeSensores;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Sensor {
    private String tipo;
    private String id;
    private String servidor;
    private int puerto;

    public Sensor(String tipo, String id, String servidor, int puerto) {
        // TODO: Inicializar variables
        this.tipo = tipo;
        this.id = id;
        this.servidor = servidor;
        this.puerto = puerto;
    }

    private double generarValor() {
        // TODO: Generar valor aleatorio según el tipo de sensor
        double valor = 0.0;

        if(tipo.equalsIgnoreCase("TEMPERATURA")) {
            // TEMPERATURA: 15.0 - 35.0
            valor = (Math.random() * 20) + 15;
        }else if(tipo.equalsIgnoreCase("PRESION")) {
            // PRESION: 980.0 - 1050.0
            valor = (Math.random() * 70) + 980;
        }else if(tipo.equalsIgnoreCase("HUMEDAD")) {
            // HUMEDAD: 30.0 - 90.0
            valor = (Math.random() * 60) + 30;
        }

        return valor;
    }

    private String construirMensaje(double valor) {
        // TODO: Construir mensaje con formato TIPO|ID|VALOR|TIMESTAMP
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String timestamp = LocalDateTime.now().format(formatter);
        return tipo + "|" + id + "|" + valor + "|" + timestamp ;
    }

    public void iniciar() {
        // TODO:
        DatagramSocket socket = null;
        try{
            // 1. Crear DatagramSocket
            socket = new DatagramSocket();
            // 2. Obtener InetAddress del servidor
            InetAddress group = InetAddress.getByName(servidor);
            // 3. Bucle infinito:
            while(true){
                // a. Generar valor
                double valor = generarValor();
                // b. Construir mensaje
                String mensaje = construirMensaje(valor);
                // c. Convertir a bytes
                byte[] buffer = mensaje.getBytes();
                // d. Crear DatagramPacket con destino (servidor, puerto)
                DatagramPacket packet = new DatagramPacket(
                        buffer,
                        buffer.length,
                        group,
                        puerto
                );
                // e. Enviar con socket.send()
                Thread.sleep(1000);//se me había olvidado que espere 1 segundo
                socket.send(packet);
                // f. Mostrar mensaje enviado
                System.out.println(mensaje);
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally {
            // 4. Cerrar socket en finally
            if (socket != null && !socket.isClosed()) {
                socket.close();
                System.out.println("Socket cerrado.");
            }
        }

    }

    public static void main(String[] args) {
        // TODO:
        // 1. Validar que args.length == 4
        if(args.length == 4){
            // 2. Extraer parámetros: tipo, id, servidor, puerto
            String tipo = args[0];
            String id = args[1];
            String servidor = args[2];
            int puerto = Integer.parseInt(args[3]);
            // 3. Crear instancia de Sensor
            Sensor sensor = new Sensor(tipo, id, servidor, puerto);
            // 4. Llamar a iniciar()
            sensor.iniciar();
        }else{
            System.out.println("Numero de argumentos no valido.");
        }

    }

}

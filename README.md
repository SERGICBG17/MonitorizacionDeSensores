# Sistema de Monitorización de Sensores Industrial

Este proyecto consiste en un sistema distribuido de monitorización para una planta industrial desarrollado en Java. El sistema recopila telemetría de sensores, gestiona alertas críticas y ofrece una interfaz de administración para la supervisión global del estado del sistema.

## Arquitectura del Sistema

El sistema implementa una arquitectura híbrida que utiliza diferentes protocolos de transporte según las necesidades de comunicación:

1. Sensores (UDP): Envío de datos de telemetría a alta frecuencia hacia el servidor central.
2. Servidor Central (Multihilo): Núcleo del sistema que gestiona simultáneamente protocolos UDP, TCP y Multicast.
3. Consola de Administración (TCP): Conexión orientada a flujo para consultas detalladas del estado actual.
4. Panel de Operador (Multicast): Difusión de alertas en tiempo real a múltiples operadores de forma eficiente.

---

## Componentes del Proyecto

### Apartado A: Sensores (UDP)
Los sensores simulan dispositivos que monitorean temperatura, presión y humedad. Envían datos cada segundo para minimizar la sobrecarga de red, asumiendo que la pérdida ocasional de paquetes no es crítica.
* Generación de valores aleatorios realistas: Temperatura (15-35°C), Presión (980-1050 hPa) y Humedad (30-90%).
* Formato de mensaje: TIPO|ID|VALOR|TIMESTAMP.

### Apartado B: Servidor Central
Actúa como el corazón del sistema y gestiona tres hilos principales:
* Hilo UDP: Recibe datos de sensores en el puerto 5000 y mantiene un registro de los últimos valores.
* Hilo TCP: Acepta conexiones en el puerto 6000 para proporcionar estadísticas y resúmenes a los administradores.
* Detección de Alertas: Si los valores superan umbrales específicos (ej. Temperatura > 30°C), envía una alerta inmediata vía Multicast.

### Apartado C: Consola de Administración (TCP)
Permite a los administradores interactuar con el servidor central mediante comandos:
* ESTADO: Obtiene un resumen detallado de todos los sensores activos.
* SENSOR <tipo> <id>: Consulta el dato específico de un sensor determinado.
* AYUDA: Muestra la lista de comandos disponibles.
* SALIR: Cierra la conexión de forma segura.

### Apartado D: Panel de Operador (Multicast)
Aplicación diseñada para recibir alertas críticas en tiempo real. Se suscribe al grupo multicast 239.0.0.1:4446, permitiendo que múltiples operadores supervisen el sistema simultáneamente sin requerir conexiones individuales al servidor.

---

## Guía de Ejecución

Para el correcto funcionamiento del sistema integrado, se recomienda seguir este orden de inicio:

1. Iniciar el Servidor:
   java -jar ServidorCentral.jar

2. Iniciar Paneles de Operadores:
   java -jar PanelOperador.jar "Nombre_Operador"

3. Iniciar Sensores:
   java -jar Sensor.jar TEMPERATURA 001 localhost 5000
   java -jar Sensor.jar PRESION 002 localhost 5000

4. Iniciar Consola de Administración:
   java -jar ConsolaAdmin.jar localhost 6000

---

## Tecnologías Utilizadas
* Lenguaje: Java (JDK 17+).
* Redes: Sockets TCP (ServerSocket), UDP (DatagramSocket) y Multicast (MulticastSocket).
* Concurrencia: Gestión multihilo mediante Threads y uso de ConcurrentHashMap para la integridad de los datos compartidos.

---
Proyecto desarrollado para el módulo de Programación de Servicios y Procesos - 2DAM (IES Luis Vives).

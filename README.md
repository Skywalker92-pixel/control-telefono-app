# Control de Teléfono - Laboratorio Controlado de C2 (Command & Control)

Este proyecto consiste en un laboratorio académico y controlado diseñado para demostrar el funcionamiento de un sistema de **Command & Control (C2)** simple a través de sockets TCP entre un dispositivo Android y un servidor de control en Python. Su objetivo es entender cómo funcionan las conexiones en segundo/primer plano, el manejo de sockets persistentes y la importancia del sistema de permisos en entornos móviles Android.

---

## 📁 Estructura del Proyecto

El repositorio está dividido en dos partes principales:

1. **`android-client/`**: Aplicación de Android desarrollada en Java.
   - Contiene un servicio en primer plano (**Foreground Service**) llamado `ConnectionService` para mantener la conexión persistente con el servidor C2 incluso si la aplicación principal se minimiza.
   - Solicita y comprueba el permiso nativo `READ_SMS` para demostrar el acceso controlado a recursos del dispositivo.

2. **`c2-server/`**: Servidor de control desarrollado en Python (`app.py`).
   - Crea un socket TCP interactivo en el puerto `8080` que espera la conexión de la app móvil.
   - Proporciona una interfaz de consola interactiva para enviar comandos en tiempo real al dispositivo Android conectado.

---

## 🎮 Comandos Soportados por el Servidor

Una vez conectado el dispositivo, el servidor C2 puede enviar los siguientes comandos interactivos:

| Comando | Descripción | Respuesta del Dispositivo Android |
| :--- | :--- | :--- |
| **`PING`** | Verifica la disponibilidad de la conexión. | `PONG - Dispositivo Android activo y respondiendo.` |
| **`LEER_SMS`** | Simula y lee los últimos 3 mensajes SMS en la bandeja de entrada. | Retorna el remitente y cuerpo de los SMS, o un error controlado de falta de permisos (`SecurityException`) si no fueron otorgados. |
| **`SALIR`** | Cierra la sesión interactiva y apaga la conexión de forma limpia. | Desconecta el socket y detiene el servicio en Android. |

---

## 🛠️ Instrucciones de Configuración y Uso

### 1. Configurar y Arrancar el Servidor C2 (Python)

1. Ve a la carpeta del servidor:
   ```bash
   cd c2-server
   ```
2. Ejecuta el script del servidor con Python 3:
   ```bash
   python app.py
   ```
3. El servidor empezará a escuchar conexiones en el puerto `8080` de tu red local y mostrará:
   `[*] Servidor C2 iniciado. Escuchando en 0.0.0.0:8080...`

### 2. Configurar y Compilar el Cliente (Android)

1. Abre el proyecto en **Android Studio** seleccionando la carpeta `android-client`.
2. Abre el archivo `ConnectionService.java` localizado en:
   `android-client/app/src/main/java/com/curso/controlapp/ConnectionService.java`
3. Modifica la constante `SERVER_IP` en la línea 24 con la IP local real de la máquina donde estás ejecutando el servidor de Python:
   ```java
   private static final String SERVER_IP = "192.168.X.X"; // Tu dirección IP local
   ```
4. Compila y ejecuta la aplicación en tu dispositivo físico Android (en la misma red local) o en un emulador.

### 3. Ejecución del Laboratorio

1. Al abrir la app en Android, esta intentará conectarse inmediatamente a la IP del servidor.
2. En la terminal del servidor Python verás el mensaje de éxito:
   `[+] ¡Dispositivo conectado exitosamente desde: 192.168.X.X!`
3. Escribe los comandos en la consola del servidor (ej. `PING` o `LEER_SMS`) para interactuar con el dispositivo móvil.

---

## 🛡️ Propósito Académico y Seguridad

Este proyecto ha sido desarrollado exclusivamente con **fines académicos, didácticos y demostrativos**.
* **Visualización de Permisos**: Permite comprobar en tiempo real cómo el sistema Android bloquea accesos no autorizados a datos sensibles (SMS) a menos que el usuario acepte explícitamente el permiso de lectura.
* **Uso de Foreground Services**: Muestra la implementación correcta y obligatoria del sistema de notificaciones persistentes exigido por las políticas modernas de Android para notificar al usuario sobre procesos activos de red en segundo plano.

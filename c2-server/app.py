import socket
import sys

# Configuración de red local
HOST = '0.0.0.0'  # Escucha en todas las interfaces de red disponibles de la PC
PORT = 8080       # Puerto elegido para el laboratorio controlado

def iniciar_servidor():
    # 1. Creación del socket TCP
    server_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    # Permite reutilizar el puerto inmediatamente si el script se reinicia
    server_socket.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
    
    try:
        # 2. Enlace del puerto
        server_socket.bind((HOST, PORT))
        # Escucha conexiones entrantes (cola máxima de 1 conexión para el laboratorio)
        server_socket.listen(1)
        print(f"[*] Servidor C2 iniciado. Escuchando en {HOST}:{PORT}...")
        print("[*] Esperando la conexión del dispositivo Android...")
        
        # 3. Aceptación de la conexión del cliente (APK)
        client_socket, client_address = server_socket.accept()
        print(f"\n[+] ¡Dispositivo conectado exitosamente desde: {client_address[0]}!")
        print("==============================================================")
        print(" Menú de Comandos Disponibles:")
        print("   - PING          : Verifica el estado de la conexión.")
        print("   - LEER_SMS      : Simula la solicitud de lectura de mensajes.")
        print("   - SALIR         : Cierra la sesión de manera segura.")
        print("==============================================================")
        
        # 4. Bucle interactivo de comandos (Loop de control)
        while True:
            # Solicitar comando por consola
            comando = input(f"C2-Console@{client_address[0]}> ").strip()
            
            if not comando:
                continue
                
            # Enviar el comando al cliente codificado en bytes (UTF-8)
            client_socket.send((comando + '\n').encode('utf-8'))  # '\n' requerido por readLine() en Android
            
            if comando.upper() == 'SALIR':
                print("[*] Cerrando conexión de forma ordenada...")
                break
                
            # Esperar y recibir la respuesta del cliente (Buffer de 4096 bytes)
            respuesta = client_socket.recv(4096).decode('utf-8')
            print(f"[Respuesta del Dispositivo]:\n{respuesta}\n")
            
    except KeyboardInterrupt:
        print("\n[-] Servidor interrumpido manualmente.")
    except Exception as e:
        print(f"[-] Ocurrió un error en el servidor: {e}")
    finally:
        # 5. Cierre seguro de sockets para liberar los recursos del sistema operativo
        if 'client_socket' in locals():
            client_socket.close()
        server_socket.close()
        print("[*] Servidor apagado limpiamente.")

if __name__ == "__main__":
    iniciar_servidor()
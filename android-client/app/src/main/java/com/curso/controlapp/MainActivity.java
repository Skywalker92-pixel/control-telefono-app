package com.curso.controlapp;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String TAG = "C2_Lab_MainActivity";
    private static final int SMS_PERMISSION_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Cargar la interfaz básica
        try {
            setContentView(R.layout.activity_main);
        } catch (Exception e) {
            Log.d(TAG, "Continuando sin interfaz gráfica compleja para fines de simulación.");
        }

        verificarYActivarFlujo();
    }

    private void verificarYActivarFlujo() {
        // Validación de permisos utilizando la API nativa del SDK de Android
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.READ_SMS) == PackageManager.PERMISSION_GRANTED) {
                Log.d(TAG, "[+] El permiso READ_SMS ya está activo.");
                iniciarServicioConexion();
            } else {
                Log.d(TAG, "[*] Solicitando permiso READ_SMS al usuario de forma nativa...");
                requestPermissions(new String[]{Manifest.permission.READ_SMS}, SMS_PERMISSION_CODE);
            }
        } else {
            // En versiones antiguas de Android, los permisos se conceden en la instalación
            iniciarServicioConexion();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == SMS_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Log.d(TAG, "[+] Permiso otorgado por el usuario.");
                Toast.makeText(this, "Permiso concedido para el laboratorio", Toast.LENGTH_SHORT).show();
            } else {
                Log.w(TAG, "[-] El usuario denegó el acceso a sus SMS.");
                Toast.makeText(this, "Permiso denegado. El canal SMS estará restringido.", Toast.LENGTH_LONG).show();
            }

            iniciarServicioConexion();
        }
    }

    private void iniciarServicioConexion() {
        Log.d(TAG, "[*] Lanzando ConnectionService...");
        Intent intent = new Intent(this, ConnectionService.class);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent);
        } else {
            startService(intent);
        }

        finish();
    }
}
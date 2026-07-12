package com.unitutor.client;

import com.unitutor.client.ui.Menus;
import com.unitutor.client.data.impl.ApiClient;
import com.unitutor.client.util.ServerChecker;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("UniTutor - Sistema de Tutorias");
            System.out.println("=".repeat(60) + "\n");

            ApiClient.printApiInfo();

            System.out.println("Paso 1: Validando conexion a la API...");
            ServerChecker.checkServer();

            System.out.println("Paso 2: Verificando disponibilidad del servidor...");
            try {
                String response = ApiClient.get("/api/health");
                if (response != null && response.contains("ok")) {
                    System.out.println(" Conexion a API validada exitosamente\n");
                } else {
                    System.out.println(" Respuesta inesperada del servidor\n");
                }
            } catch (Exception e) {
                System.out.println(" [ADVERTENCIA] No se puede conectar al servidor backend");
                System.out.println("  La aplicacion funcionara en modo DEMO sin persistencia");
                System.out.println("  Para ejecutar con BD: java BackendServer\n");
            }

            System.out.println("Paso 3: Iniciando interfaz de usuario...\n");
            Menus menus = new Menus();
            menus.showMainMenu();

        } catch (Exception e) {
            System.err.println("\n Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

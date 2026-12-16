package com.mycompany.proyectofinalpcs;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorPedidos {
    private static final int PUERTO = 5000;

    public static void iniciarServidor() {
        Thread hiloServidor = new Thread(new Runnable() {
            @Override
            public void run() {
                try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
                    while (true) {
                        Socket cliente = serverSocket.accept();
                        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()))) {
                            String mensaje = entrada.readLine();
                            if (mensaje != null) {
                                System.out.println("[RED - FideBurguesas] " + mensaje);
                            }
                        }
                    }
                } catch (IOException ex) {
                    System.err.println("Error en servidor de red: " + ex.getMessage());
                }
            }
        });
        hiloServidor.setDaemon(true);
        hiloServidor.start();
    }
}

package com.mycompany.proyectofinalpcs;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteRedPedido {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    public static void enviarNotificacion(String mensaje) {
        try (Socket socket = new Socket(HOST, PUERTO);
             PrintWriter salida = new PrintWriter(socket.getOutputStream(), true)) {
            salida.println(mensaje);
        } catch (IOException ex) {
            System.err.println("No se pudo enviar notificación por red: " + ex.getMessage());
        }
    }
}
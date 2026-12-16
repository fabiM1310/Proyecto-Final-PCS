package com.mycompany.proyectofinalpcs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/fideburguesas_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Caravaltc13*";

    public static Connection conectar() throws FideBurguesasExcepcion {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException ex) {
            throw new FideBurguesasExcepcion("Error de conexión a la base de datos: " + ex.getMessage());
        }
    }
}
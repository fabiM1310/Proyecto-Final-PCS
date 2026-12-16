package com.mycompany.proyectofinalpcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public Usuario iniciarSesion(String username, String contrasena) throws FideBurguesasExcepcion {
        String sql = "SELECT idUsuario, nombre, username, contrasena, rol FROM Usuario WHERE username = ? AND contrasena = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, contrasena);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                        String.valueOf(rs.getInt("idUsuario")),
                        rs.getString("nombre"),
                        rs.getString("username"),
                        rs.getString("contrasena"),
                        rs.getString("rol")
                    );
                }
            }
            return null;
        } catch (SQLException ex) {
            throw new FideBurguesasExcepcion("Error al consultar usuario: " + ex.getMessage());
        }
    }

    public void registrarUsuario(Usuario usuario, String contrasena) throws FideBurguesasExcepcion {
        String sql = "INSERT INTO Usuario (nombre, username, contrasena, rol) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getUsername());
            ps.setString(3, contrasena);
            ps.setString(4, usuario.getRol());
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new FideBurguesasExcepcion("Error al registrar usuario: " + ex.getMessage());
        }
    }
}

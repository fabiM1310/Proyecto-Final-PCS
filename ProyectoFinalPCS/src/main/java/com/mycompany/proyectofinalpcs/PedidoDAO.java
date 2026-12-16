package com.mycompany.proyectofinalpcs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public void guardarPedido(Pedido pedido) throws FideBurguesasExcepcion {
        String sqlPedido = "INSERT INTO Pedido (idPedido, idUsuario, estado, total) VALUES (?, ?, ?, ?)";
        String sqlDetalle = "INSERT INTO DetallePedido (idDetalle, idPedido, codigoItem, cantidad, subtotal) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.conectar()) {
            conn.setAutoCommit(false);

            try (PreparedStatement psPedido = conn.prepareStatement(sqlPedido);
                 PreparedStatement psDetalle = conn.prepareStatement(sqlDetalle)) {

                psPedido.setString(1, pedido.getIdPedido());
                psPedido.setString(2, pedido.getIdUsuario());
                psPedido.setString(3, pedido.getEstado());
                psPedido.setDouble(4, pedido.getTotal());
                psPedido.executeUpdate();

                for (DetallePedido d : pedido.getDetalles()) {
                    psDetalle.setString(1, d.getIdDetalle());
                    psDetalle.setString(2, pedido.getIdPedido());
                    psDetalle.setString(3, d.getCodigoItem());
                    psDetalle.setInt(4, d.getCantidad());
                    psDetalle.setDouble(5, d.getSubtotal());
                    psDetalle.executeUpdate();
                }

                conn.commit();
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException ex) {
            throw new FideBurguesasExcepcion("Error al guardar pedido en BD: " + ex.getMessage());
        }
    }

    public List<Pedido> obtenerPedidosPendientes() throws FideBurguesasExcepcion {
        List<Pedido> pendientes = new ArrayList<>();
        String sql = "SELECT idPedido, idUsuario, estado, total FROM Pedido WHERE estado = 'Pendiente'";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pedido p = new Pedido(rs.getString("idPedido"), rs.getString("idUsuario"));
                p.setEstado(rs.getString("estado"));
                p.setTotal(rs.getDouble("total"));
                pendientes.add(p);
            }
            return pendientes;
        } catch (SQLException ex) {
            throw new FideBurguesasExcepcion("Error al cargar pedidos pendientes: " + ex.getMessage());
        }
    }

    public void actualizarEstadoPedido(String idPedido, String nuevoEstado) throws FideBurguesasExcepcion {
        String sql = "UPDATE Pedido SET estado = ? WHERE idPedido = ?";
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setString(2, idPedido);
            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new FideBurguesasExcepcion("Error al actualizar estado del pedido: " + ex.getMessage());
        }
    }
}
